package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.BooleanSupplier;

public class ep extends dc {
   private final eJ a;
   private final BooleanSupplier x;
   private final Runnable y;

   public ep(BooleanSupplier var1, Runnable var2) {
      super();
      this.compiled$init$5e8b4ee1$575(var1, var2);
   }

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(ep.class, 528);
   }
}
