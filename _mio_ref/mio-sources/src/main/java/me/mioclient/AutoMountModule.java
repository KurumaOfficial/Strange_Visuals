package me.mioclient;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Mount;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.entity.vehicle.VehicleEntity;
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class AutoMountModule extends Module {
   private MioType0042 m$$MAwgb6zvSnZDMfb1MJtrmakBHaAVM2sz7DtF2Bkv08GzZ3bWzP3dsEyG46PJ9ZqLmVH3C7QLqx2sGfMkRBJxayY329bfyIji9;
   private MioType0042 m$$cIZSWUEiQxvXi5qcvsb1BvCf418sZqzr4sTBh1T9NN9JlDGIpLM3euLlU4jkqv3GaghhLHcSa4B7f9laY3lczsLbXt0ZRnjbL;
   private MioType0042 m$$Vlbd3Oo4GYB7YxXaC5YI06lW3ML6LTWrm99TieFzOz2GRGpXtZOfEIsC4PhMKSeNKFZNUTrPZVqQFs6pBYO7XNVVmd34w8oQg;
   private final MioType0557 m$$mpMq1T7y7H39p7DH4ltr3zx6FeGv5Y6xUDWLp34jek1f86nI75y8uflAgGcb7smTQ6vmNQgms5JIZNdTvnlEUy75BP6irhx5s;

   public AutoMountModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoMountModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$mpMq1T7y7H39p7DH4ltr3zx6FeGv5Y6xUDWLp34jek1f86nI75y8uflAgGcb7smTQ6vmNQgms5JIZNdTvnlEUy75BP6irhx5s = new MioType0557();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var5).hasVehicle()) {
         MioType0557 var10000 = this.m$$mpMq1T7y7H39p7DH4ltr3zx6FeGv5Y6xUDWLp34jek1f86nI75y8uflAgGcb7smTQ6vmNQgms5JIZNdTvnlEUy75BP6irhx5s;
         MioType0042 var6 = this.m$$cIZSWUEiQxvXi5qcvsb1BvCf418sZqzr4sTBh1T9NN9JlDGIpLM3euLlU4jkqv3GaghhLHcSa4B7f9laY3lczsLbXt0ZRnjbL;
         Float var7 = (Float)var6.getValue();
         float var10001 = var7;
         int var8 = 1036831949;
         float var10 = 0.1F;
         float var9 = var10001;
         double var42 = Math.max(var9, var10);
         TimeUnit var14 = TimeUnit.SECONDS;
         double var12 = var42;
         MioType0557 var11 = var10000;
         if (var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var14)) {
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var15.isSneaking()) {
               return;
            }

            ClientWorld var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Iterable var17 = var16.getEntities();
            Iterator var2 = var17.iterator();

            while (true) {
               Iterator var18 = var2;
               if (!var18.hasNext()) {
                  break;
               }

               Iterator var19 = var2;
               Entity var3 = (Entity)var19.next();
               Entity var21 = var3;
               ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var40 = ((Entity)var20).distanceTo(var21);
               MioType0042 var22 = this.m$$MAwgb6zvSnZDMfb1MJtrmakBHaAVM2sz7DtF2Bkv08GzZ3bWzP3dsEyG46PJ9ZqLmVH3C7QLqx2sGfMkRBJxayY329bfyIji9;
               Double var23 = (Double)var22.getValue();
               if (!(var40 > var23)) {
                  if (var3 instanceof LivingEntity var4) {
                     LivingEntity var24 = var4;
                     if (var24.isBaby()) {
                        continue;
                     }
                  }

                  if (var3 instanceof MobEntity var39) {
                     MobEntity var25 = var39;
                     if (!var25.hasSaddleEquipped() && !(var3 instanceof AbstractHorseEntity)) {
                        continue;
                     }
                  }

                  if (var3 instanceof Mount || var3 instanceof VehicleEntity || var3 instanceof StriderEntity) {
                     Hand var27 = Hand.MAIN_HAND;
                     Entity var26 = var3;
                     MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27);
                     MioType0042 var28 = this.m$$Vlbd3Oo4GYB7YxXaC5YI06lW3ML6LTWrm99TieFzOz2GRGpXtZOfEIsC4PhMKSeNKFZNUTrPZVqQFs6pBYO7XNVVmd34w8oQg;
                     Boolean var29 = (Boolean)var28.getValue();
                     if (var29) {
                        MioType0626 var41 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                        Entity var30 = var3;
                        Box var31 = var30.getBoundingBox();
                        Vec3d var43 = var31.getCenter();
                        int var33 = 628622988;
                        Vec3d var32 = var43;
                        float[] var44 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                           var32, var33
                        );
                        byte var36 = 5;
                        float[] var35 = var44;
                        MioType0626 var34 = var41;
                        var34.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35, var36);
                     }

                     int var38 = -1036018400;
                     MioType0557 var37 = this.m$$mpMq1T7y7H39p7DH4ltr3zx6FeGv5Y6xUDWLp34jek1f86nI75y8uflAgGcb7smTQ6vmNQgms5JIZNdTvnlEUy75BP6irhx5s;
                     var37.reset(var38);
                     break;
                  }
               }
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var7 = var1;
      if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntityPassengersSetS2CPacket var2
         )
       {
         int var9 = -1955929507;
         MioType0042 var8 = this.m$$cIZSWUEiQxvXi5qcvsb1BvCf418sZqzr4sTBh1T9NN9JlDGIpLM3euLlU4jkqv3GaghhLHcSa4B7f9laY3lczsLbXt0ZRnjbL;
         if (var8.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var9)) {
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var10).getVehicle() != null) {
               EntityPassengersSetS2CPacket var11 = var2;
               int var10000 = var11.getEntityId();
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Entity var13 = ((Entity)var12).getVehicle();
               if (var10000 == var13.getId()) {
                  EntityPassengersSetS2CPacket var14 = var2;

                  for (int var6 : var14.getPassengerIds()) {
                     ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (var6 == ((Entity)var15).getId()) {
                        return;
                     }
                  }

                  MioType0557 var16 = this.m$$mpMq1T7y7H39p7DH4ltr3zx6FeGv5Y6xUDWLp34jek1f86nI75y8uflAgGcb7smTQ6vmNQgms5JIZNdTvnlEUy75BP6irhx5s;
                  var16.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
               }
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoMount";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Mounts rideable entities automatically.";
   }
}
