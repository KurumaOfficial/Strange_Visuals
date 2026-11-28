package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class eC extends df {
   private final Color a;

   private eC(float var1, float var2, Color var3) {
      super(var1, var2);
      this.compiled$init$5e8b4eb4$605(var1, var2, var3);
   }

   public static native eC a(Color var0);

   public static native eC a(float var0, Color var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(eC.class, 558);
   }
}
