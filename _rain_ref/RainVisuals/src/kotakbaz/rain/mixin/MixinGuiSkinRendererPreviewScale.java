package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import kotakbaz.rain.render.ui.GuiRenderTargets;

import net.minecraft.client.gui.render.PlayerSkinGuiElementRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerSkinGuiElementRenderer.class)
public class MixinGuiSkinRendererPreviewScale {
    @ModifyExpressionValue(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/util/Window;getScaleFactor()I"))
    private int rain$usePreviewGuiScale(int i) {
        return GuiRenderTargets.guiScaleOr(i);
    }
}
