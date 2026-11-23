package pulse.utils.audio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public final class PulseSoundOptions {
   private static final String a = "sound.properties";
   private static final String b = "emoteMusic";
   private static final String c = "phraseVoice";
   private static volatile double d = 1.0;
   private static volatile double e = 1.0;
   private static volatile boolean f;

   private PulseSoundOptions() {
   }

   public static double a() {
      c();
      return d;
   }

   public static double b() {
      c();
      return e;
   }

   public static void a(double var0) {
      d = c(var0);
      d();
   }

   public static void b(double var0) {
      e = c(var0);
      d();
   }

   private static double c(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }

   private static void c() {
      if (!f) {
         synchronized (PulseSoundOptions.class) {
            if (!f) {
               f = true;

               try {
                  Path var1 = e();
                  if (!Files.exists(var1)) {
                     return;
                  }

                  Properties var2 = new Properties();

                  try (BufferedReader var3 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
                     var2.load(var3);
                  }

                  d = c(a(var2.getProperty("emoteMusic"), 1.0));
                  e = c(a(var2.getProperty("phraseVoice"), 1.0));
               } catch (Exception var9) {
                  Pulse.m().warn("[Sound] настройки громкости не прочитались: {}", var9.toString());
               }
            }
         }
      }
   }

   private static double a(String var0, double var1) {
      if (var0 == null) {
         return var1;
      } else {
         try {
            return Double.parseDouble(var0.trim());
         } catch (NumberFormatException var4) {
            return var1;
         }
      }
   }

   private static void d() {
      try {
         Path var0 = e();
         Files.createDirectories(var0.getParent());
         Properties var1 = new Properties();
         var1.setProperty("emoteMusic", String.valueOf(d));
         var1.setProperty("phraseVoice", String.valueOf(e));

         try (BufferedWriter var2 = Files.newBufferedWriter(var0, StandardCharsets.UTF_8)) {
            var1.store(var2, "Громкость звуков Pulse");
         }
      } catch (Exception var7) {
         Pulse.m().warn("[Sound] настройки громкости не сохранились: {}", var7.toString());
      }
   }

   private static Path e() {
      return MinecraftClient.getInstance().runDirectory.toPath().resolve("pulse_cache").resolve("sound.properties");
   }
}
