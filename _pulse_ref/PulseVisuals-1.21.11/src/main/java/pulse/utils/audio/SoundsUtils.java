package pulse.utils.audio;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioFormat.Encoding;
import javax.sound.sampled.LineEvent.Type;
import javazoom.spi.mpeg.sampled.convert.MpegFormatConversionProvider;
import javazoom.spi.mpeg.sampled.file.MpegAudioFileReader;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public class SoundsUtils {
   private static final MinecraftClient a = MinecraftClient.getInstance();
   private static final Random b = new Random();
   private static final Set<String> c = ConcurrentHashMap.newKeySet();

   public static void a(String var0, float var1) {
      b("assets/pulse/sounds/" + var0 + ".wav", var1);
   }

   public static void a(float var0) {
      int var1 = b.nextInt(4) + 1;
      b("assets/pulse/sounds/moan" + var1 + ".wav", var0);
   }

   public static void b(String var0, float var1) {
      Thread var2 = new Thread(() -> {
         try {
            InputStream var2x = SoundsUtils.class.getClassLoader().getResourceAsStream(var0);
            if (var2x == null) {
               return;
            }

            BufferedInputStream var3 = new BufferedInputStream(var2x);
            a(AudioSystem.getAudioInputStream(var3), var1);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      });
      var2.setDaemon(true);
      var2.start();
   }

   public static void a(File var0, float var1) {
      if (var0 != null && var0.isFile()) {
         Thread var2 = new Thread(() -> {
            try {
               a(b(var0), var1);
            } catch (UnsupportedAudioFileException var3) {
               if (c.add(var0.getName())) {
                  Pulse.m().warn("[CustomSounds] Не удалось декодировать {}: {}", var0.getName(), a(var0));
               }
            } catch (Throwable var4) {
               var4.printStackTrace();
            }
         });
         var2.setDaemon(true);
         var2.start();
      }
   }

   private static String a(File var0) {
      try {
         String var4;
         try (FileInputStream var1 = new FileInputStream(var0)) {
            byte[] var2 = new byte[12];
            int var3 = var1.read(var2);
            if (var3 >= 8 && var2[4] == 102 && var2[5] == 116 && var2[6] == 121 && var2[7] == 112) {
               return "это M4A/AAC с переименованным расширением — конвертируйте в настоящий mp3 или wav";
            }

            if (var3 < 4 || var2[0] != 79 || var2[1] != 103 || var2[2] != 103 || var2[3] != 83) {
               return "неподдерживаемый формат";
            }

            var4 = "это OGG с переименованным расширением — конвертируйте в mp3 или wav";
         }

         return var4;
      } catch (Exception var7) {
         return "неподдерживаемый формат";
      }
   }

   private static AudioInputStream b(File var0) throws Exception {
      try {
         return AudioSystem.getAudioInputStream(var0);
      } catch (UnsupportedAudioFileException var2) {
         return new MpegAudioFileReader().getAudioInputStream(var0);
      }
   }

   private static void a(AudioInputStream var0, float var1) throws Exception {
      AudioFormat var2 = var0.getFormat();
      if (var2.getEncoding() != Encoding.PCM_SIGNED && var2.getEncoding() != Encoding.PCM_UNSIGNED) {
         AudioFormat var3 = new AudioFormat(
            Encoding.PCM_SIGNED, var2.getSampleRate(), 16, var2.getChannels(), var2.getChannels() * 2, var2.getSampleRate(), false
         );
         if (var2.getEncoding().toString().startsWith("MPEG")) {
            var0 = new MpegFormatConversionProvider().getAudioInputStream(var3, var0);
         } else {
            var0 = AudioSystem.getAudioInputStream(var3, var0);
         }
      }

      Clip var6 = AudioSystem.getClip();
      var6.addLineListener(var1x -> {
         if (var1x.getType() == Type.STOP) {
            var6.close();
         }
      });
      var6.open(var0);
      FloatControl var4 = (FloatControl)var6.getControl(javax.sound.sampled.FloatControl.Type.MASTER_GAIN);
      float var5 = (float)(Math.log(var1) / Math.log(10.0) * 20.0);
      var5 = Math.max(var4.getMinimum(), Math.min(var5, var4.getMaximum()));
      var4.setValue(var5);
      var6.start();
   }
}
