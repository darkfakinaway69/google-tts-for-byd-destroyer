## BYD DESTROYER SUITE

Apps, [Morphe](https://morphe.software) patches, and tools made to work together on BYD Destroyer 05 (DiLink) head units without Google services:

**Apps**
- **[BYD Destroyer Assistant](https://github.com/darkfakinaway69/BYD-Destroyer-Assistant)** — A Gemini voice assistant overlay using your own API key, with custom themes (default **Dusty Nebula**), permanent bubble mode, wake word support, and hands-free car & camera control.
- **[BYD Destroyer Services](https://github.com/darkfakinaway69/BYD-Destroyer-Services)** — Background service that reads live car data and **integrates climate control into BYD Destroyer Assistant's voice commands**. It also powers **real-time battery, fuel, and range estimates inside the patched Google Maps Automotive** EV/Hybrid planner and Car info live card, plus home screen widgets for car status, tyres, levels, and fuel use.
- **[BYD Destroyer Camera](https://github.com/darkfakinaway69/BYD-Destroyer-Camera)** — Pixel Camera-based app for taking photos, Night shots, videos, and time lapses for fun (not intended for continuous dashcam security recording), with HDR, 22 color palettes, and voice control via BYD Destroyer Assistant.
- **[BYD Destroyer Launcher](https://github.com/darkfakinaway69/BYD-Destroyer-Launcher)** — A Material 3 home screen with widgets, a floating dock, and an apps list, with car cards from BYD Destroyer Services.

**Morphe Patches**
- **[Google Maps Automotive](https://github.com/darkfakinaway69/google-maps-automotive-for-byd-destroyer)** — MicroG-RE & Android 10 support, EV/Hybrid battery & fuel planner, 3D vehicle icon, voice engine, Now playing & Car info live cards, and BYD Destroyer Assistant button integration.
- **[YouTube Music & Spotify](https://github.com/darkfakinaway69/ytmusic-spotify-for-byd-destroyer)** — Adds Now playing live card & lyrics support for the patched Google Maps Automotive, and BYD Destroyer Assistant autoplay integration for BYD head units.
- **[Files by Google](https://github.com/darkfakinaway69/files-by-google-for-byd-destroyer)** — MicroG-RE, Android 10, and USB drive support for Files by Google on DiLink head units.
- **[Files (DocumentsUI)](https://github.com/darkfakinaway69/documentsui-for-byd-destroyer)** — Runs Google's Files (DocumentsUI) on Android 10 BYD head units with internal storage, Downloads, SD card, and USB drive support.
- **[Google TTS Morphe](https://github.com/darkfakinaway69/google-tts-for-byd-destroyer)** — Google's text-to-speech voices in 81 languages and variants on head units without Google services, for the patched Google Maps Automotive, BYD Destroyer Assistant, BYD Destroyer Services, and other apps.

**Tools**
- **[LiveKit wake word maker](https://github.com/darkfakinaway69/livekit-wakeword-maker)** — Generates custom on-device `.onnx` wake word models on your own Windows PC, free, for BYD Destroyer Assistant 1.1.12 and newer. An NVIDIA graphics card is recommended; without one it takes many hours.

---

# Google TTS for BYD Destroyer

[Morphe](https://morphe.software) patches for Google's speech app (**Speech Recognition & Synthesis**, Google Text-to-speech) on **BYD head units** (DiLink) without Google services: 81 languages and variants, for Google Maps, BYD Destroyer Assistant, BYD Destroyer Services and every app that lets you choose a voice app.

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/darkfakinaway69)

## Install

1. Install [Morphe MicroG](https://github.com/MorpheApp/MicroG-RE/releases) **8.0 or newer**.
2. Download **Speech Recognition & Synthesis** `googletts.google-speech-apk_20261109.02_p1.1039299754` (the APKM bundle) from [APKMirror](https://www.apkmirror.com/).
3. In Morphe Manager, add this patch source: `https://github.com/darkfakinaway69/google-tts-for-byd-destroyer`
4. Patch it with all three patches and install it. It installs next to Google's own version.
5. On BYD, untick the app and Morphe MicroG under **Disable Autostart**.
6. Open **Google TTS Morphe** and tap a language to download it. An app that asks for a new language also starts its download. Downloaded voices work without internet.

## Patches

| Patch | What it does |
|---|---|
| MicroG support | Voice downloads work without Google Play services. |
| Package name | Names the app `app.morphe.android.tts`, so nothing has to be uninstalled. The original name can be chosen instead. |
| App name and icon | Adds an icon that opens the languages and voices. **App name** is "Google TTS Morphe" unless you type another. |

## Use it in your apps

- **[Google Maps Automotive](https://github.com/darkfakinaway69/google-maps-automotive-for-byd-destroyer)**: BYD Settings → Voice.
- **[BYD Destroyer Assistant](https://github.com/darkfakinaway69/BYD-Destroyer-Assistant)**: Settings → Answers → Voice app.
- **[BYD Destroyer Services](https://github.com/darkfakinaway69/BYD-Destroyer-Services)**: App → Voice → Speech app.

## Languages

81 languages and regional variants, among them English, Español, Русский, 简体中文, Português (Brasil), ไทย, Bahasa Indonesia and Filipino.

## App version

| App | Package | Version | Android |
|---|---|---|---|
| Speech Recognition & Synthesis | `com.google.android.tts` | **googletts.google-speech-apk_20261109.02_p1.1039299754** | 10 or newer |

Only this version is supported.

## License

GPLv3: see [LICENSE](LICENSE) and [NOTICE](NOTICE). The license does not cover Google's app or voices. Not affiliated with Morphe, Google or BYD.
