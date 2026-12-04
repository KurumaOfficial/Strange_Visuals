package dev.kuruma.features.client.presence;

import com.google.gson.JsonObject;

/** The JSON of the messages sent to the application: the handshake and the activity commands. */
public final class PresencePacket {

    /** The application refuses a text shorter than two or longer than 128 characters. */
    static final int MAX_TEXT = 128;
    private static final int MIN_TEXT = 2;

    private PresencePacket() {
    }

    /** The first message of a connection. */
    public static String handshake(String clientId) {
        JsonObject root = new JsonObject();
        root.addProperty("v", 1);
        root.addProperty("client_id", clientId);
        return root.toString();
    }

    /** The command that sets the player's activity to {@code presence}. */
    public static String setActivity(long pid, Presence presence, String nonce) {
        JsonObject activity = new JsonObject();
        activity.addProperty("type", 0);
        putText(activity, "details", presence.details());
        putText(activity, "state", presence.state());
        if (presence.startSeconds() > 0) {
            JsonObject timestamps = new JsonObject();
            timestamps.addProperty("start", presence.startSeconds());
            activity.add("timestamps", timestamps);
        }
        JsonObject assets = new JsonObject();
        putKey(assets, "large_image", presence.largeImage());
        putText(assets, "large_text", presence.largeText());
        putKey(assets, "small_image", presence.smallImage());
        putText(assets, "small_text", presence.smallText());
        if (!assets.isEmpty()) {
            activity.add("assets", assets);
        }
        return command(pid, activity, nonce);
    }

    /** The command that takes the activity away. */
    public static String clearActivity(long pid, String nonce) {
        return command(pid, null, nonce);
    }

    private static String command(long pid, JsonObject activity, String nonce) {
        JsonObject args = new JsonObject();
        args.addProperty("pid", pid);
        if (activity != null) {
            args.add("activity", activity);
        }
        JsonObject root = new JsonObject();
        root.addProperty("cmd", "SET_ACTIVITY");
        root.add("args", args);
        root.addProperty("nonce", nonce);
        return root.toString();
    }

    private static void putText(JsonObject target, String name, String text) {
        String clipped = clip(text);
        if (clipped.codePointCount(0, clipped.length()) >= MIN_TEXT) {
            target.addProperty(name, clipped);
        }
    }

    private static void putKey(JsonObject target, String name, String key) {
        if (!key.isBlank()) {
            target.addProperty(name, key);
        }
    }

    /** The text without surrounding blanks, cut to {@link #MAX_TEXT} code points. */
    static String clip(String text) {
        String stripped = text.strip();
        if (stripped.codePointCount(0, stripped.length()) <= MAX_TEXT) {
            return stripped;
        }
        return stripped.substring(0, stripped.offsetByCodePoints(0, MAX_TEXT));
    }
}
