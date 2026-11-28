package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class aA implements aE {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final float c = 14.0F;
   private static final float d = 6.0F;
   private static final float e = 11.0F;
   private static final float f = 4.0F;
   private static final Color g;
   private final String h;
   private float i;
   private float j;
   private float k;
   private final qA l;
   private final Z m;
   private final sj n;
   private boolean o;
   private float p;
   private float q;
   private float r;
   private boolean s;

   public aA(qA var1) {
      this.compiled$init$5e8b4e36$170(var1);
   }

   public aA(String var1, Color var2) {
      this.compiled$init$5e8b4e36$171(var1, var2);
   }

   public aA(String var1, float var2, float var3, float var4) {
      this.compiled$init$5e8b4e36$172(var1, var2, var3, var4);
   }

   @Override
   public native String a();

   @Override
   public native float b();

   public native Color c();

   public native void a(Color var1);

   public native float e();

   public native float f();

   public native float g();

   public native boolean h();

   public native boolean i();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10);

   @Override
   public native boolean j();

   @Override
   public native boolean a(float var1, float var2, float var3, int var4, int var5);

   private native void o();

   public native void k();

   private native void b(Color var1);

   @Override
   public native void a(int var1, int var2);

   @Override
   public native void a(int var1, int var2, double var3, double var5);

   @Override
   public native boolean l();

   public native void m();

   public native boolean b(int var1, int var2);

   public native float[] n();

   @Override
   public native boolean d();

   static {
      NativeMethodLookup.lookup(aA.class, 155);
      compiled$clinit$5e8b4e36();
   }
}
