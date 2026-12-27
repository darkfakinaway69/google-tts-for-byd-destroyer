package app.googletts.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patcher.string
import app.morphe.patcher.util.getReference
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.reference.FieldReference

// Google Text-to-speech on a head unit without Google Play services. Speaking works without them, but every voice
// download stops: before each secure connection the app asks Play services for its TLS library, and gives up with
// "Blocked unpatched use of SSL stack." when there is none. That one step now goes to the extension
// (SecureConnection), which takes the library from Morphe MicroG 8.0 or uses Android's own.

private const val MICROG = "app.morphe.android.gms"
private const val EXTENSION = "Lapp/googletts/extension/SecureConnection;"

/** The app's "get the TLS library from Play services" step. Its parameter holds the app's Context. */
internal object SecureConnectionFingerprint : Fingerprint(
    returnType = "V",
    filters = listOf(
        string("com.google.android.gms.providerinstaller.dynamite"),
        string("Blocked unpatched use of SSL stack."),
    ),
)

@Suppress("unused")
val microGSupportPatch = patch(
    name = "MicroG support",
    description = "Makes voice downloads work without Google Play services, with Morphe MicroG 8.0 or newer " +
        "($MICROG). Without MicroG it uses Android's own secure connection.",
) {
    compatibleWith(COMPATIBILITY_TTS)
    extendWith("extensions/extension.mpe")

    execute {
        SecureConnectionFingerprint.method.apply {
            val holder = parameterTypes.single().toString()
            val context = implementation!!.instructions.firstNotNullOfOrNull { instruction ->
                instruction.takeIf { it.opcode == Opcode.IGET_OBJECT }?.getReference<FieldReference>()
                    ?.takeIf { it.definingClass == holder }
            } ?: throw PatchException("The app's Context was not found in $definingClass->$name")

            addInstructions(
                0,
                """
                    move-object/from16 v0, p1
                    iget-object v0, v0, $holder->${context.name}:${context.type}
                    invoke-static { v0 }, $EXTENSION->prepare(Ljava/lang/Object;)V
                    return-void
                """,
            )
        }

        // Android 11 and newer only show an app the packages it names.
        resourceXml("AndroidManifest.xml").use { manifest ->
            val queries = manifest.elements("queries").firstOrNull() ?: manifest.root.appendChild("queries")
            if (queries.children("package").none { it.attribute("android:name") == MICROG }) {
                queries.appendChild("package") { setAttribute("android:name", MICROG) }
            }
        }
    }
}
