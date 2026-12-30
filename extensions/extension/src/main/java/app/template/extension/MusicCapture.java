package app.template.extension;

import android.app.Application;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Debug only: records what Messenger publishes over MQTT. */
public final class MusicCapture {

    private static final Pattern LABEL = Pattern.compile("label\\\\*\":\\\\*\"(\\d+)");

    private MusicCapture() { }

    public static void publish(String topic, int qos, byte[] payload) {
        try {
            if (topic == null || payload == null) return;
            String text = new String(payload, "UTF-8");
            String lower = text.toLowerCase(java.util.Locale.ROOT);
            StringBuilder line = new StringBuilder();
            line.append(System.currentTimeMillis()).append(' ').append(topic)
                    .append(" bytes=").append(payload.length).append(" labels=");
            Matcher labels = LABEL.matcher(text);
            while (labels.find()) line.append(labels.group(1)).append(',');
            // Full contents only for music-related requests, so other chats stay private.
            if (lower.contains("music") || lower.contains("song")) {
                line.append('\n').append(text);
            }
            line.append('\n');

            Application app = (Application) Class.forName("android.app.ActivityThread")
                    .getMethod("currentApplication").invoke(null);
            File file = new File(new File(android.os.Environment.getExternalStoragePublicDirectory(
                    android.os.Environment.DIRECTORY_DOWNLOADS), "MessengerAvatarEffects"),
                    "music-capture.txt");
            file.getParentFile().mkdirs();
            synchronized (MusicCapture.class) {
                try (OutputStream out = new FileOutputStream(file, true)) {
                    out.write(line.toString().getBytes("UTF-8"));
                }
            }
        } catch (Throwable failure) {
            Log.e("MusicCapture", "capture failed", failure);
        }
    }
}
