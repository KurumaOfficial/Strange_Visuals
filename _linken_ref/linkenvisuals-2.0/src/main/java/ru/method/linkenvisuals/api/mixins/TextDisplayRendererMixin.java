package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.DisplayEntityRenderer;
import net.minecraft.client.render.entity.state.TextDisplayEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.DisplayEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.utils.render.HologramLateRenderer;

/**
 * Ники-голограммы (text display) пропадали за шалкерами/табличками: ванильный порядок отрисовки не
 * гарантирует, что их полупрозрачный текст ляжет поверх. Фикс двухчастный:
 * 1) ваниль-рендер отменяется, голограмма уходит в очередь {@link HologramLateRenderer} и рисуется
 *    ПОСЛЕ всего мира (мировая фаза мода) — её больше нечему перекрывать;
 * 2) при повторном рендере форсируется бит SEE_THROUGH (0x2) — текст не депнется об геометрию.
 */
@Mixin(DisplayEntityRenderer.TextDisplayEntityRenderer.class)
public abstract class TextDisplayRendererMixin {

    @Inject(
            method = "render(Lnet/minecraft/client/render/entity/state/TextDisplayEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IF)V",
            at = @At("HEAD"),
            cancellable = true,
            require = 0
    )
    private void linkenvisuals$deferHologram(TextDisplayEntityRenderState state, MatrixStack matrices,
                                             VertexConsumerProvider vertexConsumers, int light, float progress,
                                             CallbackInfo ci) {
        if (HologramLateRenderer.replaying) {
            return;
        }
        HologramLateRenderer.queue(
                (DisplayEntityRenderer.TextDisplayEntityRenderer) (Object) this, state, matrices, light, progress);
        ci.cancel();
    }

    @Redirect(
            method = "render*",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;flags()B"
            ),
            require = 0
    )
    private byte linkenvisuals$forceSeeThrough(DisplayEntity.TextDisplayEntity.Data data) {
        return (byte) (data.flags() | DisplayEntity.TextDisplayEntity.SEE_THROUGH_FLAG);
    }
}
