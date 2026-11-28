package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;

public enum dO {
   a,
   b,
   c,
   d;

   public static final dO[] e;
   private final String f;
   private final Color g;

   private dO(String var3, Color var4) {
      this.compiled$init$5e8b4ea1$517(var1, var2, var3, var4);
   }

   public native String a();

   public native Color b();

   public native boolean c();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(dO.class, 470);
      compiled$clinit$5e8b4ea1();
   }
}
