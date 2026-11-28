package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;

public final class gX {
   private static final EnumMap<gX.a, gX.b> a;

   private gX() {
   }

   public static native gX.b a(gX.a var0);

   public static native void a(gX.a var0, gX.b var1);

   public static native void b(gX.a var0);

   static {
      NativeMethodLookup.lookup(gX.class, 891);
      compiled$clinit$5e8b4f07();
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gX.a.class, 889);
         compiled$clinit$68f3ae04();
      }
   }

   public static final class b {
      public float a;
      public float b;
      public float c;
      public float d;
      public float e;
      public float f;
      public float g;

      public b(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.compiled$init$68f3ae05$970(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(gX.b.class, 890);
      }
   }
}
