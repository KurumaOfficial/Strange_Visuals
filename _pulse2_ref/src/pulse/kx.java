package pulse;

import aethereal.NativeMethodLookup;

public enum kx {
   a,
   b,
   c,
   d,
   e,
   f;

   public static final kx g;
   private final String h;
   private final String i;

   private kx(String var3, String var4) {
      this.compiled$init$5e8b4fa3$1321(var1, var2, var3, var4);
   }

   public native String a();

   public native String b();

   public native String c();

   public native String d();

   public static native kx a(String var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(kx.class, 1235);
      compiled$clinit$5e8b4fa3();
   }
}
