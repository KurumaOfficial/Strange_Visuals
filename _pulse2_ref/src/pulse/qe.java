package pulse;

import aethereal.NativeMethodLookup;

public enum qe {
   a,
   b,
   c;

   final String d;
   final float e;
   final float f;
   final float g;
   final float h;
   final boolean i;

   private qe(String var3, float var4, float var5, float var6, float var7, boolean var8) {
      this.compiled$init$5e8b504a$1729(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static native String[] a();

   public static native qe a(int var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(qe.class, 1624);
      compiled$clinit$5e8b504a();
   }
}
