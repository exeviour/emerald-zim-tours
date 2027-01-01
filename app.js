const WHATSAPP_PHONE = "263776576655";
const SHORTLIST_KEY = "savanna_tours_saved_v1";
const THEME_KEY = "savanna_tours_theme_v1";

const RECORDINGS = [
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
    location: "Field Briefing • Samuel Moyo",
    transcriptTip:
      "Pack breathable olive or khaki layers for crisp 06:00 game drives, a windproof fleece, wide-brim hat, polarizing sunglasses, and a soft duffel bag under 15 kg for light charter flights.",
  },
];

const DESTINATIONS = [
  {
    id: "dest_hwange",
    title: "Big Five & Savanna Safari",
    location: "Hwange National Park",
    category: "park",
    badge: "Game Park",
    bestSeason: "May – October",
    idealDuration: "3 – 5 Days",
    groupStyle: "Private or Small Group",
    shortDescription:
      "Early morning game drives, elephant herds gathering at the waterhole, and unforgettable amber sunset views.",
    fullStory:
      "Hwange is Zimbabwe's largest wildlife reserve and home to one of Africa's greatest concentrations of elephants. During the crisp dry months, wildlife converges around natural and pumped pans—offering rare, unhurried sightings of lion, painted dog, buffalo, giraffe, and sweeping birdlife right beneath towering acacia canopies.",
    highlights: [
      "Sunrise open-4×4 game drives",
      "Elephant herds at waterholes",
      "Painted dog tracking zones",
      "Sunset sundowners in the bush",
    ],
    rhythm: [
      ["05:45", "Coffee by the campfire & early departure"],
      ["06:15", "Predator & waterhole drive across open plains"],
      ["12:30", "Shaded brunch & mid-day rest overlooking the pan"],
      ["15:45", "Afternoon game drive ending with golden-hour drinks"],
    ],
    image: "assets/hero-hwange.jpg",
    videoTitle: "Hwange Waterhole Dawn Tour",
    videoDuration: "04:18",
    recording: RECORDINGS[0],
    interestPreset: "Game Park Safari",
    youtubeUrl: "https://www.youtube.com/results?search_query=Hwange+National+Park+safari+tour",
  },
  {
    id: "dest_zambezi_lodge",
    title: "Riverside Luxury Safari Lodge",
    location: "Victoria Falls / Zambezi River",
    category: "lodge",
    badge: "Lodge & Resort",
    bestSeason: "Year-Round",
    idealDuration: "2 – 4 Nights",
    groupStyle: "Couples & Families",
    shortDescription:
      "Peaceful timber chalets overlooking the river, lantern-lit open-air dining, and effortless sunset boat cruises.",
    fullStory:
      "Tucked along a tranquil bend upstream of Victoria Falls, this eco-conscious timber lodge pairs refined comfort with wild riverfront stillness. Fall asleep to soft currents and distant hippos, wake to fish eagles calling over the mist, and step straight onto guided walking trails or uncrowded sunset cruises.",
    highlights: [
      "Private riverfront timber decks",
      "Lantern-lit open-air dining",
      "Sunset Zambezi boat cruises",
      "Easy access to Victoria Falls",
    ],
    rhythm: [
      ["07:00", "Fresh breakfast served beside the flowing river"],
      ["09:00", "Guided rainforest walk or village craft visit"],
      ["16:00", "Private sundowner cruise with hippos & elephants"],
      ["19:30", "Boma fire dinner under southern stars"],
    ],
    image: "assets/lodge-zambezi.jpg",
    videoTitle: "Zambezi Lodge Walkthrough",
    videoDuration: "03:42",
    recording: RECORDINGS[1],
    interestPreset: "Lodge / Resort Recommendation",
    youtubeUrl: "https://www.youtube.com/results?search_query=Zambezi+river+safari+lodge+walkthrough",
  },
  {
    id: "dest_highlands",
    title: "Mountain Trails & Waterfall Retreat",
    location: "Eastern Highlands & Matobo",
    category: "leisure",
    badge: "Leisure Site",
    bestSeason: "March – November",
    idealDuration: "2 – 3 Days",
    groupStyle: "Weekend & Day Trips",
    shortDescription:
      "Crisp mountain air, shaded hiking trails, scenic picnics, and misty waterfalls away from the crowds.",
    fullStory:
      "Step away from the savanna plains into Zimbabwe's emerald highland sanctuary. Ancient indigenous forests, cool granite ridges, and crystal cascades create an ideal pace for relaxed walking, photography, family picnics, and birdwatching among rare montane species.",
    highlights: [
      "Guided mossy forest hikes",
      "Waterfall viewpoint picnic",
      "Cool mist & emerald swimming pool",
      "Rare highland birding spots",
    ],
    rhythm: [
      ["08:00", "Morning ridge drive through misty pine & tea hills"],
      ["09:30", "Guided walk down to the main waterfall ledge"],
      ["12:30", "Locally sourced picnic basket beside the river"],
      ["15:00", "Panoramic valley overlook before evening return"],
    ],
    image: "assets/leisure-highlands.jpg",
    videoTitle: "Eastern Highlands Cascade Trail",
    videoDuration: "02:56",
    recording: RECORDINGS[2],
    interestPreset: "Leisure & Day Tour",
    youtubeUrl: "https://www.youtube.com/results?search_query=Eastern+Highlands+Zimbabwe+waterfall+trail",
  },
];

const VIDEO_CHAPTERS = [
  { timestamp: "00:00", title: "Golden Hour at Main Pan", desc: "Bull elephants arriving at dawn as mist clears off the water.", sec: 0 },
  { timestamp: "01:28", title: "Zambezi River Crossing", desc: "Lantern-lit deck views and sunset drift along the upper river.", sec: 88 },
  { timestamp: "02:54", title: "Eastern Highlands Cascades", desc: "Guided forest descent into the emerald waterfall amphitheater.", sec: 174 },
  { timestamp: "03:45", title: "Campfire Briefing Tips", desc: "How Samuel crafts each custom itinerary around light and season.", sec: 225 },
];

// State
let activeCategory = "all";
let savedIds = loadSavedIds();
let attachedPlaces = [];
let activeDetailDest = null;
let activeVideoDest = null;
let videoPreviewPlaying = false;
let videoPreviewSec = 0;
let videoTimer = null;

// Audio State (Web Audio API gentle ambient soundscapes)
let audioCtx = null;
let audioGain = null;
let audioSourceNodes = [];
let activeRecording = null;
let isAudioPlaying = false;
let audioPosSec = 0;
let audioTickTimer = null;
let toastTimer = null;

function loadSavedIds() {
  try {
    const raw = localStorage.getItem(SHORTLIST_KEY);
    const parsed = raw ? JSON.parse(raw) : [];
    return Array.isArray(parsed) ? parsed : [];
  } catch {
    return [];
  }
}

function saveIds() {
  try {
    localStorage.setItem(SHORTLIST_KEY, JSON.stringify(savedIds));
  } catch {
    // ignore storage errors
  }
}

function formatTime(seconds) {
  const s = Math.max(0, Math.floor(seconds));
  const m = Math.floor(s / 60);
  const r = s % 60;
  return `${String(m).padStart(2, "0")}:${String(r).padStart(2, "0")}`;
}

function el(tag, className, text) {
  const node = document.createElement(tag);
  if (className) node.className = className;
  if (text !== undefined) node.textContent = text;
  return node;
}

function showToast(message) {
  const toast = document.getElementById("toast");
  toast.textContent = message;
  toast.hidden = false;
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => {
    toast.hidden = true;
  }, 2600);
}

/* Theme */
function applyTheme(theme) {
  document.documentElement.setAttribute("data-theme", theme);
  document.getElementById("themeToggleIcon").textContent = theme === "dark" ? "☀️" : "🌙";
  try {
    localStorage.setItem(THEME_KEY, theme);
  } catch {
    // ignore
  }
}

/* Web Audio ambient sound engine */
function stopAudioNodes() {
  audioSourceNodes.forEach((node) => {
    try {
      node.stop();
    } catch {
      // ignore
    }
    try {
      node.disconnect();
    } catch {
      // ignore
    }
  });
  audioSourceNodes = [];
  if (audioGain) {
    try {
      audioGain.disconnect();
    } catch {
      // ignore
    }
    audioGain = null;
  }
}

function startAmbientSound(type) {
  try {
    const AudioContextCtor = window.AudioContext || window.webkitAudioContext;
    if (!AudioContextCtor) return;
    if (!audioCtx) audioCtx = new AudioContextCtor();
    if (audioCtx.state === "suspended") audioCtx.resume();
    stopAudioNodes();

    const master = audioCtx.createGain();
    master.gain.value = 0.22;
    master.connect(audioCtx.destination);
    audioGain = master;

    // Gentle pink-like noise buffer
    const bufLen = audioCtx.sampleRate * 3;
    const buffer = audioCtx.createBuffer(1, bufLen, audioCtx.sampleRate);
    const data = buffer.getChannelData(0);
    let last = 0;
    for (let i = 0; i < bufLen; i++) {
      const white = Math.random() * 2 - 1;
      last = (last + 0.04 * white) / 1.04;
      data[i] = last * 2.2;
    }

    const noise = audioCtx.createBufferSource();
    noise.buffer = buffer;
    noise.loop = true;

    const filter = audioCtx.createBiquadFilter();
    filter.type = "lowpass";
    filter.frequency.value =
      type === "WATERFALL" ? 1150 : type === "RIVER_DUSK" ? 520 : type === "DAWN_BIRDS" ? 780 : 380;

    const noiseGain = audioCtx.createGain();
    noiseGain.gain.value = type === "WATERFALL" ? 0.52 : type === "RIVER_DUSK" ? 0.42 : 0.24;

    noise.connect(filter);
    filter.connect(noiseGain);
    noiseGain.connect(master);
    noise.start();
    audioSourceNodes.push(noise);

    if (type === "GUIDE_TIPS" || type === "SAVANNA_NIGHT") {
      const osc = audioCtx.createOscillator();
      osc.type = "sine";
      osc.frequency.value = type === "GUIDE_TIPS" ? 220 : 88;
      const oscGain = audioCtx.createGain();
      oscGain.gain.value = type === "GUIDE_TIPS" ? 0.08 : 0.06;
      osc.connect(oscGain);
      oscGain.connect(master);
      osc.start();
      audioSourceNodes.push(osc);
    }
  } catch {
    // Keep visual progress playback even if browser audio API is unavailable
  }
}

function toggleRecording(recording) {
  if (activeRecording && activeRecording.id === recording.id) {
    if (isAudioPlaying) {
      pauseAudio();
    } else {
      resumeAudio();
    }
    return;
  }
  activeRecording = recording;
  audioPosSec = 0;
  isAudioPlaying = true;
  startAmbientSound(recording.type);
  startAudioTicker();
  renderAllAudioUI();
}

function pauseAudio() {
  isAudioPlaying = false;
  clearInterval(audioTickTimer);
  stopAudioNodes();
  renderAllAudioUI();
}

function resumeAudio() {
  if (!activeRecording) return;
  if (audioPosSec >= activeRecording.durationSeconds) audioPosSec = 0;
  isAudioPlaying = true;
  startAmbientSound(activeRecording.type);
  startAudioTicker();
  renderAllAudioUI();
}

function stopAudio() {
  isAudioPlaying = false;
  activeRecording = null;
  audioPosSec = 0;
  clearInterval(audioTickTimer);
  stopAudioNodes();
  renderAllAudioUI();
}

function seekAudio(fraction) {
  if (!activeRecording) return;
  audioPosSec = Math.round(activeRecording.durationSeconds * Math.min(1, Math.max(0, fraction)));
  renderAllAudioUI();
}

function startAudioTicker() {
  clearInterval(audioTickTimer);
  audioTickTimer = setInterval(() => {
    if (!isAudioPlaying || !activeRecording) return;
    audioPosSec += 1;
    if (audioPosSec >= activeRecording.durationSeconds) {
      audioPosSec = activeRecording.durationSeconds;
      pauseAudio();
      return;
    }
    renderAllAudioUI();
  }, 1000);
}

/* Rendering */
function updateSavedBadges() {
  const count = savedIds.length;
  const savedNavBtn = document.getElementById("savedNavBtn");
  document.getElementById("savedCountLabel").textContent = count > 0 ? String(count) : "Saved";
  savedNavBtn.classList.toggle("has-saved", count > 0);
  document.getElementById("savedFilterTab").textContent = count > 0 ? `Saved (${count})` : "Saved";

  const banner = document.getElementById("shortlistBanner");
  const showBanner = activeCategory === "saved" && count > 0;
  banner.hidden = !showBanner;
  if (showBanner) {
    document.getElementById("shortlistTitle").textContent = `${count} saved for your trip`;
  }
}

function renderDestinations() {
  const grid = document.getElementById("destinationsGrid");
  grid.innerHTML = "";

  const items = DESTINATIONS.filter((dest) => {
    if (activeCategory === "all") return true;
    if (activeCategory === "saved") return savedIds.includes(dest.id);
    return dest.category === activeCategory;
  });

  if (items.length === 0) {
    const empty = el("div", "empty-state");
    empty.appendChild(el("h3", "", "No saved places yet"));
    empty.appendChild(el("p", "", "Tap the heart icon on any park, lodge, or leisure site to build your trip shortlist."));
    const btn = el("button", "btn btn-primary", "Browse All Places");
    btn.type = "button";
    btn.addEventListener("click", () => setCategory("all"));
    empty.appendChild(btn);
    grid.appendChild(empty);
    updateSavedBadges();
    return;
  }

  items.forEach((dest) => {
    const card = el("article", "dest-card");
    const isSaved = savedIds.includes(dest.id);
    const isRecActive = activeRecording && activeRecording.id === dest.recording.id;
    const isRecPlaying = isRecActive && isAudioPlaying;

    const media = el("div", "dest-media");
    const img = el("img");
    img.src = dest.image;
    img.alt = `${dest.title} in ${dest.location}`;
    media.appendChild(img);
    media.appendChild(el("div", "dest-media-scrim"));
    media.appendChild(el("span", "category-badge", dest.badge));
    media.appendChild(el("span", "season-pill", dest.bestSeason));

    const favBtn = el("button", `bookmark-btn${isSaved ? " saved" : ""}`, isSaved ? "♥" : "♡");
    favBtn.type = "button";
    favBtn.setAttribute("aria-label", isSaved ? "Remove from saved" : "Save destination");
    favBtn.addEventListener("click", (e) => {
      e.stopPropagation();
      toggleBookmark(dest.id);
    });
    media.appendChild(favBtn);
    media.addEventListener("click", () => openDetailModal(dest));

    const body = el("div", "dest-body");
    body.appendChild(el("div", "dest-location", `📍 ${dest.location}`));
    const heading = el("h3", "", dest.title);
    heading.addEventListener("click", () => openDetailModal(dest));
    body.appendChild(heading);
    body.appendChild(el("p", "dest-desc", dest.shortDescription));

    const audioBox = el("div", `inline-audio-box${isRecActive ? " active" : ""}`);
    const playBtn = el("button", `audio-play-btn${isRecPlaying ? " playing" : ""}`, isRecPlaying ? "❚❚" : "▶");
    playBtn.type = "button";
    playBtn.setAttribute("aria-label", isRecPlaying ? "Pause field audio" : "Play field audio");
    playBtn.addEventListener("click", () => toggleRecording(dest.recording));

    const meta = el("div", "audio-meta");
    meta.appendChild(el("strong", "", dest.recording.title));
    meta.appendChild(
      el(
        "small",
        "",
        isRecActive
          ? `${formatTime(audioPosSec)} / ${dest.recording.durationLabel}`
          : `Field audio • ${dest.recording.durationLabel}`
      )
    );
    audioBox.appendChild(playBtn);
    audioBox.appendChild(meta);
    body.appendChild(audioBox);

    const row = el("div", "card-btn-row");
    const videoBtn = el("button", "btn btn-secondary", `Video (${dest.videoDuration})`);
    videoBtn.type = "button";
    videoBtn.addEventListener("click", () => openVideoModal(dest));

    const detailBtn = el("button", "btn btn-primary", "View Details");
    detailBtn.type = "button";
    detailBtn.addEventListener("click", () => openDetailModal(dest));

    row.appendChild(videoBtn);
    row.appendChild(detailBtn);
    body.appendChild(row);

    card.appendChild(media);
    card.appendChild(body);
    grid.appendChild(card);
  });

  updateSavedBadges();
}

function renderSoundscapes() {
  const list = document.getElementById("soundscapesList");
  list.innerHTML = "";

  RECORDINGS.forEach((rec, idx) => {
    const isRecActive = activeRecording && activeRecording.id === rec.id;
    const isRecPlaying = isRecActive && isAudioPlaying;

    const card = el("div", `sound-card${isRecActive ? " active" : ""}`);
    const row = el("div", "sound-card-row");

    const playBtn = el("button", `audio-play-btn${isRecPlaying ? " playing" : ""}`, isRecPlaying ? "❚❚" : "▶");
    playBtn.type = "button";
    playBtn.setAttribute("aria-label", isRecPlaying ? `Pause ${rec.title}` : `Play ${rec.title}`);
    playBtn.addEventListener("click", () => toggleRecording(rec));

    const info = el("div", "sound-card-info");
    info.appendChild(el("strong", "", `${idx + 1}. ${rec.title}`));
    info.appendChild(el("small", "", rec.subtitle));

    const time = el(
      "span",
      "sound-time",
      isRecActive ? `${formatTime(audioPosSec)} / ${rec.durationLabel}` : rec.durationLabel
    );

    row.appendChild(playBtn);
    row.appendChild(info);
    row.appendChild(time);
    card.appendChild(row);

    if (isRecActive) {
      const slider = el("input", "sound-slider");
      slider.type = "range";
      slider.min = "0";
      slider.max = String(rec.durationSeconds);
      slider.value = String(audioPosSec);
      slider.setAttribute("aria-label", `Seek ${rec.title}`);
      slider.addEventListener("input", (e) => {
        seekAudio(Number(e.target.value) / rec.durationSeconds);
      });
      card.appendChild(slider);
    }

    if (rec.transcriptTip) {
      card.appendChild(el("p", "sound-tip", rec.transcriptTip));
    }

    list.appendChild(card);
  });
}

function renderMiniPlayer() {
  const mini = document.getElementById("miniPlayer");
  if (!activeRecording) {
    mini.hidden = true;
    return;
  }
  mini.hidden = false;
  document.getElementById("miniTitle").textContent = activeRecording.title;
  document.getElementById("miniMeta").textContent = `${activeRecording.location} • ${formatTime(audioPosSec)} / ${activeRecording.durationLabel}`;
  document.getElementById("miniToggleBtn").textContent = isAudioPlaying ? "❚❚" : "▶";
  const pct = activeRecording.durationSeconds > 0
    ? Math.min(100, (audioPosSec / activeRecording.durationSeconds) * 100)
    : 0;
  document.getElementById("miniProgressFill").style.width = `${pct}%`;
}

function renderAllAudioUI() {
  renderDestinations();
  renderSoundscapes();
  renderMiniPlayer();
}

function setCategory(category) {
  activeCategory = category;
  document.querySelectorAll(".filter-btn").forEach((btn) => {
    const isActive = btn.dataset.category === category;
    btn.classList.toggle("active", isActive);
    btn.setAttribute("aria-selected", String(isActive));
  });
  renderDestinations();
}

function toggleBookmark(destId) {
  const idx = savedIds.indexOf(destId);
  if (idx >= 0) {
    savedIds.splice(idx, 1);
    showToast("Removed from shortlist");
  } else {
    savedIds.push(destId);
    showToast("Saved to your trip shortlist");
  }
  saveIds();
  renderDestinations();
  if (activeDetailDest && activeDetailDest.id === destId) {
    updateDetailBookmarkButton();
  }
}

function updateDetailBookmarkButton() {
  if (!activeDetailDest) return;
  const saved = savedIds.includes(activeDetailDest.id);
  document.getElementById("detailBookmarkBtn").textContent = saved ? "♥ Saved" : "♡ Save Place";
}

function openDetailModal(dest) {
  activeDetailDest = dest;
  document.getElementById("detailImg").src = dest.image;
  document.getElementById("detailImg").alt = dest.title;
  document.getElementById("detailBadge").textContent = dest.badge;
  document.getElementById("detailTitle").textContent = dest.title;
  document.getElementById("detailLocation").textContent = `📍 ${dest.location}`;
  document.getElementById("detailStory").textContent = dest.fullStory;

  const metaGrid = document.getElementById("detailMetaGrid");
  metaGrid.innerHTML = "";
  [
    ["Best Time", dest.bestSeason],
    ["Suggested", dest.idealDuration],
    ["Style", dest.groupStyle],
  ].forEach(([label, value]) => {
    const box = el("div", "quick-meta-card");
    box.appendChild(el("small", "", label));
    box.appendChild(el("strong", "", value));
    metaGrid.appendChild(box);
  });

  const highlightsWrap = document.getElementById("detailHighlights");
  highlightsWrap.innerHTML = "";
  dest.highlights.forEach((item) => {
    highlightsWrap.appendChild(el("span", "meta-pill", `✓ ${item}`));
  });

  const rhythmWrap = document.getElementById("detailRhythm");
  rhythmWrap.innerHTML = "";
  dest.rhythm.forEach(([time, desc]) => {
    const row = el("div", "rhythm-row");
    row.appendChild(el("span", "rhythm-time", time));
    row.appendChild(el("span", "", desc));
    rhythmWrap.appendChild(row);
  });

  updateDetailBookmarkButton();
  document.getElementById("detailModal").hidden = false;
  document.body.style.overflow = "hidden";
}

function closeDetailModal() {
  document.getElementById("detailModal").hidden = true;
  document.body.style.overflow = "";
  activeDetailDest = null;
}

function openVideoModal(dest) {
  activeVideoDest = dest || null;
  videoPreviewPlaying = false;
  videoPreviewSec = 0;
  clearInterval(videoTimer);

  document.getElementById("videoModalImg").src = dest ? dest.image : "assets/hero-hwange.jpg";
  document.getElementById("videoModalTitle").textContent = dest ? dest.videoTitle : "Featured Field Tour";
  document.getElementById("videoPreviewTime").textContent = `Preview • ${dest ? dest.videoDuration : "04:18"}`;
  document.getElementById("videoPreviewToggle").textContent = "▶";
  document.getElementById("videoYouTubeLink").href = dest
    ? dest.youtubeUrl
    : "https://www.youtube.com/results?search_query=Zimbabwe+safari+wildlife+tour";

  const chaptersWrap = document.getElementById("videoChaptersList");
  chaptersWrap.innerHTML = "";
  VIDEO_CHAPTERS.forEach((ch) => {
    const btn = el("button", "chapter-item");
    btn.type = "button";
    btn.appendChild(el("span", "rhythm-time", ch.timestamp));
    const txt = el("div");
    txt.appendChild(el("strong", "", ch.title));
    txt.appendChild(el("small", "", ch.desc));
    btn.appendChild(txt);
    btn.addEventListener("click", () => {
      videoPreviewSec = ch.sec;
      startVideoPreview();
    });
    chaptersWrap.appendChild(btn);
  });

  document.getElementById("videoModal").hidden = false;
  document.body.style.overflow = "hidden";
}

function startVideoPreview() {
  videoPreviewPlaying = true;
  document.getElementById("videoPreviewToggle").textContent = "❚❚";
  clearInterval(videoTimer);
  videoTimer = setInterval(() => {
    videoPreviewSec += 1;
    if (videoPreviewSec >= 258) {
      videoPreviewSec = 0;
      videoPreviewPlaying = false;
      clearInterval(videoTimer);
      document.getElementById("videoPreviewToggle").textContent = "▶";
    }
    document.getElementById("videoPreviewTime").textContent = `${formatTime(videoPreviewSec)} / 04:18`;
  }, 1000);
  document.getElementById("videoPreviewTime").textContent = `${formatTime(videoPreviewSec)} / 04:18`;
}

function closeVideoModal() {
  clearInterval(videoTimer);
  videoPreviewPlaying = false;
  document.getElementById("videoModal").hidden = true;
  document.body.style.overflow = "";
}

function renderAttachedPlaces() {
  const wrap = document.getElementById("attachedPlacesWrap");
  const chips = document.getElementById("attachedPlacesChips");
  chips.innerHTML = "";
  if (attachedPlaces.length === 0) {
    wrap.hidden = true;
    return;
  }
  wrap.hidden = false;
  attachedPlaces.forEach((place) => {
    const chip = el("button", "attached-chip", `${place} ×`);
    chip.type = "button";
    chip.setAttribute("aria-label", `Remove ${place}`);
    chip.addEventListener("click", () => {
      attachedPlaces = attachedPlaces.filter((p) => p !== place);
      renderAttachedPlaces();
    });
    chips.appendChild(chip);
  });
}

function attachAndScrollToInquiry(places, interestPreset) {
  places.forEach((p) => {
    if (!attachedPlaces.includes(p)) attachedPlaces.push(p);
  });
  if (interestPreset) {
    document.getElementById("inquiryInterest").value = interestPreset;
  }
  renderAttachedPlaces();
  document.getElementById("contact").scrollIntoView({ behavior: "smooth" });
}

function buildInquiryPlainMessage() {
  const name = document.getElementById("inquiryName").value.trim();
  const interest = document.getElementById("inquiryInterest").value;
  const dates = document.getElementById("inquiryDates").value.trim() || "Flexible";
  const message = document.getElementById("inquiryMessage").value.trim() || "No extra notes.";

  let out = `Hello Samuel! My name is ${name}.\nInterested in: ${interest}`;
  if (attachedPlaces.length > 0) {
    out += `\nPlaces of interest: ${attachedPlaces.join(", ")}`;
  }
  out += `\nDates/Group: ${dates}\nMessage: ${message}`;
  return out;
}

function validateInquiryName() {
  const name = document.getElementById("inquiryName").value.trim();
  const err = document.getElementById("nameError");
  err.hidden = name.length > 0;
  return name.length > 0;
}

function copyText(text) {
  if (navigator.clipboard && navigator.clipboard.writeText) {
    return navigator.clipboard.writeText(text).catch(() => {});
  }
  return Promise.resolve();
}

// Wire events
document.addEventListener("DOMContentLoaded", () => {
  const savedTheme = (() => {
    try {
      return localStorage.getItem(THEME_KEY) || "light";
    } catch {
      return "light";
    }
  })();
  applyTheme(savedTheme);

  renderDestinations();
  renderSoundscapes();

  document.getElementById("themeToggleBtn").addEventListener("click", () => {
    const next = document.documentElement.getAttribute("data-theme") === "dark" ? "light" : "dark";
    applyTheme(next);
  });

  document.getElementById("savedNavBtn").addEventListener("click", () => {
    setCategory(activeCategory === "saved" ? "all" : "saved");
    document.getElementById("destinations").scrollIntoView({ behavior: "smooth" });
  });

  const mobileBtn = document.getElementById("mobileMenuBtn");
  const mobileDrawer = document.getElementById("mobileDrawer");
  mobileBtn.addEventListener("click", () => {
    const open = mobileDrawer.hidden;
    mobileDrawer.hidden = !open;
    mobileBtn.setAttribute("aria-expanded", String(open));
  });
  document.querySelectorAll(".mobile-link").forEach((link) => {
    link.addEventListener("click", () => {
      mobileDrawer.hidden = true;
      mobileBtn.setAttribute("aria-expanded", "false");
    });
  });

  document.querySelectorAll(".filter-btn").forEach((btn) => {
    btn.addEventListener("click", () => setCategory(btn.dataset.category));
  });

  document.getElementById("inquireShortlistBtn").addEventListener("click", () => {
    const names = DESTINATIONS.filter((d) => savedIds.includes(d.id)).map((d) => d.title);
    attachAndScrollToInquiry(names, names.length > 1 ? "Full Custom Itinerary" : null);
  });

  document.getElementById("openFeaturedVideoBtn").addEventListener("click", () => openVideoModal(null));
  document.getElementById("watchTourTextBtn").addEventListener("click", () => openVideoModal(null));

  document.getElementById("miniToggleBtn").addEventListener("click", () => {
    if (activeRecording) toggleRecording(activeRecording);
  });
  document.getElementById("miniStopBtn").addEventListener("click", stopAudio);

  document.getElementById("closeDetailBtn").addEventListener("click", closeDetailModal);
  document.getElementById("detailModal").addEventListener("click", (e) => {
    if (e.target.id === "detailModal") closeDetailModal();
  });
  document.getElementById("detailBookmarkBtn").addEventListener("click", () => {
    if (activeDetailDest) toggleBookmark(activeDetailDest.id);
  });
  document.getElementById("detailInquireBtn").addEventListener("click", () => {
    if (!activeDetailDest) return;
    const dest = activeDetailDest;
    closeDetailModal();
    attachAndScrollToInquiry([dest.title], dest.interestPreset);
  });

  document.getElementById("closeVideoBtn").addEventListener("click", closeVideoModal);
  document.getElementById("videoModal").addEventListener("click", (e) => {
    if (e.target.id === "videoModal") closeVideoModal();
  });
  document.getElementById("videoPreviewToggle").addEventListener("click", () => {
    if (videoPreviewPlaying) {
      videoPreviewPlaying = false;
      clearInterval(videoTimer);
      document.getElementById("videoPreviewToggle").textContent = "▶";
    } else {
      startVideoPreview();
    }
  });
  document.getElementById("videoInquireBtn").addEventListener("click", () => {
    const dest = activeVideoDest;
    closeVideoModal();
    if (dest) {
      attachAndScrollToInquiry([dest.title], dest.interestPreset);
    } else {
      document.getElementById("contact").scrollIntoView({ behavior: "smooth" });
    }
  });

  document.getElementById("inquiryName").addEventListener("input", () => {
    if (document.getElementById("inquiryName").value.trim()) {
      document.getElementById("nameError").hidden = true;
    }
  });

  document.getElementById("inquiryForm").addEventListener("submit", (e) => {
    e.preventDefault();
    if (!validateInquiryName()) return;
    const plain = buildInquiryPlainMessage();
    copyText(plain);
    const url = `https://wa.me/${WHATSAPP_PHONE}?text=${encodeURIComponent(plain)}`;
    window.open(url, "_blank", "noopener,noreferrer");
    showToast("Opening WhatsApp inquiry to +263 776 576 655");
  });

  document.getElementById("copyInquiryBtn").addEventListener("click", () => {
    if (!validateInquiryName()) return;
    copyText(buildInquiryPlainMessage()).then(() => {
      showToast("Inquiry copied to clipboard");
    });
  });

  document.addEventListener("keydown", (e) => {
    if (e.key === "Escape") {
      if (!document.getElementById("detailModal").hidden) closeDetailModal();
      if (!document.getElementById("videoModal").hidden) closeVideoModal();
      if (!document.getElementById("installModal").hidden) closeInstallModal();
    }
  });

  // PWA Service Worker & Install App flow
  let deferredInstallPrompt = null;
  const installBtn = document.getElementById("installAppBtn");
  const mobileInstallBtn = document.getElementById("mobileInstallBtn");
  const installModal = document.getElementById("installModal");

  const isStandalone =
    window.matchMedia("(display-mode: standalone)").matches ||
    window.navigator.standalone === true;

  function setInstallButtonsHidden(hidden) {
    if (installBtn) installBtn.hidden = hidden;
    if (mobileInstallBtn) mobileInstallBtn.hidden = hidden;
  }

  function openInstallModal() {
    installModal.hidden = false;
    document.body.style.overflow = "hidden";
  }

  function closeInstallModal() {
    installModal.hidden = true;
    document.body.style.overflow = "";
  }

  if (isStandalone) {
    setInstallButtonsHidden(true);
  }

  window.addEventListener("beforeinstallprompt", (e) => {
    e.preventDefault();
    deferredInstallPrompt = e;
    if (!isStandalone) setInstallButtonsHidden(false);
  });

  window.addEventListener("appinstalled", () => {
    deferredInstallPrompt = null;
    setInstallButtonsHidden(true);
    showToast("Savanna Tours installed!");
  });

  async function handleInstallClick() {
    mobileDrawer.hidden = true;
    mobileBtn.setAttribute("aria-expanded", "false");
    if (deferredInstallPrompt) {
      deferredInstallPrompt.prompt();
      const choice = await deferredInstallPrompt.userChoice;
      deferredInstallPrompt = null;
      if (choice && choice.outcome === "accepted") {
        setInstallButtonsHidden(true);
        showToast("Installing Savanna Tours…");
      }
    } else {
      openInstallModal();
    }
  }

  if (installBtn) installBtn.addEventListener("click", handleInstallClick);
  if (mobileInstallBtn) mobileInstallBtn.addEventListener("click", handleInstallClick);
  document.getElementById("closeInstallBtn").addEventListener("click", closeInstallModal);
  document.getElementById("installDoneBtn").addEventListener("click", closeInstallModal);
  installModal.addEventListener("click", (e) => {
    if (e.target.id === "installModal") closeInstallModal();
  });

  if ("serviceWorker" in navigator) {
    window.addEventListener("load", () => {
      navigator.serviceWorker.register("/sw.js").catch(() => {});
    });
  }
});
