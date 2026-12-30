package app.template.patches.capture

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.template.patches.shared.Constants.COMPATIBILITY_MESSENGER

object MqttPublishFingerprint : Fingerprint(
    definingClass = "Lcom/facebook/msys/mcd/MqttNetworkSessionPlugin;",
    name = "onPublish",
    returnType = "I",
    parameters = listOf("Ljava/lang/String;", "I", "[B")
)

@Suppress("unused")
val messengerMusicStickerCapturePatch = bytecodePatch(
    name = "Messenger Music Sticker Capture (debug)",
    description = "Logs outgoing music sticker requests to a file. Remove after capturing.",
    default = false
) {
    compatibleWith(COMPATIBILITY_MESSENGER)
    extendWith("extensions/extension.mpe")

    execute {
        MqttPublishFingerprint.match(classDefBy("Lcom/facebook/msys/mcd/MqttNetworkSessionPlugin;"))
            .method.addInstructions(
                0,
                "invoke-static/range {p0 .. p2}, Lapp/template/extension/MusicCapture;->publish(Ljava/lang/String;I[B)V"
            )
    }
}
