const CACHE_NAME = "emerald-zw-tours-pwa-v6";
const PRECACHE_ASSETS = [
  "/",
  "/styles.css",
  "/directory.js",
  "/app.js",
  "/manifest.json",
  "/assets/favicon.jpg",
  "/assets/icon-192.png",
  "/assets/icon-512.png",
  "/assets/apple-touch-icon.png",
  "/assets/hero-hwange.jpg",
  "/assets/lodge-zambezi.jpg",
  "/assets/leisure-highlands.jpg",
  "/assets/guide-exeviour.jpg"
];

self.addEventListener("install", (event) => {
  event.waitUntil(
    caches.open(CACHE_NAME).then((cache) =>
      Promise.allSettled(
        PRECACHE_ASSETS.map((url) =>
          fetch(url, { cache: "reload" }).then((res) => {
            if (res && res.ok && !res.redirected) {
              return cache.put(url, res);
            }
          })
        )
      )
    )
  );
  self.skipWaiting();
});

self.addEventListener("activate", (event) => {
  event.waitUntil(
    caches.keys().then((keys) =>
      Promise.all(
        keys
          .filter((key) => key !== CACHE_NAME)
          .map((oldKey) => caches.delete(oldKey))
      )
    )
  );
  self.clients.claim();
});

self.addEventListener("fetch", (event) => {
  const { request } = event;
  if (request.method !== "GET") return;

  const url = new URL(request.url);
  if (url.origin !== self.location.origin || url.pathname.endsWith(".apk")) return;

  if (request.mode === "navigate") {
    event.respondWith(
      fetch(request)
        .then((response) => {
          if (response && response.ok && !response.redirected) {
            const copy = response.clone();
            caches.open(CACHE_NAME).then((cache) => cache.put("/", copy));
          }
          return response;
        })
        .catch(async () => {
          const cachedHome = await caches.match("/");
          if (cachedHome && !cachedHome.redirected) return cachedHome;
          return new Response(
            "<!doctype html><html><body style='font-family:sans-serif;padding:24px;text-align:center'><h2>Emerald-Zw-Tours</h2><p>You appear to be offline. Please check your connection and tap reload.</p><button onclick='location.reload()' style='padding:10px 18px;border-radius:8px;border:none;background:#1B4332;color:#fff;font-weight:bold'>Reload</button></body></html>",
            { status: 200, headers: { "Content-Type": "text/html; charset=utf-8" } }
          );
        })
    );
    return;
  }

  event.respondWith(
    caches.match(request).then((cached) => {
      if (cached) return cached;
      return fetch(request).then((response) => {
        if (response && response.ok && !response.redirected) {
          const copy = response.clone();
          caches.open(CACHE_NAME).then((cache) => cache.put(request, copy));
        }
        return response;
      });
    })
  );
});
