package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import kotakbaz.rain.render.ui.GuiRenderTargets;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.render.GuiRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GuiRenderer.class)
public class MixinGuiRendererFiguraPreviewTarget {
    @ModifyExpressionValue(
            method = {"prepareSpecialElements", "renderPreparedDraws"},
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/util/Window;getScaleFactor()I"))
    private int rain$useFiguraPreviewGuiScale(int i) {
        return GuiRenderTargets.guiScaleOr(i);
    }

    @ModifyExpressionValue(
            method = "renderPreparedDraws",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/util/Window;getFramebufferHeight()I"))
    private int rain$useFiguraPreviewHeight(int i) {
        return GuiRenderTargets.physicalHeightOr(i);
    }

    @ModifyExpressionValue(
            method = "renderPreparedDraws",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/MinecraftClient;getFramebuffer()Lnet/minecraft/client/gl/Framebuffer;"))
    private Framebuffer rain$useFiguraPreviewTarget(Framebuffer framebuffer) {
        return GuiRenderTargets.targetOr(framebuffer);
    }

    @ModifyExpressionValue(
            method = "renderPreparedDraws",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/util/Window;getFramebufferWidth()I"))
    private int rain$useFiguraPreviewWidth(int i) {
        return GuiRenderTargets.physicalWidthOr(i);
    }
}
