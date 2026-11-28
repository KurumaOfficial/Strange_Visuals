package pulse;

import aethereal.NativeMethodLookup;

public enum iY {
   a,
   b,
   c;

   private final String e;
   public static final String[] d;

   private iY(String var3) {
      this.compiled$init$5e8b4f46$1196(var1, var2, var3);
   }

   public native String a();

   public native boolean b();

   public static native iY a(String var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(iY.class, 1109);
      compiled$clinit$5e8b4f46();
   }

   private static native String[] buildTypeNames();
}
