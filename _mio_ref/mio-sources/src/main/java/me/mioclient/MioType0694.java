package me.mioclient;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import net.minecraft.util.crash.CrashException;

public final class MioType0694 {
   private static final String a = "\u0001\u0001";

   public static Path m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Path var0, String... var1) {
      Path var8 = var0;
      File var9 = var8.toFile();
      if (var9.exists()) {
         return var0;
      }

      for (String var5 : var1) {
         Path var10 = var0;
         String var6 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var10))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(a);
         String[] var12 = new String[0];
         String var11 = var6;
         Path var7 = Path.of(var11, var12);
         Path var13 = var7;
         File var14 = var13.toFile();
         if (var14.exists()) {
            return var7;
         }
      }

      return var0;
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Path var0, String var1) {
      Charset var3 = StandardCharsets.UTF_8;
      String var2 = var1;
      byte[] var5 = var2.getBytes(var3);
      Path var4 = var0;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Path var0, byte[] var1) {
      try {

      Path var5 = var0;
      FileOutputStream var2 = new FileOutputStream(var5.toFile());

      try {
         byte[] var7 = var1;
         FileOutputStream var6 = var2;
         var6.write(var7);
      } catch (Throwable var13) {
         try {
            FileOutputStream var9 = var2;
            var9.close();
         } catch (Throwable var12) {
            var13.addSuppressed(var12);
         }

         throw var13;
      }

      FileOutputStream var8 = var2;
      var8.close();
   
      } catch (Throwable $sourceException29) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException29);
      }
}

   public static byte[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Path var0) {
      try {

      FileInputStream var1 = null;

      byte[] var2;
      try {
         Path var6 = var0;
         var1 = new FileInputStream(var6.toFile());
         FileInputStream var7 = var1;
         var2 = var7.readAllBytes();
      } finally {
         if (var1 != null) {
            try {
               FileInputStream var9 = var1;
               var9.close();
            } catch (Exception var13) {
            }
         }
      }

      return var2;
   
      } catch (Throwable $sourceException30) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException30);
      }
}

   public static String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Path var0) {
      Path var1 = var0;
      return new String(m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1), StandardCharsets.UTF_8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
