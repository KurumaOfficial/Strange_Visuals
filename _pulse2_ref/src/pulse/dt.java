package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class dt extends da {
   private final Z a;
   private boolean x;
   private boolean y;
   private Color z;
   private Color A;
   private float B;
   private Runnable C;

   public dt() {
      super();
      this.compiled$init$5e8b4ec6$480();
   }

   public native dt g();

   public native dt a(Color var1, Color var2, float var3);

   public native dt a(Runnable var1);

   public native df d();

   public native boolean h();

   public native ds.a i();

   public native void j();

   @Override
   protected native void a();

   public native void e();

   public native void k();

   public native float l();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(dt.class, 433);
   }
}
