package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;

public final class mc {
   private static final String a = "нерушимая клетка";
   private static final String b = "нерушимая стена";

   private mc() {
   }

   private static native md a(String var0);

   private static native md a(Component var0);

   private static native String a(CompoundTag var0, String var1);

   private static native String b(String var0);

   static {
      NativeMethodLookup.lookup(mc.class, 1339);
   }
}
