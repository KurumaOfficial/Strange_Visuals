package kotakbaz.rain.integration;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.integration.discord.DiscordIpcClient;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;

public final class DiscordPresence {
    private static final String APP_ID = "1523103626338500718";
    private static final String IMAGE =
            "https://r2.e-z.host/7d033548-c904-4c5c-b3b6-413d65aadf76/q5rn5pfs1dx3n6qwf6.gif";
    private static final long START_TIME = System.currentTimeMillis() / 1000L;
    private static volatile DiscordIpcClient client;
    private static boolean tickRegistered;
    private static long nextUpdate;

    private DiscordPresence() {}

    public static synchronized void startup() {
        if (client != null) return;
        client = new DiscordIpcClient(APP_ID);
        if (!tickRegistered) {
            tickRegistered = true;
            ClientTickEvents.END_CLIENT_TICK.register(
                    ignored -> {
                        if (client != null && System.currentTimeMillis() >= nextUpdate) {
                            nextUpdate = System.currentTimeMillis() + 750;
                            refreshPresence();
                        }
                    });
        }
        refreshPresence();
    }

    public static synchronized void shutdown() {
        if (client == null) return;
        client.close();
        client = null;
    }

    public static void refreshPresence() {
        DiscordIpcClient connection = client;
        if (connection == null) return;
        JsonObject activity = new JsonObject();
        activity.addProperty("details", String.valueOf(ProfileBridge.getUid()));
        activity.addProperty("state", status());
        JsonObject timestamps = new JsonObject();
        timestamps.addProperty("start", START_TIME);
        activity.add("timestamps", timestamps);
        JsonObject assets = new JsonObject();
        assets.addProperty("large_image", IMAGE);
        assets.addProperty("large_text", clean(ProfileBridge.getUsername()));
        activity.add("assets", assets);
        JsonArray buttons = new JsonArray();
        buttons.add(button("Купить", "https://rainvisuals.pro"));
        buttons.add(button("Телеграм", "https://t.me/rainvisuals"));
        activity.add("buttons", buttons);
        connection.updateActivity(activity);
    }

    private static JsonObject button(String label, String url) {
        JsonObject button = new JsonObject();
        button.addProperty("label", label);
        button.addProperty("url", url);
        return button;
    }

    private static String status() {
        ServerInfo server = MinecraftClient.getInstance().getCurrentServerEntry();
        if (server == null) return "В главном меню";
        if (ProfileBridge.debugMode) return "Сервер: Секрет";
        if (server.isRealm()) return "Minecraft Realms";
        if (server.isLocal()) return "локальная сеть";
        String address = clean(server.address);
        return address.isEmpty() ? "В главном меню" : address;
    }

    private static String clean(String value) {
        String cleaned = value == null ? "" : value.replaceAll("\\p{Cntrl}", "").strip();
        return cleaned.substring(0, Math.min(cleaned.length(), 96));
    }
}
