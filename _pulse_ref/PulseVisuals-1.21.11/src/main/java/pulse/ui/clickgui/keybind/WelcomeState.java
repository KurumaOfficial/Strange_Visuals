package pulse.ui.clickgui.keybind;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public final class WelcomeState {
   private static boolean a;
   private static boolean b;
   private static boolean c;

   private WelcomeState() {
   }

   private static Path e() {
      return MinecraftClient.getInstance().runDirectory.toPath().resolve("pulse_cache").resolve("welcome.json");
   }

   private static void f() {
      if (!c) {
         c = true;

         try {
            Path var0 = e();
            if (Files.exists(var0)) {
               String var1 = new String(Files.readAllBytes(var0), StandardCharsets.UTF_8);
               JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
               if (var2.has("keybindClosed")) {
                  a = var2.get("keybindClosed").getAsBoolean();
               }

               if (var2.has("invManagerClosed")) {
                  b = var2.get("invManagerClosed").getAsBoolean();
               }
            }
         } catch (Exception var3) {
            Pulse.m().error("Не удалось прочитать pulse_cache/welcome.json", (Throwable)var3);
         }
      }
   }

   private static void g() {
      try {
         Path var0 = e();
         Files.createDirectories(var0.getParent());
         JsonObject var1 = new JsonObject();
         var1.addProperty("keybindClosed", a);
         var1.addProperty("invManagerClosed", b);
         Files.write(var0, var1.toString().getBytes(StandardCharsets.UTF_8));
      } catch (Exception var2) {
         Pulse.m().error("Не удалось сохранить pulse_cache/welcome.json", (Throwable)var2);
      }
   }

   public static boolean a() {
      f();
      return a;
   }

   public static boolean b() {
      f();
      return b;
   }

   public static void c() {
      f();
      if (!a) {
         a = true;
         g();
      }
   }

   public static void d() {
      f();
      if (!b) {
         b = true;
         g();
      }
   }
}
