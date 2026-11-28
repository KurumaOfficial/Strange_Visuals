package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Random;
import org.joml.Vector3f;

public final class pX {
   public static final float a = 0.085F;
   public final double b;
   public final double c;
   public final double d;
   public final float e;
   public final float f;
   public final float g;
   public final boolean h;
   private final float[] i;
   private final List<float[]> j;
   private final List<Integer> k;
   private final float[] l;
   private final float m;
   private float n;
   private boolean o;

   private pX(double var1, double var3, double var5, float[] var7, float[] var8, float var9, float var10, float var11, boolean var12) {
      this.compiled$init$5e8b501e$1718(var1, var3, var5, var7, var8, var9, var10, var11, var12);
   }

   public static native pX a(Random var0, double var1, double var3, double var5, float var7, float var8, float var9, float var10);

   public static native pX a(Random var0, double var1, double var3, double var5, float var7, float var8, float var9);

   private static native float[] a(Random var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8);

   native boolean a(float var1);

   public native boolean a();

   public native float b();

   private native float c();

   native float a(double var1, double var3, double var5);

   native void a(double var1, double var3, double var5, Vector3f var7);

   native Vector3f b(double var1, double var3, double var5, Vector3f var7);

   public native int a(pX.a var1, double var2, double var4, double var6, float var8, float var9);

   private static native int a(pX.a var0, float[] var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

   private static native int a(
      pX.a var0, float[] var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, boolean var10, float var11
   );

   static {
      NativeMethodLookup.lookup(pX.class, 1613);
   }

   public interface a {
      void vertex(float var1, float var2, float var3, float var4, float var5);
   }
}
