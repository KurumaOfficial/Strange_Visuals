package me.mioclient;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1924;
import net.minecraft.block.AirBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;

public class NoFallModule extends Module {
   private MioType0042 m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
   private MioType0042 m$$5mApMerW1il4YxZVnzJON4WkzbM0L03jEHxi7X9TavEJzk9UDEBi8DHJCUBT2g97nYoZPeQiE8bPjXV9tDzivLiQjvlFX15hT;
   private double m$$LoSw4A9iMx26BsS40K8aQTGdRrL72rhkxIECRLThvgZLNarAVcGZBRUwFPyI9NFnILb3IIdZrNPDmns3omRrQWMYYUVx5eMUc;
   private boolean m$$AfWFXUpJIeGBDnag9OxTaT0RLyP9OiwYw8hTWoDMfXl5zkMIQAWEUh998Q5pUDvI9nqK8qzByJveTuXQ2sT6skMIyqEHEPSnF;

   public NoFallModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      NoFallModule var5 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var5);

      for (NoFallModule.MioEnum1604 var4 : NoFallModule.MioEnum1604.values()) {
         NoFallModule var7 = this;
         NoFallModule.MioEnum1604 var6 = var4;
         var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      }
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
      NoFallModule.MioEnum1604 var2 = (NoFallModule.MioEnum1604)var1.getValue();
      return var2.getName();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0042 var2 = this.m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
      NoFallModule.MioEnum1604 var3 = (NoFallModule.MioEnum1604)var2.getValue();
      var3.m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType0042 var2 = this.m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
      NoFallModule.MioEnum1604 var10000 = (NoFallModule.MioEnum1604)var2.getValue();
      MioType1552.MioType1555 var4 = var1;
      NoFallModule.MioEnum1604 var3 = var10000;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      MioType0042 var2 = this.m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
      NoFallModule.MioEnum1604 var3 = (NoFallModule.MioEnum1604)var2.getValue();
      var3.m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
         int var4 = 467734315;
         NoFallModule var3 = this;
         var3.m$$8c98cRQcAl2Ar8ueIjevyDADFl8DqGjGMwEHuXGDzE44hAWm8pQaaBeuSq7zISL7VpCnBLOtamCffAm4MUfJg9zfIsxcmdUc7(var4);
      }

      MioType0042 var5 = this.m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
      NoFallModule.MioEnum1604 var10000 = (NoFallModule.MioEnum1604)var5.getValue();
      MioType0515 var7 = var1;
      NoFallModule.MioEnum1604 var6 = var10000;
      var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7);
      int var9 = 104699321;
      MioType1463 var8 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      this.m$$LoSw4A9iMx26BsS40K8aQTGdRrL72rhkxIECRLThvgZLNarAVcGZBRUwFPyI9NFnILb3IIdZrNPDmns3omRrQWMYYUVx5eMUc = var8.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(
         var9
      );
   }

   private void m$$8c98cRQcAl2Ar8ueIjevyDADFl8DqGjGMwEHuXGDzE44hAWm8pQaaBeuSq7zISL7VpCnBLOtamCffAm4MUfJg9zfIsxcmdUc7(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var5).getEntityPos();
      double var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
      double var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
      double var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
      Vec3d var6 = var10000;
      var10000 = var6.subtract(var7, var9, var11);
      long var13 = 4607632778870128640L;
      double var16 = 1.1F;
      Vec3d var15 = var10000;
      Vec3d var2 = var15.multiply(var16);
      ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10002 = ((Entity)var18).getEntityPos();
      ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10003 = ((Entity)var19).getEntityPos();
      Vec3d var21 = var2;
      Vec3d var20 = var10003;
      MioType0462.MioType0463 var22 = new MioType0462.MioType0463(var10002, var20.add(var21));
      MioType0462 var3 = var22.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
      MioType0462 var23 = var3;
      BlockHitResult var4 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23);
      BlockHitResult var24 = var4;
      if (var24.getType() == Type.MISS) {
         this.m$$AfWFXUpJIeGBDnag9OxTaT0RLyP9OiwYw8hTWoDMfXl5zkMIQAWEUh998Q5pUDvI9nqK8qzByJveTuXQ2sT6skMIyqEHEPSnF = false;
      } else {
         BlockHitResult var25 = var4;
         this.m$$AfWFXUpJIeGBDnag9OxTaT0RLyP9OiwYw8hTWoDMfXl5zkMIQAWEUh998Q5pUDvI9nqK8qzByJveTuXQ2sT6skMIyqEHEPSnF = var25.getSide() == Direction.UP;
      }
   }

   private HashSet m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Box var1, int var2) {
      double var7 = var1.maxZ;
      double var5 = var1.minY;
      double var3 = var1.maxX;
      BlockPos var10002 = BlockPos.ofFloored(var3, var5, var7);
      double var13 = var1.minZ;
      double var11 = var1.minY;
      double var9 = var1.maxX;
      BlockPos var10003 = BlockPos.ofFloored(var9, var11, var13);
      double var19 = var1.maxZ;
      double var17 = var1.minY;
      double var15 = var1.minX;
      BlockPos var10004 = BlockPos.ofFloored(var15, var17, var19);
      double var25 = var1.minZ;
      double var23 = var1.minY;
      double var21 = var1.minX;
      BlockPos var30 = BlockPos.ofFloored(var21, var23, var25);
      BlockPos var29 = var10004;
      BlockPos var28 = var10003;
      BlockPos var27 = var10002;
      return new HashSet<>(List.of(var27, var28, var29, var30));
   }

   private boolean m$$fgPDkVwkhvf3Q37LCcjYoMteMU2HXRlAsC5eKHXuqCRHgXz3ucZWbNB5s66bOp6eS5ULdLSStyZ3OH1W2P5depMiWfTiOQjAF(int var1) {
      int var2 = 2103672663;
      if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var2)) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var3).isGliding()) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoFall";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents falling damage.";
   }

   public enum MioEnum1604 implements MioContract1193 {
      PACKET("Packet") {
         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
            MioType1552.MioType1555 var4 = var1;
            if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2
               )
             {
               int var5 = -414119848;
               if (MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var5) > 2.1) {
                  int var6 = -2002170807;
                  if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var6)) {
                     ((MioContract1924)var2).setOnGround(true);
                  }
               }
            }
         }

         @Override
         public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
            ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((LivingEntity)var2).isGliding()) {
               MioType0515 var4 = var1;
               NoFallModule.MioEnum1604 var3 = NoFallModule.MioEnum1604.GRIM;
               var3.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var4);
            }
         }

         private static CrashException b(CrashException var0) {
            return var0;
         }
      },
      ANTI("Anti") {
         private static final long c = 3638437761495664728L;

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
            MioType1552.MioType1555 var2 = var1;
            if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket) {
               int var3 = (int)c;
               if (MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var3) > 3.0F) {
                  var var4 = this;
                  if (var4.m$$5oRRbPs0KQ9mxmjgXg41WHyRimRq8aJ6xwOSiaEOTW8PFAtShAVMLXmIIbq5KqWA2XUmT055VdmoP7wDJYpGdzWiFnn7ASNBz()) {
                     ClientWorld var10000 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                        .world;
                     ClientPlayerEntity var5 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                        .player;
                     Box var10001 = ((Entity)var5).getBoundingBox();
                     ClientPlayerEntity var6 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                        .player;
                     double var10003 = ((Entity)var6).getVelocity().y * 1.1;
                     double var12 = 0.0;
                     double var10 = var10003;
                     double var8 = 0.0;
                     Box var7 = var10001;
                     Box var15 = var7.stretch(var8, var10, var12);
                     ClientWorld var14 = var10000;
                     if (!((CollisionView)var14).isSpaceEmpty(var15)) {
                        ClientPlayerEntity var16;
                        ClientPlayerEntity var26 = var16 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        double var27 = ((Entity)var16).getX();
                        ClientPlayerEntity var17 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        double var10002 = ((Entity)var17).getY() + 2.0;
                        ClientPlayerEntity var18 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        double var24 = ((Entity)var18).getZ();
                        double var22 = var10002;
                        double var20 = var27;
                        ClientPlayerEntity var19 = var26;
                        ((Entity)var19).setPos(var20, var22, var24);
                     }
                  }
               }
            }
         }

         private static CrashException b(CrashException var0) {
            return var0;
         }
      },
      TELEPORT("Teleport") {
         private boolean m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT;

         @Override
         public void m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1() {
            int var1 = -414119848;
            if (MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var1) > 3.0F) {
               this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = true;
            }
         }

         @Override
         public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
            if (this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT) {
               MioType0515 var2 = var1;
               if (var2.m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf()) {
                  MioType0515 var3 = var1;
                  if (var3.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
                     var var4 = this;
                     if (var4.m$$5oRRbPs0KQ9mxmjgXg41WHyRimRq8aJ6xwOSiaEOTW8PFAtShAVMLXmIIbq5KqWA2XUmT055VdmoP7wDJYpGdzWiFnn7ASNBz()) {
                        double var6 = 0.0;
                        MioType0515 var5 = var1;
                        var5.setX(var6);
                        short var10000 = 16320;
                        double var9 = 0.0;
                        MioType0515 var8 = var1;
                        var8.setY(var9);
                        long var10001 = 8316552491744643365L;
                        double var12 = 0.0;
                        MioType0515 var11 = var1;
                        var11.setZ(var12);
                        boolean var15 = false;
                        MioType0515 var14 = var1;
                        var14.setOnGround(var15);
                        int var16 = 839718121;
                        MioEnum1200 var17 = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(
                           var16
                        );
                        if (var17.m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW()) {
                           double var19 = 64.0;
                           MioType0515 var18 = var1;
                           var18.setY(var19);
                        }

                        this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = false;
                     }
                  }
               }
            }
         }

         private static CrashException b(CrashException var0) {
            return var0;
         }
      },
      MLG("MLG") {
         private boolean m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh;

         @Override
         public void m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1() {
            if (this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh) {
               this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
            } else {
               boolean var9 = true;
               Item var8 = Items.WATER_BUCKET;
               MioType1253.MioType1254 var1 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var8, var9
               );
               ClientPlayerEntity var10 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var11 = ((PlayerEntity)var10).getInventory();
               int var2 = var11.getSelectedSlot();
               int var12 = -414119848;
               if (!(MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var12) <= 3.0F)) {
                  MioType1253.MioType1254 var13 = var1;
                  if (var13.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
                     ClientPlayerEntity var14 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                        .player;
                     if (!((LivingEntity)var14).isGliding()) {
                        NoFallModule var10000 = this.m$$jQboByaNs2ya71koHi38EdaRzkuZCZtIcd088C0Z6qcT28R2kzU6DC6f3DZ58c1Rb7JnhQW4ocoToOhUa3BlP6y5hbG401NOU;
                        ClientPlayerEntity var15 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        Box var10001 = ((Entity)var15).getBoundingBox();
                        int var18 = 1678291620;
                        Box var17 = var10001;
                        NoFallModule var16 = var10000;
                        HashSet var3 = var16.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var17, var18);
                        ClientPlayerEntity var19 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        Vec3d var20 = ((Entity)var19).getEntityPos();
                        BlockPos var22 = BlockPos.ofFloored((Position)var20);
                        HashSet var21 = var3;
                        var21.add(var22);
                        int var4 = 0;

                        label35:
                        while (true) {
                           float var50 = var4;
                           MioType0042 var23 = this.m$$jQboByaNs2ya71koHi38EdaRzkuZCZtIcd088C0Z6qcT28R2kzU6DC6f3DZ58c1Rb7JnhQW4ocoToOhUa3BlP6y5hbG401NOU.m$$5mApMerW1il4YxZVnzJON4WkzbM0L03jEHxi7X9TavEJzk9UDEBi8DHJCUBT2g97nYoZPeQiE8bPjXV9tDzivLiQjvlFX15hT;
                           Float var24 = (Float)var23.getValue();
                           if (!(var50 <= var24)) {
                              return;
                           }

                           HashSet var25 = var3;
                           Iterator var5 = var25.iterator();

                           BlockPos var6;
                           BlockState var33;
                           do {
                              Iterator var26 = var5;
                              if (!var26.hasNext()) {
                                 var4++;
                                 continue label35;
                              }

                              Iterator var27 = var5;
                              var6 = (BlockPos)var27.next();
                              ClientWorld var51 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                                 .world;
                              int var30 = var4;
                              Direction var29 = Direction.DOWN;
                              BlockPos var28 = var6;
                              BlockPos var32 = var28.offset(var29, var30);
                              ClientWorld var31 = var51;
                              BlockState var7 = ((World)var31).getBlockState(var32);
                              var33 = var7;
                           } while (((AbstractBlockState)var33).getBlock() instanceof AirBlock);

                           BlockPos var35 = var6;
                           ClientWorld var34 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                              .world;
                           FluidState var52 = ((World)var34).getFluidState(var35);
                           TagKey var37 = FluidTags.WATER;
                           FluidState var36 = var52;
                           if (var36.isIn(var37)) {
                              return;
                           }

                           float var39 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                           ClientPlayerEntity var38 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                              .player;
                           ((Entity)var38).setPitch(var39);
                           MioType1253.MioType1254 var40 = var1;
                           MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var40);
                           ClientPlayerInteractionManager var53 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                              .interactionManager;
                           ClientPlayerEntity var55 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                              .player;
                           MioType1253.MioType1254 var41 = var1;
                           Hand var44 = var41.c();
                           ClientPlayerEntity var43 = var55;
                           ClientPlayerInteractionManager var42 = var53;
                           var42.interactItem((PlayerEntity)var43, var44);
                           ClientPlayerEntity var54 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                              .player;
                           MioType1253.MioType1254 var45 = var1;
                           Hand var47 = var45.c();
                           ClientPlayerEntity var46 = var54;
                           var46.swingHand(var47);
                           MioType1253.MioType1254 var49 = var1;
                           int var48 = var2;
                           MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var48, var49);
                           this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = true;
                           return;
                        }
                     }
                  }
               }
            }
         }

         private static CrashException b(CrashException var0) {
            return var0;
         }
      },
      GRIM("Grim") {
         private static final long c = -6009941810263371246L;

         @Override
         public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
            MioType0515 var3 = var1;
            if (var3.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
               ClientPlayerEntity var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var4).isOnGround()
                  && !(
                     this.m$$jQboByaNs2ya71koHi38EdaRzkuZCZtIcd088C0Z6qcT28R2kzU6DC6f3DZ58c1Rb7JnhQW4ocoToOhUa3BlP6y5hbG401NOU.m$$LoSw4A9iMx26BsS40K8aQTGdRrL72rhkxIECRLThvgZLNarAVcGZBRUwFPyI9NFnILb3IIdZrNPDmns3omRrQWMYYUVx5eMUc
                        < 3.0
                  )) {
                  int var6 = (int)c;
                  MioType1463 var5 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                  Vec3d var2 = var5.m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl(var6);
                  Vec3d var7 = var2;
                  double var10000 = var7.getX();
                  Vec3d var8 = var2;
                  double var10001 = var8.getY() + 1.0E-9;
                  Vec3d var9 = var2;
                  double var10002 = var9.getZ();
                  ClientPlayerEntity var10 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  float var10003 = ((Entity)var10).getYaw();
                  ClientPlayerEntity var11 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  float var10004 = ((Entity)var11).getPitch();
                  boolean var20 = false;
                  float var19 = var10004;
                  float var18 = var10003;
                  double var16 = var10002;
                  double var14 = var10001;
                  double var12 = var10000;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var12, var14, var16, var18, var19, var20
                  );
               }
            }
         }

         private static CrashException b(CrashException var0) {
            return var0;
         }
      },
      GRIM_JUMP("GrimJump") {
         private boolean skip;

         @Override
         public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL() {
            if (this.skip) {
               ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var1).isOnGround()) {
                  int var4 = -2001240675;
                  boolean var3 = true;
                  MioType1739 var2 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var2.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var3, var4);
                  this.skip = false;
                  return;
               }
            }
         }

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
            MioType1552.MioType1555 var4 = var1;
            if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof MioContract1924 var2) {
               int var5 = -414119848;
               if (MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var5) > 3.0F || this.skip) {
                  ClientPlayerEntity var6 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  if (!((LivingEntity)var6).isGliding()) {
                     var2.setOnGround(false);
                     this.skip = true;
                  }
               }
            }
         }

         private static CrashException b(CrashException var0) {
            return var0;
         }
      };

      private final String m$$JX1TziwGOubW0FMIYWeTBPORgTcCZCx5Qu5SewbzXJjxU1c5VIKgyF1vFoYi39fqg6IR2sWNFXvuzVwhQmNadT02ZW9tZGnKU;
      protected NoFallModule m$$jQboByaNs2ya71koHi38EdaRzkuZCZtIcd088C0Z6qcT28R2kzU6DC6f3DZ58c1Rb7JnhQW4ocoToOhUa3BlP6y5hbG401NOU;

      MioEnum1604(String var3) {
         this.m$$JX1TziwGOubW0FMIYWeTBPORgTcCZCx5Qu5SewbzXJjxU1c5VIKgyF1vFoYi39fqg6IR2sWNFXvuzVwhQmNadT02ZW9tZGnKU = var3;
      }

      @Override
      public String getName() {
         return this.m$$JX1TziwGOubW0FMIYWeTBPORgTcCZCx5Qu5SewbzXJjxU1c5VIKgyF1vFoYi39fqg6IR2sWNFXvuzVwhQmNadT02ZW9tZGnKU;
      }

      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      }

      public void m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1() {
      }

      public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL() {
      }

      public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      }

      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(NoFallModule var1) {
         this.m$$jQboByaNs2ya71koHi38EdaRzkuZCZtIcd088C0Z6qcT28R2kzU6DC6f3DZ58c1Rb7JnhQW4ocoToOhUa3BlP6y5hbG401NOU = var1;
      }

      protected boolean m$$5oRRbPs0KQ9mxmjgXg41WHyRimRq8aJ6xwOSiaEOTW8PFAtShAVMLXmIIbq5KqWA2XUmT055VdmoP7wDJYpGdzWiFnn7ASNBz() {
         ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((LivingEntity)var1).isGliding()) {
            return true;
         }

         int var3 = 1860216632;
         MioType1463 var2 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         float var4 = var2.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(var3)[1];
         return Math.abs(var4) <= MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g
            ? true
            : this.m$$jQboByaNs2ya71koHi38EdaRzkuZCZtIcd088C0Z6qcT28R2kzU6DC6f3DZ58c1Rb7JnhQW4ocoToOhUa3BlP6y5hbG401NOU.m$$AfWFXUpJIeGBDnag9OxTaT0RLyP9OiwYw8hTWoDMfXl5zkMIQAWEUh998Q5pUDvI9nqK8qzByJveTuXQ2sT6skMIyqEHEPSnF;
      }

      // $VF: synthetic method
      private static NoFallModule.MioEnum1604[] m$$OEdwAdBzqeShcFIsjSzG03gwuyOdXuua6rFJCcP3W1rfZxvKcU5h6PfisAH8qknAIfbetW5lUKL2C1RYiE6WWySe4LkThPjBw() {
         return new NoFallModule.MioEnum1604[]{PACKET, ANTI, TELEPORT, MLG, GRIM, GRIM_JUMP};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private NoFallModule m$$IodZI73MSk4MgLlfunFwKVokwwwTC5ckX4JX5hu3ucrZ11Kk5kFm1O69Gx9FReLFIablaiqhoJYqgtpiTM8mMtefRMBSK1gXy;

      public VisibilityRule01(NoFallModule var1) {
         this.m$$IodZI73MSk4MgLlfunFwKVokwwwTC5ckX4JX5hu3ucrZ11Kk5kFm1O69Gx9FReLFIablaiqhoJYqgtpiTM8mMtefRMBSK1gXy = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$IodZI73MSk4MgLlfunFwKVokwwwTC5ckX4JX5hu3ucrZ11Kk5kFm1O69Gx9FReLFIablaiqhoJYqgtpiTM8mMtefRMBSK1gXy.m$$TB3hyULhmVdCiWKAqa9F6aD6qptJchb84rRykEDXO3ux4vEql1G94eUWwb2Keb0XoN3wc4OpY8VHHUOl4ZPoUE82aUq5GQRS8;
         return var2.getValue() == NoFallModule.MioEnum1604.MLG;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
