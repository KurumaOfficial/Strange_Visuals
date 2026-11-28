package pulse;

import aethereal.NativeMethodLookup;

public enum kz {
   a,
   b,
   c;

   private final String d;

   private kz(String var3) {
      this.compiled$init$5e8b4fa5$1323(var1, var2, var3);
   }

   public native String a();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(kz.class, 1237);
      compiled$clinit$5e8b4fa5();
   }
}
