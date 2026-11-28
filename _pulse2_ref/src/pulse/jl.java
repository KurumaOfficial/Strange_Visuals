package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;

public final class jl {
   private static final ItemStackRenderState a;

   private jl() {
   }

   public static native void a(ob var0, PoseStack var1, ItemStack var2, float var3, float var4, float var5, float var6);

   static {
      NativeMethodLookup.lookup(jl.class, 1127);
      compiled$clinit$5e8b4f78();
   }
}
