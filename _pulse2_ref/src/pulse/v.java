package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.regex.Pattern;

public final class v {
   public static final String a = "<hidden>";
   public static final String b = "<user>";
   public static final int c = 400;
   private static final Pattern d;
   private static final Pattern e;
   private static final Pattern f;
   private static final Pattern g;
   private static final Pattern h;
   private static final Pattern i;
   private static final Pattern j;
   private static final Pattern k;
   private static final Pattern l;
   private static final Pattern m;

   static native String a(String var0);

   private static native boolean a(v.a var0, String var1);

   public static native List<String> a(List<String> var0, v.a var1, String var2, int var3);

   public static native String b(String var0);

   static native boolean c(String var0);

   public static native List<String> a(String var0, boolean var1);

   private v() {
   }

   static {
      NativeMethodLookup.lookup(v.class, 49);
      compiled$clinit$72889f80();
   }

   public static enum a {
      a,
      b,
      c;

      public static native v.a a(String var0);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(v.a.class, 48);
         compiled$clinit$72dec43d();
      }
   }
}
