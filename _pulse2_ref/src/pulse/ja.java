package pulse;

import aethereal.NativeMethodLookup;

public enum ja {
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h;

   private final String i;

   private ja(String var3) {
      this.compiled$init$5e8b4f6d$1198(var1, var2, var3);
   }

   public native String a();

   public static native ja a(String var0);

   public static native String[] b();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(ja.class, 1111);
      compiled$clinit$5e8b4f6d();
   }
}
