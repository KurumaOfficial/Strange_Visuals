package me.mioclient;

import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.util.crash.CrashException;

public class MioType0440 implements MioContract0709 {
   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1142 var1) {
      int var3 = -1831174251;
      MioType1142 var2 = var1;
      int var10000 = var2.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var3);
      int var5 = 1660868427;
      MioType1142 var4 = var1;
      int var10001 = var4.m$$QpGM29HSU8xuyeg2hitbZSCa2gHenQ1f1yQZuxnhppZ3lAOWTSUW8fHvvTjiZZKegoV6y44QJcV4pbteOsBj1yaW4ZDtgsc0E(var5);
      int var8 = -1023718069;
      int var7 = var10001;
      int var6 = var10000;
      MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7, var8);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1142 var1) {
      int var3 = 1660868427;
      MioType1142 var2 = var1;
      int var10000 = var2.m$$QpGM29HSU8xuyeg2hitbZSCa2gHenQ1f1yQZuxnhppZ3lAOWTSUW8fHvvTjiZZKegoV6y44QJcV4pbteOsBj1yaW4ZDtgsc0E(var3);
      int var5 = -1831174251;
      MioType1142 var4 = var1;
      int var10001 = var4.m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY(var5);
      int var8 = -1023718069;
      int var7 = var10001;
      int var6 = var10000;
      MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7, var8);
   }

   @Override
   public MioType1142 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Item[] var1) {
      int var2 = 6;

      for (Item var6 : var1) {
         Item var9 = var6;
         if (!ActionComponent.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var9)) {
            return MioType1142.m$$JFPi7iynUD0VGvZqbDz0VuGAG1VLGgnJd354DBNbtU4Vu4l1XWuDaq2SAGWm8JGfNC3gm2Sqi7dj6Pzjyv81EN6Ls6vdof120;
         }

         Item var10 = var6;
         ComponentMap var10000 = var10.getComponents();
         ComponentType var12 = DataComponentTypes.EQUIPPABLE;
         ComponentMap var11 = var10000;
         if (((ComponentsAccess)var11).get(var12) instanceof EquippableComponent var7) {
            EquippableComponent var13 = var7;
            EquipmentSlot var14 = var13.slot();
            var2 = 8 - var14.getEntitySlotId();
         }
      }

      Item[] var15 = var1;
      int var16 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15);
      return new MioType1142(var16, var2);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
