package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0681 implements MioContract1193, MioContract1416 {
   NONE("None"),
   NORMAL("Normal") {
      private static final long c = -3505548855297564938L;

      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, Runnable var2) {
         int var4 = (int)c;
         int var3 = var1;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var3, var4);
         Runnable var5 = var2;
         var5.run();
      }
   },
   SILENT("Silent") {
      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, Runnable var2) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
         int var3 = var5.getSelectedSlot();
         int var7 = -1456070922;
         int var6 = var1;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var6, var7);
         Runnable var8 = var2;
         var8.run();
         int var10 = -1456070922;
         int var9 = var3;
         MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var9, var10);
      }
   };

   private final String m$$d1lFESdEwnwszaYMaeYvhXfAcjPAxX6LMfkLXzDLZmJmnKvuAhpvVRj9yVWG99848KZzEqGSJbNgGIZPWWkBSMkT4U2VD26tw;

   MioEnum0681(String var3) {
      this.m$$d1lFESdEwnwszaYMaeYvhXfAcjPAxX6LMfkLXzDLZmJmnKvuAhpvVRj9yVWG99848KZzEqGSJbNgGIZPWWkBSMkT4U2VD26tw = var3;
   }

   @Override
   public String getName() {
      return this.m$$d1lFESdEwnwszaYMaeYvhXfAcjPAxX6LMfkLXzDLZmJmnKvuAhpvVRj9yVWG99848KZzEqGSJbNgGIZPWWkBSMkT4U2VD26tw;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, Runnable var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var4 = ((PlayerEntity)var3).getInventory();
      if (var4.getSelectedSlot() == var1) {
         Runnable var5 = var2;
         var5.run();
      }
   }

   // $VF: synthetic method
   private static MioEnum0681[] m$$6SeY5ON76yh6KkjXwgKdZVA64hVDrvcaBeUfjIZEG9hrUl3MqQKGgPWRDT4CRFrn6UtAfv0jdhPyYrh1BpQAkpGsApEXphYM8() {
      return new MioEnum0681[]{NONE, NORMAL, SILENT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
