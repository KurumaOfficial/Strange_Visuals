package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity.AnimationStage;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.state.State;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class HighJumpModule extends Module {
   private static AntiCheatModule m$$oO8M7S8eZhf2dMraKSGLktMuDXydKvG0PAAgKSTclyHRPNQQGPhU7QmDLYuI8bSQGFK3Y5VhmtaU400ADI6Lqpg82Yo4m6o3L;
   private MioType0042 m$$iAwvTHmr8YCu7DFrvt97jZ4xocxy2gWp6zyuohjM3n3hkVe7r0WdPmhcrIpK8QhoqamID9459BX3IZMEpfiBzYJ9qBaZvccAL;
   private MioType0042 m$$FI2bGaxHAg6VFsSn839DW4Hy3JdXd3yKp1q9oS8NP5xjTfmHAbRBr2b8JYD2N5yq5uRvD4RCUnvpgmaQ3ftC1n8ZinIxwZqhc;
   private MioType0042 m$$EXLU89pYP8RjtrqXek3wpLoCmiErqzdeBouBteBysY6bHc4mCGqr4NYGip7KYANBIqZqI2qXiG3b7K8hKagxpDkCTCs6BY8aS;
   private MioType0042 m$$z5nioVIIq5sG40mmzXolax8w57Z24auJ3WxhQzXPp2QVf2Iq5OsrMr05AgNrih7AWLUMVE1RYIII1lPVXi9AjamyuEKkQef1B;
   private int m$$tHyTI6IU3T0eXLkvEewdZfnuDpPMC2DuRIoEaPcq1mkrlrNjBDtL80MqirMyLFEb6AlSxGfz8pRsNJFsAOhH1kIaiI8G3jTl1;
   private boolean m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh;
   private boolean m$$GphdmxIuEjUcWmtykltMJ1aNxRsYjpuPU7uJ4YecncUbEKnsQhCWXWif9hiZFZ0u26zXNo0OH6bYTr7OUYjL6N9vIoRXIqqse;
   private static int protectionSeed = -16625980;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public HighJumpModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      HighJumpModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @Override
   public void onDisable() {
      HighJumpModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ;
      }
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$iAwvTHmr8YCu7DFrvt97jZ4xocxy2gWp6zyuohjM3n3hkVe7r0WdPmhcrIpK8QhoqamID9459BX3IZMEpfiBzYJ9qBaZvccAL;
      HighJumpModule.MioEnum0779 var2 = (HighJumpModule.MioEnum0779)var1.getValue();
      return var2.getName();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1005 var1) {
      MioType0042 var2 = this.m$$iAwvTHmr8YCu7DFrvt97jZ4xocxy2gWp6zyuohjM3n3hkVe7r0WdPmhcrIpK8QhoqamID9459BX3IZMEpfiBzYJ9qBaZvccAL;
      HighJumpModule.MioEnum0779 var3 = (HighJumpModule.MioEnum0779)var2.getValue();
      switch (var3.ordinal()) {
         case 0:
            MioType1005 var5 = var1;
            HighJumpModule var4 = this;
            var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
            break;
         case 1:
            int var8 = -1225033291;
            MioType1005 var7 = var1;
            HighJumpModule var6 = this;
            var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7, var8);
            break;
         case 2:
            int var11 = 2056318497;
            MioType1005 var10 = var1;
            HighJumpModule var9 = this;
            var9.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10, var11);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      int var7 = -1277092663;
      boolean var6 = false;
      HighJumpModule var5 = this;
      boolean var2 = var5.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var6, var7) != null;
      int var10 = -1277092663;
      boolean var9 = true;
      HighJumpModule var8 = this;
      boolean var3 = var8.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var9, var10) != null;
      if (!var2 && !this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh || !var3) {
         this.m$$tHyTI6IU3T0eXLkvEewdZfnuDpPMC2DuRIoEaPcq1mkrlrNjBDtL80MqirMyLFEb6AlSxGfz8pRsNJFsAOhH1kIaiI8G3jTl1 = 0;
      }

      if (this.m$$tHyTI6IU3T0eXLkvEewdZfnuDpPMC2DuRIoEaPcq1mkrlrNjBDtL80MqirMyLFEb6AlSxGfz8pRsNJFsAOhH1kIaiI8G3jTl1 > 0 && var2) {
         if (!this.m$$GphdmxIuEjUcWmtykltMJ1aNxRsYjpuPU7uJ4YecncUbEKnsQhCWXWif9hiZFZ0u26zXNo0OH6bYTr7OUYjL6N9vIoRXIqqse) {
            int var11 = 1063809712;
            float var4 = 0.908F;
            AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
            int var13 = -780296236;
            AntiCheatModule var12 = var10000;
            if (var12.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var13)) {
               int var14 = 1065353216;
               var4 = 1.0F;
            } else if (this.m$$tHyTI6IU3T0eXLkvEewdZfnuDpPMC2DuRIoEaPcq1mkrlrNjBDtL80MqirMyLFEb6AlSxGfz8pRsNJFsAOhH1kIaiI8G3jTl1 == 1) {
               int var15 = 1065781035;
               var4 = 1.051F;
            }

            double var10002 = var4;
            double var21 = 0.0;
            double var19 = var10002;
            double var17 = 0.0;
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var16).addVelocity(var17, var19, var21);
            ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            long var24 = 4619567317775286272L;
            if (((Entity)var23).getVelocity().y >= 7.0) {
               this.m$$GphdmxIuEjUcWmtykltMJ1aNxRsYjpuPU7uJ4YecncUbEKnsQhCWXWif9hiZFZ0u26zXNo0OH6bYTr7OUYjL6N9vIoRXIqqse = true;
            }
         } else {
            ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            long var27 = -4626998257160447590L;
            this.m$$GphdmxIuEjUcWmtykltMJ1aNxRsYjpuPU7uJ4YecncUbEKnsQhCWXWif9hiZFZ0u26zXNo0OH6bYTr7OUYjL6N9vIoRXIqqse = ((Entity)var26).getVelocity().y > -0.2;
         }

         this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
         MioType0042 var29 = this.m$$z5nioVIIq5sG40mmzXolax8w57Z24auJ3WxhQzXPp2QVf2Iq5OsrMr05AgNrih7AWLUMVE1RYIII1lPVXi9AjamyuEKkQef1B;
         Boolean var30 = (Boolean)var29.getValue();
         if (!var30) {
            this.m$$tHyTI6IU3T0eXLkvEewdZfnuDpPMC2DuRIoEaPcq1mkrlrNjBDtL80MqirMyLFEb6AlSxGfz8pRsNJFsAOhH1kIaiI8G3jTl1--;
         }
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1005 var1) {
      MioType0042 var2 = this.m$$EXLU89pYP8RjtrqXek3wpLoCmiErqzdeBouBteBysY6bHc4mCGqr4NYGip7KYANBIqZqI2qXiG3b7K8hKagxpDkCTCs6BY8aS;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         int var4 = -1661869041;
         if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var4)) {
            return;
         }
      }

      MioType0042 var5 = this.m$$FI2bGaxHAg6VFsSn839DW4Hy3JdXd3yKp1q9oS8NP5xjTfmHAbRBr2b8JYD2N5yq5uRvD4RCUnvpgmaQ3ftC1n8ZinIxwZqhc;
      Float var6 = (Float)var5.getValue();
      float var8 = var6;
      MioType1005 var7 = var1;
      var7.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var8);
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1005 var1, int var2) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var6 = ((Entity)var4).getBoundingBox();
      ClientWorld var5 = var10000;
      Stream var12 = ((BlockView)var5).getStatesInBox(var6);
      Predicate<BlockState> lambdaLocal8 = var0 -> {
         BlockState var1x = var0;
         return ((AbstractBlockState)var1x).getBlock() instanceof FenceBlock;
      };
      Stream var7 = var12;
      boolean var3 = var7.anyMatch(lambdaLocal8);
      if (var3) {
         int var9 = (1041931161 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 16777216;
         float var11 = Float.intBitsToFloat(var9);
         MioType1005 var10 = var1;
         var10.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var11);
      }
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType1005 var1, int var2) {
      int var7 = ((-659653035 + var2 >>> 5 | -659653035 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      boolean var6 = true;
      HighJumpModule var5 = this;
      BlockPos var3 = var5.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var6, var7);
      if (var3 != null) {
         BlockPos var9 = var3;
         ClientWorld var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         ShulkerBoxBlockEntity var4 = (ShulkerBoxBlockEntity)((World)var8).getBlockEntity(var9);
         ShulkerBoxBlockEntity var10 = var4;
         if (var10.getAnimationStage() == AnimationStage.CLOSED) {
            int var13 = ((1305557068 + var2 >>> 15 | 1305557068 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
            BlockPos var12 = var3;
            HighJumpModule var11 = this;
            var11.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O(var12, var13);
         } else {
            int var14 = (1048576511 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 16777216;
            float var16 = Float.intBitsToFloat(var14);
            MioType1005 var15 = var1;
            var15.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var16);
         }

         this.m$$GphdmxIuEjUcWmtykltMJ1aNxRsYjpuPU7uJ4YecncUbEKnsQhCWXWif9hiZFZ0u26zXNo0OH6bYTr7OUYjL6N9vIoRXIqqse = false;
         this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = true;
         MioType0042 var17 = this.m$$FI2bGaxHAg6VFsSn839DW4Hy3JdXd3yKp1q9oS8NP5xjTfmHAbRBr2b8JYD2N5yq5uRvD4RCUnvpgmaQ3ftC1n8ZinIxwZqhc;
         Float var18 = (Float)var17.getValue();
         this.m$$tHyTI6IU3T0eXLkvEewdZfnuDpPMC2DuRIoEaPcq1mkrlrNjBDtL80MqirMyLFEb6AlSxGfz8pRsNJFsAOhH1kIaiI8G3jTl1 = var18.intValue();
      }
   }

   private BlockPos m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(boolean var1, int var2) {
      int var6 = (1711027585 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      List var7 = MioType1312.m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg(var6);
      Iterator var3 = var7.iterator();

      while (true) {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            return null;
         }

         Iterator var9 = var3;
         BlockEntity var4 = (BlockEntity)var9.next();
         if (var4 instanceof ShulkerBoxBlockEntity var5) {
            ShulkerBoxBlockEntity var11 = var5;
            HighJumpModule var10 = this;
            if (var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((BlockEntity)var11)) {
               ShulkerBoxBlockEntity var12 = var5;
               if (var12.getAnimationStage() != AnimationStage.CLOSED || var1) {
                  ShulkerBoxBlockEntity var13 = var5;
                  BlockState var10000 = ((BlockEntity)var13).getCachedState();
                  EnumProperty var15 = ShulkerBoxBlock.FACING;
                  BlockState var14 = var10000;
                  if (((State)var14).get((Property)var15) == Direction.UP) {
                     BlockEntity var16 = var4;
                     return var16.getPos();
                  }
               }
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockEntity var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var2).getEntityPos();
      BlockEntity var3 = var1;
      BlockPos var4 = var3.getPos();
      Vec3d var10001 = var4.toCenterPos();
      int var7 = -701744804;
      Vec3d var6 = var10001;
      Vec3d var5 = var10000;
      float var9 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6, var7);
      int var8 = 1065353216;
      return var9 <= 1.0F;
   }

   private void m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O(BlockPos var1, int var2) {
      BlockPos var8 = var1;
      List var3 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
      List var9 = var3;
      Direction var10000;
      if (var9.isEmpty()) {
         var10000 = Direction.UP;
      } else {
         List var10 = var3;
         var10000 = (Direction)var10.getFirst();
      }

      Direction var4 = var10000;
      BlockPos var11 = var1;
      Vec3d var23 = var11.toCenterPos();
      double var14 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Direction var13 = var4;
      Vec3d var12 = var23;
      Vec3d var5 = var12.offset(var13, var14);
      MioType0042 var16 = this.m$$z5nioVIIq5sG40mmzXolax8w57Z24auJ3WxhQzXPp2QVf2Iq5OsrMr05AgNrih7AWLUMVE1RYIII1lPVXi9AjamyuEKkQef1B;
      Boolean var17 = (Boolean)var16.getValue();
      int var6 = var17 ? ((1487449728 + var2 >>> 15 | 1487449728 + var2 << 17) ^ var2 >>> 4) - protectionSeed : 1;

      for (int var7 = 0; var7 < var6; var7++) {
         Hand var24 = Hand.MAIN_HAND;
         BlockHitResult var19 = new BlockHitResult(var5, var4, var1, false);
         Hand var18 = var24;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19);
         MioEnum0366 var22 = MioEnum0366.INTERACT;
         Hand var21 = Hand.MAIN_HAND;
         MioType0038 var20 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
         var20.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var21, var22);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00c1\u00bf\u00b7\u00df\u0083\u0012\u0014\t\u00a1\u0083\u0085!\u00fa\u008f\u00bf\u00e7\u00ba\u00fe{1x\u00c1",
         "\u0002\u009df\u009f\r\u00e3\u00cf\u00d7"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -3987989904671295364L,
         4430752715984389262L,
         2522117528038048005L,
         9054449276410729998L,
         7526394451921640890L,
         -4923078313550549296L,
         -7721516378796681252L,
         5345388083025499154L,
         1737268207982635150L,
         -8751595619015564752L,
         -3071671083223745929L,
         -3005109365022463215L,
         -737981643653188385L,
         4869140346117037976L,
         4191173122403145097L,
         6690200955994776286L,
         9186170609979564875L,
         -7823887033238378016L,
         7729970502441179145L,
         -1448018821557011461L,
         -3404844921429904123L,
         -5819277618251530924L,
         3553006630210726560L,
         -1292298783637279359L,
         7065456118920249068L,
         6320047282872324168L,
         -1982545618434589763L,
         -3078850536146232897L,
         -8255723246252556758L,
         -6024910731368491220L,
         -8174649669717607714L,
         5837025758473310643L,
         1996042880554270872L,
         5603874966168984699L,
         -5147003727720929652L,
         -8053415658306005219L,
         1891105772571000689L,
         7715153883863675241L,
         5326477188751085386L,
         3332443626072085993L,
         1872714713563570533L,
         -3943746404264533138L,
         7981022791886913746L,
         5278046574431844602L,
         7344761186344259834L,
         7214296096325469351L,
         -5547209032292321869L,
         -8049638531341170117L,
         -5171879781515220733L,
         7191937174174680776L,
         -4873726311301603282L
      };
      g = var2;
      Integer[] var3 = new Integer[51];
      h = var3;
      long[] var4 = new long[]{
         1502822285833040503L,
         7714142777732175825L,
         3743083738845599209L,
         7908489529277035995L,
         -2256685200204088040L,
         3711664897083576697L,
         9196456900861243076L,
         8418321936732655750L,
         6740246984211480207L
      };
      i = var4;
      Long[] var5 = new Long[9];
      j = var5;
      Object[] var6 = new Object[]{
         "\u000eZr\u001a\u0001s\u0010RhUfr\u0001Ie\u000f@t",
         "88E=\u0018637Try88<P(",
         "\u0002<\u000f2ch\u0002<\u0018nog\u0018w\u0018por\u001f\u0006I*61",
         "I@\u0000U\u0000\u001cI@\u0017\t\f\u0013S\u000b\u0017\u0017\f\u0006TzFL[L",
         "k\u001ff\u000fc&`\u0010w@\u000e%l\u000eq\u001c,(m\u001b",
         "\t.3?3\u0006\u0007't74\u001dJ&9v\b'Q\u0011E>\":P\u001ds\n13\\9$?\u0002\u000bP\u001e|\b?\u0007 \u0019O*?\u001b %W\u0000\u0017\u001e\u00028*7?'\u0015-q\u000bm\u0019\n\u0018+\n3?69zf\r\u001e>\r{:\u001e\\4~yd\u0019\u0003Q\u001dE\u0010*\u000e\f\bS7*.\u0016\u0007N=\u0010/\u0005s\u007f\n2",
         "\u0012!U'[\u0000\u0012!B{W\u000f\bjBeW\u001a\u000f\u001b\u0013<\u000e_",
         boolean.class,
         "oO\u0000K\t\u0000oO\u0017\u0017\u0005\u000fu\u0004\u0017\t\u0005\u001aruFSV^",
         "o/\f\u001d\u0001Ta&K\u0015\u0006O,'\u0006T\u0003PEy\u0013\u0005\"T0%\u0010\u0003!Wf\u0003L\u001c\u0006]O%o% o:&i8P}u+s;\u0004x::jF#Wx\u0003h3*PO\fQI<Jw9l\u0016.Rd|K\u001a?a4<O\u0006\u001fUz#c\u001d\u0019UX;L8;u`~S\t\u001blP\"C#/",
         int.class,
         "fhgof5x`} \u0004)\u007f}",
         "eC[x~\u0016eCL$r\u0019\u007f\bL:r\fxy\u001de G",
         "/Qc\r|^/QtQpQ5\u001atOpD2k%\u0015#\u0000eW{BbD\u001e\u0006!\u0011)",
         "qV.a\u001cgqV9=\u0010hk\u001d9#\u0010}llm{G",
         "\u0005adaFE\u0005as=JJ\u001f*s#J_\u0018[\"{\u0018",
         double.class,
         void.class,
         "m\u001ciF\u0005\nf\u0013x\ti\th\u0011zFE",
         "\u0002Q[4xK\t^J{\u0010K\u0007QY",
         float.class,
         "6\u0019p<\u001eK8\u001074\u0019Pu\u0011zu#\u001c/;\u000f\u001e\u001bJj5l2-V\f=)7\rC)\u0017f88om+g%?p\u0002\r\u0017$$k,;\u0010\u0002-v0=g\u001b/H\u001c\u0006\u0012\u0005$Fb\u000b1c\u0013]#.=(DR\b=6\"2\u001c5\u001a&\u00172U9\u0017\b3\u001b\u0014\b0m7'J\n\r5\b#",
         "`%6N\fWk*'\u0001fT\u007f&,J",
         long.class,
         "=@;e3+3I|m40~H1,j\u0013\u001e\u007faRi%\u0015O,\u007fi}b\u0017}c\u0016>:UAF\f+c`]O\u00124\"BfF)-)hYk3\t\nU~}\u0000*hM%{n,\u0014I'Y;\u0011$qS<\u001b/\u001fFqx\u001cv\nvMM\u0002\u0014\u0019},N\u0013\u000f\u001f\u001d#o+<=JrA>",
         "\u0012y\u0019 ><\u001cp^(9'Qq\u0013i\r\u000b7Ob>%f3PE{\r?.NYz\u0002\u0017%]A~!;%ev>g\u00145(s4\u00100\u0019kp43\u0003\nP\u000f\u0017\u0006\t%R\u000f\u000bd\u0005GUg~d\u0011\u0005j\u000e&\u0014\u000b8Hf.e\t\rRo$4#\u0006Fp)3$2lV<=#1Z[ \u000e",
         "p!D!7\u0012p!S};\u001djjSc;\bm\u001b\u0001=lC",
         "\u000bT9kQ\u0015\u000bT.7]\u001a\u0011\u001f.)]\u000f\u0016n~|\nI",
         "N5|Xb\n@<;Pe\u0011\r=v\u0011d\u0012['j\u00059?H\u0018![N\u0015[<$M?\u0017Wh1vE*Y\u0011\u0017|\u007f @<4Lr\u0007a2\n\u0002bT@?=_h\u000bR`?pIT\u0011=\u0013YO\u000b\u0012;\u0014\u0001@\u0004s>'Fy\u0012l\u0018\u0010w`/B\u0005bA9-\u0012i Pq2[*9yx",
         "}\u0004X\u000f\u0015r}\u0004OS\u0019}gOOM\u0019h`>\u001e\u0012M+",
         "Qv2D%&_\u007fuL\"=\u0012~8\r|\u0007{\\{A<\u0019v\\O|\u000b\u0002rfK@\u000b\u0019rZe\u0018\u0000(s`l^\r\u001d}C{b\n\u000fYyd]&:s\u007f[l \u0011S\"fGx3XqKN \u000bi!KB\u0004\u001f^IWp6:jwU` ,rTE`'\f\u000fT.\u0019\u0007|\fRwo~",
         "Zj\u0002:9GTcE2>\\\u0019b\bs\u0014\u001bzx{`=Roe\\nfy\u000e?~\u00079Kv:e`\u0011_Y8@a\u0004oNA@\u001e:_\u0007f\u001b\u00079Fd^Aff\u001b\u0002@\u001deem\u0007vM\u0016\u001coYNI\u0011\u001ezgf\u001b>\u0005dZ|k\u0016\u0004\u001f\u0000{}0\u001bq\u0004{i\u0011'FUwu8a",
         "\u0012nW2HS\u001cg\u0010:OHQf]{{X'@<(VP\u0005Q2\f\u0010[\u0016D\u0003\u001cFS\f:;\u0012\u0011[\u0012~8\u0011\u0015e*m\u0014\u000bdV\u001e2\u0000\u0014XQ>s<\u0006VHJ{\u001a)p}<h\u000f\u000epPGC2\u0016r]\u0019?>\f`w2S\r&u\u000fLE\fj`x8a\u0017\u0016mn;D\noW",
         "2[=FX%<RzN_>qS7\u000fk\u0002m\u000et|[.'Kqh~<kw\"\u001f`\u0001\u0006\f@^V\u000f3\nqF\u0001y/r+{S'5pEAp21_B`u0iYxJ`\u0001\rxF\u0013Z>\u0011tR\u0018}81z|L{\r\u0007xj`Y\u000e,T]ZI\b*q|@y\t;w*\u001eb",
         "\u0018Le\b\u007fD\u0006D\u007fG\"E\u0000Hr\u0004\u007fb\u0006_v\b<",
         "bm\u001b[]n|e\u0001\u0014\u0015nfo\u0019S\u001cu&\\\u001f_\u0017rkm\u0019_",
         "O\u0018\u000b\u001a8 O\u0018\u001cF4/US\u001cX4:R\"I\u0007m",
         "6!+Ejp6!<\u0019f\u007f,j<\u0007fj+\u001bmX?",
         "=}\u0000D\u001b\u00113tGL\u001c\n~u\n\r\u001d:fV\u001c_\"\u0017\u001f*~N9+*uMf\u0001(4zt\u00197F2^{\u001a#*hHiH\u0019\u0013*qfp65\u001eia\u001c65\u001eb\u0019M\u0016Ia*l|J\u001a\u001c\\AH\b)\u0016QB\u0010\u0002O*mDM 1\u001cbl\u007f\u0006\u0016\u001d\u007f\u001bs6*ik}\\$",
         "\u000eDWeG_\u000eD@9KP\u0014\u000f@'KE\u0013~\u0011y\u001e\u000e",
         "\\\tJ\rj&R\u0000\r\u0005m=\u001f\u0001@DJ\u0010\b&/\u0012b\u007fC+W\u0014P(bU\u00068n\u001aR.\u0002:d\u001c\t=2\u0017O\u0001rZ\u0010+Q\nF;(\u0010ex`=+UM\u0004eZ+*W1T<\u001dYE\u0007D^5\f5\u001c\u0004.W*r\bI\u001f'&i/g\n\u0016)m(u&\t86\u0005a?\u0010-{",
         "x*5\u0019d[v#r\u0011c@;\"?PHwb\n~\u0018F\u0002Z\"^Gasz+J\u0012C\f#\b\u007f\u001ftegxl\u00008Zw<s\"Dq[)}3O{Wxn\u001eO{M\u000b|\u001elgf.O3LcP8rL@}D-p5G\u0003'(s\";ma\u001fQ\u0018jR!\u001a,9AQAv^9L",
         "+\u0019}F~4%\u0010:Ny/h\u0011w\u000fE\u0015s&\u000bGo\br*=s|\u0001~\u000ejFO9r)2qr5\u0002.\u0001Sr)\u0002\u0012\u0019yZ, \u000fdNr\u00157\u001a?r +(/es~\r\u0014\u000e4\u001f@,\u001c:5CSn\u0016I7\u001dT1s*\u000big<.?\u001dNg\u001c40\u0000D]\u001d'D1s\u007f\u007f+Xw\u007f_\u0002%&fEC5/\u00148J\u007f23:\nzz\u001f4(5\u001fr.t8\u0010zc\u001f(\f2[`\u001a\u0005\u001b\u001eZ$22\t\t\u001bbj1\u001f\t\u0012@6\u000b?\na'\b2K&B@9#3\u0000RF\u0003\u0017.>et0\u001c\u000f\u001eDF/\u0015\u001a%X l\b>:f",
         "\u0002~y\u00062\t\tqhIO\u0011\u001ava\u0000",
         "\u0014\u0005>\u0014W\u0005KF\u007f\u001f:\u0010\u0014\r\u0005\u0019F\u0012\u0012|'\u0014EE\u001dA&\bU\u000brAz\u0010\u0003\u001f\u0012\u00122L\u0000y",
         "\ta\u0012\u000fB1Pd\u0015\u000b>n\r\"\u001f\u000bR\\_eF\\\u000f\u000b\t/\u0001\bFy\t5C\t>",
         "ig@f\u0019:0bGbeem$Mb\tW=g\u0013?ej`\"\u0017;Zyp4C\u0005\u000f`zb\u0013:\u001cpl6-o\u0005z:f\u0012|\u0015lnXGy\u000b9:>Hf\u0007c\u0000",
         "\u0010r)v\u0001{\u0019\u007fqJ\u0019r\u0003a\u0012;\u001fcI,($Cxs",
         "Kl>\u001fP:Ra!\u0011?>Mf9\u0010V=75a\u001fE+\\e!O\u0000Y",
         "\u0019:yi_\f\u000e8>a>\u0003\f~'bR1[3z9\u0000f\u0019e{8N\u0017\u001f`{w>\u0000\u0018|#hB_[=(\u0005",
         "b!Cp.\u0019g=\u0015*\u0017\bh3o k\u0012R(k%p\u0000rO\u001ax~\u0013|$J8.V\u000e\"H,*U6~O~ii",
         "fe:\u0000\u0000e?`=\u0004|:b&7\u0004\u0010\b2jmR|'hfj\u0013\r!mf%c",
         "1\u0012q=W3(\u001fn38? \bQ=]=M\t&%_ !\u0006t5\bP",
         "^2mVSPI`n\u000blM\u001c&A\u0007\u0016NRVG\u0015*g\u000163Z!L\\V@\u00052\u0011Z`n#,cZ:p\u0003WCJ3@_\u001cV~jV\u0007\rGs6k(5MpI:;\u0002\u0017]SP5 I^Pp%\u0010n}{{8WJ\u0000VQ \rIMJk70Q\u000fME*4N\\TFgS\u0011Ypx\f\u0003Q\t5\nZVH\tlj\t\u001e\u0014\n\n",
         "+1\u0015\u0007q\u0014j/Z\u0018Ov\u00146t7.O?-\u0018<r\u001d.\u000ez\"p}\t)A\u001d*\u001cm\u000eB\u0014>\u001c\t\u000e\u001f\u0006\u0006\u007f!\u0010u[0}\u0019\u0003L\r2@\u0012pOZ\u0001I\u001e)j\u001c\u0003^\t!x:\u0017_\u000f\u001e\u0014,\u000bA\u0010qG\u001c=Jl\rB;\u001fb>wt=\u000fO\u001a\tU_\u000fT0\u0002ef G,%K[=\u001a?/%YvM*<N\t6\u001doN",
         "\n,/P\u00009Jc(Qg2\u001dp\fl\u001c\u0010I\u0010'_\u001b+u\u0002xo&\u0005J\u001e\u000fn_%I\f\u0001\u001f\u001c\u001ai\u0004sG\u0007\u000e_3-\u001e*\bA:\u0015L:\u0013a=\tY=<U\u00031c\u0019<M,9_\\kT3tJVlO\u00107]\u0019\u0016rg1{\u001b=W<v{:9a\u0013$K\u001ejzg\u000f W%^g6D\u000b6@lH\u001f^>K.#O\u001en\u000e\\\"\\\tn\u000b:-C\u000541",
         "\u0017QN/c\u001aW\u001eI.\u0004\u0011\u0000\r@\u001f\u007fOq|H\u0011M\u0006g^T=41M^u\u000f~?S\u007fU;`\u0013\u001dlk\u0006~1K\u001f\u0018`E\u0011qFK\u0018?/t|T;;%H\\I-K\f\u0011\u0011me{=PZS\u001fO;\u0010zQ J\fBKL=J6hbe\u0003f:\u001d]qog\u0006}{\u0019_aK^DP3f\u0015W\u0019)`=\u001dVSB0}M\u0013!C#jM\u0016GL<f\u0017,",
         "`O\u0015~D+g\u0011\u001c#=\")\\\u0004ul%8>-ZS\u001a[>)KM(U-\r{o~[(\u000e%V<D\b\u0019W^\u001az(\u000egS%_7.\\Y\u001acJ\u0003Qm~NA,Iaxf\u0010\\xs-\\;\u0004ar\ry\u00019F`\u001b@)\u0003vs&W\u0014+DM\u0001c!\u0016wP\u0007j.(\u001bP*hM[#\f-:\u000egqA)<J\u0001~^%fp",
         "?E||R(:Y*&k95WD$\u000f%>+%t\u0002\"!@u4RgS",
         "qy\u001d\u0014\n\u001816\u001a\u0015m\u0013f%\nY46vMA\u0004\u000b\u001b;8\u0003\t4\u0019\u0016s\u0018;*\u0007&K<'\u00125\u0001Q8%\u0002+;9\"%+6\u0006q\u0018]<2rSE=\u001c,+u76\u0004L\u001bp??\\4\u00162J\u0000U\u0017/uF\u001a\u0017\u0013p36\u0000*\u001c\u0016xK\u0002$*\u00170\u0018\u001f\u0000J\u0006F\u0001d\bI8l\u0003\b\u000f\u001711z[T\u001f0{\u0011\u000b\u0014Ou\t\u0010\u0018\u0003Opo\u001f\u0007\u000f\u0015J",
         "\u0012\t\\\u0012\u0013\r\u0017K\u0005\u001ev\u0013Q\u001d\u001dG\n\u0015Wp\u0004AMNS\u0014\rL\u0015r",
         "\ris\u001a\u0004Q\u0012ew\u0019aKGti,\u0010\u00179#K]P\u001e\u000e\bQ\u001e\u0005|0$)\r_L$8#\f=J\u0006>+\u001a=T%\u001dv\nQa5\u0003x\u001c\u0018d0\tc#\u0013o\u001a\u0016wW1_9 |$\u0003u\u000b3y\u0004\u0006n5 w\u001d `.!p\b\u000f\u0016S\u0006b\u001d;w\u001b:\"\\\b\u007f&<Tg^\u0017\u0002\"`\f\u000eWRg\u0012Z[NR>r\t\u0013\u0012QX",
         "=\u001c'?\u0019\u00053\u0000$6\u007fP?\u001dG6\u001bB?ah?\u0003\u0005c[wc\u0018?",
         "w6\u0003IX`\u007f*MO9e?zE\u0003^|_\u000ez\u0000{Xi\u000by,\u0003=J\f@\u001bgqJ:@3foy:c0G<\u007f\u001c^;sPh6\u0004#Ak|\u0018P\u0016E~Q6Z\u000b\u0004zU*\u0002ID:o\u000e\u0005-AMk-\u0005=}{y*Z\u001fWJW?bH|Q.iR\tTnb\u001bmrXak+Y\b\b9i2?\u0016Cp}8RM]bcVU\u000eW9)0Z\u0011[c\u0013",
         "\u0018/RLJ-A*UH6r\u001cl_HZ@H \u0000\u001e\u0006\u0017\u0018aAKNe\u0018{\u0003J6",
         "k\tD&\u0014\u0014|\u000b\u0003.u\u001b~M\u001a-\u0019)#\n@suNa^A4\u0011\u0012r@JJI\u0011h^F;\b\u001esXz",
         "3T-a/+)Abm^4\u007f\u0007LB\u000f:\u0001\u0016v^803Hyb?,\u001dzIg\u0012+\u000fE,o#k\u001f`I~\u00127+Bh}\u0017\u001a<ni9?-.y(\u007fg.8y!];\u0014\u0018zR:\u0005-lVq]4<\u0014pa[\u000e\b\tNVi=\u0003(nw[\"\n=Uk=a\u0017\u0019JU\u0002?0+Vvxoh)O\u0010`cakJ m5o9+z~0hiMua<2S",
         "&UD\u0016$|f\u001aC\u0017Cw1\tq\u000f\u0011yvJh/y+^jd\u000f\u000f.$Am9\b{A\u0015g^\u0018\"%h|':yWJr\u0007|QzNm'\u000f*l\u0018\u001c\b<|eL\u001c\u0002\u0007JSbRV\u000eR}nd#r|F{\u001c\u001e2t#\u001cZ\u0003>JZ\\]\b!@,KE=,i^yEf~(}\u001cE\u0006-`!\u001f#Yz{gWH\t:+\"%\u0013\u0014,)cAO\u00072\"\u001d",
         "L\u000e,H<_\u001f\u0006}\u001eNO@\nw\u001a'Cy\u0004w\n#%\u001aWsN(EI\u001f/MN",
         "kxE\u0000_thhH\u00051(?kW\u0000]\u001ak.\tZ\rMh)I\u000eU36oN\u00171vhnVZ\f$<fSg",
         "0mS@O\u001bp\"TA(\u0010'1hpy\u001eY RlN\u0014k~]PI\bELmUd\u000fWs\b]UOGVmLd\u0013stLOa>dXM\u000bI\tvO\fM\u0011\n`O\u0005oM0@Lv\bs\t4`UoB\u0018LFEix,Qxr[K'pXSiT.ecO\u000f\u00173A|q0\u0014\u001apr\bAU\u0015kt4\r\u0012\u00152{T^ZI1\u001d",
         "0pWJ[Y52\u000eF>Ibu\"\u0017D]s\t\u001d\u0016B\u001c>3\u0002JY&",
         "'+\u0007u\u00156\"7Q/,(/\"\b8r//8\fDA+&x]|\u001d,t;a",
         ":_2\u0019\u001e9?\u001c \u0018&5l\u000f)(]k\u001d~!&o\"\u000b\\=\n\u0016\u0015!\\\u001c8\\\u001b?}<\fB7qn\u00021\\\u0015'\u001dqWg5\u001dD\"/\u001d\u000b\u0018~=\f\u0019\u0001$^ \u001ai(}\u0013\u0004RY\u0019<X:(m\u001f|x8\u0017h(.I%\nh\u0012\u0004`\f4D\u001eq_\u0018XE\"\u0011yphO!>G8\u001aO;|F@\u0001W.$[2\u0001Ml%#\u007fQO*2H/\u0011\u001fo@N-\u0005\u001blx\u0012*WXP",
         "e\u0018h\u000b\u000b}9\u000bv\u0000u|8\u0016gW\u0019NiT:\rE\u0019<\u001byT\rk<\u0001;Uu",
         "M]{?[FSC+z7\u001e\u0018\u0016U\u001dG\u0017\u000ete9\u000b\u000bIEN\u0005}\tOuI%o8V\u007fN\u000b\u0007*_\u0002'\u0000Y\u001fr\n' |\u0004w@w\u0012[#sbJ\nT?\u000f^*=mDNsu\u0007L=N\u0003I\u0004G\u0012T\u007fkx\u00070s{Rx~*f\u0007)\u0010L8P\u0007~+}\u0015k\u0002S@\nAT\u0003q Y\t\b\u0000\u0017",
         "O\u0010\u001amCoL\u0000\u0017h-3\u001b\u0003\bmA\u0001LAR2\u0011V\f\u001a\u00165Jf\u0014\u0004\b7-",
         "m^{oGPh\u001c\"c\"N)j%+^^R\u001az3\u001bI2I2o\u0018/",
         "\u00124P{\u000b:\u001b9\bG\u00157\n\u001d\u00067\t^La\u000b~\u0013>\u001f)W}u",
         "f)jcskkb*x\u0012w(~<D^j:l6qcKX>\u0015_tbJ\u0002(bkV?#\u0002cSK];\u0011fv-A1\u001eh._;\u000eo8}N\\\u000fhJN[B7\u001fxs/g\u000eiOYc:\u0016\u001dlSTf\"m9p_A)(jLNM\u001cn8U`<j/>[TH5\u000e\u0001\"`ki,e~subR>k)87-;)p4R",
         "}OS.#_<Q\u001c1\u001d\t}U>2B){\f;\u0005A6EY\u0004\u0002s3WM\r6A#Zl\u0002\u0013o6ow9\u0017^7?\u007f\u0006~q\fKZ\u001a\u0011\u007f\u000f9WX\u000eB0>w\\\u0005@\fb\b\b\ts?]\\_\u0017 \u0014LN\u001d=$SH['\u0002y |M<=q\u0005Gk-\u0002g\u0015}T\u0011Ol\u000fz\nRusSa0\t3sV<V\u0006,\u007f\f\u0006",
         "Z)W/PP\\!F)0[\n/G1\\i^j\u001fo\b>^<U1^\u0007],X40",
         "L\u00136XSg\u001eRb\u0005+:^Cr\u0000k\u0012\u0014\bSVE\u000e.%4X[> \u0004NaM\u0000C m\u0003d>3/=Ps\u001f1_igd43\u0010i]Y:,.J\\Qo\u000bUf\bq/\u0016=cb[6\u0019)6Y\u0014n+\u0005UYd\u0006\u001b1\u007fGj\u000f\u0002.gah\u001d\u0016\u001dFsU\u001fH\u001fb9\u0014f\u001b\u0015\u007fRD&KP\r\u0006RdN\nr\u0003\u0010=Bo",
         "eADmE'$N_ky34R_e\u0015\u0001`\u0017\u0007;GVi\\P9\u000725ON2y",
         "[8!QcfIb5O\fzR>%dmbN\u0004-bkc_<'.c}I3$\u0013~ Z9JDld\u000ffuW|r[X",
         "\u0001nr5hs\u0001t04\u0010d\u0005cl6|VT$6i.\u0001\u000bgjk-9\u0002bw*\u0010k\be6o/x\u0018sbQyp\u0016{t#yjTz\f",
         "m\u001aI\u0001@*-UN\u0000'!zFT\u0000@8\u001a2k\u0003e\u001c,7h/\u001dy\u000f0Q\u0018y5\u000f\u0006Q0x+<\u0006r3Yx: O8m\u0014-\n\u0015 _/9$A\u0015[:\u0014\nK\b\u001a>\u0010\u0016\u0013JZ~*2\u0014._\t.\u0011\u0014>c?<\u0016K\u001cI\u000e\u0012\u0003sKb\u0015kUC\nJ*''|qB{$\u000fW\u001dE%-R.\u001b[*oPH\u0014D&5j",
         "Vu\u0019\u0002\u0014\u0014P}\b\u0004t\u001f\u0006s\t\u001c\u0018-R6RBOzZ5\u0015B\u0004C\flQEt"
      };
      m = var6;
      String[] var7 = new String[88];
      var7[7] = "java/lang/Boolean";
      var7[10] = "java/lang/Integer";
      var7[16] = "java/lang/Double";
      var7[17] = "java/lang/Void";
      var7[20] = "java/lang/Float";
      var7[23] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "HighJump";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you jump higher.";
   }

   public enum MioEnum0779 implements MioContract1193 {
      PLAIN("Plain"),
      FENCE("Fence"),
      SHULKER("Shulker");

      private final String m$$JOKKtTIYC2bSnlBSLwp1nYKF8dAtbE7CIyUtEMbh1KQ4xFgxivS6vKsTknohzM5SXW8WmhTjFOXghVvu12dWZsr76uilw6MvU;

      MioEnum0779(String var3) {
         this.m$$JOKKtTIYC2bSnlBSLwp1nYKF8dAtbE7CIyUtEMbh1KQ4xFgxivS6vKsTknohzM5SXW8WmhTjFOXghVvu12dWZsr76uilw6MvU = var3;
      }

      @Override
      public String getName() {
         return this.m$$JOKKtTIYC2bSnlBSLwp1nYKF8dAtbE7CIyUtEMbh1KQ4xFgxivS6vKsTknohzM5SXW8WmhTjFOXghVvu12dWZsr76uilw6MvU;
      }

      // $VF: synthetic method
      private static HighJumpModule.MioEnum0779[] m$$KkkPN7kN9jampYmlxdwPa5KoJ63Ykys9jemB44vzMLGUbEuxAhJYnO5G6CtQSf6W5xi8lsrh7JpcDNM2NJjXAtrCUSoBv01IQ() {
         return new HighJumpModule.MioEnum0779[]{PLAIN, FENCE, SHULKER};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private HighJumpModule m$$NaZxztOO4FcbOBVJ7UcK2NSEo5sZNxlwotQtgpfidsDQEbvuwCkSktGBX2TOPp8bIbIdAYc0Xn9JCdS5u4P1LfpjcHeENPkmS;

      public VisibilityRule01(HighJumpModule var1) {
         this.m$$NaZxztOO4FcbOBVJ7UcK2NSEo5sZNxlwotQtgpfidsDQEbvuwCkSktGBX2TOPp8bIbIdAYc0Xn9JCdS5u4P1LfpjcHeENPkmS = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$NaZxztOO4FcbOBVJ7UcK2NSEo5sZNxlwotQtgpfidsDQEbvuwCkSktGBX2TOPp8bIbIdAYc0Xn9JCdS5u4P1LfpjcHeENPkmS.m$$iAwvTHmr8YCu7DFrvt97jZ4xocxy2gWp6zyuohjM3n3hkVe7r0WdPmhcrIpK8QhoqamID9459BX3IZMEpfiBzYJ9qBaZvccAL;
         return var2.getValue() != HighJumpModule.MioEnum0779.FENCE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private HighJumpModule m$$HbjmQukJ2UHz0aB2nAa5SdfXm26B8BoRaA6lyCjLI0CW9bN9Lkh28BvAI5QtlwL2sWWvMKOhttcfDbhCHlgFboSFyQcSmjLmF;

      public VisibilityRule02(HighJumpModule var1) {
         this.m$$HbjmQukJ2UHz0aB2nAa5SdfXm26B8BoRaA6lyCjLI0CW9bN9Lkh28BvAI5QtlwL2sWWvMKOhttcfDbhCHlgFboSFyQcSmjLmF = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$HbjmQukJ2UHz0aB2nAa5SdfXm26B8BoRaA6lyCjLI0CW9bN9Lkh28BvAI5QtlwL2sWWvMKOhttcfDbhCHlgFboSFyQcSmjLmF.m$$iAwvTHmr8YCu7DFrvt97jZ4xocxy2gWp6zyuohjM3n3hkVe7r0WdPmhcrIpK8QhoqamID9459BX3IZMEpfiBzYJ9qBaZvccAL;
         return var2.getValue() == HighJumpModule.MioEnum0779.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private HighJumpModule m$$TRWOdYiSJJk4FLzxeLyxp0tXDvUpkIKMFqHsyG1Ambl0kURsdKyTHdPNdnDdgsYkYeWNrACS4exbpZfWT15UsChw7KGJu4cEw;

      public VisibilityRule03(HighJumpModule var1) {
         this.m$$TRWOdYiSJJk4FLzxeLyxp0tXDvUpkIKMFqHsyG1Ambl0kURsdKyTHdPNdnDdgsYkYeWNrACS4exbpZfWT15UsChw7KGJu4cEw = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$TRWOdYiSJJk4FLzxeLyxp0tXDvUpkIKMFqHsyG1Ambl0kURsdKyTHdPNdnDdgsYkYeWNrACS4exbpZfWT15UsChw7KGJu4cEw.m$$iAwvTHmr8YCu7DFrvt97jZ4xocxy2gWp6zyuohjM3n3hkVe7r0WdPmhcrIpK8QhoqamID9459BX3IZMEpfiBzYJ9qBaZvccAL;
         return var2.getValue() == HighJumpModule.MioEnum0779.SHULKER;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
