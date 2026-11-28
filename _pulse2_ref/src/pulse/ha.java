package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;

public final class ha {
   private static final EnumMap<ha.a, ha.b> a;
   private static final EnumMap<ha.a, ha.b> b;

   private ha() {
   }

   public static native ha.b a(ha.a var0, boolean var1);

   public static native void a(ha.a var0, boolean var1, ha.b var2);

   public static native void b(ha.a var0, boolean var1);

   static {
      NativeMethodLookup.lookup(ha.class, 897);
      compiled$clinit$5e8b4f2f();
   }

   public static enum a {
      a;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ha.a.class, 895);
         compiled$clinit$68f4442c();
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
         this.compiled$init$68f4442d$976(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(ha.b.class, 896);
      }
   }
}
