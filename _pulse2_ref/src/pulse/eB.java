package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class eB extends df {
   private final nk a;
   private final float b;

   public eB(nk var1, float var2, float var3) {
      super(var2, var2);
      this.compiled$init$5e8b4eb3$604(var1, var2, var3);
   }

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   public static native void a(ob var0, PoseStack var1, nk var2, float var3, float var4, float var5, float var6);

   static {
      NativeMethodLookup.lookup(eB.class, 557);
   }
}
