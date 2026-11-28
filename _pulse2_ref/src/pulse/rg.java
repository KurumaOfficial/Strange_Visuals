package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

public final class rg {
   static final String a = "cooldowns";
   private static final int b = 370;
   private static final long c = 18500L;

   private rg() {
   }

   static native long a(CompoundTag var0, long var1);

   static native void a(CompoundTag var0, Minecraft var1);

   static native List<rg.a> a(CompoundTag var0, Map<Integer, ItemStack> var1, long var2);

   private static native long a(long var0);

   static {
      NativeMethodLookup.lookup(rg.class, 1710);
   }

   public static final class a {
      public final String a;
      public final ItemStack b;
      public final long c;
      public final long d;

      a(String var1, ItemStack var2, long var3, long var5) {
         this.compiled$init$68f8e668$1839(var1, var2, var3, var5);
      }

      public native long a(long var1);

      public native float b(long var1);

      static {
         NativeMethodLookup.lookup(rg.a.class, 1709);
      }
   }
}
