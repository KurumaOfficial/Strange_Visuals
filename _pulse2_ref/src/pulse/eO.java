package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class eO extends da {
   private final Z a;
   private float x;
   private float y;
   private boolean z;
   private static final float A = 3.0F;
   private boolean B;
   private boolean C;
   private float D;
   private float E;
   private float F;

   public eO() {
      super();
      this.compiled$init$5e8b4ec0$626();
   }

   public native eO a(boolean var1);

   @Override
   public native void a();

   private native float d();

   private native float e();

   @Override
   public native void c(float var1, float var2);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   protected native float b();

   @Override
   public native boolean a_(float var1, float var2, double var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean b_(float var1, float var2, int var3);

   private native void f(float var1, float var2);

   public native void b(float var1, float var2);

   public native boolean a(double var1);

   static {
      NativeMethodLookup.lookup(eO.class, 578);
   }
}
