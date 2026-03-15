/**
 * Mixin для BackgroundRenderer — управление туманом (fog).
 *
 * <p>Реализует функционал Fog фичи:</p>
 * <ul>
 *   <li>Заменяет цвет тумана (getFogColor)</li>
 *   <li>Заменяет дальность и цвет тумана (applyFog)</li>
 * </ul>
 *
 * <p>Получает настройки через ServiceRegistry → FogSettings интерфейс,
 * чтобы не иметь прямой зависимости от реализации фичи.</p>
 *
 * <p>BackgroundRenderer — утилитный класс со статическими методами,
 * поэтому все inject-методы должны быть {@code private static}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.FogSettings;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.BackgroundRenderer.FogType;
import net.minecraft.client.render.Camera;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Fog;
import net.minecraft.client.render.FogShape;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(BackgroundRenderer.class)
public abstract class MixinBackgroundRenderer {

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает настройки Fog из ServiceRegistry.
     *
     * @return настройки или null если недоступны
     */
    @Unique
    @Nullable
    private static FogSettings holo$getSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return null;
        }
        Optional<FogSettings> opt = core.services().get(FogSettings.class);
        return opt.orElse(null);
    }

    /**
     * Проверяет, нужно ли пропустить кастомный туман.
     *
     * <p>1:1 с {@code shouldntApplyCustomFog()} из оригинала:</p>
     * <ul>
     *   <li>Если fogType != FOG_TERRAIN → пропустить</li>
     *   <li>Если камера под водой / лавой → пропустить</li>
     *   <li>Если у сущности эффект Слепоты или Тьмы → пропустить</li>
     * </ul>
     *
     * @param camera  текущая камера
     * @param fogType тип тумана
     * @return true если кастомный туман применять НЕ нужно
     */
    @Unique
    private static boolean holo$shouldSkip(Camera camera, FogType fogType) {
        if (fogType != FogType.FOG_TERRAIN) {
            return true;
        }
        CameraSubmersionType sub = camera.getSubmersionType();
        if (sub != CameraSubmersionType.NONE) {
            return true;
        }
        if (camera.getFocusedEntity() instanceof LivingEntity le) {
            return le.hasStatusEffect(StatusEffects.BLINDNESS)
                || le.hasStatusEffect(StatusEffects.DARKNESS);
        }
        return false;
    }

    /**
     * Извлекает красный канал из ARGB int.
     *
     * @param color ARGB цвет
     * @return float [0..1]
     */
    @Unique
    private static float holo$redf(int color) {
        return ((color >> 16) & 0xFF) / 255f;
    }

    /**
     * Извлекает зелёный канал из ARGB int.
     *
     * @param color ARGB цвет
     * @return float [0..1]
     */
    @Unique
    private static float holo$greenf(int color) {
        return ((color >> 8) & 0xFF) / 255f;
    }

    /**
     * Извлекает синий канал из ARGB int.
     *
     * @param color ARGB цвет
     * @return float [0..1]
     */
    @Unique
    private static float holo$bluef(int color) {
        return (color & 0xFF) / 255f;
    }

    /**
     * Извлекает альфа-канал из ARGB int.
     *
     * @param color ARGB цвет
     * @return float [0..1]
     */
    @Unique
    private static float holo$alphaf(int color) {
        return ((color >> 24) & 0xFF) / 255f;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT — getFogColor
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Заменяет цвет тумана на кастомный (или акцент-цвет клиента).
     *
     * <p>1:1 с {@code getFogColorHook} из оригинала.</p>
     */
    @Inject(method = "getFogColor", at = @At("HEAD"), cancellable = true)
    private static void holo$onGetFogColor(
        Camera camera,
        float tickDelta,
        ClientWorld world,
        int clampedViewDistance,
        float skyDarkness,
        CallbackInfoReturnable<Vector4f> cir
    ) {
        if (holo$shouldSkip(camera, FogType.FOG_TERRAIN)) {
            return;
        }
        FogSettings settings = holo$getSettings();
        if (settings == null || !settings.isEnabled()) {
            return;
        }
        int color = settings.getEffectiveFogColor();
        cir.setReturnValue(new Vector4f(
            holo$redf(color),
            holo$greenf(color),
            holo$bluef(color),
            holo$alphaf(color)
        ));
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT — applyFog
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Заменяет параметры тумана: дальность и цвет.
     *
     * <p>1:1 с {@code modifyFog} из оригинала.</p>
     *
     * <p>start=2.0F, end=distance, shape=SPHERE — как в оригинале.</p>
     */
    @Inject(method = "applyFog", at = @At("HEAD"), cancellable = true)
    private static void holo$onApplyFog(
        Camera camera,
        FogType fogType,
        Vector4f fogColor,
        float viewDistance,
        boolean thickenFog,
        float tickDelta,
        CallbackInfoReturnable<Fog> cir
    ) {
        if (holo$shouldSkip(camera, fogType)) {
            return;
        }
        FogSettings settings = holo$getSettings();
        if (settings == null || !settings.isEnabled()) {
            return;
        }
        int color = settings.getEffectiveFogColor();
        cir.setReturnValue(new Fog(
            2.0f,
            settings.getDistance(),
            FogShape.SPHERE,
            holo$redf(color),
            holo$greenf(color),
            holo$bluef(color),
            holo$alphaf(color)
        ));
    }
}
