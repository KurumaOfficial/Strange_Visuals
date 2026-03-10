/**
 * Mixin для InGameOverlayRenderer — управление отображением огня.
 *
 * <p>Реализует функционал NoFire фичи:</p>
 * <ul>
 *   <li>Отмена рендеринга (если hideFire=true)</li>
 *   <li>Смещение по Y (yOffset)</li>
 *   <li>Изменение прозрачности (fireAlpha)</li>
 * </ul>
 *
 * <p>Получает настройки через ServiceRegistry → NoFireSettings интерфейс,
 * чтобы не иметь прямой зависимости от реализации фичи.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.NoFireSettings;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(InGameOverlayRenderer.class)
public abstract class MixinInGameOverlayRenderer {

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPER — получение настроек из ServiceRegistry
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает настройки NoFire из ServiceRegistry.
     *
     * <p>Кэширование не используется — настройки могут меняться.</p>
     *
     * @return настройки или null если недоступны
     */
    @Unique
    private static NoFireSettings holo$getNoFireSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return null;
        }

        Optional<NoFireSettings> opt = core.services().get(NoFireSettings.class);
        return opt.orElse(null);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // CANCEL FIRE OVERLAY (если hideFire=true)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Отменяет рендеринг огня если включена опция hideFire.
     */
    @Inject(
        method = "renderFireOverlay",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void holo$cancelFireOverlay(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
        NoFireSettings settings = holo$getNoFireSettings();

        if (settings != null && settings.isEnabled() && settings.shouldHideFire()) {
            ci.cancel();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // Y OFFSET — смещение огня вниз
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Добавляет смещение по Y после первого translate.
     */
    @Inject(
        method = "renderFireOverlay",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V",
            ordinal = 0,
            shift = At.Shift.AFTER
        )
    )
    private static void holo$injectYOffset(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
        NoFireSettings settings = holo$getNoFireSettings();

        if (settings != null && settings.isEnabled() && !settings.shouldHideFire()) {
            float yOffset = settings.getYOffset();
            if (yOffset != 0.0f) {
                matrices.translate(0.0f, yOffset, 0.0f);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIRE ALPHA — прозрачность огня
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Перехватывает вызов color() для изменения прозрачности огня.
     */
    @Redirect(
        method = "renderFireOverlay",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/VertexConsumer;color(FFFF)Lnet/minecraft/client/render/VertexConsumer;"
        )
    )
    private static VertexConsumer holo$redirectFireColor(
        VertexConsumer instance,
        float r, float g, float b, float a
    ) {
        NoFireSettings settings = holo$getNoFireSettings();

        if (settings == null || !settings.isEnabled() || settings.shouldHideFire()) {
            // Без изменений — стандартное поведение
            return instance.color(r, g, b, a);
        }

        // Применяем кастомную прозрачность
        float alpha = settings.getFireAlpha();
        return instance.color(r, g, b, alpha);
    }
}
