package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.audio.AudioPlayerState
import com.example.audio.FieldAudioPlayer
import com.example.data.AudioRecording
import com.example.data.Destination
import com.example.data.DestinationCategory
import com.example.data.SafariCatalog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AppTab(val route: String) {
    EXPLORE("explore"),
    MEDIA("media"),
    GUIDE("guide"),
    INQUIRE("inquire"),
}

data class InquiryDraft(
    val name: String = "",
    val interest: String = SafariCatalog.interestOptions.first(),
    val datesAndGroup: String = "",
    val message: String = "",
    val attachedPlaces: List<String> = emptyList(),
    val nameError: Boolean = false,
)

data class SafariUiState(
    val currentTab: AppTab = AppTab.EXPLORE,
    val selectedCategory: DestinationCategory = DestinationCategory.ALL,
    val bookmarkedIds: Set<String> = emptySet(),
    val selectedDestination: Destination? = null,
    val videoTourDestination: Destination? = null,
    val showFeaturedVideoSheet: Boolean = false,
    val inquiryDraft: InquiryDraft = InquiryDraft(),
) {
    val destinations: List<Destination> = SafariCatalog.destinations
    val filteredDestinations: List<Destination>
        get() = when (selectedCategory) {
            DestinationCategory.ALL -> destinations
            DestinationCategory.SAVED -> destinations.filter { it.id in bookmarkedIds }
            else -> destinations.filter { it.category == selectedCategory }
        }

    val savedDestinationNames: List<String>
        get() = destinations.filter { it.id in bookmarkedIds }.map { it.title }
}

class SafariViewModel : ViewModel() {

    private val audioPlayer = FieldAudioPlayer()
    val audioState: StateFlow<AudioPlayerState> = audioPlayer.state

    private val _uiState = MutableStateFlow(SafariUiState())
    val uiState: StateFlow<SafariUiState> = _uiState.asStateFlow()

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab, selectedDestination = null) }
    }

    fun selectCategory(category: DestinationCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun toggleBookmark(destinationId: String): Boolean {
        var added = false
        _uiState.update { state ->
            val updated = state.bookmarkedIds.toMutableSet()
            if (!updated.add(destinationId)) {
                updated.remove(destinationId)
                added = false
            } else {
                added = true
            }
            state.copy(bookmarkedIds = updated)
        }
        return added
    }

    fun openDestination(destination: Destination) {
        _uiState.update { it.copy(selectedDestination = destination) }
    }

    fun closeDestination() {
        _uiState.update { it.copy(selectedDestination = null) }
    }

    fun openFeaturedVideo(destination: Destination? = null) {
        _uiState.update {
            it.copy(
                showFeaturedVideoSheet = true,
                videoTourDestination = destination,
            )
        }
    }

    fun closeFeaturedVideo() {
        _uiState.update {
            it.copy(
                showFeaturedVideoSheet = false,
                videoTourDestination = null,
            )
        }
    }

    fun inquireAboutDestination(destination: Destination) {
        _uiState.update { state ->
            val existing = state.inquiryDraft.attachedPlaces.toMutableList()
            if (destination.title !in existing) {
                existing.add(destination.title)
            }
            state.copy(
                selectedDestination = null,
                currentTab = AppTab.INQUIRE,
                inquiryDraft = state.inquiryDraft.copy(
                    interest = destination.interestPreset,
                    attachedPlaces = existing,
                ),
            )
        }
    }

    fun inquireAboutShortlist() {
        _uiState.update { state ->
            val places = state.savedDestinationNames
            state.copy(
                selectedDestination = null,
                currentTab = AppTab.INQUIRE,
                inquiryDraft = state.inquiryDraft.copy(
                    interest = if (places.size > 1) "Full Custom Itinerary" else state.inquiryDraft.interest,
                    attachedPlaces = places,
                ),
            )
        }
    }

    fun removeAttachedPlace(placeName: String) {
        _uiState.update { state ->
            state.copy(
                inquiryDraft = state.inquiryDraft.copy(
                    attachedPlaces = state.inquiryDraft.attachedPlaces.filterNot { it == placeName },
                ),
            )
        }
    }

    fun updateInquiryName(name: String) {
        _uiState.update { state ->
            state.copy(
                inquiryDraft = state.inquiryDraft.copy(
                    name = name,
                    nameError = if (name.isNotBlank()) false else state.inquiryDraft.nameError,
                ),
            )
        }
    }

    fun updateInquiryInterest(interest: String) {
        _uiState.update { state ->
            state.copy(inquiryDraft = state.inquiryDraft.copy(interest = interest))
        }
    }

    fun updateInquiryDates(dates: String) {
        _uiState.update { state ->
            state.copy(inquiryDraft = state.inquiryDraft.copy(datesAndGroup = dates))
        }
    }

    fun updateInquiryMessage(message: String) {
        _uiState.update { state ->
            state.copy(inquiryDraft = state.inquiryDraft.copy(message = message))
        }
    }

    fun validateInquiry(): Boolean {
        val valid = _uiState.value.inquiryDraft.name.isNotBlank()
        if (!valid) {
            _uiState.update { state ->
                state.copy(inquiryDraft = state.inquiryDraft.copy(nameError = true))
            }
        }
        return valid
    }

    fun toggleAudio(recording: AudioRecording) {
        audioPlayer.toggleRecording(recording)
    }

    fun seekAudio(fraction: Float) {
        audioPlayer.seekTo(fraction)
    }

    fun stopAudio() {
        audioPlayer.stop()
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayer.release()
    }
}
