package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class aD implements aE {
   public static final float a = 28.0F;
   private static final float b = 8.0F;
   private static final float c = 6.0F;
   private static final float d = 20.0F;
   private static final float e = 3.0F;
   private static final float f = 7.0F;
   private static final float g = 8.0F;
   private static final Color h;
   private static final Color i;
   private static final Color j;
   private final String k;
   private float l;
   private final float m;
   private final float n;
   private final float o;
   private final qH p;
   private final Z q;
   private final Z r;
   private final Z s;
   private final Z t;
   private final Z u;
   private final Z v;
   private final sj w;
   private boolean x;
   private boolean y;
   private float z;
   private float A;
   private float B;
   private boolean C;
   private float D;
   private final Z E;
   private final Z F;

   public aD(String var1, float var2, float var3, float var4, float var5) {
      this(null, var1, var2, var3, var4, var5);
   }

   public aD(qH var1) {
      this(var1, var1.p(), var1.d(), var1.g(), var1.h(), var1.i());
   }

   private aD(qH var1, String var2, float var3, float var4, float var5, float var6) {
      this.compiled$init$5e8b4e39$184(var1, var2, var3, var4, var5, var6);
   }

   public native void a(boolean var1);

   public native boolean c();

   @Override
   public native String a();

   @Override
   public native float b();

   public native float e();

   public native void a(float var1);

   public native float g();

   public native float h();

   public native float i();

   private native float k();

   private native float m();

   private native String b(float var1);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9);

   @Override
   public native boolean a(float var1, float var2, float var3, int var4, int var5);

   @Override
   public native void a(int var1, int var2);

   @Override
   public native void a(int var1, int var2, double var3, double var5);

   private native void a(float var1, float var2, int var3);

   @Override
   public native boolean d();

   static {
      NativeMethodLookup.lookup(aD.class, 158);
      compiled$clinit$5e8b4e39();
   }
}
