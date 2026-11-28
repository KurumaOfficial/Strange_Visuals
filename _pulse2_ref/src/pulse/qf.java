package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class qf {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   public static final int g = 6;
   private static final float[][] n;
   private final float[] o;
   public boolean h;
   public float i;
   private final Matrix4f[] p;
   public float j;
   private float q;
   private float r;
   private float s;
   private float t;
   public final float[] k;
   public float l;
   public float m;
   private final Matrix4f u;
   private final Matrix4f v;
   private final Matrix4f[] w;
   private final Matrix3f x;
   private final Quaternionf y;
   private final Vector3f z;

   public qf() {
      this.compiled$init$5e8b504b$1730();
   }

   public native void a(int var1, float var2, float var3, float var4);

   public native qf a();

   public native float b();

   public native float c();

   public native float d();

   public native void a(float[] var1);

   public native void a(int var1, Matrix4f var2);

   public native Matrix4f a(Matrix4f var1);

   public native Matrix4f b(int var1, Matrix4f var2);

   private native void a(int var1, Matrix4f var2, float var3, float var4, float var5);

   private native void c(int var1, Matrix4f var2);

   public native Vector3f a(int var1, float var2, float var3, float var4, Vector3f var5);

   public native float e();

   private native float a(int var1, float var2, float var3);

   public native int f();

   public native boolean a(int var1, Vector3f var2);

   static {
      NativeMethodLookup.lookup(qf.class, 1625);
      compiled$clinit$5e8b504b();
   }
}
