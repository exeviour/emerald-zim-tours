package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

enum class DestinationCategory(val label: String, val badgeLabel: String) {
    ALL("All Places", "All"),
    PARK("Game Parks", "Game Park"),
    LODGE("Lodges", "Safari Lodge"),
    RESORT("Resorts", "Resort"),
    HOTEL("Hotels", "Hotel"),
    MUSEUM("Museums", "Museum & Heritage"),
    LEISURE("Leisure Areas", "Leisure Area"),
    SAVED("Saved", "Saved"),
}

enum class SoundscapeType {
    DAWN_BIRDS,
    RIVER_DUSK,
    WATERFALL,
    SAVANNA_NIGHT,
    GUIDE_TIPS,
}

data class AudioRecording(
    val id: String,
    val title: String,
    val subtitle: String,
    val durationSeconds: Int,
    val durationLabel: String,
    val soundscapeType: SoundscapeType,
    val locationLabel: String,
    val transcriptTip: String? = null,
)

data class VideoChapter(
    val timestamp: String,
    val title: String,
    val description: String,
    val secondsMark: Int,
)

data class Destination(
    val id: String,
    val title: String,
    val location: String,
    val category: DestinationCategory,
    val bestSeason: String,
    val idealDuration: String,
    val groupStyle: String,
    val shortDescription: String,
    val fullStory: String,
    val highlights: List<String>,
    val sampleRhythm: List<Pair<String, String>>,
    @DrawableRes val imageRes: Int,
    val videoTitle: String,
    val videoDuration: String,
    val audioRecording: AudioRecording,
    val interestPreset: String,
    val youtubeUrl: String,
)

data class GuideProfile(
    val name: String,
    val brandPrimary: String,
    val brandSecondary: String,
    val role: String,
    val yearsExperience: Int,
    val licenseNumber: String,
    val languages: String,
    val whatsappPhone: String,
    val bioParagraph1: String,
    val bioParagraph2: String,
    @DrawableRes val portraitRes: Int,
    val specialties: List<String>,
    val socialLinks: List<SocialLink>,
)

data class SocialLink(
    val platform: String,
    val handle: String,
    val url: String,
)

object SafariCatalog {
    const val DEFAULT_WHATSAPP_PHONE = "263776576655"

    val interestOptions = listOf(
        "Game Park Safari",
        "Lodge / Resort Recommendation",
        "Hotel Booking & Transfers",
        "Museum & Cultural Tour",
        "Leisure & Day Tour",
        "Full Custom Itinerary",
    )

    val audioRecordings = listOf(
        AudioRecording(
            id = "snd_waterhole_dawn",
            title = "Morning Chorus by the Waterhole",
            subtitle = "Recorded near Main Camp Pan at 05:50 AM",
            durationSeconds = 105,
            durationLabel = "01:45",
            soundscapeType = SoundscapeType.DAWN_BIRDS,
            locationLabel = "Hwange National Park",
        ),
        AudioRecording(
            id = "snd_river_dusk",
            title = "Evening River & Hippo Calls",
            subtitle = "Zambezi wooden jetty during golden hour",
            durationSeconds = 80,
            durationLabel = "01:20",
            soundscapeType = SoundscapeType.RIVER_DUSK,
            locationLabel = "Zambezi River",
        ),
        AudioRecording(
            id = "snd_waterfall_breeze",
            title = "Waterfall & Forest Breeze",
            subtitle = "Indigenous canopy trail above the emerald pool",
            durationSeconds = 95,
            durationLabel = "01:35",
            soundscapeType = SoundscapeType.WATERFALL,
            locationLabel = "Eastern Highlands",
        ),
        AudioRecording(
            id = "snd_lions_dusk",
            title = "Lions Calling at Dusk",
            subtitle = "Distant pride contact calls echoing over dry grass",
            durationSeconds = 52,
            durationLabel = "00:52",
            soundscapeType = SoundscapeType.SAVANNA_NIGHT,
            locationLabel = "Hwange Savanna",
        ),
        AudioRecording(
            id = "snd_guide_packing",
            title = "Guide Tip: Packing for Safari",
            subtitle = "Layers, neutral tones, optics, and dry-season gear",
            durationSeconds = 135,
            durationLabel = "02:15",
            soundscapeType = SoundscapeType.GUIDE_TIPS,
            locationLabel = "Field Briefing • Exeviour Zezayi",
            transcriptTip = "Pack breathable olive or khaki layers for crisp 06:00 game drives, a windproof fleece, wide-brim hat, polarizing sunglasses, and a soft duffel bag under 15 kg for light charter flights.",
        ),
    )

    val destinations: List<Destination> by lazy { ZimbabweDirectory.allEntries }

    val featuredVideoChapters = listOf(
        VideoChapter(
            timestamp = "00:00",
            title = "Golden Hour at Main Pan",
            description = "Bull elephants arriving at dawn as mist clears off the water.",
            secondsMark = 0,
        ),
        VideoChapter(
            timestamp = "01:28",
            title = "Zambezi River Crossing",
            description = "Lantern-lit deck views and sunset drift along the upper river.",
            secondsMark = 88,
        ),
        VideoChapter(
            timestamp = "02:54",
            title = "Eastern Highlands Cascades",
            description = "Guided forest descent into the emerald waterfall amphitheater.",
            secondsMark = 174,
        ),
        VideoChapter(
            timestamp = "03:45",
            title = "Campfire Briefing Tips",
            description = "How Exeviour crafts each custom itinerary around light and season.",
            secondsMark = 225,
        ),
    )

    val guideProfile = GuideProfile(
        name = "Exeviour Zezayi",
        brandPrimary = "Emerald-Zw-",
        brandSecondary = "Tours",
        role = "ZTA Licensed Professional Guide",
        yearsExperience = 9,
        licenseNumber = "ZTA #4821",
        languages = "English, Shona, Ndebele",
        whatsappPhone = DEFAULT_WHATSAPP_PHONE,
        bioParagraph1 = "Hello! I am a passionate, experienced tour guide with 9+ years leading travelers through Zimbabwe's national parks, secluded riverside resorts, and mountain sanctuaries. I created this guide to share authentic photography, videos, and raw wildlife recordings from the places I love.",
        bioParagraph2 = "Whether you are a solo traveler, family, or private group looking for custom itineraries, lodge recommendations, or a trusted local guide, I am here to make your trip safe, smooth, and deeply memorable.",
        portraitRes = R.drawable.img_guide_exeviour,
        specialties = listOf(
            "Big Five & Walking Safaris",
            "Family & Custom Itineraries",
            "Wildlife Photography Timing",
            "Birding & Ecological Storytelling",
            "Lodge & Resort Curation",
        ),
        socialLinks = listOf(
            SocialLink("Instagram", "@emeraldzwtours", "https://instagram.com"),
            SocialLink("YouTube", "Emerald-Zw-Tours", "https://youtube.com"),
            SocialLink("Facebook", "Emerald-Zw-Tours", "https://facebook.com"),
            SocialLink("TikTok", "@emeraldzwtours", "https://tiktok.com"),
        ),
    )
}
