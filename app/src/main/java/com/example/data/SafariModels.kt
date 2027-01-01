package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

enum class DestinationCategory(val label: String, val badgeLabel: String) {
    ALL("All Places", "All"),
    PARK("Game Parks", "Game Park"),
    LODGE("Lodges & Resorts", "Lodge & Resort"),
    LEISURE("Leisure Sites", "Leisure Site"),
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
            locationLabel = "Field Briefing • Samuel Moyo",
            transcriptTip = "Pack breathable olive or khaki layers for crisp 06:00 game drives, a windproof fleece, wide-brim hat, polarizing sunglasses, and a soft duffel bag under 15 kg for light charter flights.",
        ),
    )

    val destinations = listOf(
        Destination(
            id = "dest_hwange",
            title = "Big Five & Savanna Safari",
            location = "Hwange National Park",
            category = DestinationCategory.PARK,
            bestSeason = "May – October",
            idealDuration = "3 – 5 Days",
            groupStyle = "Private or Small Group",
            shortDescription = "Early morning game drives, elephant herds gathering at the waterhole, and unforgettable amber sunset views.",
            fullStory = "Hwange is Zimbabwe's largest wildlife reserve and home to one of Africa's greatest concentrations of elephants. During the crisp dry months, wildlife converges around natural and pumped pans—offering rare, unhurried sightings of lion, painted dog, buffalo, giraffe, and sweeping birdlife right beneath towering acacia canopies.",
            highlights = listOf(
                "Sunrise open-4×4 game drives",
                "Elephant herds at waterholes",
                "Painted dog tracking zones",
                "Sunset sundowners in the bush",
            ),
            sampleRhythm = listOf(
                "05:45" to "Coffee by the campfire & early departure",
                "06:15" to "Predator & waterhole drive across open plains",
                "12:30" to "Shaded brunch & mid-day rest overlooking the pan",
                "15:45" to "Afternoon game drive ending with golden-hour drinks",
            ),
            imageRes = R.drawable.img_safari_hero_1798821394249,
            videoTitle = "Hwange Waterhole Dawn Tour",
            videoDuration = "04:18",
            audioRecording = audioRecordings[0],
            interestPreset = "Game Park Safari",
            youtubeUrl = "https://www.youtube.com/results?search_query=Hwange+National+Park+safari+tour",
        ),
        Destination(
            id = "dest_zambezi_lodge",
            title = "Riverside Luxury Safari Lodge",
            location = "Victoria Falls / Zambezi River",
            category = DestinationCategory.LODGE,
            bestSeason = "Year-Round",
            idealDuration = "2 – 4 Nights",
            groupStyle = "Couples & Families",
            shortDescription = "Peaceful timber chalets overlooking the river, lantern-lit open-air dining, and effortless sunset boat cruises.",
            fullStory = "Tucked along a tranquil bend upstream of Victoria Falls, this eco-conscious timber lodge pairs refined comfort with wild riverfront stillness. Fall asleep to soft currents and distant hippos, wake to fish eagles calling over the mist, and step straight onto guided walking trails or uncrowded sunset cruises.",
            highlights = listOf(
                "Private riverfront timber decks",
                "Lantern-lit open-air dining",
                "Sunset Zambezi boat cruises",
                "Easy access to Victoria Falls",
            ),
            sampleRhythm = listOf(
                "07:00" to "Fresh breakfast served beside the flowing river",
                "09:00" to "Guided rainforest walk or village craft visit",
                "16:00" to "Private sundowner cruise with hippos & elephants",
                "19:30" to "Boma fire dinner under southern stars",
            ),
            imageRes = R.drawable.img_safari_lodge_1798821395167,
            videoTitle = "Zambezi Lodge Walkthrough",
            videoDuration = "03:42",
            audioRecording = audioRecordings[1],
            interestPreset = "Lodge / Resort Recommendation",
            youtubeUrl = "https://www.youtube.com/results?search_query=Zambezi+river+safari+lodge+walkthrough",
        ),
        Destination(
            id = "dest_highlands",
            title = "Mountain Trails & Waterfall Retreat",
            location = "Eastern Highlands & Matobo",
            category = DestinationCategory.LEISURE,
            bestSeason = "March – November",
            idealDuration = "2 – 3 Days",
            groupStyle = "Weekend & Day Trips",
            shortDescription = "Crisp mountain air, shaded hiking trails, scenic picnics, and misty waterfalls away from the crowds.",
            fullStory = "Step away from the savanna plains into Zimbabwe's emerald highland sanctuary. Ancient indigenous forests, cool granite ridges, and crystal cascades create an ideal pace for relaxed walking, photography, family picnics, and birdwatching among rare montane species.",
            highlights = listOf(
                "Guided mossy forest hikes",
                "Waterfall viewpoint picnic",
                "Cool mist & emerald swimming pool",
                "Rare highland birding spots",
            ),
            sampleRhythm = listOf(
                "08:00" to "Morning ridge drive through misty pine & tea hills",
                "09:30" to "Guided walk down to the main waterfall ledge",
                "12:30" to "Locally sourced picnic basket beside the river",
                "15:00" to "Panoramic valley overlook before evening return",
            ),
            imageRes = R.drawable.img_leisure_waterfall_1798821395339,
            videoTitle = "Eastern Highlands Cascade Trail",
            videoDuration = "02:56",
            audioRecording = audioRecordings[2],
            interestPreset = "Leisure & Day Tour",
            youtubeUrl = "https://www.youtube.com/results?search_query=Eastern+Highlands+Zimbabwe+waterfall+trail",
        ),
    )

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
            description = "How Samuel crafts each custom itinerary around light and season.",
            secondsMark = 225,
        ),
    )

    val guideProfile = GuideProfile(
        name = "Samuel Moyo",
        brandPrimary = "Savanna",
        brandSecondary = "Tours",
        role = "ZTA Licensed Professional Guide",
        yearsExperience = 9,
        licenseNumber = "ZTA #4821",
        languages = "English, Shona, Ndebele",
        whatsappPhone = DEFAULT_WHATSAPP_PHONE,
        bioParagraph1 = "Hello! I am a passionate, experienced tour guide with 9+ years leading travelers through Zimbabwe's national parks, secluded riverside resorts, and mountain sanctuaries. I created this guide to share authentic photography, videos, and raw wildlife recordings from the places I love.",
        bioParagraph2 = "Whether you are a solo traveler, family, or private group looking for custom itineraries, lodge recommendations, or a trusted local guide, I am here to make your trip safe, smooth, and deeply memorable.",
        portraitRes = R.drawable.img_guide_portrait_1798821394801,
        specialties = listOf(
            "Big Five & Walking Safaris",
            "Family & Custom Itineraries",
            "Wildlife Photography Timing",
            "Birding & Ecological Storytelling",
            "Lodge & Resort Curation",
        ),
        socialLinks = listOf(
            SocialLink("Instagram", "@savannatours.zw", "https://instagram.com"),
            SocialLink("YouTube", "Savanna Field Notes", "https://youtube.com"),
            SocialLink("Facebook", "Savanna Tours", "https://facebook.com"),
            SocialLink("TikTok", "@savannatours", "https://tiktok.com"),
        ),
    )
}
