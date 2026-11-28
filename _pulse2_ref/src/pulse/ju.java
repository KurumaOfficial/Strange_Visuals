package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class ju extends je {
   private static final float n = 2.0F;
   private static final float o = 12.5F;
   private static final float p = 2.0F;
   private static final int q = 14;
   private static final double r = 0.2;
   private final Z s;
   private final Z t;
   private boolean u;
   private int v;
   private long w;
   private float x;
   private boolean y;

   public ju(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f81$1225(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native float y();

   @Override
   public native boolean B();

   private native boolean C();

   private native String D();

   private native void E();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   static {
      NativeMethodLookup.lookup(ju.class, 1140);
   }
}
