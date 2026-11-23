package pulse.ui.menu;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import pulse.Pulse;
import pulse.utils.render.gif.GifTexture;

@Environment(EnvType.CLIENT)
public final class MenuState {
   private static Theme a = Theme.g;
   private static boolean b = false;
   private static boolean c = true;
   private static boolean d = false;

   private MenuState() {
   }

   private static Path f() {
      return MinecraftClient.getInstance().runDirectory.toPath().resolve("pulse_menu.json");
   }

   public static void a() {
      Theme var0 = c();
      GifTexture.a(var0.d()).a();

      for (Theme var4 : Theme.values()) {
         MenuTextures.a(var4);
      }
   }

   public static void b() {
      if (!d) {
         d = true;

         try {
            Path var0 = f();
            if (Files.exists(var0)) {
               String var1 = new String(Files.readAllBytes(var0), StandardCharsets.UTF_8);
               JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
               if (var2.has("theme")) {
                  a = Theme.a(var2.get("theme").getAsString());
               }

               if (var2.has("dailyGiftOpened")) {
                  b = var2.get("dailyGiftOpened").getAsBoolean();
               }

               if (var2.has("useCustomMenu")) {
                  c = var2.get("useCustomMenu").getAsBoolean();
               }
            }
         } catch (Exception var3) {
            Pulse.m().error("Не удалось прочитать pulse_menu.json", (Throwable)var3);
         }
      }
   }

   private static void g() {
      try {
         JsonObject var0 = new JsonObject();
         var0.addProperty("theme", a.a());
         var0.addProperty("dailyGiftOpened", b);
         var0.addProperty("useCustomMenu", c);
         Files.write(f(), var0.toString().getBytes(StandardCharsets.UTF_8));
      } catch (Exception var1) {
         Pulse.m().error("Не удалось сохранить pulse_menu.json", (Throwable)var1);
      }
   }

   public static Theme c() {
      b();
      return a;
   }

   public static void a(Theme var0) {
      b();
      if (var0 != null && var0 != a) {
         a = var0;
         g();
      }
   }

   public static boolean d() {
      b();
      return c;
   }

   public static void a(boolean var0) {
      b();
      if (c != var0) {
         c = var0;
         g();
      }
   }

   public static boolean e() {
      b();
      return b;
   }

   public static void b(boolean var0) {
      b();
      if (b != var0) {
         b = var0;
         g();
      }
   }
}
