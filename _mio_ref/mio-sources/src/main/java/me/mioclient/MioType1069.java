package me.mioclient;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import me.mioclient.mixin.MioContract1924;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;

public class MioType1069 extends MioType0207 {
   private static ObstaclePasserModule m$$cmoJUiF3zya33PisGxadlbQKlqEAmRAk9MuxSQ0VPkPrkIoRR5TMQfctKXwSEBcu4zdUwkgc5l8iFJSkIbFG8FsmkY9xbjZ06;
   private final MioType0557 m$$d0t5oFF7GeX6vPYcL2kMtBWdy1voNioqm0WbHnLc2O0J8HUYsi7QBBunrcQsXKS87Sosi3KkpnMua7aN0otEo1y8KCKxiVSlb = new MioType0557();
   private final Queue m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m = new ArrayDeque();
   private int m$$bVBsjwJPI3oaqXqTKJvXiMZvmcup8fNgnpdTkYMcHSvLOQ6kdUmAg8dQQfMjmZnSHLBe8Mp4BUzNFQ2vwFkGPuwgATcVn9gdl;
   private int m$$qAcbOG6LFPp5HobKvd2XsSe9eXfIZQzsvObrEG3crSUNma8JDcEiEPvR9V1idLduFUa0q0v3JXgCgUcS4pspynaNOZ2Se5lgk;
   private boolean m$$E4Dhkdkb2iEKUBep865Efp7SgC5sd5WFDO445iadSXXo5CdSEL72MHcTLElQ8MIY8xULwCplOTelesGf7uZqI9Zw1ATO6MWPf;
   private boolean m$$qwJlUt9LhgJLKotSnKJVknQkHvx0DdhuNQhtZxVwjOdvFsNB1gctNxEArIU6ETAjr42g4NFIlLfHJGYhwnaEgtW5oVeopQXwQ;
   private boolean m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY;
   private float m$$gCNnNVSsre4UWZYGCGVWzXviDLHpV8y2GCKWmx0bzh4s3cRSqYWtcxiyASFf9Fm1b5G4pTN8crsA4sNC0Ibsdi5Wfge9iy0MF;
   private static int protectionSeed = -1564865697;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1069(ElytraFlyModule var1) {
      super(var1);
      int var2 = 1119092736;
      this.m$$gCNnNVSsre4UWZYGCGVWzXviDLHpV8y2GCKWmx0bzh4s3cRSqYWtcxiyASFf9Fm1b5G4pTN8crsA4sNC0Ibsdi5Wfge9iy0MF = 90.0F;
   }

   @Override
   public void onEnable() {
      boolean var10001;
      label13: {
         this.m$$qAcbOG6LFPp5HobKvd2XsSe9eXfIZQzsvObrEG3crSUNma8JDcEiEPvR9V1idLduFUa0q0v3JXgCgUcS4pspynaNOZ2Se5lgk = 0;
         MioType0042 var1 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$wSGEEEiL1wrSC6vDpCfDVvcDpTdQMYhbvJSzyU0ydCszakauVPPqK0V75pAVLStX2U2WJag0bbR9u2zNjEHEt67xsO4dXLQg0;
         Boolean var2 = (Boolean)var1.getValue();
         if (var2) {
            MioType0042 var3 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
            Boolean var4 = (Boolean)var3.getValue();
            if (var4) {
               var10001 = true;
               break label13;
            }
         }

         var10001 = false;
      }

      this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY = var10001;
   }

   @Override
   public void onDisable() {
      boolean var2 = false;
      KeyBinding var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.jumpKey;
      var1.setPressed(var2);
      boolean var4 = false;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ((LivingEntity)var3).setSprinting(var4);
      MioType1069 var5 = this;
      var5.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN();
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      label51: {
         int var4 = 1985410491;
         MioType1069 var3 = this;
         if (var3.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var4)) {
            Queue var5 = this.m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m;
            if (!var5.isEmpty()) {
               break label51;
            }
         }

         if (!this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY) {
            int var8 = -1699238680;
            ElytraFlyModule var7 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
            if (var7.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var8)) {
               return;
            }

            MioType0042 var9 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
            Boolean var10 = (Boolean)var9.getValue();
            if (var10) {
               MioType0042 var11 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$wSGEEEiL1wrSC6vDpCfDVvcDpTdQMYhbvJSzyU0ydCszakauVPPqK0V75pAVLStX2U2WJag0bbR9u2zNjEHEt67xsO4dXLQg0;
               Boolean var12 = (Boolean)var11.getValue();
               if (var12) {
                  ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var10000 = ((Entity)var13).getYaw();
                  int var14 = 1065353216;
                  float var15 = (var10000 + 1.0F)
                     / MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
                  float var2 = Math.round(var15)
                     * MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
                  if (var2 % MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl == 0.0F) {
                     var2 += MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
                  }

                  float var17 = var2;
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((Entity)var16).setYaw(var17);
               }
            }

            ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((LivingEntity)var18).isGliding()) {
               ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((AbstractClientPlayerEntity)var19).getState().distanceMoved = 0.0F;
            }

            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var20)) {
               int var22 = -1080472425;
               ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var21, var22)
                  )
                {
                  MioType0042 var24 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$q6MdNrwYgjoNk8zsVk90267RtJIOVeoocuI4Pu0hHzi1KJb9cg9VovrMAsJzwg3LRs288O1riyPkkXxrGGDja86maTnG7lPzE;
                  Boolean var25 = (Boolean)var24.getValue();
                  if (var25) {
                     int var27 = 1516683886;
                     MioType1069 var26 = this;
                     if (var26.m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD(var27)) {
                        MioType1069 var28 = this;
                        var28.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN();
                     }
                  } else {
                     Queue var29 = this.m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m;
                     if (!var29.isEmpty()) {
                        MioType1069 var30 = this;
                        var30.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN();
                     }
                  }

                  return;
               }
            }

            MioType1069 var23 = this;
            var23.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN();
            return;
         }
      }

      MioType1069 var6 = this;
      var6.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN();
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      MioType0042 var5 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$uda5MRvcqw8Ry2iXqt7BsBQKgxAhxN8kPd586Sv7IIJ6XN1spNJVhCH93io2JbAEkTW2MDmRxxdfFelGoYMUzmtY31qyjAj2N;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         if (this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY) {
            int var8 = -802415927;
            MioType1069 var7 = this;
            Vec3d var66 = var7.m$$i95WfSp9P2fLjgPDJVD8mFQQspiOzbyX1IEQyeo5LhQkWUkzUoYiLHf166XSaJuXujPUDY9OQo9wYiAH0hOOSYmJJUhlL2v2w(var8);
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10001 = ((Entity)var9).getEntityPos();
            int var12 = -701744804;
            Vec3d var11 = var10001;
            Vec3d var10 = var66;
            float var10000 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               var10, var11, var12
            );
            int var13 = 1036831949;
            float var16 = 0.1F;
            float var15 = 0.0F;
            float var14 = var10000;
            float var3 = MathHelper.clamp(var14, var15, var16);
            double var67 = var3;
            long var17 = 4591870180066957722L;
            if (var67 < 0.1) {
               this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY = false;
               double var22 = 0.0;
               double var20 = 0.0;
               MioType1362 var19 = var1;
               var19.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var20, var22);
               ClientPlayerEntity var68 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var70 = var66.x;
               ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var10002 = ((Entity)var24).getY();
               double var30 = var66.z;
               double var28 = var10002;
               double var26 = var70;
               ClientPlayerEntity var25 = var68;
               ((Entity)var25).setPosition(var26, var28, var30);
            } else {
               ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var34 = ((Entity)var32).getEntityPos();
               Vec3d var33 = var66;
               Vec3d var35 = var33.subtract(var34);
               Vec3d var69 = var35.normalize();
               long var36 = 4592590756007337001L;
               double var39 = 0.11;
               Vec3d var38 = var69;
               Vec3d var4 = var38.multiply(var39);
               double var44 = 0.0;
               double var42 = 0.0;
               MioType1362 var41 = var1;
               var41.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var42, var44);
               double var49 = var4.z;
               double var47 = var4.x;
               MioType1362 var46 = var1;
               var46.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var47, var49);
            }
         } else {
            long var52 = 200L;
            MioType0431 var51 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            if (var51.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var52)) {
               int var54 = 1262329694;
               if (!MioType0342.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(var54)) {
                  int var55 = -2002170807;
                  if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var55)) {
                     int var57 = 3826358;
                     MioType0265 var56 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
                     double var2 = var56.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x(var57);
                     ClientPlayerEntity var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (((Entity)var58).isOnGround()) {
                        MioType0042 var59 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$lWkUXpPu6FRumTw1o5g636VLhaK1rDTS1nN4rVdrbu8M7QazX5kru0IFwFSWjM1AiB964g6WMAACiaH3oL8dDi0BdPv5Hf0jy;
                        Integer var60 = (Integer)var59.getValue();
                        if (var2 < var60.intValue()) {
                           long var61 = 4636526185122103296L;
                           if (var2 >= 97.0) {
                              double var64 = 0.0;
                              MioType1362 var63 = var1;
                              var63.setY(var64);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (!(var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DeathMessageS2CPacket)) {
         MioType1552.MioType1554 var3 = var1;
         if (!(
            var3.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket
         )) {
            return;
         }
      }

      MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Runnable var5 = this::m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN;
      MinecraftClient var4 = var10000;
      ((ThreadExecutor)var4).execute(var5);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      int var5 = 1985410491;
      MioType1069 var4 = this;
      if (!var4.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var5)
         && !this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY
         && this.m$$qwJlUt9LhgJLKotSnKJVknQkHvx0DdhuNQhtZxVwjOdvFsNB1gctNxEArIU6ETAjr42g4NFIlLfHJGYhwnaEgtW5oVeopQXwQ) {
         int var7 = -1882467076;
         MioType1069 var6 = this;
         if (var6.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var7)) {
            MioType1552.MioType1555 var8 = var1;
            if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof MioContract1924 var2) {
               MioType0042 var9 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$RqxzHUHNi5pgSryhyhQ83Fz9caUfuUbRO2dYaVYivoyILro7RrSJ7WKv9TPfht6qs2odIWpRiNpINek4L7VNcqBWP0ZQCLRDS;
               Boolean var10 = (Boolean)var9.getValue();
               if (var10) {
                  MioType0042 var11 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
                  Boolean var12 = (Boolean)var11.getValue();
                  if (var12) {
                     int var14 = -1699238680;
                     ElytraFlyModule var13 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
                     if (!var13.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var14)) {
                        int var16 = 1051331376;
                        MioType1069 var15 = this;
                        var2.setPitch(var15.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var16));
                     }
                  }
               }
            }

            MioType0042 var17 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$q6MdNrwYgjoNk8zsVk90267RtJIOVeoocuI4Pu0hHzi1KJb9cg9VovrMAsJzwg3LRs288O1riyPkkXxrGGDja86maTnG7lPzE;
            Boolean var18 = (Boolean)var17.getValue();
            if (var18) {
               int var20 = -1699238680;
               ElytraFlyModule var19 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
               if (!var19.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var20)) {
                  MioType1552.MioType1555 var21 = var1;
                  if (!(
                     var21.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClientCommandC2SPacket
                  )) {
                     MioType1552.MioType1555 var22 = var1;
                     if (!(
                        var22.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommonPongC2SPacket
                     )) {
                        Queue var10000 = this.m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m;
                        MioType1552.MioType1555 var23 = var1;
                        Packet var25 = var23.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
                        Queue var24 = var10000;
                        var24.add(var25);
                        MioType1552.MioType1555 var26 = var1;
                        var26.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                        return;
                     }
                  }

                  return;
               }
            }

            return;
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      if (this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY) {
         MioType0515 var10 = var1;
         if (var10.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
            int var12 = -802415927;
            MioType1069 var11 = this;
            Vec3d var61 = var11.m$$i95WfSp9P2fLjgPDJVD8mFQQspiOzbyX1IEQyeo5LhQkWUkzUoYiLHf166XSaJuXujPUDY9OQo9wYiAH0hOOSYmJJUhlL2v2w(var12);
            int var14 = 628622988;
            Vec3d var13 = var61;
            float[] var3 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var13, var14);
            float[] var16 = var3;
            MioType0515 var15 = var1;
            var15.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var16);
         }
      } else {
         MioType0515 var17 = var1;
         label45:
         if (var17.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
            ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var2 = ((Entity)var18).getX()
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
            ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var4 = ((Entity)var19).getY()
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var6 = ((Entity)var20).getZ()
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
            ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10000 = ((Entity)var21).getEntityPos();
            double var27 = var6;
            double var25 = var4;
            double var23 = var2;
            Vec3d var22 = var10000;
            Vec3d var8 = var22.add(var23, var25, var27);
            ClientWorld var62 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            long var29 = 4591870180066957722L;
            long var31 = 4591870180066957722L;
            long var33 = 4591870180066957722L;
            double var40 = 0.1;
            double var38 = 0.1;
            double var36 = 0.1;
            Vec3d var35 = var8;
            Box var44 = Box.of(var35, var36, var38, var40);
            ClientPlayerEntity var43 = var10001;
            ClientWorld var42 = var62;
            boolean var9 = ((CollisionView)var42).isBlockSpaceEmpty((Entity)var43, var44);
            if (var9) {
               ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((Entity)var45).isOnGround()) {
                  if (this.m$$bVBsjwJPI3oaqXqTKJvXiMZvmcup8fNgnpdTkYMcHSvLOQ6kdUmAg8dQQfMjmZnSHLBe8Mp4BUzNFQ2vwFkGPuwgATcVn9gdl > 0) {
                     this.m$$bVBsjwJPI3oaqXqTKJvXiMZvmcup8fNgnpdTkYMcHSvLOQ6kdUmAg8dQQfMjmZnSHLBe8Mp4BUzNFQ2vwFkGPuwgATcVn9gdl--;
                  }
                  break label45;
               }
            }

            this.m$$bVBsjwJPI3oaqXqTKJvXiMZvmcup8fNgnpdTkYMcHSvLOQ6kdUmAg8dQQfMjmZnSHLBe8Mp4BUzNFQ2vwFkGPuwgATcVn9gdl = 2;
         }

         int var47 = -1699238680;
         ElytraFlyModule var46 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (!var46.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var47)) {
            int var49 = -1882467076;
            MioType1069 var48 = this;
            if (var48.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var49)) {
               int var51 = 1985410491;
               MioType1069 var50 = this;
               if (!var50.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var51)) {
                  MioType0515 var52 = var1;
                  if (var52.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
                     MioType0042 var53 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
                     Boolean var54 = (Boolean)var53.getValue();
                     if (var54) {
                        MioType0042 var55 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$RqxzHUHNi5pgSryhyhQ83Fz9caUfuUbRO2dYaVYivoyILro7RrSJ7WKv9TPfht6qs2odIWpRiNpINek4L7VNcqBWP0ZQCLRDS;
                        Boolean var56 = (Boolean)var55.getValue();
                        if (var56) {
                           int var58 = 1051331376;
                           MioType1069 var57 = this;
                           float var60 = var57.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var58);
                           MioType0515 var59 = var1;
                           var59.setPitch(var60);
                        }
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      if (!this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY) {
         label55: {
            int var3 = -2002170807;
            this.m$$qwJlUt9LhgJLKotSnKJVknQkHvx0DdhuNQhtZxVwjOdvFsNB1gctNxEArIU6ETAjr42g4NFIlLfHJGYhwnaEgtW5oVeopQXwQ = MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(
               var3
            );
            int var5 = 1985410491;
            MioType1069 var4 = this;
            if (!var4.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var5)) {
               int var7 = -1882467076;
               MioType1069 var6 = this;
               if (var6.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var7)) {
                  int var9 = -1699238680;
                  ElytraFlyModule var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
                  if (!var8.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var9)) {
                     boolean var2 = this.m$$qAcbOG6LFPp5HobKvd2XsSe9eXfIZQzsvObrEG3crSUNma8JDcEiEPvR9V1idLduFUa0q0v3JXgCgUcS4pspynaNOZ2Se5lgk != 2;
                     int var12 = -2001240675;
                     boolean var11 = var2;
                     MioType1739 var10 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                     var10.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var11, var12);
                     int var15 = 2142634138;
                     boolean var14 = true;
                     MioType1739 var13 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                     var13.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var14, var15);
                     int var18 = 1927891356;
                     boolean var17 = true;
                     MioType1739 var16 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                     var16.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var17, var18);
                     int var19 = 1065353216;
                     int var22 = -412451317;
                     float var21 = 1.0F;
                     MioType1739 var20 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                     var20.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var21, var22);
                     boolean var24 = true;
                     ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ((LivingEntity)var23).setSprinting(var24);
                     this.m$$qAcbOG6LFPp5HobKvd2XsSe9eXfIZQzsvObrEG3crSUNma8JDcEiEPvR9V1idLduFUa0q0v3JXgCgUcS4pspynaNOZ2Se5lgk++;
                     break label55;
                  }
               }
            }

            this.m$$qAcbOG6LFPp5HobKvd2XsSe9eXfIZQzsvObrEG3crSUNma8JDcEiEPvR9V1idLduFUa0q0v3JXgCgUcS4pspynaNOZ2Se5lgk = 0;
         }

         int var26 = 307814232;
         ElytraFlyModule var25 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         this.m$$E4Dhkdkb2iEKUBep865Efp7SgC5sd5WFDO445iadSXXo5CdSEL72MHcTLElQ8MIY8xULwCplOTelesGf7uZqI9Zw1ATO6MWPf = var25.m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(
            var26
         );
         ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var27).isGliding()) {
            int var29 = -983183308;
            MioType1463 var28 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            if (var28.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var29) > 5) {
               ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((LivingEntity)var30).stopGliding();
               return;
            }
         }

         int var32 = -1882467076;
         MioType1069 var31 = this;
         boolean var48 = var31.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var32);
         ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var33)) {
            int var35 = -1080472425;
            ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var34, var35)) {
               int var37 = -1699238680;
               ElytraFlyModule var36 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
               if (!var36.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var37)) {
                  int var39 = 1985410491;
                  MioType1069 var38 = this;
                  if (!var38.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var39) && var48) {
                     MioType0042 var40 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
                     Boolean var41 = (Boolean)var40.getValue();
                     if (var41) {
                        MioType0042 var42 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$RqxzHUHNi5pgSryhyhQ83Fz9caUfuUbRO2dYaVYivoyILro7RrSJ7WKv9TPfht6qs2odIWpRiNpINek4L7VNcqBWP0ZQCLRDS;
                        Boolean var43 = (Boolean)var42.getValue();
                        if (!var43) {
                           ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           int var45 = 1051331376;
                           MioType1069 var44 = this;
                           float var47 = var44.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var45);
                           ClientPlayerEntity var46 = var10000;
                           ((Entity)var46).setPitch(var47);
                        }
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
      int var3 = -1882467076;
      MioType1069 var2 = this;
      if (var2.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var3)) {
         int var5 = 1985410491;
         MioType1069 var4 = this;
         if (!var4.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var5)
            && !this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY) {
            MioType0042 var6 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$ndAaql0WMmB1Ic2V6pRaSgNd1GJDvkSmF3RC8RRcUvizHWzmM30dQr9yrbnSsFfDcxsRe0weP7FDab9D6pzMWCN5Ill3Atifd;
            Boolean var7 = (Boolean)var6.getValue();
            if (var7) {
               int var9 = -1699238680;
               ElytraFlyModule var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
               if (!var8.m$$byjJgSWCQiZh7yMVwXPWcyeKtsg1MWLZje5WtJSfFW2oKcrylUXlA4PeY5PzRrKAgN9ZbpLGosPvEqjHHfhbRWm7sA7WWMOwl(var9)) {
                  MioType0042 var10 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$NB7gfc8SmkEqVkXSRp9KLcIVuNr9sCEFPphaKhmOh8Rp2fslnKpnCrCVVn4JxTKqDTbs4NVdNjLDZRMt1bAq7qXbciWzOsthY;
                  Boolean var11 = (Boolean)var10.getValue();
                  if (var11) {
                     MioType1407 var12 = var1;
                     if (!var12.m$$FzJhGoTsVvZNyg2yPhVoALKu0qVSrYC3mhv53GayC0Wl7cbNzZnx62fT8GwF0BV9X3uuYazVJKRhkTuXus5HUc0YQ2KTYdfnP()) {
                        ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        long var14 = -4626998257160447590L;
                        float var10001;
                        if (((Entity)var13).getVelocity().y > -0.2) {
                           int var16 = 1119092736;
                           var10001 = 90.0F;
                        } else {
                           int var17 = 1073741824;
                           var10001 = 2.0F;
                        }

                        this.m$$gCNnNVSsre4UWZYGCGVWzXviDLHpV8y2GCKWmx0bzh4s3cRSqYWtcxiyASFf9Fm1b5G4pTN8crsA4sNC0Ibsdi5Wfge9iy0MF = var10001;
                     }
                  }

                  int var19 = 1051331376;
                  MioType1069 var18 = this;
                  float var21 = var18.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var19);
                  MioType1407 var20 = var1;
                  var20.setPitch(var21);
                  MioType1407 var22 = var1;
                  var22.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }

            return;
         }
      }
   }

   private float m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(int var1) {
      MioType0042 var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$NB7gfc8SmkEqVkXSRp9KLcIVuNr9sCEFPphaKhmOh8Rp2fslnKpnCrCVVn4JxTKqDTbs4NVdNjLDZRMt1bAq7qXbciWzOsthY;
      Boolean var3 = (Boolean)var2.getValue();
      float var10000;
      if (var3) {
         var10000 = this.m$$gCNnNVSsre4UWZYGCGVWzXviDLHpV8y2GCKWmx0bzh4s3cRSqYWtcxiyASFf9Fm1b5G4pTN8crsA4sNC0Ibsdi5Wfge9iy0MF;
      } else {
         MioType0042 var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$uHky7W44X2pHcZSdBJP8DotZwBDCpTDtHqtmBvhbvSjdRee8oETyZzDlbZX3mh13x3TUdajBOuNjjuAvefpjRvmVEzTnNrZle;
         Float var5 = (Float)var4.getValue();
         var10000 = var5;
      }

      return var10000;
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MioType1069 var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((LivingEntity)var3).isGliding()) {
            int var7 = -368287667;
            long var5 = 10L;
            MioType0557 var4 = this.m$$d0t5oFF7GeX6vPYcL2kMtBWdy1voNioqm0WbHnLc2O0J8HUYsi7QBBunrcQsXKS87Sosi3KkpnMua7aN0otEo1y8KCKxiVSlb;
            if (var4.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var5, var7)) {
               if (this.m$$qAcbOG6LFPp5HobKvd2XsSe9eXfIZQzsvObrEG3crSUNma8JDcEiEPvR9V1idLduFUa0q0v3JXgCgUcS4pspynaNOZ2Se5lgk >= 4) {
                  int var9 = 310604816;
                  ElytraFlyModule var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
                  var8.m$$HWSFX4uHL9x8BuXQ1R5U4Jm7hF2dbOlFmlFXWXE1Kav5T2iTZbPQcr3XVDoiTO9hr6EaHs1uIiNkVZGkkQESb17ZogeMb4hNY(var9);
               }
            }
         }
      }
   }

   private void m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN() {
      MioType1069 var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         Queue var3 = this.m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m;
         var3.clear();
      } else {
         while (true) {
            Queue var4 = this.m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m;
            if (var4.isEmpty()) {
               break;
            }

            Queue var5 = this.m$$JUNyKSGxxhlvN8r67kmweyH0Ac5OrGvvgIkC58EggRbJ1Uoix86Foouv7gvwlyheVExvCfq7GGmgT5WjumDSHpJl8uPrFWv3m;
            Packet var1 = (Packet)var5.poll();
            if (var1 == null) {
               break;
            }

            int var7 = 977545289;
            Packet var6 = var1;
            MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var7);
         }
      }
   }

   public Vec3d m$$i95WfSp9P2fLjgPDJVD8mFQQspiOzbyX1IEQyeo5LhQkWUkzUoYiLHf166XSaJuXujPUDY9OQo9wYiAH0hOOSYmJJUhlL2v2w(int var1) {
      int var3 = ((-1974812285 + (protectionSeed - var1) >>> 6 | -1974812285 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var5 = Integer.reverseBytes(var3) ^ protectionSeed;
      MioType1069 var4 = this;
      Direction var2 = var4.m$$faWg2qgcwO84wUFzcqeGG8PguaWOzZbbWIlDRsoBs7dmebKBRkqyFRcfHNcB8e5xGt5vtJj8MWckrlWg1JK7qjwPOIBu7lYr0(var5);
      if (var2 == null) {
         int var6 = ((1814599652 + (protectionSeed ^ var1) ^ 29) >>> 10 | (1814599652 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 14) ^ 83316;
         BlockPos var7 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var6);
         return var7.toBottomCenterPos();
      } else {
         int var8 = ((1814599652 + (protectionSeed ^ var1) ^ 29) >>> 10 | (1814599652 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 14) ^ 83316;
         BlockPos var10000 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var8);
         Direction var10 = var2;
         BlockPos var9 = var10000;
         BlockPos var11 = var9.offset(var10);
         return var11.toBottomCenterPos();
      }
   }

   public Direction m$$faWg2qgcwO84wUFzcqeGG8PguaWOzZbbWIlDRsoBs7dmebKBRkqyFRcfHNcB8e5xGt5vtJj8MWckrlWg1JK7qjwPOIBu7lYr0(int var1) {
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var2 = ((Entity)var7).getBlockPos();
      int var3 = 0;
      Direction var4 = null;
      Type var8 = Type.HORIZONTAL;
      Iterator var5 = var8.iterator();

      while (true) {
         Iterator var9 = var5;
         if (!var9.hasNext()) {
            if (var3 == 0) {
               return null;
            }

            return var4;
         }

         Iterator var10 = var5;
         Direction var6 = (Direction)var10.next();
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Direction var12 = var6;
         BlockPos var11 = var2;
         BlockPos var14 = var11.offset(var12);
         ClientWorld var13 = var10000;
         BlockState var15 = ((World)var13).getBlockState(var14);
         if (!((AbstractBlockState)var15).isReplaceable()) {
            var3++;
         } else {
            var4 = var6;
         }
      }
   }

   private boolean m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD(int var1) {
      return this.m$$bVBsjwJPI3oaqXqTKJvXiMZvmcup8fNgnpdTkYMcHSvLOQ6kdUmAg8dQQfMjmZnSHLBe8Mp4BUzNFQ2vwFkGPuwgATcVn9gdl == 0;
   }

   private boolean m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(int var1) {
      if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) == null) {
         return false;
      }

      ObstaclePasserModule var10000 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
      int var3 = ((1105237311 + (protectionSeed ^ var1) ^ 38) >>> 10 | (1105237311 + (protectionSeed ^ var1) ^ 38) << 22) - (var1 << 20) ^ 10414;
      ObstaclePasserModule var2 = var10000;
      return var2.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var3);
   }

   private boolean m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(int var1) {
      if (!this.m$$E4Dhkdkb2iEKUBep865Efp7SgC5sd5WFDO445iadSXXo5CdSEL72MHcTLElQ8MIY8xULwCplOTelesGf7uZqI9Zw1ATO6MWPf) {
         ElytraFlyModule var10000 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         int var2 = (-267144162 ^ var1 << 3) + 10664459 ^ var1;
         int var4 = Integer.reverse(var2) - protectionSeed;
         ElytraFlyModule var3 = var10000;
         if (!var3.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var4)) {
            return false;
         }
      }

      return true;
   }

   public boolean m$$9CnkreJFef5tvThzGF3b78m0KqG2FuaMLVRE6b3UfDYtvX5lFByt3YIdywZtfjhgg1y2bwO2tjLKQDilNKxpyYglhvY1WgyKQ(int var1) {
      return this.m$$QevN88nTXkmR9q1MfEDGeIqebiRNoSIlwpMBucLOAOH6ut4UgurvlTjaPy2x2zOdWYW6yrmo760yUPiLh5n40cOl098G8T4ZY;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         5178693079700417962L,
         4386372571301479350L,
         8340784701350124528L,
         5818272684282839187L,
         1931373494035990586L,
         -4461912969339556555L,
         -7783213506223735026L,
         -4180998103169599458L,
         6265795841528819174L,
         6913271970130717672L,
         6216508401721368856L,
         -4976495451889099529L,
         6308050246261196833L,
         2729557377775396283L,
         8201021589703527413L,
         -5139785844535118582L,
         5727947668569540983L,
         1770200324639296669L,
         8463010062463455562L,
         1445464616146738155L,
         -4588939996737230354L,
         7684799767579789460L,
         -3449547883184056085L,
         4085342254872775347L,
         8917378683860813158L,
         -2127109788986910515L,
         3479769875179017881L,
         4925537666663945770L,
         3416086486533230908L,
         -757493671083191061L,
         -5303629651822017999L,
         -6812689405369847295L,
         -651066196510650294L,
         -5673203078716253181L,
         839639952873296014L,
         4191990920293418731L,
         -4451838368878529315L,
         -4540297949605966180L,
         -7634999812175292535L,
         -5631242836286833223L,
         4478796036840171074L,
         8160373938921406051L,
         1115050079001162227L,
         -6136055424770634052L,
         -8525343842299179167L,
         2122645437449161829L,
         5962368698725896858L,
         816740517456286149L,
         -994240259325517638L,
         -1668620261793176356L,
         -6115261581130223884L,
         -1234287236314495135L,
         4685917030889324687L,
         -7821243411160202862L,
         -1248359653618733210L,
         -2047754002747960607L,
         3253006090243391124L,
         860282346382035753L,
         2957308402997663657L,
         -7783006049165668046L,
         -8769110317981744313L,
         8595493656021398122L,
         2356919049072935712L,
         7105552561259801564L,
         4302910312102052503L,
         -2129200075149759065L,
         700622017448895663L,
         -2001276367509709862L,
         2026464990685225662L,
         6972742482449165262L,
         4174544596024133917L,
         -8506364598391353087L,
         6103344517917574662L,
         -5107384267141147518L,
         -799565325116899044L,
         8938802178108480853L,
         1630814349167435396L,
         2381541612755181769L,
         4456736802218519530L,
         -954024937375593755L,
         -7224196956899697112L,
         -6512019853334045752L,
         -906544640987724329L,
         -8175569340249013032L,
         7561543448445079951L,
         4284642646081427463L,
         -1964735499034896252L,
         -5878923268950477544L,
         3270209683516542489L,
         -1603230116815214935L,
         -8714091361038038630L,
         4096914270941895010L,
         7430838110034225946L,
         9221124341827664108L,
         3371632507842382764L,
         3608292508323671535L,
         2004378114207244808L,
         3294752585607239448L,
         3723210622153632603L,
         -5150008779776300902L,
         8232042538092119638L,
         9048441837410083797L,
         6652043937182622140L,
         -4234098090496562691L,
         3252350024026952720L,
         1359384422633191870L,
         -6973466562936079667L,
         1724270887980303699L,
         -353608673558470390L,
         7293325920586082453L,
         -552359380652164727L,
         -1578305875087133007L,
         -7204189700247171745L,
         81515814939784322L,
         -3620894139983960142L,
         -3683086798886449367L,
         6394919309118447343L,
         -8307110031633462582L,
         -865889495946280515L,
         -9209260455563365837L,
         3773609782261124351L,
         -7226208339449945751L,
         2331884507357742643L
      };
      c = var0;
      Integer[] var1 = new Integer[123];
      d = var1;
      long[] var2 = new long[]{
         341022976513284035L,
         4169746752619116442L,
         5607542340473602612L,
         3487011245696549824L,
         6674444892619662410L,
         181617337985661693L,
         7447403448916300314L,
         2115566209670890894L,
         4966568587641678123L,
         532609190987382022L,
         1486137307749106493L,
         4417877362731332706L,
         8371221131924178937L,
         7109948917565995797L,
         6142023300388168483L,
         1335836217664844116L,
         -1580808882896603656L,
         -7832911457169454270L,
         8817306777460309602L,
         7750203230216639976L,
         1915460668254347306L,
         615846694331323983L,
         6196818985635898576L,
         7568644828256935917L,
         9202254108125845694L,
         8876932241355256473L,
         2120074622328904121L,
         7861439853103135121L
      };
      e = var2;
      Long[] var3 = new Long[28];
      f = var3;
      Object[] var4 = new Object[]{
         "H2\rds.F;Jlt5\u000b:\u0007-ytBoM_-\u0000g&SA-\u0015m&rK@5C\u0010o@@\u0002I=OJu,\u00159\u0010Ki%j:VXK\u0019}2\u0012OB\u0003m\u001e[Dk\u0003K\u0011sFM\u0019p5Yhsy_9Kg#;R5kS^\u0015S\"J`j/W-\u001bxS\u0010d/oFm",
         int.class,
         boolean.class,
         "2*uw\u000b*9%d8h',#",
         float.class,
         ",)#F@\u0003'&2\t,\u0000)$0F\u0000",
         "tf!\u0010klzof\u0018lw7n+YAOME~I:T{Ig\b1`QSM-ZEhEvOpU.sh6H2\u007fVw*Lo`2b\u0011VVH@H1nZC{;\u001eq3\u007fzv+fHOU{\u000e1D`vI7Ktogd-UpWIk\u0019qJUb{NZo|VwM3",
         ")\n\u0002e9\u0018)\n\u001595\u00173A\u0015'5\u000240G}aF",
         "sWD!NIxXUn&IvWF",
         "^$\u007f\u0019>yP-8\u00119b\u001d,uP\u0004eB\u001841\u001e|\\,\u001aD\rB`\f=Lf#\u0006\fc\u0000nLP9e\r\u0006EA\u00062F1&W\u0004\u00063\u0004LP00>%\u007f|,(B\u001beir\u0017>:dC$\u000b@o`_%`\f\u000ea\n\u0019i\u0002bS|$\u0006BcS\u0004\u0015\u0007\r\u001a&zqd<\u000f",
         "$\u000f\u000ek\u0012z$\u000f\u00197\u001eu>D\u0019)\u001e`95MqI",
         void.class,
         "g?zcQ'y7`,.'h+i",
         "\u0013gM%\u0018\u000e\u0013gZy\u0014\u0001\t,Zg\u0014\u0014\u000e]\b:LWO",
         "ar2t8Lo{u|?W\"z8=atBMhCbBI}%nb\u001a>%tr\u001dYfgHW\u0007L?RT^\u0019S~poW\"JuZPz8nVgwl\u000bM4\u007f,jeKH{.H0vxCZ-\u0010HCtxi\u0017\u0011VDD\\\tsEO%_\u0018hC/*~ [ax{P5",
         "^\u0017-H\u0019YU\u0018<\u0007xW^\u00138]",
         "\rfC\u0004C/\rfTXO \u0017-TFO5\u0010\\\u0004\u001b\u001e",
         "\u000bn77'&\u0000a&x[?\u000fa 4e/",
         "C\u0014\u000f0!XM\u001dH8&C\u0000\u001c\u0005y;Xy\u0010V8+\u000f\u001f\u0019W\n\u001e\u0000@!u)=vlAE$?{\u0016\u0003R+$RG9\u0010-!\u0004b3v?\u0001Y\u001fHGny}G\u0002q\u001c\u001f[}\b{.8e@\u0013l:%Vw@\u0012e\u0010\u0000\u0018?gl\u0010\u0006w\u0000t\u00112EF<T)=c\u001a\u0013\u0013;p",
         "PjUJS4PjB\u0016_;J!B\b_.MP\u0013Q\u0007k",
         "D\u001fYiRPD\u001fN5^_^TN+^JY%\u001fs\f",
         "f,gt\u0013lh% |\u0014w%$m=2y[\u0001 m\u000eBz\"\u000eQ\u0003k\\\"!q\u0016o8/zZ87Y\u0019\u0001)>J9% p\u0012KL\u001b\bqCd`x}t/gc9(\u007fOVq\u0013x_\ntf\u000e%W<3s'+P0j}\u0007\u0004/\u001fsl~1K\u000bQy #!)I\\\f(`(",
         "5f4\u0007P{;os\u000fW`vn>Nls11J<^B\u000ffW]p,\u001d6b\u001bh}l4r\u001fL` 7U<sV/{)\u0019{_>mS-jF1sYX|Q1WB\u0004iU\"Pl\u0002`gi[b\u001cH~ktB(Ln\u001dU)\u000bZ%\"Hl\u001cpm.w-#\nw\u0011RO\u0001\f",
         double.class,
         "{m\u0017]{\u000e{m\u0000\u0001w\u0001a&\u0000\u001fw\u0014fWQ@.",
         "\u0015\u0010",
         "s\u0001V|Lms\u0001A @biJA>@wn;\u0014a\u0019",
         "\u0013-&0\t>\u0013-1l\u00051\tf1r\u0005$\u000e\u0017c,]`",
         "6,\u0014`8m=#\u0005/Rn)/\u000ed",
         long.class,
         "&$\u00186\u0005.(-_>\u00025e,\u0012\u007f!t1\u0007~\f\\\u0013\u001c\u000eA=(\r%t\u000f2#\u0006\u0004ut\u0002\u0014\u0014\bvX?#r3tF<\b&r,r\u0013!\u0005#\"t*<s\u0003/E*\u0016'.\u0014\u00023[\u000b\t6a=\u0004\u001bx yi8\u0002~\"W\u0018),\u00064r\u0018\"x!/~7\u001a\b\u001a\t`0)",
         "]L",
         "Z\b\u0004E@^Z\b\u0013\u0019LQ@C\u0013\u0007LDG2C[\u0019",
         "=CA#sq6LPl\u0014s#GP'/",
         "^\u0012\u0004\u0007WYP\u001bC\u000fPB\u001d\u001a\u000eN\u0007\u000e`\"I?O\u0003y&_-t]\u0000\u001a^^\\Yu>[\u001dnF`\u0016\u001b(l\\P<B\u0019hLx3}$HGq#\u001c\bRs{\u0014O={pW0\u001e+RCG\u001dB\u0018NR_&`8{_C\u0019P\u0005\u0006q\u0007$x?l\u0001{\u0004\u0012?gu\u0004\u001c]\u0019r",
         "HLc\u0013{\u0016FE$\u001b|\r\u000bDiZ\u007f>kl/(H=\u0017l$KT8Aa\u0015IP\riH\u001a8$\nmS\u0018\u000esK\u0014Q{<gMiP'=*5bcx-XAgJ\u0001\u001cT\u0001D\u0019zNs(Vo\u0000\u0013t6]\u001c|\u0018}Ma\u001b>\by\u001dH\u0018\b\u0004T\t\u0015\u0018>8\\\u000eJn\u0006JU",
         "Ji;Vw=D`|^p&\ta1\u001fW\u000b\u001eF^I\u007fdUK&OM3t5wcs\u0001DNsay\u0007\u001f]CLR\u001ad:apL\u0011P[YKxcv]Z\u000eP\u001fs:ZqJ*B\\l\u0002X\u001cR>DW(\u0007\u0012N&qo\u0013_\u007fV}t4qjgrp3cFxc+\u001ew_avf",
         "cC\u000fx%OmJHp\"T K\u00051\nHKQms\u0005mcED'!\u0015f\u0010se\u001aox\u001e\u0010\\-lfmC\u007f\boo_\u0013%ubk\u0011pW\u001bca\u0014U-\u001aT`uBC\u0001K{ukX?x`pJa<n_HyX4X>csd\u007fb6\\JS\u0019\u0011Kq\u0015m\u0006\u0010=_Vb;",
         "cp\u007fzo\u001dcph&c\u0012y;h8c\u0007~J8a1F",
         "\u0013l\u0000/$\u001a\u0013l\u0017s(\u0015\t'\u0017m(\u0000\u000eVF2zK",
         "s\b\u0011FNks\b\u0006\u001aBdiC\u0006\u0004Bqn2W[\u00162",
         "y&(6\u007f\u0015w/o>x\u000e:.\"\u007fy>\"\r4-F\u0013[qV<]/n.e\u0014e,p!\\kSBv\u0005ShG.,\u0013A:}\u0017n*N\u0002R1Z2InR1Z91?rM%qD\u000e.\u001eX\u0007i:l-R\njbfKn6l?D5X9D\rb\u0012Y$3\u0001R.-0U.@",
         "^\u001an-2aP\u0013)%5z\u001d\u0012dd\u0011V~8\u0012\u0004\u000fCR6$\u0017oyE+5\u001a\u0001}\u0007.%\u0017c_g\u0018\n7\u0010{Q\u000f7q\u0003xP\f7\u0019iM[M\u0006\u0006-OU\u0007\u0007\u0001(hr\bvv\u0019Lj642h6G5\u0019):Gx*\u0015\u0004\u0019Aw&\u0001.\u000edy\u001b7\u0015mMwMr0\u0015",
         "Vx0{s(Xqwst3\u0015p:2+\nmo-sP\u001d\\Ej[L-Z%JTJqXu\\Oh?x*_/_=~yHew+NHKS|!\t)[&t6W,}evpJ)JZ/\u0005IP)~h\u0010r,zo]3wXNdc\u0000lQlDw#\rysSu/\u007f%f!s",
         "Y1x^|~Y1o\u0002pqCzo\u001cpdD\u000b>F)'",
         "\ffP_\u0000N\u0012nJ\u0010gO\u0003uGJAI",
         "O5<Q(\u000fO5+\r$\u0000U~+\u0013$\u0015R\u000fzLpV\u00053$\u001e6\u0015~b{Jv",
         "\u001e\u0001\" \u0005\u0002\u0010\be(\u0002\u0019]\t(i).\u0004!i!'[<\tI~\u0000*\u001c\u0000]+\"UE#h&\u0015<\u0001S{9Y\u0003\u0011\u0017d\u001b%(=\u0002j\n.\"1Sy'.\"+ k'\r>\u0000\u0005X\n-:6\u0013eu!$\"\u0006g\f&ZA\u0003d\u001bZ4\u00074F!\u000b\u000bG1;\u0000 \b']I\u0000-",
         "Y\t-\u0018\u00108W\u0000j\u0010\u0017#\u001a\u0001'Q\u0000\u0013PTm\u0013\u001f`lZ6\"\u0017\u001fp'N3\u0017\u001eL\u001aWEL\u0002\f:`D\u0010;a-3\u0017?4D\rI1\u001d.u J4:#\u0000&v\u0012\u000b5VYp98\r\u0006\u0016b\u001d6?`\u001aD'(/U\u0004Q\u001dO?^\u000f:7/bV P>\t9UTU\u001b=",
         "!^F<l{/W\u00014k`bVLut$9|%\bmd\u0000b250A\u001dw8\u0015Ge\u000bw\u0011#FY\u000ek\u0006ehd\u001cA\u0006\u001fSr}T \u0016cF}\r\r2_g\u001f\u0003\u0007f6A\u0005s\u000b?QV\ny\u0018cg\u007f>\t\u001a5_|xc\u0010\u000bM\u007fz|\n\u0006v\u007f\u0015C\u0018cmq{N\u001c\u0019T",
         "Tnkd\u000fhZg,l\bs\u0017fa-7iRx19\u0000fXS\u0004|%]\u007f:-s.4xC\tK\u000f\u007fc_6n6WOx\u000bx\"o\u000e:/0)nJZ1d3K^8\t\u007f\rv\rsvcWoT_}=>2[I$`16cf&zTQ^Z0J 0rS\u0011C/jpa\u0003Y\u000e",
         "2\u0018$U5Q<\u0011c]2Jq\u0010.\u001c2J;L`\b,t8\u0016\u007f\f\u0018p.+<J(d\u001cM=q(\u000b\r\n{\n\u0004]>N[s+_\n\u0015d\t5W*;xu%{\u00075`zd\b6\u000fR\u0000\u0014v\t$R\u000e\bJ\u001e6:h4TiDH\rkQ-\u0010y_1x(N\u007f|eq\u001e3AB=",
         " .e;T\u0001.'\"3S\u001ac&org6\u0005\u0018\u001e%O[\u0001\u00079`g\u0002\u001c\u0019%ah*\u0017\n=eK\u0006\u00172\n%\r)\u0007\u007f\u000f/z\r+<\f/Y>8\u0007s\fl4\u0017\u0005s\u0010\u000e8u\u0002\u001be\u000e,7=r=~6\n\u001f\u001a5\u000f4?\u0005\u0013?^\u001e4\u0011\f2Y\u0019\u0000;*'W\u001e\u0003\r';d",
         "L8jbE^\u0002d-i5U\u001e|0iYgL;i>\u00040\u001ek.5R]\u001ae9e5",
         "B0&-D2Ni*\u007f6yB*\u0003wJiOVakPe\u00109`|V</i+&V?F,`tY\u0002",
         "m\b%9},u\u0005j4D7m\u001aD= +ff#k$8e\u000fq98f\u000b",
         "[\t\u000b\u0011&>MWEWM2K\u0011\u0015\u000e!\u0000\u001aPIVqW\u001f\u0003D\u000e#;\u0017\u0015L\u0000M",
         "<_0F$('[3\u0005Y%/M&\u007f0$s]8\u0002>r \u0007Z",
         ")\u0018B\u000f\n\u000b}Q\u0017Wc[q]cQ\u001fAKFgT\u0004Sk!\u0010\u000f\u0003TyHB]\u001f\n\u0017\u001bTV\u0004\u0005x\u001aCP]:",
         "8&9ac{-);>\u001f`/8\"dsR{|z2$\u0005889b\"w3%#2\u001f\u007f ? \u007faj/=\u007f\u0003",
         "%\u0010Iv\u0003}k\u0004\u0000qfwyGiU$+3\u0000\u000e{$u/\u0001\u000bL\u001b`.\u001aHp\fvoU\u0000L)O\u0019*lP<]\u0019*qC\\(l)`P]ye[ob\u001a{\u0004\u000eOE\u0007Oj'\b2+|+Wp5Wt?ZO8-/\u0018\u0013}[Z.\u0018:lT\u0017P\u000eQpUXL%\u0014k\t\\o3\f\u000ef]x5U10Yr;\u0005Xb\u000bnek\u000eyVrh\u0002K2\u0004}U",
         "\u001c\u0016\u000ft\u001cZ\u0018\u0018\u0018${R\u001c\u0001\u0011(\u0017`HEJv{XI\u0002K\u007f\u001f\u0006\u0010\u0010OO\u0014\u000f\u000eGA+JV\u001cCq CHKM\u0015~\u001aZO}\u001c$\u0005\f\u0016\u0010\u0018*\u0012\\q",
         "=e\u0019Cq4.(T\u001b\u0010_\u0006l5rqf-wYy-4<T;g/T\u001bs\u0000Xu5\u007fT\u0003Qa5\u001bT^CYV3J4\u001eoT\u000bY\rHmi\u0000*\u000e\u001f^`\fs+Y\\w\u001b{9\u007fHv\u001dDUiTh\u0002+\u0006Ybc~W\u0003~@K,-5xPf\bS\u0014\u001aP}\"X$#st't]Ris3ld\u001a/m,z\rH}qr\u0014",
         "\u0017T~evaY\b9n\u0006jE\u0010$njX\u0013Rx4:\u000f\u0012\u0011\"n9`\u0013\u0006$7\u0006",
         "\u007f-y\u001e)\u001a1q>\u0015Y\u0011-i#\u00155#\u007f)zCctq+3O E\u007f$!\u001dY",
         "\u0012qs\u0007\u001b,\\tpc\u001d?\u0002\u000e\u0018&7Ib\u0010\r\n9\u007fqp7\u001d$n|\u001e3_!~q|\u0011?\u0017QQ\u000f5\t\u0000l\u0017\u001c6\b\u0003l\u007fv\u0003\u0003B]`2\u0001\r\b\\g7&*\u0007-\u0010\u0006\u000229oTwx\u001f:BO%\t %Nb\u0006\u000f/)ZH\u0011*!\u0014lsr\u0003/B)V\nH\\\b#Nq!\u0019CqAL",
         "{D*Mn\u0013*T;D\u0000F<\u0019\u0017N^\u0018yU6\u000b9\u001e\u007fR>TObjV\u001bFRGLw8z^@H_8h1[bD;fZ\u001a(K\u0018I0\u0019yq0tYH(\b`YGgIv3r|zyo\u0010H1{[\r;qzdsV&\\fnH_\u0011\fxmbP\u0000Ra\u001abd\u00166lAvN7I}[yXZ",
         "t\u0013adrS:\u0016b\u0000t@dOk=N\u0002\u0013VkX+\u0002\fL5X].\u0016bje_5\u0011U\"aV\u001e\"_\n9P!\u0011_7g,((w9_L\u000f:s=Qp(\b@c>/<\u0013G\u0018}A\u0011*v\u0007L@]\u000fw=1n=)g\u001a8q+\u000fu\u000beS.\u0015N>D+\u0012rQZ9.\f&@3k|\u0010x.7koW/C3ex\u0007H",
         "9hI^o\nk+Y\u000f\u000b\u0012)8[lE\u000b]/\u000bWf\u000bWRXPS\bxY\u007fw@\u0011A$\f_I\u001aHLiD[\u001e\u007fwUe:\u001a?zHPpMXTliy6:xpT4:B$\u0005{n&ZkHvK:zs\fHZ\u001c;WRoY9lYqV[1nJ\fFQ\u0018?Ns42HezZ]`\u001ay$4Ni\fghJ[f\u000e8\u0014",
         "_%C8t|\u0011 @\\roOv\u0011\u0003xy\u001aw\u0013#Ps_g%\u0012e(\u001au7\u0013'\u001b\fe\u0011\u0003P11r\u0012\u0003V'/B\u0003;]8\\t\u001d1}\u0000)B\u001b%f\r9s\u0016\u001cQ()(\u0015ag\f\u001f%\u0006 U!S]'7t9\u0007G\u0017eU\u0000\\a\u001a#O\u0004\"R\u0005cs\u0012\u0019 xe(#\rv\u00117z?S\u0018\u0002 l\"^j\t=vrc",
         "\u001aaB\t9<Tu\u000b\u000e\\6F6Y\b:3\fVZ\u0016\f\u000b)Z[\u000e\u0005i5[SF\u0012\fZfW\f\u000e7UZD<\u0013\u0012\u0015Yf*\u001b\u001f3pW\u0011 \u0016;CT&m(:^w3\u0016\u0015\u000eSa\u000e\u001b\u00137X[4=l\u0010ze.eb\u000bF|45!\u0014Ec<\u001f\u0015\b#tI\r*ZFFve=[}T\u001am+Ss:Oc3\u0004tS\u001d1/Z\u001a\u0005\u0006l3Ws@M><j",
         "\tEl\u0010p\u0002L\u0004,D\u0001Z\n\u0019.A}\\\ft*Jk\u0002\u000b\u001f1NhAv",
         "[\u0007lo@n\u0007\u001c{k)p\u0007\u0006I~Mb\u0007z~p\u0018\u007f\b\u0007p&K%j",
         "q'Li\u0017\u0017m4X>gSn4o3\u001bCcH\r/\u0001O<'\f8\u0007\u0016\u0003wGb\u0007\u0015j2\f0\b(",
         ">B0{k_eP7z\u000eHv\u00004rI\\<@8F\\ngq\u0006q5\u0010\u0018\u0015%mkRcVdfPbjI9H3h$\u0016\nLLg\b`\u0014Q6i\u000br\u001f*`\u0017$\u0015d\u007fWC7\u0013o|\\K3\u0014\u0019-Aj=T+Z7\u007f\u0003T\toe`\u0017\u0011\u001a{\u007fO:H(gNV\u001fkj\u0016cF$\u00173{gH3GT/1M4B=}cQj,1-uB*W/vlBZ",
         "L\u0012i\u0004R;\u0002N.\u000f\"0\u001eV3\u000fN\u0002M\u0014iX\u001bULZc\b\u001f<\t\u00111\u0007\"",
         "\\\u000b=Xm\u001e\u0012WzS\u001d\u0015\u000eOgSq'Z\u00038\u0005-p\u000eXy\u000fz\u001d\nVn_\u001d",
         "tIPQ\u000bf)KOXbjf\u0006Pc27\u000e@K\u001e\u000bb\u0004D\bA\u0001wrjOd3wt\u0017\t\u001b\u0000E7El`]crKLZ j\bea\u001f-2sMAl&u1nlZ\tp\nS^|\u000ei.FaY I K\r|)hw\u0014BE\u0013H\u0004vyX\u001eE0eM[[^\u0013I@#[0*D^J\tb6\u001a0\u001a\f>-D\\\u0012\u001a6#*",
         "r\u0012K\u001c[q<\u0017Hx]bbR@\u001af\u0001\u001feM\u001az\u0011t] \u001a\u0000>~l,Hr5\u000bc\u0015;Q~\f\u001eA;g(5H9 j\u0002)\u0012N(V\t!\u0010\u000b\u0006Ew2b\u0014\u0016j\u000b!C!\u001czv\u001e].3b$tT\u0011\u001dW\u000e\u0001s\u0016\u0004\u0005\u0011\u007f\u00143\u0016B\u0016>u@>\u0005s7DpA\u0007. A\u0019\u0013U2~/I\u0016\t) CA\u0000\u0001'N",
         "I\u001bx_t4L\u001dz\\\n.\u0014\u0004z\t\nn\u000e\u001f{Zeo\u0019\u0019\"e3k\u0013\u0017r\fa9\u000fI\u001c",
         "}!\u001dR5J\u007f1\u000fLVPw01-9\u0013evPIgJwr`\u0012&\u001bzq\tWmIuL",
         "\u00008g\u0006\u000b\u007f\u0000b:\u000e6$Tt>vMz%\u00056x\u007f33'*T\u0006\u0004\u0019'\u000bfL\n\u0007\u0006+RR&I\u0015\u0015oL\u0004\u001fff\tw$%?5q\r\u001a \u0005*R\t\u0010\u001c%7Dy9Eh\u0013\fI\b\u0004#-v}\u000eD\u0003/Ix9\u001622Tx\u0003<\u001b\u001bjT\u000fI$\u000f\u0006U3)\u0002g6[*\u0006c0[_$\u00113W[]?C?:_S(\u0013Xn\tV/\u00161<[Jqxb*PQ~\u0017c=V\bA",
         "&ILsD7r\u0000\u0019+-h|\u0017N0so|\rJL\u0017{~\u0017\u0018#\u0016lxN'",
         "n;[UCz /\u0012R&p2l^sxEepIP\u001c.P$Muly]\nH@Xjz\u0000Fx\u0016zl\u0007\\PzHS\u001c][AxZp}\u0017zK^\u000b@\u0016t\\L/FnTDB\"Y\u0015\u0019k/:G\u0015]-^)GEHO!\u0000\u0013Jtyr2Mp@,E\f~d^jx=h*\u001f{/'MF\u0017m')#\u0013\u0019up.JAKi.@\u001cZ\u0016u#)Y\u0011Dz\u001e",
         "Y0%)\u0017]\u00049''fI\u00059[*\u0001\u0011\t7&$WBSUb-WG\u00079j;_Ii",
         "3_.&\u00158'\t*1*<)X\u007f4V<Y^z'\u00105&KosUQfE$)\u00178#\u000ev&*",
         "~?, o{vzo3Rc*j\u001b\u00022Di$\u0014&hfWv\u0007s1Tb\u0001<2n`<z5\u000e\u001eA\\\u0019\u0012\u0014.J6\u000bbu1?6!\u0011\t5Ez~\u0003\"-iy~\u0004-\u0015|B\rc3\u0018g8#2u,B^88+(]J{3\u0010>C7\"\f\u0010\u0012Z\\\u001d\u001a\u0012\u0015B@-\u001aI1\u007fc&g8+xw>^p<7a(2x*?oF",
         "\u001e49\t\u0003\u000bP p\u000ef\u0001Bc<:!6*\u0010\u0011\t\u001d+Pp{\u0015\f[\u0015\u0012\u0000\u0015Z=\u000eu8\u0004&-7q+\u0016,\u0007\u0011.;+'\r\u0000\u0016\u001e,=;\u0016t\u00062\u0005-7+\u0000G$5#$\u0006\u0019%;6/\u000e1\"\u0014Q/\u001f\u001d:-\u0012#\u000fG6^<\u00168\b%/\u0004$\u000fG\u001bY<\u001e\u001fv_\n_(/\u001aW\u001cW&AOY\u0004\u0000!(\u001d\u000b\u0018^O~\u0006V\u0004S&;M\u0004\u000bn",
         "l13w,2`h?%^g-{>q\u0007B=\u0013u,8opf7!\u0007m]-,\u0013\u0019sm\u0015\b\u000f!AJ\u000f\f\r1_pg\u0016\r\u0018BM/,u\u000fF9\rq\u0015/X`+\u0003\u001e78P.\u000b\u0017o@]l~(fcd+r2$g;m\u0002(\u0019h]&\u007f*\u0017^\\n,73>M\u00185L;9z8>7%bc8Ns.2aj'6e`nW",
         "_@\u001cv(w\u0011\u001c[}X|\r\u0004F}4N]G\u001c*X \u000eIAt4(\u0018AO\u001agiP\u0018\u001bs\"\"\u0002\u0017&",
         "&,U\u0014PA>3\bVn]2(\n\n\u0002ofiQSU8e)\f\nQWd>\nSn\u0002\"2\rR\u0001\u000354TmTE93U\u0002UR?jjW\u0013^8k\u0005V\u0004XaT",
         "\u0010!S&x\u000b\u0014/Dv\u001f\u0003\u00106Mzs1Dr\u0017$\u001f\tE5\u0017-{W\u001c'\u0013\u001dr\r\u0003qJpv\u0003\u0014!-",
         "d\"\"8k\u0017q- g\u0017\fs<9={> yaj-is+'ap\u0004w%01\u0017",
         "\u0019%\u0005\u0005\u0003I\u000f3\rT9LIx'V\u0005S;(+5\u0006{^\u001f\u001b\u0002AO?\u000fZ4fj;\u0019X2~u(m8)\\W\b).4^c\u0019\u0006-\u0005Ih5n_<\u0002o/?\t\u0002SuZ\b\u0000\"\u0003s[-$]\u007fg?)\u001e2cs\u0018:.-D\u0013\u0003d'\u001cX\u0014\u001b%&PIw7*%l\u0006YU4_\u0005C\u0012\u0007;b",
         "q3UI@\tj7V\n=\u0002f*y\u001dM\u001e\u000fhQAZ\fc`GITb",
         "'@]!n\u0010+SM8\u0001L\"^^\u0011`T>dV\u0017fU/\\\\[bQ X\b*xV4@149W\u007f\bUj`E{8",
         "G+-t3\b\u001a)2}Z\u0004Ud\rY\u0001/)t0F\u001eP\tx\u0007{\n8@\u0012p[f#\u001cw-H`\r\u0013\u000f)H?\u00057\u0018\u0012V\u0017X:!3;\u0006[\u0018\u0014\u001fl\u00028\u00122vV\u0004-\u001e)\u0011Ak\u0001\u0003v\u0000o\u001a\u001a@5\fg\u001c\u0002'\u001a\u0002e984\u0013'?e3\u001e' C0]\u0019\u000e\u001c\u0006c^\u0019&#o1\f\u0005xM?4P\u001e&!7\"X\u0010H",
         "W]b\u0000i7\u0019\u0001%\u000b\u0019<\u0005\u00198\u000bu\u000eV\\b\\\u0019`\u0006T?\u0002uh\u0010\\1l",
         "\u007f\u001a~\nP\u00161\u001f}nV\u0005oB\u001b\u001ew@\u0018U:\u0010hF\u0012\u0017)._R>\\!\u0004YG}v\u001a\u0016sG\u001e\u001d\b?^G\"D>\r\u0003L\u007fV4\u0001orz\u007fx2]B)\u007f.'UT\u001ev\u0005RJL\u0013\u001e;3vN8~\u0014\rjD8b\n.]J<d\f\u001fhK\u001c})\u0011|p\u0001kEW\fI-I,\u0005^Us'|\u0000\u0002N-Kt\u0016\n@C",
         "i\u00075z}x'[rq\rs;CoqaAl\u00044,4\u00169\u0007p,=rg^b(\r",
         "1\u0013md\u0007{-[c|za{MHw\u0000G(\u00102y(yh/sx%a\u001eX}-7On\u0010l_\u001ce\u000b&DV e\u0013\u001c:-58\u001e>CJ\n\\l1kE\u0019|h\u001bBq'{\u0014<x~\bA\t'G\\\u001f\\\r<Sv=e\u000f$9z\u0007V\nZ~+>t\u001a\u001eoD\u001a|)[r\u0015C;7\u000fl|\u0011i+Q\u0002zB{mQf$\u001biia",
         "Ky\"kHp\u0019:2:,h[)b{\\GLg<{ePHA'k@LNk/xUG\n8\r}K`LH4anl\u0016l>fJg\u0016f\u001f:jW:e\u00130VNKl%nbG\u0017\u007f\u001aDrk&E={W<\u0005n\u0019fP7-W4Ywo\bB0]eU&}\u0016EG1\u0016c\u001c\u0001\u00152\u0017k1hG`\u000b5_8B<\u0010k30T4\u001e\u0005",
         "{rqss\t)1a\"\u0017\u0011k\"IRw6(lFv-\u0014\u0016>U#t&#Inb+\u0012}2g^[3\u001dQ@Dk8wC0%tMwiCYp7;6Qrh\u001b86V}P\u000e\u0003E1c]\u0015yk`%i0\u001fpj{m/\u000b3a@{1vj^@W(\u001dUHBP0\u0001eH\u0019+\u00056rg '\u0017ve\f yE ``(oM.\u000e",
         "}_6[7\u0012 ])R^\u001eo\u0010\u000bHe\u0015\u0005}ow`\u001a\u001a\u0005\u0011l\u0012G>z\u0011`<Cr^l\u00118F\u0011PiB\f\u001e\u001ab'D\u0007\u0006y\u0000\u001bE9</\u0007/K04\u0005v*C7?.L\u000fy\u001b!\u001b\u0000n[#\u001f*{1w8\n!L,v:\u0004/{\u001bq>$<e\u001b\u001845xLn)gD#R8@5\u0016?\fV\u00100J$R:\u0018&B*<",
         "9[`b\u0001Dh^z,>\u00185\u001de;R*hZ?d>\u0007:\u001ag @\u00125\u00188\\C\u0019&\u0019n5UGh_\u0005",
         "zKMi% v\u0012A;Wu;\u0001z7\u000fuoq\u000e\u0018\u0016-Ph|2oBJay\u000f3_qa{,\bvrml\u00123@sQ]\f\u0019Y,k^8\u0018AXkI\u0002)\\Nt|\u0003&bUik4\u0007\\.\u0012\u0000k\u0005KqdI\u0003fNzPQ\r\u0015s{\u001dV7\u000f-q@}2:^wBrR9rtP\ro6o'N0",
         "VWzN-5IF-\r\u0017h\u000b\u0004\u0006sNHzk\u0000z~h\u001cg\u0010~.uY\u0016={r7]u?E~4\u0017B\u0012EF5B\u0010\n\u0005z7aV'\u000feILG\u0006IVrhx\u000epQIWo\u001c[ET\u001eq%D/5@W}lJmXh\u000b\t|VBe+T.HeU\u001cHzrwt~5.2GF.\\|`[\u0018@\fy<@F,\u0004o4N(",
         "3~wq}\u0018<g`.\u001a\u00181xi,v*g<1w*}1owp}\u00105a` \u001a\u0012d{3{~L=i7KuE#>9/+\u001c1:\t$\"\u0002f4mz{\u0010b\u0004f1dG;ai(s\u0018\\",
         "5\u000foq8R!R+0@\u0006hB\u001a3\nY\u0014%\tu\u007f\u001e\r\u0003\u00000<1*+#,q( 3\u000b\r>^\u0016\u0005\u0001*\u001e\u0019\u001e#\f\u0011\u001c\u0005\u0006<\u0003w\u001c(\u000b\u00140/%?>\n\u001d=>(&\u0003\u001d%.\u001a\u000b$\u0003r}\u001cu?\u000b\u00152\u001e\u007f\t<2:\u00188\u0004 28,t\"!1\t \u0016\u0016\u0016Oy\\$\u0000?&+\u000e8^Qv\u007f\u0003*\u00008$-\u001ftn",
         "k_\n-\bK6V\b#y]?W\u001d=y\t+\n\u0014z\u0010L`X\u001bG",
         "79\u0013\u00199\u0017/4\\\u0014\u0000\u0017<)A\u000e{\u0000Qn\u0013\u0014n\u00038<A\b0mhhL\u001an\u0004::PD\u0000",
         "_yC[x\u0011\u0003|\u0019Y\u007fi\u0003m\rK>0&}e\u0000c\u000f\u000b0\u0010Bn0\t\u001d[Y\\.\u0017-c}@\u0016%\nyyB\u0006;0\u0011cB/&\rYY:8\"y{\u0004Z\u0018< ]vQ\u0000\\\u0010X~XX$\u001d\u001a\u000bgQ\u0007$]\u0007}\u0013\u0003{\u001bwg.\f\u001dP\ne :\u001c\u0018Yx\u0004Z\rn@\u0003\u0005\u0004'ZV|\u0014\u001e(L;:V\u0006/ORh\u0004\u001aq!\u0004sY\u0006|HA8\u000b\tA",
         "$tWFLAuqM\bs\u001d(2R\u001f\u001f/xt\u000fFBx't\\IO\u001c\u007f\"W\u001fs\u0017?0\b\u001f\u0016\u0018&'WxJ\u0016t)\\\u0014B\u0000|'2",
         "v\fq\u0019\u0016>$OaHr&f\\A=\u000b'&)cI\t#\u000eJIO(%'@g4C)\u000eOc\u0016\b \u0013\u0012V\u000fI\u001et>a\u0002I\"{\rML/2\u0007\u0011AJ\u0016!,3G(\u0013-\b9c\u0016\u000e\u001b\u0015\u00152\u0010->,\u00173\u0001\n\u0006v;g\r#153k6+\u007f\u0005\u001ag\u0013+$*6LsK|*\u001eb\u001a\u0019.6@\fJ\u001cr-\u001e`B\nz#p",
         "=T.f\u0006fo\u0017>7b~-\u0004:L\u0019 \\u2B+iJW.nR^`W\u000f\\\u0018P~v/h\u0006|0e\u0011U\u0018^f\u0016b3#~\\O1KY@Yu.h]JeU3~-c<\u0018\u00176\u001dR}S)L)T=s+s,coB6n,YEk\u001fP\u0000U0T\u000b<\u0001iPrc\f^jpT85Rx0CS5]{oF:g\u000fg1(jbS|oDbt[r\u0001",
         "oX0\u0000i7!\u0004w\u000b\u0019<=\u001cj\u000bu\u000ej\\7U$Y*\u0002q\u000ee'?\rsQ\u0019",
         "W\u001a%jYlS\u00142:>dW\r;6RV\u0003Ia`>lQ\u000f`6Sh_\u00180Q",
         "\u0015}\u0012\u0004kO\rp]\tRO\u001em@\u0013)X9bQ\u0004)5J,M\u0007<\\\u0018~QYR\fLsC\u0007;^\u001eo\u001di",
         "?\u000bn\u0010C5b\u0002l\u001e20h\ntz[/>\u000er\u0007UymT\u0010",
         ":\u00190~)i&\n$)Y3dZ\u00057\u001b6\u0007\u0011\u0017>\u0007(\u001a0:*c'\u0010\u0016\u0015\"\u0010\u0012\u000b\u000bs<\u0007\r2'\u0000~<66Kp\n0'\u0003N\u0014!f=\"09\u0017?&vL%\u0019i\u001978s\u000f\u0007g\u0018M68\b?:(\t\u0006\u00036+*6\u0015$-u6\u0016.a\u0007\u0011L\b\u0019\b:&\u0010\u0013E`8y\u0011%)h.q\u001fK",
         "pn\u0013\u0013\u0016T a\u0017\u000b{L,l\u0018\u0019\u0012@\u0015b\u0018\t\u0016&reM\u0013\u0015JzsE\u001d{",
         "J\u001bsG{:\u0004\u001ep#})Z~\u0014a!c\u001d\u0019:a\u007f\u007f\u001c\u001c\r^j~\u0007_1I|?H\u0017\rlEI7{\u0011yWI7f\u0002\u0019\"<4w\u0011\u0018s5Fx#_qT\u0013X\u0004BE::\u001fsnv{Jgt\u0012~oGXyh%H\u000ej\u001a\u001f$H'{\u0015RZ^Lg\u0014\u001dFu\t|H\u001a'e\u0018H!HuyF&r^~bIIsIx;v",
         "]\u001b~T|V\u0013\u001e}0zEM{$\u000bq/ \u001f\u001b\u000e~0Xa\u0000|#\u0014'a\fR'X\u0003\u001c}V\";\r\u0019.bz0?W(ibS]k)WX\u0005Z_'^P/+Z/Y[\u0004\u0011\u007f\u0015uE1]\u001e7M{\u0000&A\u001bVn\u000b\u0011\\\u001aT`\u0005&k\u001dP@\u00168ktZQR\u0011\u001eE\t \t\u000fH,[r\u0015Q&|^.\u000e\u000fJtH&\u0000a",
         "_H/8\u000bG\u0002J01bKM\u0007%;\u0000l\u000ep\u0010\u0001;O3Kp;'p\u001e{\u0017\u0015\t_\fh31\r\u0017$t\u000b\u0018\u0000C\\t3\b9@/tu-!E\u001bZ+\u00172J(\u0017\u0017'3\u00139Y\u00150!g\u000em~\u0018\bV%d(1:P,R-\n\"@\u0001A\u0015\u0015\u0007\u0011\u001abp\u0015=k&T+J[\u0011\u0001E!#\tC\u001d\u001bOs\f\u001f\u0006E#{\u001a\u0017\b+",
         "\u0000\fd|wANP#w\u0007JRH>wkx\u0004\nb-9/\u0005I8w8@\u0004^>.\u0007\u0010O\u0004>-nU\u0004V1\u0010",
         "G5)DN\u0012F<)StHO/uD\u0018z\u0018h)\u0013M-\u001b=$D\u001aA\u0013+,Jt\u0012Rcu\u001e\u001dW\u00191z#",
         "gyZ!,#&:\u001bk\u0016!7oh\u0006f(!\rX\"*4f<s\u001e\\6`\ft>N\u0007y\u0006s\u0010&\u0015p{\u001a\u001bx ]s\u001a;];X9J\tz\u001c\\\u001bw\u0011u\u0000 '\u0017&L{a\nH\u001cm\u0002azt\u001ff-{\u0006Vc&\u000f\\\u0002oc_\u0015I~\u0014\u000bm\u0007\u007f~C0\\*D{n[/**$D7'<\"**",
         "<\u0006\fI\tMa\u000f\u000eGxQw.\u0017[\u0004A\fZ\u001c\u0012\u001f^`R\n\u001a\u00110",
         "W;i`Be\u0019g.k2n\u0005\u007f3k^\\R8h5\u0002\u000b\u0007;,6\u0002oYb>22",
         "\"[9\u0005\u001d0.Bj\u0006|kr\u0015X\u001f7l\u001bdK \u001cS=dh\u0001\u0007I`e1;\u001fk?cq\u001c;|ggX3L@\u001eG\\\u001b\u001fd\u001fiZ\u001dCg\u0013}m433\u0013\u0003:\u0013\u001aG:Hg\u0004\u0019@\u0011~9O\u0017P:^pF@^7BEG-O\u0012fS8#~\u0001\u0004X;FI\u0003X1\u007f\u001fw;Y8\u000e\u0005p/A\u0001FCn0Wh\u0014\u0011rn98\u0011Mi0U0\u0007Eg^",
         "Y\u0013r=?\u0019[\u0003`#\\\u001d\u0012R\u007f\u007f\u00058\u0002:4\":\u0015OOv/\u0005\u0017b\u0004m\u001d\u001b\tR<I\u0001#;u&M\u00033%ONW\u0003\u001a8r\u0006m{\r<\u0006$0\u001b-\"_\u0002B\u00105Bo\u0007J\u0019m:bE?&d\u0019[\u00023<&\u001d\u0004DC&\u001b\u0012b\u000f>$\u0015$cGm91Dr1tB3@AD?&m\u0019S@\u000f-d\u0007\u0004Nks=\u0015\u0000~02l\u0018\u0003\u0017uy>\u0017>",
         "\u000fk,z<&A7kqL-]/vq \u001f\rc/*L'\b,,&(yQ>(\u0016#pOi&r})]m\u0016yt7\ncr'-%\u000eS)f|(\r:l-.'0",
         "l2\\id_\"n\u001bb\u0014T>v\u0006bxfi1]<+1<2\u0019?$Ubk\u000b;\u0014",
         "\u000b\u001bn\u0007\u0016\rEG)\ff\u0006Y_4\f\n4\u000e\u001fdQVc\rMe\f\b\u000f\u0005[m\u0002f",
         "A>\"FN{E05\u0016)sA)<\u001aEA\u0015mfE){G+g\u001aD\u007fI<7}D}Rn;\u0010@sE>\\",
         "x{{M\u001e`6'<Fnk*?!F\u0002Y|}}\u001cQ\u000e}>'FQa|)!\u001fn17s!\u001c\u0007t|!.!"
      };
      i = var4;
      String[] var5 = new String[136];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Float";
      var5[11] = "java/lang/Void";
      var5[23] = "java/lang/Double";
      var5[29] = "java/lang/Long";
      j = var5;
   }
}
