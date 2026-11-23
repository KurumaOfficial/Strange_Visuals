package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.RenderTweaksModule;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.random.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class MixinRenderTweaksInGameOverlayRenderer {
    @Inject(method = "setFloatingItem", at = @At("HEAD"), cancellable = true)
    private void rain$cancelTotemAnimation(
            ItemStack itemstack, Random random, CallbackInfo callbackinfo) {
        if (RenderTweaksModule.INSTANCE.isEnabled()) {
            if ((Boolean) RenderTweaksModule.INSTANCE.getNoTotemAnimation().getValue()
                    && itemstack.isOf(Items.TOTEM_OF_UNDYING)) {
                callbackinfo.cancel();
            }
        }
    }
}
