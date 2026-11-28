package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class fm extends da {
   private static final qH a;
   private final Z x;
   private boolean y;
   private Runnable z;

   public fm() {
      super();
      this.compiled$init$5e8b4efd$724();
   }

   private native da a(String var1);

   public native fm a(Runnable var1);

   public native boolean a();

   public native void b();

   public native void d();

   public native void e();

   public native float g();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private static native void a(int var0);

   static {
      NativeMethodLookup.lookup(fm.class, 675);
      compiled$clinit$5e8b4efd();
   }
}
