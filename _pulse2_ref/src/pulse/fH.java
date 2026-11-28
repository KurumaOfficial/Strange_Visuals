package pulse;

import aethereal.NativeMethodLookup;

public final class fH {
   private static fH.a a;
   private static Runnable b;

   private fH() {
   }

   public static native void a();

   public static native void a(fH.a var0, Runnable var1);

   public static native void b();

   public static native void c();

   static {
      NativeMethodLookup.lookup(fH.class, 724);
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f,
      g;

      private final int h;

      private a(int var3) {
         this.compiled$init$68f2fd95$771(var1, var2, var3);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(fH.a.class, 723);
         compiled$clinit$68f2fd95();
      }
   }
}
