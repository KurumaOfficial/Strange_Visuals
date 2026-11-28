package pulse;

import aethereal.NativeMethodLookup;

public final class dC {
   private boolean a;
   private dC.a b;
   private dC.a c;
   private int d;
   private long e;

   public dC() {
      this.compiled$init$5e8b4e95$497();
   }

   public native boolean a();

   public native void a(boolean var1);

   public native dC.a b();

   public native void a(dC.a var1);

   public native dC.a c();

   public native void b(dC.a var1);

   public native void d();

   public native void e();

   public native void a(String var1, String var2, String var3);

   static {
      NativeMethodLookup.lookup(dC.class, 451);
   }

   public static enum a {
      a,
      b,
      c;

      private final String d;
      private final String e;

      private a(String var3, String var4) {
         this.compiled$init$68f20212$496(var1, var2, var3, var4);
      }

      public native String a();

      public native String b();

      public static native dC.a a(String var0, dC.a var1);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(dC.a.class, 450);
         compiled$clinit$68f20212();
      }
   }
}
