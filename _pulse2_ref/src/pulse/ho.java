package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;

public final class ho {
   private static final EnumMap<ho.a, ho.b> a;
   private static final EnumMap<ho.a, ho.b> b;

   private ho() {
   }

   public static native ho.b a(ho.a var0, boolean var1);

   public static native void a(ho.a var0, boolean var1, ho.b var2);

   public static native void b(ho.a var0, boolean var1);

   public static native ho.b a(ho.b var0);

   static {
      NativeMethodLookup.lookup(ho.class, 928);
      compiled$clinit$5e8b4f3d();
   }

   public static enum a {
      a,
      b;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ho.a.class, 926);
         compiled$clinit$68f478ba();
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
         this.compiled$init$68f478bb$1007(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(ho.b.class, 927);
      }
   }
}
