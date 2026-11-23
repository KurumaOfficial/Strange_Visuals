package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.NoFluidModule;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.registry.tag.TagKey;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(InGameOverlayRenderer.class)
public class MixinNoFluidInGameOverlayRenderer {
    @Redirect(
            method = "renderOverlays",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/network/ClientPlayerEntity;isSubmergedIn(Lnet/minecraft/registry/tag/TagKey;)Z"))
    private boolean rain$skipUnderwaterOverlay(
            ClientPlayerEntity clientplayerentity, TagKey<Fluid> tagkey) {
        return NoFluidModule.INSTANCE.shouldClearWaterOverlay()
                ? false
                : clientplayerentity.isSubmergedIn(tagkey);
    }
}
