package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class aB implements aE {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final Color c;
   private static final Color d;
   private final String e;
   private int f;
   private boolean g;
   private final qF h;
   private final Z i;
   private final Z j;
   private final Z k;
   private final sj l;
   private boolean m;
   private boolean n;
   private float o;
   private float p;
   private float q;
   private float r;

   public aB(qF var1) {
      this.compiled$init$5e8b4e37$173(var1);
   }

   public aB(String var1, int var2) {
      this.compiled$init$5e8b4e37$174(var1, var2);
   }

   @Override
   public native String a();

   @Override
   public native float b();

   public native int c();

   public native void a(int var1);

   public native void e();

   @Override
   public native boolean a_();

   private native String g();

   private native String b(int var1);

   private native String c(int var1);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9);

   @Override
   public native boolean a(float var1, float var2, float var3, int var4, int var5);

   @Override
   public native boolean b(float var1, float var2, float var3, int var4, int var5);

   private native void d(int var1);

   @Override
   public native boolean a(int var1, int var2, int var3);

   @Override
   public native boolean d();

   static {
      NativeMethodLookup.lookup(aB.class, 156);
      compiled$clinit$5e8b4e37();
   }
}
