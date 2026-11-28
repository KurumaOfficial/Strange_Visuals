package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.player.LocalPlayer;

public class gP {
   private static final float a = 0.18F;
   private static final float b = 0.75F;
   private static final float c = 0.18F;
   private static final float d = 0.7F;
   private static final float e = 0.12F;
   private static final float f = 0.8F;
   private static final float g = 0.12F;
   private static final float h = 0.6F;
   private static final float i = 0.28F;
   private static final float j = 0.05F;
   private static final float k = 0.2F;
   private static final float l = 0.5F;
   private static final float m = 0.1F;
   private final gP.a n;
   private final gP.a o;
   private float p;
   private float q;
   private float r;
   private long s;
   private boolean t;
   private float u;

   public gP() {
      this.compiled$init$5e8b4eff$956();
   }

   public native void a(LocalPlayer var1);

   public native float a();

   public native float b();

   private static native float b(LocalPlayer var0);

   static {
      NativeMethodLookup.lookup(gP.class, 876);
   }

   private static final class a {
      private final float a;
      private final float b;
      private final float c;
      private float d;
      private float e;

      a(float var1, float var2, float var3) {
         this.compiled$init$68f38ffc$955(var1, var2, var3);
      }

      native float a(float var1);

      native float a(float var1, float var2, float var3, float var4);

      static {
         NativeMethodLookup.lookup(gP.a.class, 875);
      }
   }
}
