package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;

public class jw extends je {
   private static final Color n;
   private static final Color o;
   private static final int p = 3;
   private static final int q = 9;
   private static final float r = 16.0F;
   private static final float s = 2.0F;
   private static final ItemStackRenderState t;
   private boolean u;

   public jw(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f83$1230(var1, var2);
   }

   @Override
   public native boolean h();

   private native void C();

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ItemStack var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(jw.class, 1145);
      compiled$clinit$5e8b4f83();
   }
}
