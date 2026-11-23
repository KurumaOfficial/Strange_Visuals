package me.mioclient;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public enum MioEnum0636 implements MioContract1193, MioContract1416 {
   OFF("Off"),
   ASHES("Ashes"),
   CUSTOM("Custom");

   private final String m$$PqGjiBwRbgugN8m5GoLNuVOJwJG1Qx6r6g6dqP6ky90jYc9woq3eY6kKHpR0yDBnU6vkd2BrTpXQlvTsViHnv98RXm20gpd3C;

   MioEnum0636(String var3) {
      this.m$$PqGjiBwRbgugN8m5GoLNuVOJwJG1Qx6r6g6dqP6ky90jYc9woq3eY6kKHpR0yDBnU6vkd2BrTpXQlvTsViHnv98RXm20gpd3C = var3;
   }

   @Override
   public String getName() {
      return this.m$$PqGjiBwRbgugN8m5GoLNuVOJwJG1Qx6r6g6dqP6ky90jYc9woq3eY6kKHpR0yDBnU6vkd2BrTpXQlvTsViHnv98RXm20gpd3C;
   }

   public ParticleEffect m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(KillEffectsModule var1) {
      MioEnum0636 var2 = this;

      return (ParticleEffect)(switch (var2.ordinal()) {
         case 1 -> {
            ThreadLocalRandom var3 = ThreadLocalRandom.current();
            yield var3.nextBoolean() ? ParticleTypes.ASH : ParticleTypes.WHITE_ASH;
         }
         case 2 -> {
            KillEffectsModule var5 = var1;
            MioEnum0636 var4 = this;
            yield var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
         }
         default -> null;
      });
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ParticleEffect var1, Vec3d var2) {
      ThreadLocalRandom var3 = ThreadLocalRandom.current();
      int var4 = 0;

      while (true) {
         byte var7 = 35;
         ThreadLocalRandom var6 = var3;
         if (var4 >= var6.nextInt(var7) + 25) {
            return;
         }

         ParticleManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.particleManager;
         Vec3d var8 = var2;
         double var10002 = var8.getX();
         ThreadLocalRandom var9 = var3;
         var10002 += var9.nextGaussian() * 0.2;
         Vec3d var10 = var2;
         double var10003 = var10.getY() + 2.0;
         ThreadLocalRandom var11 = var3;
         var10003 -= var11.nextGaussian() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         Vec3d var12 = var2;
         double var10004 = var12.getZ();
         ThreadLocalRandom var13 = var3;
         var10004 += var13.nextGaussian() * 0.2;
         ThreadLocalRandom var14 = var3;
         double var10006 = -0.1
            - var14.nextGaussian() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         double var27 = 0.0;
         double var25 = var10006;
         double var23 = 0.0;
         double var21 = var10004;
         double var19 = var10003;
         double var17 = var10002;
         ParticleEffect var16 = var1;
         ParticleManager var15 = var10000;
         Particle var5 = var15.addParticle(var16, var17, var19, var21, var23, var25, var27);
         if (var5 != null) {
            var5.maxAge += 15;
         }

         var4++;
      }
   }

   private ParticleEffect m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(KillEffectsModule var1) {
      MioType0042 var3 = var1.m$$5ajrRNQJ64Fh3AZEk8EMTYwyFBifWNApgE2WxeP1m6xrkDN2kpKU3mjHtPujRiD1nLNGYEPqwHPEXw1qnWLnoXv2XCrIzhifH;
      ArrayList var2 = new ArrayList((Collection)var3.getValue());
      Predicate<ParticleType> lambdaLocal5 = var0 -> !(var0 instanceof ParticleEffect);
      ArrayList var4 = var2;
      var4.removeIf(lambdaLocal5);
      ArrayList var6 = var2;
      if (var6.isEmpty()) {
         return null;
      }

      ThreadLocalRandom var10001 = ThreadLocalRandom.current();
      ArrayList var7 = var2;
      int var9 = var7.size();
      ThreadLocalRandom var8 = var10001;
      int var11 = var8.nextInt(var9);
      ArrayList var10 = var2;
      return (ParticleEffect)var10.get(var11);
   }

   // $VF: synthetic method
   private static MioEnum0636[] m$$F8G99wVdDAZM5hfNw8slh1q89OS10OdOa1Kub9lXyukdVPeGfmHeliKr4mjtBplEfjzPg6bKrqaK1ryvIR77fAeDVOXDAYiv7() {
      return new MioEnum0636[]{OFF, ASHES, CUSTOM};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
