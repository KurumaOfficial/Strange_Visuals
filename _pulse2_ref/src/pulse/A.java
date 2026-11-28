package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.ItemStack;
import org.json.JSONObject;

public final class A {
   public static final String a = "save";
   public static final String b = "delete";
   public static final String c = "activate";
   public static final String d = "rename";
   private static final String e = "none";
   private static final int f = 60;
   private static final int g = 12;

   private static native iz a();

   private static native String b();

   private static native boolean c();

   private static native String a(String var0);

   private static native int b(String var0);

   private static native String a(ItemStack var0);

   static native S a(JSONObject var0, P var1);

   private static native String c(String var0);

   private static native String d(String var0);

   private static native boolean d();

   public static native p.a a(String var0, String var1, String var2);

   public static native boolean b(String var0, String var1, String var2);

   private static native boolean e(String var0);

   private static native boolean b(String var0, String var1);

   public static native String c(String var0, String var1, String var2);

   public static native boolean a(String var0, String var1);

   private A() {
   }

   static {
      NativeMethodLookup.lookup(A.class, 57);
   }
}
