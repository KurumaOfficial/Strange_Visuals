package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class oe {
   private final ob a;
   private float[] b;
   private float[] c;
   private float[] d;
   private float[] e;
   private float[] f;
   private int g;

   public oe(ob var1) {
      this.compiled$init$5e8b500c$1568(var1);
   }

   public native float[] a();

   public native float[] a(float[] var1);

   public native void a(float var1, float var2, float var3, float var4, PoseStack var5);

   public native void a(float var1, float var2, float var3, float var4, float var5, PoseStack var6);

   public native void a(PoseStack var1);

   private native void a(float var1, float var2, float var3, float var4, float var5);

   private native void b();

   static {
      NativeMethodLookup.lookup(oe.class, 1468);
   }
}
