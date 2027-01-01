package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.data.AudioRecording
import com.example.data.SoundscapeType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

data class AudioPlayerState(
    val activeRecording: AudioRecording? = null,
    val isPlaying: Boolean = false,
    val positionSeconds: Int = 0,
    val durationSeconds: Int = 0,
) {
    val progress: Float
        get() = if (durationSeconds <= 0) 0f else (positionSeconds.toFloat() / durationSeconds).coerceIn(0f, 1f)
}

/**
 * Generates gentle, real-time ambient field soundscapes locally via [AudioTrack]
 * so every recording control provides soothing live audio without requiring network files.
 */
class FieldAudioPlayer {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var synthJob: Job? = null
    private var tickerJob: Job? = null

    private val _state = MutableStateFlow(AudioPlayerState())
    val state: StateFlow<AudioPlayerState> = _state.asStateFlow()

    fun toggleRecording(recording: AudioRecording) {
        val current = _state.value
        if (current.activeRecording?.id == recording.id) {
            if (current.isPlaying) {
                pause()
            } else {
                resume()
            }
            return
        }
        playFromStart(recording)
    }

    private fun playFromStart(recording: AudioRecording) {
        cancelPlaybackJobs()
        _state.value = AudioPlayerState(
            activeRecording = recording,
            isPlaying = true,
            positionSeconds = 0,
            durationSeconds = recording.durationSeconds,
        )
        startSynthesis(recording.soundscapeType)
        startTicker()
    }

    fun pause() {
        cancelPlaybackJobs()
        _state.update { it.copy(isPlaying = false) }
    }

    fun resume() {
        val current = _state.value
        val recording = current.activeRecording ?: return
        val startAt = if (current.positionSeconds >= current.durationSeconds) 0 else current.positionSeconds
        cancelPlaybackJobs()
        _state.update { it.copy(isPlaying = true, positionSeconds = startAt) }
        startSynthesis(recording.soundscapeType)
        startTicker()
    }

    fun seekTo(fraction: Float) {
        val current = _state.value
        val duration = current.durationSeconds
        if (duration <= 0) return
        val clamped = fraction.coerceIn(0f, 1f)
        val newPos = (duration * clamped).toInt()
        _state.update { it.copy(positionSeconds = newPos) }
    }

    fun stop() {
        cancelPlaybackJobs()
        _state.value = AudioPlayerState()
    }

    fun release() {
        cancelPlaybackJobs()
        scope.cancel()
    }

    private fun cancelPlaybackJobs() {
        synthJob?.cancel()
        tickerJob?.cancel()
        synthJob = null
        tickerJob = null
    }

    private fun startTicker() {
        tickerJob = scope.launch {
            while (isActive) {
                delay(1000L)
                val current = _state.value
                if (!current.isPlaying || current.activeRecording == null) break
                val nextPos = current.positionSeconds + 1
                if (nextPos >= current.durationSeconds) {
                    _state.update { it.copy(isPlaying = false, positionSeconds = it.durationSeconds) }
                    synthJob?.cancel()
                    break
                } else {
                    _state.update { it.copy(positionSeconds = nextPos) }
                }
            }
        }
    }

    private fun startSynthesis(type: SoundscapeType) {
        synthJob = scope.launch {
            val sampleRate = 22050
            val chunkSamples = 2048
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
            ).coerceAtLeast(chunkSamples * 2)

            var audioTrack: AudioTrack? = null
            try {
                audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                audioTrack.play()

                val pcm = ShortArray(chunkSamples)
                var sampleIndex = 0L
                var lp1 = 0.0
                var lp2 = 0.0
                var birdPhase = 0.0
                var nextChirpSample = sampleRate / 2L
                var chirpEndSample = 0L
                var chirpBaseFreq = 2200.0
                val rng = Random(42)

                while (isActive) {
                    for (i in 0 until chunkSamples) {
                        val t = sampleIndex.toDouble() / sampleRate
                        val white = rng.nextDouble(-1.0, 1.0)
                        lp1 = lp1 * 0.96 + white * 0.04
                        lp2 = lp2 * 0.88 + lp1 * 0.12

                        val sample = when (type) {
                            SoundscapeType.DAWN_BIRDS -> {
                                if (sampleIndex >= nextChirpSample) {
                                    chirpBaseFreq = 1900.0 + rng.nextDouble(0.0, 1300.0)
                                    chirpEndSample = sampleIndex + (sampleRate * rng.nextDouble(0.09, 0.22)).toLong()
                                    nextChirpSample = chirpEndSample + (sampleRate * rng.nextDouble(0.7, 2.3)).toLong()
                                }
                                var chirp = 0.0
                                if (sampleIndex < chirpEndSample) {
                                    val frac = 1.0 - (chirpEndSample - sampleIndex).toDouble() / (sampleRate * 0.22)
                                    val env = sin(frac.coerceIn(0.0, 1.0) * PI)
                                    val freq = chirpBaseFreq + sin(t * 28.0) * 320.0
                                    birdPhase += 2.0 * PI * freq / sampleRate
                                    chirp = sin(birdPhase) * env * 0.18
                                }
                                val breeze = lp2 * (0.28 + 0.08 * sin(t * 0.35))
                                breeze + chirp
                            }

                            SoundscapeType.RIVER_DUSK -> {
                                val currentFlow = lp2 * (0.45 + 0.14 * sin(t * 0.45)) + lp1 * 0.08
                                val duskPulse = sin(2.0 * PI * 98.0 * t) *
                                    (0.04 * (0.5 + 0.5 * sin(t * 0.7)).coerceAtLeast(0.0))
                                currentFlow + duskPulse
                            }

                            SoundscapeType.WATERFALL -> {
                                val cascade = lp1 * 0.35 + lp2 * 0.55
                                val swell = 0.72 + 0.16 * sin(t * 0.32)
                                cascade * swell
                            }

                            SoundscapeType.SAVANNA_NIGHT -> {
                                val cricketEnv = (0.5 + 0.5 * sin(t * 14.0)) *
                                    (0.5 + 0.5 * sin(t * 0.8))
                                val cricket = sin(2.0 * PI * 3650.0 * t) * cricketEnv * 0.04
                                val rumbleEnv = ((sin(t * 0.55 - 0.8)).coerceAtLeast(0.0))
                                val distantCall = (sin(2.0 * PI * 78.0 * t) + 0.5 * sin(2.0 * PI * 116.0 * t)) *
                                    rumbleEnv * rumbleEnv * 0.14
                                lp2 * 0.18 + cricket + distantCall
                            }

                            SoundscapeType.GUIDE_TIPS -> {
                                val warmChord = (
                                    sin(2.0 * PI * 220.0 * t) * 0.055 +
                                        sin(2.0 * PI * 277.18 * t) * 0.04 +
                                        sin(2.0 * PI * 329.63 * t) * 0.035
                                    ) * (0.75 + 0.25 * sin(t * 0.4))
                                val crackle = if (rng.nextDouble() > 0.9985) rng.nextDouble(-0.22, 0.22) else 0.0
                                lp2 * 0.14 + warmChord + crackle
                            }
                        }

                        val scaled = (sample.coerceIn(-0.9, 0.9) * Short.MAX_VALUE * 0.65).toInt().toShort()
                        pcm[i] = scaled
                        sampleIndex++
                    }
                    audioTrack.write(pcm, 0, chunkSamples)
                }
            } catch (_: Throwable) {
                // Gracefully keep visual progress playback even if audio hardware is unavailable.
            } finally {
                try {
                    audioTrack?.pause()
                    audioTrack?.flush()
                    audioTrack?.release()
                } catch (_: Throwable) {
                }
            }
        }
    }
}

fun formatSeconds(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}
