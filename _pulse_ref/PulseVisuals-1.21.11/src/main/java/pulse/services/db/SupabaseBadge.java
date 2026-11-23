package pulse.services.db;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.text.Style;

@Environment(EnvType.CLIENT)
public final class SupabaseBadge {
   private static final String URL_BASE = "https://yrkcuplxkbvkvophkjfw.supabase.co";
   private static final String KEY = "sb_publishable_pa0Hu4CRgMzh4izs27SwPA_Eoy9sSbL";
   private static final String TABLE = "pulse_users";
   private static final long TTL = 300000L;
   private static final int MAX = 512;
   private static final Map<String, Long> cache = new LinkedHashMap<>();
   private static final ExecutorService pool = Executors.newSingleThreadExecutor(r -> {
      Thread t = new Thread(r, "PulseBadge-DB");
      t.setDaemon(true);
      return t;
   });

   private SupabaseBadge() {
   }

   public static void registerSelf() {
      String nick = null;
      if (MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().player.getGameProfile() != null) {
         nick = MinecraftClient.getInstance().player.getGameProfile().name();
      }

      pulse.services.accounts.UserInfo user = pulse.Pulse.n();
      if ((nick == null || nick.isEmpty()) && user != null && user.g() != null) {
         nick = user.g();
      }

      if (nick == null || nick.isEmpty()) {
         return;
      }

      final String who = nick;
      pool.execute(() -> {
         try {
            HttpURLConnection connection = (HttpURLConnection)new URL(URL_BASE + "/rest/v1/" + TABLE + "?on_conflict=nick").openConnection();
            connection.setRequestMethod("POST");
            connection.setConnectTimeout(4000);
            connection.setReadTimeout(4000);
            connection.setRequestProperty("apikey", KEY);
            connection.setRequestProperty("Authorization", "Bearer " + KEY);
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Prefer", "resolution=ignore-duplicates");
            connection.setDoOutput(true);
            connection.getOutputStream().write(("{\"nick\":\"" + who + "\"}").getBytes(StandardCharsets.UTF_8));
            connection.getResponseCode();
            connection.disconnect();
         } catch (Exception ignored) {
         }
      });
   }

   public static boolean isMember(String nick) {
      if (nick == null || nick.isEmpty()) {
         return false;
      }

      String key = nick.toLowerCase();
      long now = System.currentTimeMillis();
      synchronized (cache) {
         Long expiry = cache.get(key);
         if (expiry != null) {
            if (expiry > now) {
               return true;
            }

            cache.remove(key);
         }

         if (cache.size() >= MAX) {
            cache.remove(cache.keySet().iterator().next());
         }

         cache.put(key, -1L);
      }

      pool.execute(() -> check(nick));
      return false;
   }

   private static void check(String nick) {
      boolean member = false;
      try {
         String query = URL_BASE + "/rest/v1/" + TABLE + "?nick=eq." + URLEncoder.encode(nick, StandardCharsets.UTF_8) + "&select=nick&limit=1";
         HttpURLConnection connection = (HttpURLConnection)new URL(query).openConnection();
         connection.setRequestMethod("GET");
         connection.setConnectTimeout(4000);
         connection.setReadTimeout(4000);
         connection.setRequestProperty("apikey", KEY);
         connection.setRequestProperty("Authorization", "Bearer " + KEY);
         int code = connection.getResponseCode();
         if (code == 200) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
               String body = reader.readLine();
               member = body != null && new org.json.JSONArray(body).length() > 0;
            }
         }
         connection.disconnect();
      } catch (Exception ignored) {
      }

      synchronized (cache) {
         cache.put(nick.toLowerCase(), member ? System.currentTimeMillis() + TTL : 0L);
      }
   }

   public static Text decorate(Text text) {
      if (text == null || MinecraftClient.getInstance().player == null) {
         return text;
      }

      String plain = text.getString();
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player.networkHandler == null) {
         return text;
      }

      if (client.player.getGameProfile() != null && client.player.getGameProfile().name() != null) {
         String self = client.player.getGameProfile().name();
         if (plain.contains(self) && isMember(self)) {
            return badge(text);
         }
      }

      for (var entry : client.player.networkHandler.getListedPlayerListEntries()) {
         if (entry.getProfile() == null || entry.getProfile().name() == null) {
            continue;
         }

         String name = entry.getProfile().name();
         if (plain.contains(name) && isMember(name)) {
            return badge(text);
         }
      }

      return text;
   }

   private static MutableText badge(Text text) {
      return text instanceof MutableText mutable ? mutable : Text.literal(text.getString());
   }
}
