package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.screen.slot.SlotActionType;

public class MioType0895 implements MioContract0709 {
   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1142 var1) {
      ClientPlayerInteractionManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      int var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.syncId;
      int var3 = -1831174251;
      MioType1142 var2 = var1;
      int var10002 = var2.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var3);
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      SlotActionType var8 = SlotActionType.SWAP;
      byte var7 = 40;
      int var6 = var10002;
      int var5 = var10001;
      ClientPlayerInteractionManager var4 = var10000;
      var4.clickSlot(var5, var6, var7, var8, (PlayerEntity)var9);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1142 var1) {
      ClientPlayerInteractionManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      int var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.syncId;
      int var3 = -1831174251;
      MioType1142 var2 = var1;
      int var10002 = var2.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var3);
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      SlotActionType var8 = SlotActionType.SWAP;
      byte var7 = 40;
      int var6 = var10002;
      int var5 = var10001;
      ClientPlayerInteractionManager var4 = var10000;
      var4.clickSlot(var5, var6, var7, var8, (PlayerEntity)var9);
   }

   @Override
   public MioType1142 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Item[] var1) {
      Item[] var2 = var1;
      int var10002 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
      int var4 = -1867425045;
      int var3 = var10002;
      return new MioType1142(MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var3, var4), 40);
   }
}
