package app.googletts.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal const val TTS_PACKAGE = "com.google.android.tts"

/** The release the patches are made for and checked against. */
internal const val TTS_VERSION = "googletts.google-speech-apk_20261109.02_p1.1039299754"

internal val COMPATIBILITY_TTS = Compatibility(
    name = "Speech Recognition & Synthesis (Google Text-to-speech)",
    packageName = TTS_PACKAGE,
    description = "Get the APKM bundle of $TTS_VERSION from APKMirror.",
    apkFileType = ApkFileType.APKM,
    appIconColor = 0x4C8CF4,
    // Google's current certificate, and the older one shown to Android 12 and older.
    signatures = setOf(
        "7ce83c1b71f3d572fed04c8d40c5cb10ff75e6d87d9df6fbd53f0468c2905053",
        "f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83",
    ),
    targets = listOf(AppTarget(version = TTS_VERSION, minSdk = 26)),
)
