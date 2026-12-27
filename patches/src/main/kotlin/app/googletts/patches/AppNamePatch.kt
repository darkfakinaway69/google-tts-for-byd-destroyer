package app.googletts.patches

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.stringOption

private const val VOICES_ACTIVITY =
    "com.google.android.apps.speech.tts.googletts.local.voicepack.ui.VoiceDataInstallActivity"
private const val SPEECH_SERVICE = "com.google.android.apps.speech.tts.googletts.service.GoogleTtsService"

private val appNameOption = stringOption(
    key = "appName",
    default = "Google TTS Morphe",
    values = mapOf("Google TTS Morphe" to "Google TTS Morphe", "Google TTS" to "Google TTS"),
    title = "App name",
    description = "Any name you like. It is shown under the icon, in Android's app list, and where Maps and other " +
        "apps let you choose a voice app.",
    required = true,
) { !it.isNullOrBlank() }

@Suppress("unused")
val appNamePatch = patch(
    name = "App name and icon",
    description = "Adds an icon to the apps list that opens Google's list of languages and voices, to download them " +
        "(BYD head units hide the Android settings page that normally opens it), and gives the app a name of your " +
        "choice instead of \"Speech Recognition and Synthesis from Google\".",
) {
    compatibleWith(COMPATIBILITY_TTS)
    appNameOption()

    execute {
        val name = appNameOption.value!!.trim()
        resourceXml("AndroidManifest.xml").use { manifest ->
            fun named(tag: String, component: String) =
                manifest.elements(tag).firstOrNull { it.attribute("android:name") == component }
                    ?: throw PatchException("$component was not found")

            val application = manifest.elements("application").first()
            application.setAttribute("android:label", name)
            // The name in voice app choosers.
            named("service", SPEECH_SERVICE).setAttribute("android:label", name)

            named("activity", VOICES_ACTIVITY)
            val icon = application.attribute("android:icon")
            // An alias, so the screen keeps its own title.
            application.appendChild("activity-alias") {
                setAttribute("android:name", "app.googletts.VoicesIcon")
                setAttribute("android:targetActivity", VOICES_ACTIVITY)
                setAttribute("android:exported", "true")
                setAttribute("android:label", name)
                if (icon != null) setAttribute("android:icon", icon)
                appendChild("intent-filter") {
                    appendChild("action") { setAttribute("android:name", "android.intent.action.MAIN") }
                    appendChild("category") { setAttribute("android:name", "android.intent.category.LAUNCHER") }
                }
            }
        }
    }
}
