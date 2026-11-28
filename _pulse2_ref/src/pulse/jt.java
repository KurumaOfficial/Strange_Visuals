package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class jt extends je {
   private static final float n = 2.0F;
   private static final float o = 4.0F;
   private static final float p = 2.0F;
   private static final float q = 12.0F;
   private static final int r = 16;
   private static final float s = 2.0F;
   private static final float t = 6.0F;
   private static final int u = 14;
   private static final int v = 13;
   private static final String w = "88.8м";
   private static final Color x;
   private static final double y = 0.2;
   private static final double z = 1.5;
   private final Z A;
   private final Z B;
   private final Z C;
   private boolean D;
   private boolean E;
   private rL.a F;
   private Color G;
   private Color H;
   private float I;
   private String J;
   private int K;
   private float L;
   private float M;
   private boolean N;

   public jt(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f80$1224(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native float y();

   public static native Color a(rL.a var0);

   private static native String b(rL.a var0);

   private static native String a(rL.b var0);

   private static native String d(float var0);

   private native boolean C();

   private native void D();

   private native void a(rL.a var1, boolean var2);

   private native Color E();

   private native float b(rL.b var1);

   private native String F();

   @Override
   protected native void e();

   private native float G();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ob var2, float var3);

   private native boolean H();

   static {
      NativeMethodLookup.lookup(jt.class, 1139);
      compiled$clinit$5e8b4f80();
   }
}
