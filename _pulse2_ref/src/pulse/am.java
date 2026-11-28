package pulse;

import aethereal.NativeMethodLookup;

final class am extends Exception {
   private final am.a a;

   am(am.a var1, String var2) {
      super(var2);
      this.compiled$init$5e8b4e62$136(var1, var2);
   }

   am(am.a var1, String var2, Throwable var3) {
      super(var2, var3);
      this.compiled$init$5e8b4e62$137(var1, var2, var3);
   }

   native am.a a();

   native String b();

   static {
      NativeMethodLookup.lookup(am.class, 132);
   }

   static enum a {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l,
      m,
      n,
      o,
      p;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(am.a.class, 131);
         compiled$clinit$68f1429f();
      }
   }
}
