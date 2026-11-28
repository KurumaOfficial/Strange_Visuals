package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;

public final class hd {
   private static final EnumMap<hd.a, hd.b> a;

   private hd() {
   }

   public static native hd.b a(hd.a var0);

   public static native void a(hd.a var0, hd.b var1);

   public static native void b(hd.a var0);

   static {
      NativeMethodLookup.lookup(hd.class, 904);
      compiled$clinit$5e8b4f32();
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hd.a.class, 902);
         compiled$clinit$68f44f6f();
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
         this.compiled$init$68f44f70$983(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(hd.b.class, 903);
      }
   }
}
