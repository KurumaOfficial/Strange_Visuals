package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;

public class dj extends da {
   private final dl a;
   private final ek x;
   private final ej y;
   private final eJ z;
   private final eJ A;
   private final da B;
   private final eO C;
   private final ek D;
   private ei E;
   private String F;
   private dJ G;

   public dj(dl var1) {
      super();
      this.compiled$init$5e8b4ebc$448(var1);
   }

   private static native List<dJ.c> a(dJ var0);

   public native boolean a();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(dj.class, 400);
   }
}
