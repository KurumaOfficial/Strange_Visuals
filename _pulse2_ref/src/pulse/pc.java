package pulse;

import aethereal.NativeMethodLookup;

public class pc {
   private final pb a;

   private pc() {
      this.compiled$init$5e8b5029$1634();
   }

   public static native pc a();

   public native pc a(String var1, pc.a var2);

   public native pc b();

   public native pb c();

   static {
      NativeMethodLookup.lookup(pc.class, 1531);
   }

   public static enum a {
      a,
      b;

      private final int c;

      public native int a();

      private a(int var3) {
         this.compiled$init$68f7eea6$1633(var1, var2, var3);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(pc.a.class, 1530);
         compiled$clinit$68f7eea6();
      }
   }
}
