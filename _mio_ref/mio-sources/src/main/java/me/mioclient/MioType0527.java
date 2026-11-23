package me.mioclient;

import me.mioclient.mixin.MioContract1992;
import net.minecraft.util.math.Vec3d;

public final class MioType0527 {
   private MioType0527() {
      throw new AssertionError();
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, double var1, double var3, double var5
   ) {
      MioContract1992 var10000 = (MioContract1992)var0;
      double var12 = var5;
      double var10 = var3;
      double var8 = var1;
      MioContract1992 var7 = var10000;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var10, var12);
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioContract1992 var0, double var1, double var3, double var5
   ) {
      var0.setX(var1);
      var0.setY(var3);
      var0.setZ(var5);
   }

   public static float m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Vec3d var0, Vec3d var1, int var2) {
      double var9 = var1.z;
      double var7 = var1.x;
      double var5 = var0.z;
      double var3 = var0.x;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var5, var7, var9);
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, double var6
   ) {
      double var10000 = var0 - var4;
      double var10 = var2 - var6;
      double var8 = var10000;
      return (float)Math.hypot(var8, var10);
   }

   public static float m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Vec3d var0, Vec3d var1, int var2) {
      double var9 = var1.z;
      double var7 = var1.x;
      double var5 = var0.z;
      double var3 = var0.x;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var5, var7, var9);
   }

   public static float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      double var0, double var2, double var4, double var6
   ) {
      double var8 = var4 - var0;
      double var10 = var6 - var2;
      return (float)(var8 * var8 + var10 * var10);
   }

   public static Vec3d m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var0, Vec3d var1, Vec3d var2) {
      Vec3d var4 = var1;
      Vec3d var3 = var2;
      Vec3d var10001 = var3.subtract(var4);
      double var6 = var0;
      Vec3d var5 = var10001;
      Vec3d var9 = var5.multiply(var6);
      Vec3d var8 = var1;
      return var8.add(var9);
   }
}
