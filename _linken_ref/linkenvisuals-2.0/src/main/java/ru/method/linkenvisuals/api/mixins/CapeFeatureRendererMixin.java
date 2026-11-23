package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.CapeFeatureRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.accessors.ICapeRenderState;
import ru.method.linkenvisuals.cosmetics.wave.CapeSimulation;
import ru.method.linkenvisuals.cosmetics.wave.WaveCapeRenderer;

/**
 * Плащи колышутся у всех игроков: вместо ванильного плоского плаща рисуем сшитый меш по верёвочной
 * физике ({@link CapeSimulation}). Настроек нет — это поведение по умолчанию.
 *
 * <p>Если симуляции нет (плащ невидим, ещё не построена цепочка, элитры и т.п.) — не трогаем ничего
 * и плащ рисуется штатно.</p>
 */
@Mixin(CapeFeatureRenderer.class)
public class CapeFeatureRendererMixin {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void linkenvisuals$waveCape(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                                        PlayerEntityRenderState state, float limbAngle, float limbDistance,
                                        CallbackInfo ci) {
        if (state == null || state.invisible || !state.capeVisible || state.skinTextures == null) {
            return;
        }
        Identifier cape = state.skinTextures.capeTexture();
        if (cape == null || !(state instanceof ICapeRenderState capeState)) {
            return;
        }
        CapeSimulation simulation = capeState.linkenvisuals$capeSimulation();
        if (simulation == null || !simulation.isBuilt()) {
            return;
        }
        matrices.push();
        if (ru.method.linkenvisuals.cosmetics.character.RudyCharacter.active(state)) {
            matrices.translate(0f, .28f, .42f);
            matrices.scale(1.2f, .9f, 1f);
        }
        try {
            WaveCapeRenderer.render(matrices, vertexConsumers, light, cape, simulation,
                    capeState.linkenvisuals$capeTickDelta(), capeState.linkenvisuals$capeCrouching());
        } catch (Throwable t) {
            LinkenVisuals.LOGGER.warn("[WaveCape] render failed: {}", t.toString());
            return; // падать в чёрный плащ не будем — отдаём кадр ванили
        }
        finally { matrices.pop(); }
        ci.cancel(); // ванильный статичный плащ поверх нашего не нужен
    }
}
