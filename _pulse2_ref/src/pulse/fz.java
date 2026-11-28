package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public abstract class fz extends da {
   protected final qK<?> a;
   protected final eJ x;
   protected final dc y;

   protected fz(qK<?> var1) {
      super();
      this.compiled$init$5e8b4f0a$761(var1);
   }

   public native qK<?> h();

   public native fz a(String var1);

   public native void d(PoseStack var1, ob var2, float var3, float var4, float var5);

   public native boolean c(float var1, float var2, int var3);

   public static native boolean a(df var0, float var1, float var2);

   public native void f_();

   protected native void i();

   @Override
   public native boolean b(float var1, float var2);

   public native boolean a();

   public native void g_();

   static {
      NativeMethodLookup.lookup(fz.class, 712);
   }
}
