package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class jy extends je {
   private static final float n = 150.0F;
   private static final float o = 84.375F;
   private static final float p = 5.0F;
   private static final float q = 6.0F;
   private static final float r = 2.0F;
   private static final double s = 0.26;
   private static final double t = 0.18;
   private static final float u = 0.08F;
   private final Z v;
   private final Z w;
   private final Z x;
   private final Z y;
   private boolean z;
   private boolean A;
   private boolean B;

   public jy(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f85$1233(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native String a();

   @Override
   public native boolean h();

   @Override
   public native boolean z();

   @Override
   public native boolean i_();

   @Override
   public native float l();

   @Override
   public native float y();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private static native float d(float var0);

   private native void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7);

   private native void a(ob var1, PoseStack var2, float var3, float var4, float var5, float var6, float var7, float var8);

   private native float a(ob var1, PoseStack var2, ou var3, String var4, String var5, float var6, float var7, float var8, Color var9, float var10);

   private static native Color C();

   private static native Color a(Color var0, Color var1, float var2);

   static {
      NativeMethodLookup.lookup(jy.class, 1148);
   }
}
