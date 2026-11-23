package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;

public class MioType1379 implements MioContract0709 {
   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1142 var1) {
      int var3 = -1831174251;
      MioType1142 var2 = var1;
      int var10000 = var2.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var3);
      int var5 = -213459677;
      int var4 = var10000;
      MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var4, var5);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1142 var1) {
      int var3 = -1831174251;
      MioType1142 var2 = var1;
      int var10000 = var2.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var3);
      int var5 = -213459677;
      int var4 = var10000;
      MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var4, var5);
   }

   @Override
   public MioType1142 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Item[] var1) {
      Item[] var3 = var1;
      int var10000 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3);
      int var5 = -1867425045;
      int var4 = var10000;
      int var2 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var5);
      if (var2 == -1) {
         Item[] var6 = var1;
         var2 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      }

      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var8 = ((PlayerEntity)var7).getInventory();
      return new MioType1142(var2, var8.getSelectedSlot());
   }
}
