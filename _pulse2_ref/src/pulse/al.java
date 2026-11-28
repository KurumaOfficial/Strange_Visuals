package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import java.util.regex.Pattern;

final class al {
   static final String a = "https://www.google.com/search?q=";
   private static final String[] b;
   private static final Pattern c;
   private static final Pattern d;
   private static final Pattern e;
   private static final Pattern f;
   private static final Pattern g;
   private static final Set<String> h;
   private static final String[] i;
   private static final String[] j;
   private static final Set<String> k;

   private al() {
   }

   static native al.b a(String var0);

   private static native boolean h(String var0);

   private static native String a(String var0, String var1);

   static native boolean b(String var0);

   private static native boolean i(String var0);

   private static native al.b j(String var0);

   private static native String k(String var0);

   private static native boolean l(String var0);

   static native boolean c(String var0);

   static native boolean d(String var0);

   static native String e(String var0);

   static native boolean f(String var0);

   static native String g(String var0);

   static native String a(String var0, int var1);

   static {
      NativeMethodLookup.lookup(al.class, 130);
      compiled$clinit$5e8b4e61();
   }

   static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(al.a.class, 128);
         compiled$clinit$68f13ede();
      }
   }

   record b() {
      private final al.a a;
      private final String b;

      b(al.a var1, String var2) {
         this.compiled$init$68f13edf$133(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native al.a a();

      public native String b();

      static {
         NativeMethodLookup.lookup(al.b.class, 129);
      }
   }
}
