package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.NameTagsModule;
import kotakbaz.rain.render.entity.SocialMarkerRenderer;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.BatchingRenderCommandQueue;
import net.minecraft.client.render.command.LabelCommandRenderer;
import net.minecraft.text.Text;

import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(LabelCommandRenderer.class)
public class MixinNameTagFeatureRenderer {
    @Unique
    private final List<MixinNameTagFeatureRenderer.RainSocialOverlay> rain$socialOverlays =
            new ArrayList<>();

    @Unique
    private static boolean rain$renderShadow(boolean flag) {
        return flag
                || NameTagsModule.INSTANCE.isEnabled()
                        && (Boolean) NameTagsModule.INSTANCE.getAddShadow().getValue();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void rain$finishNameTagRender(
            BatchingRenderCommandQueue batchingrendercommandqueue,
            Immediate immediate,
            TextRenderer textrenderer,
            CallbackInfo callbackinfo) {
        if (!this.rain$socialOverlays.isEmpty()) {
            immediate.draw();

            for (MixinNameTagFeatureRenderer.RainSocialOverlay
                    mixinnametagfeaturerenderer$rainsocialoverlay : this.rain$socialOverlays) {
                int i = mixinnametagfeaturerenderer$rainsocialoverlay.color & 0xFF000000 | 16777215;
                textrenderer.draw(
                        SocialMarkerRenderer.icon(),
                        mixinnametagfeaturerenderer$rainsocialoverlay.x,
                        mixinnametagfeaturerenderer$rainsocialoverlay.y,
                        i,
                        rain$renderShadow(false),
                        mixinnametagfeaturerenderer$rainsocialoverlay.pose,
                        immediate,
                        mixinnametagfeaturerenderer$rainsocialoverlay.displayMode,
                        0,
                        mixinnametagfeaturerenderer$rainsocialoverlay.light);
            }

            immediate.draw();
            this.rain$socialOverlays.clear();
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$beginNameTagRender(
            BatchingRenderCommandQueue batchingrendercommandqueue,
            Immediate immediate,
            TextRenderer textrenderer,
            CallbackInfo callbackinfo) {
        this.rain$socialOverlays.clear();
    }

    @Redirect(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/font/TextRenderer;draw(Lnet/minecraft/text/Text;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;II)V"))
    private void rain$renderNameTag(
            TextRenderer textrenderer,
            Text text,
            float f,
            float f1,
            int i,
            boolean flag,
            Matrix4f matrix4f,
            VertexConsumerProvider vertexconsumerprovider,
            TextLayerType textlayertype,
            int j,
            int k) {
        boolean flag1 = rain$renderShadow(flag);
        int l =
                NameTagsModule.INSTANCE.isEnabled()
                                && NameTagsModule.INSTANCE.getRemoveBackground().getValue()
                        ? 0
                        : j;
        textrenderer.draw(
                text, f, f1, i, flag1, matrix4f, vertexconsumerprovider, textlayertype, l, k);
        if (SocialMarkerRenderer.isMarked(text)) {
            this.rain$socialOverlays.add(
                    new MixinNameTagFeatureRenderer.RainSocialOverlay(
                            f - 2.0F, f1 + 0.5F, i, new Matrix4f(matrix4f), textlayertype, k));
        }
    }

    @Unique
    private record RainSocialOverlay(
            float x, float y, int color, Matrix4f pose, TextLayerType displayMode, int light) {}
}
