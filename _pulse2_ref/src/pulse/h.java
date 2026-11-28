package pulse;

import aethereal.NativeMethodLookup;

public final class h {
   private final h.a a;
   private final long b;
   private String c;
   private i d;
   private String e;
   private boolean f;
   private String g;

   h(h.a var1, String var2, long var3) {
      this.compiled$init$72889f72$18(var1, var2, var3);
   }

   public native boolean a();

   public native long b();

   public native String c();

   native void a(String var1);

   public native i d();

   native void a(i var1);

   public native String e();

   native void b(String var1);

   public native boolean f();

   native void a(boolean var1);

   public native String g();

   native void c(String var1);

   static {
      NativeMethodLookup.lookup(h.class, 16);
   }

   public static enum a {
      a,
      b;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(h.a.class, 15);
         compiled$clinit$72de8faf();
      }
   }
}
