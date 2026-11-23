package me.mioclient;

import java.awt.Color;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class MioType1030 {
   private static final float m$$vWY3oEoYcY1KlV69PwSF0X96o6ogB8in1rTwdjPDXN2pRdxcL98kHmuBRG3SZK6I3DXHapchLhY5GH2bJHjbj1BkwBIl0i1UD = 0.2F;
   public static final Color m$$hBY5XLfxxaVcHnycj1FUiCgrkVS0U8w6ZfZKd5zveliTdnqwbLtYczc4NhG46FGO9HqyUdNKyhzdGplV0W8odsQSIUB1PE6ci = new Color(0, 0, 0, 0);
   private static int protectionSeed;

   private MioType1030() {
   }

   public static Color m$$4XZ2ozYHCTKJWLcJeAkzdlAzcgCwmxEyPKFbrAfCQQ1oHrlHtgV7AYqW8rkR4Npxh62J1gPVs5m0Cj5vVxgOw510vF9iRqU1v() {
      return (Color)UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc
         .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
         .getValue();
   }

   public static Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, float var1, float var2, int var3
   ) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu, var0, var1, var2, var3
      );
   }

   public static Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, int var1, float var2, float var3, int var4
   ) {
      double var5 = Math.ceil((System.currentTimeMillis() + var1) / 20.0);
      var5 %= var0;
      Color var7 = Color.getHSBColor((float)(var5 / var0), var2, var3);
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var4);
   }

   public static Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Color var0, Color var1, double var2, double var4
   ) {
      double var6 = (System.currentTimeMillis() + var4) % var2 / var2;
      return var6 > MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
         ? m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            var0,
            (float)((var6 - MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) * 2.0)
         )
         : m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, (float)(var6 * 2.0));
   }

   public static Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Color var0, Color var1, float var2) {
      try {
         return new Color(
            (int)(var0.getRed() * var2 + var1.getRed() * (1.0F - var2)),
            (int)(var0.getGreen() * var2 + var1.getGreen() * (1.0F - var2)),
            (int)(var0.getBlue() * var2 + var1.getBlue() * (1.0F - var2)),
            (int)(var0.getAlpha() * var2 + var1.getAlpha() * (1.0F - var2))
         );
      } catch (IllegalArgumentException var4) {
         var4.printStackTrace();
         return Color.white;
      }
   }

   public static Color m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Color var0, int var1) {
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), MathHelper.clamp(var1, 0, 255));
   }

   public static Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Color var0, float var1) {
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var0, Math.round(var1 * 255.0F));
   }

   public static int m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Color var0, int var1) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0.getRed(), var0.getGreen(), var0.getBlue(), var1
      );
   }

   public static int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Color var0, float var1) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0.getRed(), var0.getGreen(), var0.getBlue(), (int)Math.min(var1 * 255.0F, 255.0F)
      );
   }

   public static Color m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Color var0, float var1) {
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var0, (int)(var0.getAlpha() * var1));
   }

   public static Color m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(float var0) {
      return new Color(Math.min((1.0F - var0) * 2.0F, 1.0F), Math.min(var0 * 2.0F, 1.0F), 0.0F);
   }

   public static Color m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Color var0) {
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var0, 0);
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, int var1, int var2, int var3
   ) {
      return (var3 & 0xFF) << 24 | (var0 & 0xFF) << 16 | (var1 & 0xFF) << 8 | var2 & 0xFF;
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      float var0, float var1, float var2, float var3
   ) {
      return ((int)(var3 * 255.0F) & 0xFF) << 24 | ((int)(var0 * 255.0F) & 0xFF) << 16 | ((int)(var1 * 255.0F) & 0xFF) << 8 | (int)(var2 * 255.0F) & 0xFF;
   }

   public static Color m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(int var0) {
      float var1 = var0 >> 24 & 0xFF;
      float var2 = var0 >> 16 & 0xFF;
      float var3 = var0 >> 8 & 0xFF;
      float var4 = var0 & 0xFF;
      return new Color(var2, var3, var4, var1);
   }

   public static Color m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Color var0, float var1) {
      return new Color(
         Math.max((int)(var0.getRed() * var1), 0), Math.max((int)(var0.getGreen() * var1), 0), Math.max((int)(var0.getBlue() * var1), 0), var0.getAlpha()
      );
   }

   public static Color m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Color var0, float var1) {
      int var2 = var0.getRed();
      int var3 = var0.getGreen();
      int var4 = var0.getBlue();
      int var5 = var0.getAlpha();
      int var6 = (int)(1.0 / (1.0 - var1));
      if (var2 == 0 && var3 == 0 && var4 == 0) {
         return new Color(var6, var6, var6, var5);
      }

      if (var2 > 0 && var2 < var6) {
         var2 = var6;
      }

      if (var3 > 0 && var3 < var6) {
         var3 = var6;
      }

      if (var4 > 0 && var4 < var6) {
         var4 = var6;
      }

      return new Color(Math.min((int)(var2 / var1), 255), Math.min((int)(var3 / var1), 255), Math.min((int)(var4 / var1), 255), var5);
   }

   public static String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Color var0, boolean var1) {
      return !var1
         ? "rgb(%d, %d, %d)".formatted(var0.getRed(), var0.getGreen(), var0.getBlue())
         : "rgba(%d, %d, %d, %d)".formatted(var0.getRed(), var0.getGreen(), var0.getBlue(), var0.getAlpha());
   }

   public static String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Color var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var0.getAlpha()));
      var2.append(m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var0.getRed()));
      var2.append(m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var0.getGreen()));
      var2.append(m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var0.getBlue()));
      return (var1 ? "#" : "") + var2;
   }

   private static String m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(int var0) {
      return (var0 < 16 ? "0" : "") + Integer.toHexString(var0);
   }

   public static Color m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(String var0) {
      if (var0.startsWith("#")) {
         var0 = var0.substring(1);
      }

      int var1 = var0.length();
      if (var1 == 3) {
         char[] var2 = var0.toCharArray();
         var0 = "" + var2[0] + var2[0] + var2[1] + var2[1] + var2[2] + var2[2];
         var1 = 6;
      }

      if (var1 != 6 && var1 != 8) {
         throw new IllegalArgumentException();
      }

      boolean var5 = var1 == 8;
      int[] var3 = new int[var5 ? 4 : 3];

      for (int var4 = 0; var4 < (var5 ? 4 : 3); var4++) {
         var3[var4] = Integer.parseInt(var0.substring(var4 * 2, (var4 + 1) * 2), 16);
      }

      int var6 = var5 ? 1 : 0;
      return new Color(var3[var6], var3[1 + var6], var3[2 + var6], var5 ? var3[0] : 255);
   }

   public static Vec3d m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Color var0) {
      return new Vec3d(var0.getRed() / 255.0F, var0.getGreen() / 255.0F, var0.getBlue() / 255.0F);
   }

   public static int m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(int var0) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0, MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()
      );
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var0, int[] var1) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1[0], var1[1], var1[2], var1[3]);
   }

   public static int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      int var0, int var1, int var2, int var3
   ) {
      int var4 = var0 >>> 24 & 0xFF;
      int var5 = (var0 >>> 16 & 0xFF) * var1 >> 8;
      int var6 = (var0 >>> 8 & 0xFF) * var2 >> 8;
      int var7 = (var0 & 0xFF) * var3 >> 8;
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, int var1, int var2, int var3, int var4
   ) {
      int var5 = (var0 >>> 24 & 0xFF) * var4 >> 8;
      int var6 = (var0 >>> 16 & 0xFF) * var1 >> 8;
      int var7 = (var0 >>> 8 & 0xFF) * var2 >> 8;
      int var8 = (var0 & 0xFF) * var3 >> 8;
      return var5 << 24 | var6 << 16 | var7 << 8 | var8;
   }

   public static Color m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(int var0) {
      float var1 = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, 30.0F, 150.0F);
      return var1 <= 0.5F ? new Color(var1 * 2.0F, 1.0F, 0.0F) : new Color(0.8F, 1.0F - (var1 - 0.5F) * 2.0F, 0.0F);
   }

   public static int m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(double var0) {
      float var2 = (float)MathHelper.clamp(var0 - 0.2F, 0.0, 1.0);
      float var3 = 1.0F;
      if (var0 <= 0.2F) {
         var3 = (float)MathHelper.clamp(var0 / 0.2F, 0.5, 1.0);
      }

      float var4 = MathHelper.clamp(2.0F * (1.0F - var2), 0.3F, 1.0F) * var3;
      float var5 = Math.min(2.0F * var2, 1.0F) * var3;
      float var6 = 0.3F * var3;
      return ColorHelper.fromFloats(1.0F, var4, var5, var6);
   }
}
