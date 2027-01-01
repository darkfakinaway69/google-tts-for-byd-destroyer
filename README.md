# Google TTS for BYD Destroyer

[Morphe](https://morphe.software) patches for Google Text-to-speech on BYD head units without Google services.

Only tested on a BYD Destroyer 05 (DiLink 3.0, Android 10). I'd like to support other cars too: if you try it on yours, [open an issue](https://github.com/darkfakinaway69/google-tts-for-byd-destroyer/issues/new) and tell me how it went.

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/darkfakinaway69)

## Patches

| Patch | What it does |
|---|---|
| MicroG support | Downloads voices without Google Play services. |
| Package name | Installs next to Google's own version. |
| App name and icon | Adds an icon that opens the voices. |

It has 81 languages and variants. Downloaded voices work without internet.

## Install

1. Install [Morphe MicroG](https://github.com/MorpheApp/MicroG-RE/releases) **8.0 or newer**.
2. Download the version below (APKM) from [APKMirror](https://www.apkmirror.com/).
3. In Morphe Manager, add this patch source: `https://github.com/darkfakinaway69/google-tts-for-byd-destroyer`
4. Patch it with all three patches and install it.
5. On BYD, untick the app and Morphe MicroG under **Disable Autostart**. Do this again after every update, or the voice may stop working.
6. Open **Google TTS Morphe** and tap a language to download it.

Then choose it as the voice app:

- **[Google Maps](https://github.com/darkfakinaway69/google-maps-automotive-for-byd-destroyer):** BYD Settings → Voice
- **[BYD Destroyer Assistant](https://github.com/darkfakinaway69/BYD-Destroyer-Assistant):** Settings → Answers (from 1.1.20: Voice & languages)
- **[BYD Destroyer Services](https://github.com/darkfakinaway69/BYD-Destroyer-Services):** Announce → Speech app

## App version

| App | Package | Version | Android |
|---|---|---|---|
| Speech Recognition & Synthesis | `com.google.android.tts` | **googletts.google-speech-apk_20261109.02_p1.1039299754** | 10 or newer |

Only this version works.

## Credits

GPLv3: see [LICENSE](LICENSE) and [NOTICE](NOTICE). The license does not cover Google's app or voices. Not affiliated with Morphe, Google or BYD. More apps and patches: [darkfakinaway69](https://github.com/darkfakinaway69).
