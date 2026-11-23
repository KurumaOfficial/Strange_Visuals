package me.mioclient;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.function.BiConsumer;

public final class MioType1671 {
   private final HashMap m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju = new HashMap();

   public MioType1671() {
      HashMap var10000 = this.m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju;
      String var10001 = recoveredText$0();
      String var3 = recoveredText$1();
      String var2 = var10001;
      HashMap var1 = var10000;
      var1.put(var2, var3);
      var10000 = this.m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju;
      var10001 = recoveredText$2();
      String var6 = recoveredText$3();
      String var5 = var10001;
      HashMap var4 = var10000;
      var4.put(var5, var6);
      var10000 = this.m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju;
      var10001 = recoveredText$4();
      String var9 = recoveredText$5();
      String var8 = var10001;
      HashMap var7 = var10000;
      var7.put(var8, var9);
      var10000 = this.m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju;
      var10001 = recoveredText$6();
      String var12 = recoveredText$7();
      String var11 = var10001;
      HashMap var10 = var10000;
      var10.put(var11, var12);
      var10000 = this.m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju;
      var10001 = recoveredText$8();
      String var15 = recoveredText$9();
      String var14 = var10001;
      HashMap var13 = var10000;
      var13.put(var14, var15);
   }

   public void m$$hhoRlXKvoqNBioCVE2R7ZB7B16qm5hn6YcbLL51uqDTJpcslbkgF2COCA9LQwjHCrbdp1IHlbUfIjirniXgvb0szN3y1fQR9Y(int var1) {
      HashMap var10000 = this.m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju;
      BiConsumer<String, String> lambdaLocal3 = this::m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
      HashMap var2 = var10000;
      var2.forEach(lambdaLocal3);
   }

   private void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(String var1, String var2) {
      String var8 = var1;
      Path var7 = MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3;
      Path var3 = var7.resolve(var8);
      Path var9 = var3;
      File var10 = var9.toFile();
      if (!var10.exists()) {
         try {
            Class<MioType0836> var11 = MioType0836.class;
            ClassLoader var10000 = var11.getClassLoader();
            String var13 = var2;
            ClassLoader var12 = var10000;
            InputStream var4 = var12.getResourceAsStream(var13);

            label56: {
               try {
                  if (var4 == null) {
                     break label56;
                  }

                  InputStream var15 = var4;
                  byte[] var17 = var15.readAllBytes();
                  Path var16 = var3;
                  MioType0694.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
               } catch (Throwable var24) {
                  if (var4 != null) {
                     try {
                        InputStream var19 = var4;
                        var19.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var4 != null) {
                  InputStream var18 = var4;
                  var18.close();
               }

               return;
            }

            if (var4 != null) {
               InputStream var14 = var4;
               var14.close();
            }
         } catch (IOException var25) {
            var25.printStackTrace();
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "textures/overlay.png";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "assets/mio/textures/overlay.png";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "textures/skin_protect.png";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "assets/mio/textures/skin_protect.png";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "textures/shine.png";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "assets/mio/textures/shine.png";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "shaders/sky.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "assets/mio/shaders/sky/sky.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "shaders/custom.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "assets/mio/shaders/custom/example.frag";
   }
}
