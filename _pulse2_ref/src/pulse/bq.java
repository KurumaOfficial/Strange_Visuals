package pulse;

import aethereal.NativeMethodLookup;

public enum bq {
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h;

   private final int i;

   private bq(int var3) {
      this.compiled$init$5e8b4e85$292(var1, var2, var3);
   }

   public native int a();

   public static native bq a(int var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(bq.class, 253);
      compiled$clinit$5e8b4e85();
   }
}
