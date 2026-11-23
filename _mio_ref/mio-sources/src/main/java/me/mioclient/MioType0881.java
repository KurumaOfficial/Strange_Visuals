package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;

public class MioType0881 implements MioContract0709 {
   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1142 var1) {
      int var3 = -1831174251;
      MioType1142 var2 = var1;
      int var10000 = var2.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var3);
      int var5 = 1002650110;
      int var4 = var10000;
      MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var4, var5);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1142 var1) {
      int var3 = 1660868427;
      MioType1142 var2 = var1;
      int var10000 = var2.m$$QpGM29HSU8xuyeg2hitbZSCa2gHenQ1f1yQZuxnhppZ3lAOWTSUW8fHvvTjiZZKegoV6y44QJcV4pbteOsBj1yaW4ZDtgsc0E(var3);
      int var5 = 1002650110;
      int var4 = var10000;
      MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var4, var5);
   }

   @Override
   public MioType1142 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Item[] var1) {
      Item[] var3 = var1;
      int var2 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3);
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
      return new MioType1142(var2, var5.getSelectedSlot());
   }
}
