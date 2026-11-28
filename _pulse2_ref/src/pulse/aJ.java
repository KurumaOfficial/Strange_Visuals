package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;

public final class aJ {
   public static final String[] a;
   private static boolean b;
   private static final Set<String> c;
   private static final Map<String, aJ.a> d;

   private aJ() {
   }

   public static native boolean a();

   public static native void a(boolean var0);

   public static native boolean a(String var0);

   public static native void b(String var0);

   public static native aJ.a c(String var0);

   public static native void a(String var0, String var1);

   static {
      NativeMethodLookup.lookup(aJ.class, 166);
      compiled$clinit$5e8b4e3f();
   }

   public static final class a {
      private String a;
      private boolean b;
      private boolean c;
      private aJ.b d;
      private final Set<String> e;

      public a() {
         this.compiled$init$68f0bf3c$193();
      }

      public native String a();

      public native void a(String var1);

      public native boolean b();

      public native void a(boolean var1);

      public native boolean c();

      public native void b(boolean var1);

      public native aJ.b d();

      public native void a(aJ.b var1);

      public native void e();

      public native boolean b(String var1);

      public native void c(String var1);

      public native Set<String> f();

      static {
         NativeMethodLookup.lookup(aJ.a.class, 164);
      }
   }

   public static enum b {
      a,
      b;

      private final String c;

      private b(String var3) {
         this.compiled$init$68f0bf3d$194(var1, var2, var3);
      }

      public native String a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(aJ.b.class, 165);
         compiled$clinit$68f0bf3d();
      }
   }
}
