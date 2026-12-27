package app.googletts.patches

import app.morphe.patcher.StringComparisonType
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.replaceStrings
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.patch.stringOption
import app.morphe.patcher.string
import app.morphe.patcher.util.getReference
import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference
import java.util.logging.Logger

private const val GOOGLE_PACKAGE = "com.google.android.tts"
private const val MORPHE_PACKAGE = "app.morphe.android.tts"

private val logger = Logger.getLogger("PackageNamePatch")

private val packageNameOption = stringOption(
    key = "packageName",
    default = MORPHE_PACKAGE,
    values = mapOf(
        "$MORPHE_PACKAGE (renamed, default)" to MORPHE_PACKAGE,
        "$GOOGLE_PACKAGE (original)" to GOOGLE_PACKAGE,
    ),
    title = "Package name",
    description = "Renamed ($MORPHE_PACKAGE, the default): installs next to Google's own speech app. Original " +
        "($GOOGLE_PACKAGE): replaces it, for apps that only accept Google's name; uninstall Google's first, as the " +
        "signature differs.",
    required = true,
) { it != null && Regex("[a-zA-Z][a-zA-Z0-9_]*(\\.[a-zA-Z][a-zA-Z0-9_]*)+").matches(it.trim()) }

/**
 * Whether [method] uses the package name to find this app itself: it starts a TextToSpeech with it, opens one of the
 * app's own components, or reads the app's entry in Android's saved voice languages. Everywhere else the name is a
 * label for Google (logs, settings groups) or a setting other apps pass in ("com.google.android.tts:Mode"), and stays.
 */
private fun looksForItself(method: Method) = method.implementation?.instructions?.any { instruction ->
    val called = instruction.getReference<MethodReference>()
    called?.name == "<init>" &&
        called.definingClass in setOf("Landroid/speech/tts/TextToSpeech;", "Landroid/content/ComponentName;") ||
        instruction.getReference<StringReference>()?.string == "tts_default_locale"
} == true

@Suppress("unused")
val packageNamePatch = patch(
    name = "Package name",
    description = "Gives the app its own package name, $MORPHE_PACKAGE, so it installs next to Google's speech app. " +
        "Apps with a voice app setting list it there.",
) {
    compatibleWith(COMPATIBILITY_TTS)
    packageNameOption()

    execute {
        val target = packageNameOption.value!!.trim()
        if (target == GOOGLE_PACKAGE) return@execute

        resourceXml("AndroidManifest.xml").use { manifest ->
            val root = manifest.root
            if (root.attribute("package") != GOOGLE_PACKAGE) throw PatchException("This is not $GOOGLE_PACKAGE")
            root.setAttribute("package", target)
            fun renamed(value: String) =
                if (value.startsWith("$GOOGLE_PACKAGE.")) target + value.removePrefix(GOOGLE_PACKAGE) else value
            // Two installed apps can't share a provider or a permission of their own.
            for (provider in manifest.elements("application").first().children("provider")) {
                val names = provider.attribute("android:authorities") ?: continue
                provider.setAttribute("android:authorities", names.split(';').joinToString(";") { name ->
                    renamed(name).also {
                        if (it == name) throw PatchException("Provider $name does not carry the package name")
                    }
                })
            }
            for (tag in listOf("permission", "uses-permission")) for (permission in root.children(tag)) {
                permission.attribute("android:name")?.let { permission.setAttribute("android:name", renamed(it)) }
            }
        }

        val changed = sortedSetOf<String>()
        replaceStrings(
            listOf(string(GOOGLE_PACKAGE), string("$GOOGLE_PACKAGE/", StringComparisonType.STARTS_WITH)),
        ) { method, _, value ->
            when {
                value.startsWith("$GOOGLE_PACKAGE/") || value == GOOGLE_PACKAGE && looksForItself(method) -> {
                    changed += "${method.definingClass}->${method.name}"
                    target + value.removePrefix(GOOGLE_PACKAGE)
                }
                else -> value
            }
        }
        if (changed.size < 5) throw PatchException("Expected 5 or more places that look for the app, found $changed")
        logger.info("Package name $target; code changed in $changed")
    }
}
