package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;

public final class hc {
   private static final EnumMap<hc.a, hc.b> a;
   private static final EnumMap<hc.a, hc.b> b;

   private hc() {
   }

   public static native hc.b a(hc.a var0, boolean var1);

   public static native void a(hc.a var0, boolean var1, hc.b var2);

   public static native void b(hc.a var0, boolean var1);

   public static native hc.b a(hc.b var0);

   static {
      NativeMethodLookup.lookup(hc.class, 901);
      compiled$clinit$5e8b4f31();
   }

   public static enum a {
      a;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hc.a.class, 899);
         compiled$clinit$68f44bae();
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
         this.compiled$init$68f44baf$980(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(hc.b.class, 900);
      }
   }
}
