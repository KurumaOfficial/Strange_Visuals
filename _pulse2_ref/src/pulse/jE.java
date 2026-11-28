package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;

public class jE extends je {
   private static final float n = 43.0F;
   private static final float o = 2.0F;
   private static final float p = 4.0F;
   private static final float q = 2.0F;
   private static final float r = 12.0F;
   private static final float s = 2.0F;
   private static final int t = 14;
   private static final double u = 0.2;
   private static final ItemStackRenderState v;
   private static final rV w;
   private final Z x;
   private final Z y;
   private boolean z;
   private boolean A;
   private float B;
   private int C;

   public jE(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f51$1248(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native String a();

   @Override
   public native float y();

   private native boolean C();

   private native void D();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ob var2, float var3);

   private native String d(float var1);

   private native boolean E();

   private native void a(PoseStack var1, ItemStack var2, float var3, float var4, float var5, float var6);

   static {
      NativeMethodLookup.lookup(jE.class, 1163);
      compiled$clinit$5e8b4f51();
   }
}
