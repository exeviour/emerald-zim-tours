/* Curated Zimbabwe-wide travel directory (57 real destinations across 6 categories) */
window.ZIMBABWE_RECORDINGS = [
  {
    id: "snd_waterhole_dawn",
    title: "Morning Chorus by the Waterhole",
    subtitle: "Recorded near Main Camp Pan at 05:50 AM",
    durationSeconds: 105,
    durationLabel: "01:45",
    type: "DAWN_BIRDS",
    location: "Hwange National Park",
  },
  {
    id: "snd_river_dusk",
    title: "Evening River & Hippo Calls",
    subtitle: "Zambezi wooden jetty during golden hour",
    durationSeconds: 80,
    durationLabel: "01:20",
    type: "RIVER_DUSK",
    location: "Zambezi River",
  },
  {
    id: "snd_waterfall_breeze",
    title: "Waterfall & Forest Breeze",
    subtitle: "Indigenous canopy trail above the emerald pool",
    durationSeconds: 95,
    durationLabel: "01:35",
    type: "WATERFALL",
    location: "Eastern Highlands",
  },
  {
    id: "snd_lions_dusk",
    title: "Lions Calling at Dusk",
    subtitle: "Distant pride contact calls echoing over dry grass",
    durationSeconds: 52,
    durationLabel: "00:52",
    type: "SAVANNA_NIGHT",
    location: "Hwange Savanna",
  },
  {
    id: "snd_guide_packing",
    title: "Guide Tip: Packing for Safari",
    subtitle: "Layers, neutral tones, optics, and dry-season gear",
    durationSeconds: 135,
    durationLabel: "02:15",
    type: "GUIDE_TIPS",
    location: "Field Briefing • Exeviour Zezayi",
    transcriptTip:
      "Pack breathable olive or khaki layers for crisp 06:00 game drives, a windproof fleece, wide-brim hat, polarizing sunglasses, and a soft duffel bag under 15 kg for light charter flights.",
  },
];

(function () {
  const R = window.ZIMBABWE_RECORDINGS;
  const badgeMap = {
    park: "Game Park",
    lodge: "Safari Lodge",
    resort: "Resort",
    hotel: "Hotel",
    museum: "Museum & Heritage",
    leisure: "Leisure Area",
  };
  const presetMap = {
    park: "Game Park Safari",
    lodge: "Lodge / Resort Recommendation",
    resort: "Lodge / Resort Recommendation",
    hotel: "Hotel Booking & Transfers",
    museum: "Museum & Cultural Tour",
    leisure: "Leisure & Day Tour",
  };

  function item(id, title, location, category, bestSeason, idealDuration, groupStyle, shortDescription, highlights, imageOverride, audioOverride) {
    const image =
      imageOverride ||
      (category === "park"
        ? "assets/hero-hwange.jpg"
        : category === "lodge" || category === "resort" || category === "hotel"
          ? "assets/lodge-zambezi.jpg"
          : "assets/leisure-highlands.jpg");
    const recording =
      audioOverride ||
      (category === "park"
        ? R[0]
        : category === "lodge" || category === "resort" || category === "hotel"
          ? R[1]
          : category === "museum"
            ? R[4]
            : R[2]);
    const rhythm =
      category === "park"
        ? [
            ["05:45", "Early coffee & departure into wildlife territory"],
            ["06:15", "Morning game drive or guided bush walk"],
            ["12:30", "Picnic brunch & shaded mid-day pause"],
            ["16:00", "Golden-hour drive & sunset viewpoints"],
          ]
        : category === "museum"
          ? [
              ["09:00", "Guided arrival & historical context briefing"],
              ["10:00", "Gallery / monument walk with local stories"],
              ["12:30", "Nearby lunch & craft market stop"],
              ["14:30", "Scenic viewpoints & optional photo tour"],
            ]
          : category === "hotel" || category === "resort"
            ? [
                ["14:00", "Arrival welcome, check-in & property orientation"],
                ["16:30", "Sunset terrace, pool, or guided excursion"],
                ["19:30", "Dining & evening hospitality"],
                ["07:30", "Breakfast before onward transfers"],
              ]
            : [
                ["08:00", "Scenic transfer & morning arrival"],
                ["09:30", "Main guided trail, cruise, or viewpoint"],
                ["12:30", "Relaxed lunch or riverside picnic"],
                ["15:30", "Leisure exploration before return"],
              ];

    return {
      id,
      title,
      location,
      category,
      badge: badgeMap[category],
      bestSeason,
      idealDuration,
      groupStyle,
      shortDescription,
      fullStory: `${shortDescription} Located in ${location}, this destination can be visited on its own or combined into a custom guided Zimbabwe itinerary arranged directly with Exeviour Zezayi.`,
      highlights,
      rhythm,
      image,
      videoTitle: `${title} Overview`,
      videoDuration: "03:15",
      recording,
      interestPreset: presetMap[category],
      youtubeUrl: `https://www.youtube.com/results?search_query=${encodeURIComponent(title + " Zimbabwe")}`,
    };
  }

  window.ZIMBABWE_DESTINATIONS = [
    // Game Parks (11)
    item("park_hwange", "Hwange National Park", "Matabeleland North", "park", "May – October", "3 – 5 Days", "Private or Small Group", "Zimbabwe's largest wildlife reserve, famous for huge elephant herds, lions, painted dogs, and golden waterhole sunsets.", ["Big Five wildlife", "Waterhole viewing", "Painted dogs", "Open 4×4 drives"]),
    item("park_mana_pools", "Mana Pools National Park", "Mashonaland West • UNESCO", "park", "May – October", "3 – 4 Days", "Walking & Canoe Safari", "World-famous Zambezi floodplain reserve known for walking safaris, canoeing past hippos, and towering winterthorn forests.", ["UNESCO World Heritage", "Canoe safaris", "Guided walking", "Zambezi riverbanks"], null, R[1]),
    item("park_matobo", "Matobo National Park", "Matabeleland South • UNESCO", "park", "April – October", "1 – 2 Days", "Rhino & Cultural Tour", "Dramatic balancing granite kopjes sheltering white rhino tracking zones, ancient San rock art, and black eagles.", ["Rhino tracking", "Ancient rock art", "World's View", "Granite hills"], null, R[3]),
    item("park_gonarezhou", "Gonarezhou National Park", "Masvingo Province", "park", "May – October", "3 – 4 Days", "Remote Adventure", "Untamed southeastern wilderness famed for towering red Chilojo Cliffs, elephants, baobabs, and wide river valleys.", ["Chilojo Cliffs", "Remote wilderness", "Large elephants", "Baobab landscapes"], null, R[3]),
    item("park_matusadona", "Matusadona National Park", "Lake Kariba • Mashonaland West", "park", "May – October", "2 – 4 Days", "Boat & Land Safari", "Dramatic escarpment and shoreline park on Lake Kariba blending lion sightings, elephant herds, and tranquil sunsets.", ["Lake Kariba shores", "Boat game viewing", "Escarpment hikes", "Birding"], null, R[1]),
    item("park_zambezi_np", "Zambezi National Park", "Victoria Falls • Matabeleland North", "park", "May – October", "Half – Full Day", "Day & Sunset Drive", "Riverine wilderness just upstream of Victoria Falls with sable antelope, buffalo, elephants, and scenic Zambezi drives.", ["Upstream river drives", "Near Victoria Falls", "Sable antelope", "Sunset picnics"]),
    item("park_vic_falls_np", "Victoria Falls National Park", "Victoria Falls • UNESCO", "park", "Year-Round", "Half – Full Day", "Guided Rainforest Walk", "Protects the lush rainforest surrounding Mosi-oa-Tunya, framing 16 viewpoints across the thundering Batoka Gorge.", ["16 waterfall viewpoints", "Rainforest ecosystem", "Batoka Gorge", "UNESCO site"], null, R[2]),
    item("park_nyanga", "Nyanga National Park", "Eastern Highlands • Manicaland", "park", "March – November", "2 – 3 Days", "Highland Escape", "Home to Mount Nyangani, cool misty highlands, waterfalls, trout dams, and historic stone ruins.", ["Mount Nyangani", "Mutarazi views", "Trout fishing", "Cool mountain air"], "assets/leisure-highlands.jpg", R[2]),
    item("park_chimanimani", "Chimanimani National Park", "Eastern Highlands • Manicaland", "park", "April – October", "2 – 3 Days", "Trekking & Nature", "Rugged quartzite peaks, crystal mountain streams, and serene high-altitude trails for passionate hikers.", ["Mountain trekking", "Quartzite ridges", "Clear pools", "Wild flora"], "assets/leisure-highlands.jpg", R[2]),
    item("park_kazuma", "Kazuma Pan National Park", "Matabeleland North", "park", "June – October", "2 – 3 Days", "Quiet Safari", "Open grassy plains and seasonal pans on the northwestern border known for roan, gemsbok, and predators.", ["Open plains", "Rare antelope", "Zero crowds", "Predator sightings"], null, R[3]),
    item("park_chizarira", "Chizarira National Park", "Matabeleland North", "park", "May – October", "2 – 3 Days", "Wilderness Expedition", "Spectacular Zambezi escarpment reserve featuring dramatic gorges, wild vistas, and rewarding off-the-grid drives.", ["Zambezi escarpment", "Wild gorges", "Birdwatching", "Off-grid beauty"], null, R[3]),

    // Lodges (9)
    item("lodge_zambezi_sands", "Zambezi Sands River Camp", "Zambezi National Park", "lodge", "Year-Round", "2 – 4 Nights", "Luxury Riverfront", "Peaceful riverfront tented suites on timber decks overlooking the calm Zambezi with sunset boat cruises.", ["Private river decks", "Plunge pools", "Sunset cruises", "Game drives"]),
    item("lodge_the_hide", "The Hide Safari Camp", "Hwange National Park", "lodge", "May – October", "2 – 4 Nights", "Classic Safari Lodge", "Classic canvas-and-timber safari camp positioned beside a lively waterhole with an underground photographic hide.", ["Underground hide", "Waterhole views", "Guided walks", "Campfire dining"]),
    item("lodge_somalisa", "Somalisa Camp", "Hwange National Park", "lodge", "May – October", "2 – 4 Nights", "Eco Luxury", "Solar-powered luxury camp on the edge of Kennedy Vlei famed for elephants sipping right beside the main deck.", ["Elephant pool", "Eco luxury", "Kennedy Vlei", "Stargazing"]),
    item("lodge_kanga", "Kanga Camp", "Mana Pools National Park", "lodge", "May – October", "2 – 3 Nights", "Intimate Bush Camp", "Remote camp overlooking Kanga Pan—often the only perennial water source drawing rich wildlife inland.", ["Armchair safari", "Inland waterhole", "Walking safaris", "Solar powered"]),
    item("lodge_pamushana", "Singita Pamushana Lodge", "Malilangwe • Chiredzi", "lodge", "May – October", "3 – 5 Nights", "Ultra-Luxury Retreat", "Cliffside sanctuary overlooking Malilangwe Dam with dramatic architecture, black rhino conservation, and private guides.", ["Cliffside suites", "Rhino reserve", "Infinity pools", "Private dining"]),
    item("lodge_chilo", "Chilo Gorge Safari Lodge", "Gonarezhou National Park", "lodge", "May – October", "2 – 4 Nights", "Cliffside Eco Lodge", "Perched above the Save River on the edge of Gonarezhou, offering unforgettable views of Chilojo Cliffs and elephants.", ["Save River views", "Chilojo Cliff tours", "Cultural visits", "Birding"]),
    item("lodge_amalinda", "Amalinda Lodge", "Matobo Hills", "lodge", "April – October", "2 – 3 Nights", "Boutique Granite Lodge", "Handcrafted thatched suites built seamlessly into ancient granite boulders inside the scenic Matobo wilderness.", ["Granite boulder suites", "Rhino walks", "Spa caves", "Sunset decks"]),
    item("lodge_bumi", "Bumi Hills Safari Lodge", "Lake Kariba", "lodge", "Year-Round", "2 – 4 Nights", "Lakeside Safari", "Hilltop lodge overlooking Lake Kariba's shimmering shoreline with infinity pool sunsets and boat safaris.", ["Kariba sunsets", "Infinity pool", "Boat safaris", "Spa wellness"]),
    item("lodge_camp_hwange", "Camp Hwange", "Hwange National Park", "lodge", "May – October", "2 – 3 Nights", "Explorer Camp", "Intimate bush camp in Hwange's quieter northern Sinamatella area, perfect for authentic walking and tracking.", ["Quiet northern sector", "Walking focus", "Open thatched lounge", "Wildlife pans"]),

    // Resorts (8)
    item("resort_azambezi", "A'Zambezi River Lodge", "Victoria Falls", "resort", "Year-Round", "2 – 4 Nights", "Family & Couples", "Iconic curved-thatch riverside resort featuring tranquil lawns, jetty access, and views over the Zambezi River.", ["Riverfront jetty", "Swimming pool", "Garden lawns", "Sunset dining"]),
    item("resort_vic_falls_safari", "Victoria Falls Safari Lodge & Resort", "Victoria Falls", "resort", "Year-Round", "2 – 4 Nights", "Wildlife Resort", "Award-winning elevated resort facing a private waterhole frequented by elephants, buffalo, and kudu.", ["Waterhole balcony", "Boma dinner", "Shuttle to Falls", "Vulture feeding"]),
    item("resort_elephant_hills", "Elephant Hills Resort", "Victoria Falls", "resort", "Year-Round", "2 – 5 Nights", "Golf & Leisure", "Expansive hilltop resort offering an 18-hole championship golf course, conference halls, and views of Zambezi mist.", ["18-hole golf course", "Conference resort", "Tennis & pools", "Panoramic views"]),
    item("resort_troutbeck", "Troutbeck Resort", "Nyanga • Eastern Highlands", "resort", "Year-Round", "2 – 3 Nights", "Highland Retreat", "Classic mountain resort wrapped around a pine-fringed trout lake with crisp air, firesides, and outdoor pursuits.", ["Trout lake", "Pine forest trails", "Golf & tennis", "Cozy fireplaces"], "assets/leisure-highlands.jpg"),
    item("resort_caribbea", "Caribbea Bay Resort", "Lake Kariba", "resort", "Year-Round", "2 – 3 Nights", "Lakeside Family", "Mediterranean-inspired lakeside getaway right on Kariba's shoreline ideal for boating, fishing, and warm sunsets.", ["Lakeside beach", "Boat cruises", "Family pools", "Sunset terrace"]),
    item("resort_cutty_sark", "Cutty Sark Resort", "Lake Kariba", "resort", "Year-Round", "2 – 3 Nights", "Group & Family", "Relaxed lakefront resort set among green gardens on the shores of Kariba—popular for weekend escapes and anglers.", ["Shoreline gardens", "Houseboat access", "Fishing base", "Spacious rooms"]),
    item("resort_montclair", "Montclair Resort & Casino", "Juliasdale • Nyanga", "resort", "Year-Round", "2 – 3 Nights", "Mountain Leisure", "Cool pine-ridge resort with manicured gardens, golf, relaxing lounges, and easy access to Eastern Highlands sights.", ["Highland gardens", "Golf & leisure", "Day-trip base", "Calm mountain climate"], "assets/leisure-highlands.jpg"),
    item("resort_ancient_city", "Lodge at the Ancient City", "Masvingo • Great Zimbabwe", "resort", "Year-Round", "1 – 2 Nights", "Heritage Resort", "Dry-stone architectural resort styled after Great Zimbabwe's heritage, just minutes from the ancient monument.", ["Stone-walled design", "Near Great Zimbabwe", "Pool & gardens", "Cultural dining"], "assets/leisure-highlands.jpg"),

    // Hotels (10)
    item("hotel_vic_falls", "The Victoria Falls Hotel", "Victoria Falls", "hotel", "Year-Round", "2 – 4 Nights", "Historic Luxury", "Legendary 1904 Edwardian landmark hotel with manicured lawns and a private footpath directly to Victoria Falls.", ["1904 heritage", "Bridge views", "High tea terrace", "Walk to Falls"]),
    item("hotel_ilala", "Ilala Lodge Hotel", "Victoria Falls", "hotel", "Year-Round", "2 – 3 Nights", "Boutique Comfort", "Closest hotel to Victoria Falls—polished boutique rooms with lush gardens where warthogs wander past the terrace.", ["Closest to Falls", "Fine dining", "Quiet gardens", "Warm hospitality"]),
    item("hotel_meikles", "Meikles Hotel", "Central Harare", "hotel", "Year-Round", "1 – 3 Nights", "City Luxury", "Zimbabwe's flagship five-star city hotel overlooking Africa Unity Square, blending heritage elegance with business comfort.", ["Africa Unity Square", "Heritage luxury", "Rooftop pool", "Fine dining"]),
    item("hotel_rainbow_towers", "Rainbow Towers Hotel", "Harare", "hotel", "Year-Round", "1 – 3 Nights", "Conference & City", "Landmark modern high-rise hotel connected to the Harare International Conference Centre with sweeping skyline views.", ["Conference hub", "City views", "Spa & pool", "Easy airport link"]),
    item("hotel_monomotapa", "Monomotapa Hotel", "Harare", "hotel", "Year-Round", "1 – 3 Nights", "Business & Leisure", "Curved architectural icon beside Harare Gardens offering central convenience, dining lounges, and calm garden views.", ["Harare Gardens", "Central CBD", "Meeting rooms", "Classic landmark"]),
    item("hotel_cresta_lodge_hre", "Cresta Lodge Harare", "Msasa • Harare", "hotel", "Year-Round", "1 – 3 Nights", "Smart Business", "Popular garden-set hotel between the city center and airport, favored by travelers, families, and corporate teams.", ["Airport convenience", "Garden setting", "Family friendly", "Reliable stay"]),
    item("hotel_holiday_inn_byo", "Holiday Inn Bulawayo", "Bulawayo", "hotel", "Year-Round", "1 – 3 Nights", "Gateway Hotel", "Comfortable modern hotel set in quiet gardens, ideal as a gateway to Matobo Hills and Bulawayo museums.", ["Matobo gateway", "Pool & gardens", "Modern rooms", "Dining terrace"]),
    item("hotel_cresta_churchill", "Cresta Churchill Hotel", "Bulawayo", "hotel", "Year-Round", "1 – 2 Nights", "Tudor Boutique", "Charming Tudor-style hotel along the route toward Matobo National Park with courtyard dining and tranquil lawns.", ["Tudor architecture", "Courtyard dining", "South Bulawayo", "Quiet retreat"]),
    item("hotel_amber_mutare", "Amber Hotel Mutare", "Mutare • Manicaland", "hotel", "Year-Round", "1 – 2 Nights", "Highlands Gateway", "Central hotel framed by Mutare's dramatic hills—your welcoming base for Vumba, Nyanga, and Chimanimani tours.", ["Eastern Highlands base", "Central Mutare", "Mountain views", "Easy transfers"]),
    item("hotel_great_zim", "Great Zimbabwe Hotel", "Masvingo", "hotel", "Year-Round", "1 – 2 Nights", "Heritage Hotel", "Classic shaded hotel situated right at the base of the Great Zimbabwe Monument overlooking peaceful bushland.", ["At Monument gate", "Pool & lawns", "Guided walks", "Historic setting"]),

    // Museums & Heritage (9)
    item("museum_great_zim", "Great Zimbabwe Monument & Museum", "Masvingo • UNESCO", "museum", "Year-Round", "Half – Full Day", "Guided Heritage Tour", "Southern Africa's greatest medieval dry-stone kingdom featuring the Hill Complex, Great Enclosure, and soapstone birds.", ["UNESCO World Heritage", "Great Enclosure", "Zimbabwe Birds", "Guided history"]),
    item("museum_natural_history", "Natural History Museum of Zimbabwe", "Bulawayo", "museum", "Year-Round", "2 – 3 Hours", "Educational & Family", "One of Southern Africa's largest natural history museums housing wildlife galleries, geology, and the giant elephant exhibit.", ["Giant elephant hall", "Wildlife dioramas", "Geology & fossils", "Family friendly"]),
    item("museum_human_sciences", "Museum of Human Sciences", "Harare", "museum", "Year-Round", "2 Hours", "Cultural & History", "Home to the famous ancient wooden Ngoma Lungundu drum, archaeological treasures, and cultural storytelling galleries.", ["Ngoma Lungundu", "Archaeology", "Shona heritage", "Central Harare"]),
    item("museum_nat_gallery_hre", "National Gallery of Zimbabwe", "Harare", "museum", "Year-Round", "1 – 2 Hours", "Art & Culture", "Premier showcase of Zimbabwean stone sculpture, contemporary painting, textile arts, and rotating exhibitions.", ["Shona sculpture", "Contemporary art", "Sculpture garden", "Curated shows"]),
    item("museum_nat_gallery_byo", "National Gallery — Bulawayo", "Bulawayo", "museum", "Year-Round", "1 – 2 Hours", "Art & Studios", "Housed inside the historic Douslin House, celebrating Matabeleland artists, resident studios, and visual culture.", ["Douslin House", "Artist studios", "Local exhibitions", "Historic architecture"]),
    item("museum_mutare", "Mutare Museum", "Mutare • Manicaland", "museum", "Year-Round", "1 – 2 Hours", "Regional Heritage", "Famous for its vintage transport gallery, Manicaland cultural artifacts, and fascinating antique firearms display.", ["Vintage transport", "Regional history", "Eastern Highlands", "Family stop"]),
    item("museum_military_gweru", "Zimbabwe Military Museum", "Gweru • Midlands", "museum", "Year-Round", "2 Hours", "History & Aviation", "National museum showcasing historic aircraft, armored vehicles, uniforms, and Zimbabwean aviation & military history.", ["Aircraft exhibits", "Historic vehicles", "Midlands landmark", "Guided walk"]),
    item("museum_khami", "Khami Ruins Monument & Museum", "Bulawayo • UNESCO", "museum", "Year-Round", "Half Day", "Archaeology Tour", "Spectacular terraced stone ruins and museum from the Torwa Kingdom overlooking the calm Khami River valley.", ["UNESCO site", "Terraced stonework", "Torwa Kingdom", "Scenic valley"]),
    item("museum_vic_falls_field", "Victoria Falls Field Museum", "Victoria Falls", "museum", "Year-Round", "1 Hour", "Short Guided Stop", "Located by the Big Tree and Falls entrance—explores the geological formation of the Zambezi gorges and Stone Age tools.", ["Waterfall geology", "Stone Age tools", "Quick visit", "Near Falls gate"]),

    // Leisure Areas (10)
    item("leisure_vic_falls_rainforest", "Victoria Falls & Devil's Pool", "Victoria Falls • Matabeleland North", "leisure", "Year-Round", "Half – Full Day", "Bucket-List Adventure", "One of the Seven Natural Wonders of the World—thunderous spray, rainbows, bridge walks, and seasonal river activities.", ["Natural Wonder", "Rainbow viewpoints", "Sunset cruises", "Adventure hub"]),
    item("leisure_kariba", "Lake Kariba", "Kariba • Mashonaland West", "leisure", "Year-Round", "2 – 4 Days", "Houseboat & Fishing", "Vast inland sea famed for houseboat holidays, tiger fishing, floating sunsets, and drowned mopane silhouettes.", ["Houseboat stays", "Tiger fishing", "Iconic sunsets", "Dam wall views"]),
    item("leisure_chivero", "Lake Chivero Recreational Park", "Outside Harare", "leisure", "Year-Round", "Day Trip", "Picnic & Boating", "Popular weekend sanctuary near Harare with lakeside picnics, boating, rhino sanctuary drives, and rich birdlife.", ["Close to Harare", "Lakeside picnics", "Rhino sanctuary", "Birding"]),
    item("leisure_mutarazi", "Mutarazi Falls & Skywalk", "Nyanga • Eastern Highlands", "leisure", "March – November", "Half – Full Day", "Scenic & Thrill", "Zimbabwe's highest waterfall plunging over 760 m into Honde Valley—paired with suspension skywalk bridges and zip-line.", ["762 m waterfall", "Suspension skywalk", "Zip-line option", "Honde Valley views"]),
    item("leisure_bridal_veil", "Bridal Veil Falls", "Chimanimani • Manicaland", "leisure", "Year-Round", "Half Day", "Picnic & Waterfall", "Delicate misty curtain waterfall tucked inside lush Chimanimani hills with calm picnic lawns and cool mountain pools.", ["Misty falls", "Picnic lawns", "Swimming pool", "Quiet nature"]),
    item("leisure_domboshava", "Domboshava Caves & Hills", "Mashonaland East • Near Harare", "leisure", "Year-Round", "Half Day", "Sunset Hike & Art", "Sweeping granite dome just north of Harare offering ancient rock paintings, short climbs, and unforgettable golden sunsets.", ["Granite dome hike", "Rock paintings", "Golden sunsets", "Easy day trip"]),
    item("leisure_chinhoyi", "Chinhoyi Caves", "Chinhoyi • Mashonaland West", "leisure", "Year-Round", "Half Day", "Family & Wonder", "Limestone caverns surrounding the dazzling cobalt-blue Sleeping Pool—one of Zimbabwe's most iconic natural leisure stops.", ["Cobalt Sleeping Pool", "Limestone caves", "Picnic grounds", "Scenic stop"]),
    item("leisure_bunga_vumba", "Bunga Forest Botanical Reserve", "Vumba Mountains • Manicaland", "leisure", "Year-Round", "Half Day", "Botanical Walk", "Cloud-mist forest trails shaded by ancient mahogany trees, orchids, butterflies, and rare Samango monkeys.", ["Cloud forest", "Samango monkeys", "Orchids & ferns", "Vumba coffee stops"]),
    item("leisure_balancing_rocks", "Balancing Rocks (Epworth)", "Harare", "leisure", "Year-Round", "1 – 2 Hours", "Photo & Culture", "Iconic gravity-defying granite rock formations featured on Zimbabwean heritage imagery, surrounded by walking paths.", ["Iconic landmark", "Photography", "Easy walk", "Near Harare"]),
    item("leisure_botanic_garden", "National Botanic Garden", "Harare", "leisure", "Year-Round", "2 – 3 Hours", "Relaxed Stroll", "Expansive green oasis preserving over 900 species of Zimbabwean trees and flora—perfect for quiet walks and picnics.", ["900+ plant species", "Shaded lawns", "Birding", "Peaceful Harare oasis"]),
  ];
})();
