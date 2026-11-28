package pulse;

import aethereal.NativeMethodLookup;

public final class e {
   private final e.a a;
   private final String b;
   private final String c;
   private final String d;
   private String e;
   private String f;
   private String g;
   private boolean h;
   private String i;
   private boolean j;

   e(e.a var1, String var2, String var3, String var4) {
      this.compiled$init$72889f6f$13(var1, var2, var3, var4);
   }

   public static native e a(String var0, boolean var1);

   public static native e a(String var0, String var1, String var2);

   public static native e a(e.a var0, String var1, String var2, String var3);

   public native e.a a();

   public native String b();

   public native String c();

   public native String d();

   public native String e();

   public native String f();

   public native String g();

   native void a(String var1);

   public native String h();

   native void b(String var1);

   public native String i();

   native void c(String var1);

   public native boolean j();

   native void a(boolean var1);

   public native String k();

   native void d(String var1);

   public native boolean l();

   native void b(boolean var1);

   public native boolean m();

   public native boolean n();

   public native String o();

   public native String p();

   public native String q();

   public static native String e(String var0);

   static {
      NativeMethodLookup.lookup(e.class, 11);
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l;

      public final String m;

      private a(String var3) {
         this.compiled$init$72de846c$12(var1, var2, var3);
      }

      public static native e.a a(String var0);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(e.a.class, 10);
         compiled$clinit$72de846c();
      }
   }
}
