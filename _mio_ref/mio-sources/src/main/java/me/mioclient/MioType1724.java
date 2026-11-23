package me.mioclient;

import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity.AnimationStage;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class MioType1724 extends MioType1580 {
   private static AntiCheatModule m$$hqQKvhHG3yypLc2nvA4IVXvZEcyMGKT2K46Hzf7YAJ2Rnj8osRMYZEAtkQu78DRDiFwwJxxbserSYF4RMkJvmAA8sBy5y0uB6;
   private Box m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;

   public MioType1724(SpeedModule var1) {
      super(var1);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      if (this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO != null) {
         int var6 = -1661869041;
         if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var6)) {
            long var8 = 100L;
            MioType0431 var7 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            if (var7.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var8)) {
               int var2 = 0;
               int var10 = -1561918581;
               List var11 = MioType1312.m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg(var10);
               Iterator var3 = var11.iterator();

               while (true) {
                  Iterator var12 = var3;
                  if (!var12.hasNext()) {
                     AntiCheatModule var61 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
                     int var31 = -780296236;
                     AntiCheatModule var30 = var61;
                     float var62;
                     if (var30.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var31)) {
                        int var32 = 1031127695;
                        var62 = 0.06F;
                     } else {
                        int var33 = 1034147594;
                        var62 = 0.08F;
                     }

                     float var56 = var62;
                     ClientWorld var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                     Iterable var35 = var34.getEntities();
                     Iterator var57 = var35.iterator();

                     while (true) {
                        Iterator var36 = var57;
                        if (!var36.hasNext()) {
                           if (var2 == 0) {
                              return;
                           }

                           MioType1362 var42 = var1;
                           Vec3d var43 = var42.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
                           Vec3d var58 = var43.normalize();
                           double var46 = 0.0;
                           Axis var45 = Axis.Y;
                           Vec3d var44 = var58;
                           Vec3d var59 = var44.withAxis(var45, var46);
                           MioType1362 var48 = var1;
                           Vec3d var64 = var48.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
                           double var50 = var56 * var2;
                           Vec3d var49 = var59;
                           Vec3d var53 = var49.multiply(var50);
                           Vec3d var52 = var64;
                           Vec3d var55 = var52.add(var53);
                           MioType1362 var54 = var1;
                           var54.setVelocity(var55);
                           return;
                        }

                        Iterator var37 = var57;
                        Entity var60 = (Entity)var37.next();
                        if (!(var60 instanceof FakeplayerComponent.MioType0483)
                           && var60 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
                           Entity var38 = var60;
                           if (var38.isPushable()) {
                              int var41 = 58160451;
                              Entity var40 = var60;
                              MioType1724 var39 = this;
                              if (var39.m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(var40, var41)) {
                                 if (var60 instanceof BoatEntity) {
                                    var2 += 4;
                                 }

                                 var2++;
                              }
                           }
                        }
                     }
                  }

                  Iterator var13 = var3;
                  BlockEntity var4 = (BlockEntity)var13.next();
                  if (var4 instanceof ShulkerBoxBlockEntity var5) {
                     long var14 = 4602678819172646912L;
                     double var17 = 0.5;
                     Box var16 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
                     Box var10000 = var16.expand(var17);
                     Block var19 = Blocks.SHULKER_BOX;
                     BlockState var21 = var19.getDefaultState();
                     ShulkerBoxBlockEntity var20 = var5;
                     Box var10001 = var20.getBoundingBox(var21);
                     BlockEntity var22 = var4;
                     BlockPos var24 = var22.getPos();
                     Box var23 = var10001;
                     Box var26 = var23.offset(var24);
                     Box var25 = var10000;
                     if (var25.intersects(var26)) {
                        ShulkerBoxBlockEntity var27 = var5;
                        if (var27.getAnimationStage() != AnimationStage.CLOSED) {
                           AntiCheatModule var63 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
                           int var29 = -780296236;
                           AntiCheatModule var28 = var63;
                           var2 += var28.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var29) ? 0 : 4;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0515 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Post) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO = ((Entity)var3).getBoundingBox();
      }
   }

   private boolean m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(Entity var1, int var2) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var4 = (-780230703 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
      AntiCheatModule var3 = var10000;
      if (var3.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var4)) {
         Entity var5 = var1;
         Box var30 = var5.getBoundingBox();
         long var6 = 4600877379429072896L;
         long var8 = 4596373779801702400L;
         long var10 = 4600877379429072896L;
         double var17 = 0.4F;
         double var15 = 0.2F;
         double var13 = 0.4F;
         Box var12 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
         Box var20 = var12.expand(var13, var15, var17);
         Box var19 = var30;
         return var19.intersects(var20);
      } else {
         Entity var21 = var1;
         Box var29 = var21.getBoundingBox();
         long var22 = 4607182418800017408L;
         double var25 = 1.0;
         Box var24 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
         Box var28 = var24.expand(var25);
         Box var27 = var29;
         return var27.intersects(var28);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
