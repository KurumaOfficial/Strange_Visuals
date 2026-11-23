package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.crash.CrashException;

public enum MioEnum1332 implements MioContract1193 {
   NONE("None", var0 -> false),
   BREACH("Breach", var0 -> {
      ItemStack var2 = var0;
      RegistryKey var1 = Enchantments.BREACH;
      return MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2);
   }),
   DENSITY("Density", var0 -> {
      ItemStack var2 = var0;
      RegistryKey var1 = Enchantments.DENSITY;
      if (MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2)) {
         int var3 = -414119848;
         if (MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var3) > 3.0F) {
            return true;
         }
      }

      return false;
   }),
   SMART("Smart", var0 -> {
      int var1 = -414119848;
      if (!(MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var1) > 3.0F)) {
         int var3 = -983183308;
         MioType1463 var2 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         if (var2.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var3) > 1) {
            ItemStack var7 = var0;
            RegistryKey var6 = Enchantments.BREACH;
            return MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6, var7);
         }
      }

      ItemStack var5 = var0;
      RegistryKey var4 = Enchantments.DENSITY;
      return MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4, var5);
   });

   private final Predicate<ItemStack> m$$JHQkdoLBI5N2OF2iLp1o2VFvwfLcmz2zjPtcsxTOQEjFcIVmqaQjfhcAV8P5kWsl0NLrKOdxMuwpg1RGIezyNyJpv1Siuq5cH;
   private final String m$$855Svx1KkW4LUqYzMBzqhmb3kDgkby2WeVmRRXpnujBrqL7aROK8E5dlzcSSmQAogA569Btxgviphg04Vreb349vqGJ3RHSEB;

   MioEnum1332(String var3, Predicate<ItemStack> var4) {
      this.m$$JHQkdoLBI5N2OF2iLp1o2VFvwfLcmz2zjPtcsxTOQEjFcIVmqaQjfhcAV8P5kWsl0NLrKOdxMuwpg1RGIezyNyJpv1Siuq5cH = var4;
      this.m$$855Svx1KkW4LUqYzMBzqhmb3kDgkby2WeVmRRXpnujBrqL7aROK8E5dlzcSSmQAogA569Btxgviphg04Vreb349vqGJ3RHSEB = var3;
   }

   @Override
   public String getName() {
      return this.m$$855Svx1KkW4LUqYzMBzqhmb3kDgkby2WeVmRRXpnujBrqL7aROK8E5dlzcSSmQAogA569Btxgviphg04Vreb349vqGJ3RHSEB;
   }

   public boolean m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(ItemStack var1) {
      ItemStack var3 = var1;
      Predicate var2 = this.m$$JHQkdoLBI5N2OF2iLp1o2VFvwfLcmz2zjPtcsxTOQEjFcIVmqaQjfhcAV8P5kWsl0NLrKOdxMuwpg1RGIezyNyJpv1Siuq5cH;
      return var2.test(var3);
   }

   // $VF: synthetic method
   private static MioEnum1332[] m$$JXAxCdQbS0FbhBQKLarSrB3nTEAMwSKW2X9IuJDWIGC6D41O2LKzsaI5Ngescpcmtd49lwIztrD7jjJLnMGQg1z2ukjb25Bxn() {
      return new MioEnum1332[]{NONE, BREACH, DENSITY, SMART};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
