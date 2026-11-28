package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class i {
   static final int a = 120;
   private final List<e> b;
   private i.a c;
   private int d;

   i(List<e> var1) {
      this.compiled$init$72889f73$20(var1);
   }

   public native List<e> a();

   native void a(List<e> var1);

   public native int b();

   native void c();

   public native boolean d();

   private static native boolean a(e var0, e var1);

   private static native boolean a(String var0, String var1);

   public native i.a e();

   native void a(i.a var1);

   public native boolean f();

   static {
      NativeMethodLookup.lookup(i.class, 19);
   }

   public static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(i.a.class, 18);
         compiled$clinit$72de9370();
      }
   }
}
