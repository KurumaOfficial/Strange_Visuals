package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public record MioType0637(PlayerEntity a, double b) implements MioContract1416 {
   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerEntity var0, double var1) {
      if (var0 != null && var0 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         PlayerEntity var3 = var0;
         if (((LivingEntity)var3).isAlive()) {
            PlayerEntity var5 = var0;
            MioType0973 var4 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var4.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var5)) {
               MioContract1495 var6 = (MioContract1495)var0;
               if (!var6.isServerSideDead()) {
                  PlayerEntity var7 = var0;
                  if (!var7.isSpectator()) {
                     PlayerEntity var8 = var0;
                     if (!var8.getAbilities().creativeMode) {
                        PlayerEntity var10 = var0;
                        ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (!(((Entity)var9).distanceTo((Entity)var10) > var1)) {
                           return false;
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   public PlayerEntity m$$UVy2gA9c7lrQlYNIJL9PbfNIWLCK1M4vsBHL7fMvRrz4KQ3pABcCrNodCFPfUbZk9lvxH4TYta3KgDO23IrwyazmQS16CkgzX(int var1) {
      return this.a;
   }

   public double m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(int var1) {
      return this.b;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
