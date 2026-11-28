package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class ql extends qg {
   private static final float q = 4.6F;
   private static final float r = 0.008333334F;
   private static final int s = 2;
   private static final float t = 30.0F;
   private static final float u = 75.0F;
   private static final float v = 0.3F;
   private static final float w = 0.55F;
   private final float[][] x;
   private final float y;

   public ql(qf var1, ql.a var2, float var3, float var4, float var5, float var6, long var7) {
      super(var1);
      this.compiled$init$5e8b5051$1738(var1, var2, var3, var4, var5, var6, var7);
   }

   private static native void a(
      float[] var0, Quaternionf var1, Vector3f var2, float var3, float var4, float var5, float var6, float var7, float var8, ql.c[] var9
   );

   @Override
   public native float a();

   @Override
   protected native void a(float var1, float[] var2);

   static {
      NativeMethodLookup.lookup(ql.class, 1633);
   }

   public interface a {
      float a(float var1, float var2);
   }

   private static enum b {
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
      m;

      final int n;

      private b(int var3) {
         this.compiled$init$68f884cf$1736(var1, var2, var3);
      }

      native float a(float var1, float var2, float var3);

      native float a(boolean var1, float var2);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ql.b.class, 1631);
         compiled$clinit$68f884cf();
      }
   }

   private static final class c {
      float a;
      float b;

      native void a(float var1, float var2, float var3, float var4);

      static {
         NativeMethodLookup.lookup(ql.c.class, 1632);
      }
   }
}
