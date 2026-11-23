package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.crash.CrashException;

public record MioType0253(MioType0550 a) implements MioContract1352, MioContract1416 {
   @Override
   public void m$$6RTDLQZAQRH6L7TXZImuLFTUgPC4HYMx4Zy9KStKunruKuOiGi9g5UmjocXeeBJ1KBqzQRsmCvy6nbNyJtyIUGYDtDwC9l1Px() {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager != null) {
         MioType0550 var5 = this.a;
         int var1 = var5.m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf();
         MioType0550 var6 = this.a;
         int var2 = var6.m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g();
         MioType0550 var7 = this.a;
         int var3 = var7.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE();
         MioType0550 var8 = this.a;
         SlotActionType var4 = var8.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz();
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         SlotActionType var13 = var4;
         int var12 = var3;
         int var11 = var2;
         int var10 = var1;
         ClientPlayerInteractionManager var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var9.clickSlot(var10, var11, var12, var13, (PlayerEntity)var14);
      }
   }

   public MioType0550 m$$mgrR40i9zcyDIJynKOamjUgYZs86gMYsjx1CvPKdlM9qYXTSSwkEaJlXloa5c4GHLhNRHSaRafLpD4WsCtX7lKiszIIYkpiKz(int var1) {
      return this.a;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
