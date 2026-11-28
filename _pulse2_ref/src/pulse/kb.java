package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.ItemStack;

public final class kb implements jY {
   private static final String b = ".dat";
   public static final int a = 20;
   private static final Pattern c;
   private static final int d = 40;

   private kb() {
   }

   private static native Path b();

   private static native Path g(String var0);

   private static native RegistryOps<Tag> a(Provider var0);

   public static native String a(String var0);

   public static native List<kb.a> a();

   private static native int a(Path var0);

   public static native boolean b(String var0);

   public static native boolean c(String var0);

   public static native Map<Integer, ItemStack> d(String var0);

   public static native boolean e(String var0);

   private static native Path c();

   public static native String f(String var0);

   public static native boolean a(String var0, String var1);

   private static native void b(Path var0);

   public static native boolean b(String var0, String var1);

   static {
      NativeMethodLookup.lookup(kb.class, 1187);
      compiled$clinit$5e8b4f8d();
   }

   public static final class a {
      public final String a;
      public final int b;

      a(String var1, int var2) {
         this.compiled$init$68f5a50a$1269(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(kb.a.class, 1186);
      }
   }
}
