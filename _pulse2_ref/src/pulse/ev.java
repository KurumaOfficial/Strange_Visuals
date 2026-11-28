package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.Identifier;

public class ev extends df implements jY {
   private static final float a = 0.125F;
   private static final float b = 0.625F;
   private static final float c = 3.0F;
   private static final float d = 4.5F;
   private final float g;
   private Runnable h;

   public ev(float var1, float var2) {
      super(var1, var1);
      this.compiled$init$5e8b4ee7$584(var1, var2);
   }

   public native ev a(Runnable var1);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2);

   private native Identifier a();

   static {
      NativeMethodLookup.lookup(ev.class, 537);
   }
}
