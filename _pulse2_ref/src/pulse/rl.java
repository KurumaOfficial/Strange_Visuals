package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;

public final class rl {
   private static final rl b;
   public static final long a = 20000L;
   private static final long c = 3000L;
   private static final long d = 4194304L;
   private final Map<Integer, rl.a> e;
   private final Map<Integer, Long> f;

   private rl() {
      this.compiled$init$5e8b5070$1848();
   }

   public static native rl a();

   public native rl.a a(int var1);

   public native void b(int var1);

   private native void c(int var1);

   public native void a(int var1, String var2, boolean var3, boolean var4, long var5);

   public native void b();

   private static native ItemStack a(RegistryOps<Tag> var0, Tag var1);

   private static native CompoundTag b(CompoundTag var0);

   private static native String a(String var0);

   private static native String a(JsonElement var0);

   private static native RegistryOps<Tag> a(Provider var0);

   public native void a(Set<Integer> var1);

   public native void d();

   static {
      NativeMethodLookup.lookup(rl.class, 1718);
      compiled$clinit$5e8b5070();
   }

   public static final class a {
      public final Map<Integer, ItemStack> a;
      public final List<rg.a> b;
      public final boolean c;
      public final long d;
      public volatile long e;

      a(Map<Integer, ItemStack> var1, List<rg.a> var2, boolean var3, long var4, long var6) {
         this.compiled$init$68f8f92d$1847(var1, var2, var3, var4, var6);
      }

      public native boolean a();

      native void b();

      static {
         NativeMethodLookup.lookup(rl.a.class, 1717);
      }
   }
}
