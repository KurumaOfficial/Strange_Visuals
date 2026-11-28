package pulse;

import aethereal.NativeMethodLookup;

public enum iG {
   a,
   b,
   c,
   d,
   e,
   f;

   private final String g;
   private final String h;
   private final String i;

   private iG(String var3, String var4, String var5) {
      this.compiled$init$5e8b4f34$1165(var1, var2, var3, var4, var5);
   }

   public native String a();

   public native String b();

   public native String c();

   public static native iG a(String var0);

   public static native iG b(String var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(iG.class, 1079);
      compiled$clinit$5e8b4f34();
   }
}
