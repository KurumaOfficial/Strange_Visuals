/**
 * Mixin для ClientWorld — модификация громкости vanilla звуков атаки.
 *
 * <p>Реализует настройки {@code sweepVolume}, {@code critVolume}, {@code knockbackVolume}
 * из F046 HitSounds (1:1 с оригиналом {@code ClientWorldMixin}).</p>
 *
 * <h2>Перехватываемые звуки:</h2>
 * <ul>
 *   <li>{@code SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP} → sweepVolume</li>
 *   <li>{@code SoundEvents.ENTITY_PLAYER_ATTACK_CRIT} → critVolume</li>
 *   <li>{@code SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK} → knockbackVolume</li>
 * </ul>
 *
 * <h2>Оригинальный mixin (1:1):</h2>
 * <pre>
 *   {@literal @}ModifyVariable(
 *     method = "playSound(DDDLnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZJ)V",
 *     at = {@literal @}At("HEAD"), argsOnly = true, ordinal = 0)
 *   private float modifySoundVolume(float volume, ...) {
 *     HitSounds hs = HitSounds.getInstance();
 *     if (hs != null && hs.isEnabled()) {
 *       if (event == SWEEP) return volume * hs.getSweepVolume();
 *       if (event == CRIT) return volume * hs.getCritVolume();
 *       if (event == KNOCKBACK) return volume * hs.getKnockbackVolume();
 *     }
 *     return volume;
 *   }
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.HitSoundsSettings;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Optional;

@Mixin(ClientWorld.class)
public abstract class MixinClientWorld {

    // ═══════════════════════════════════════════════════════════════════════════════
    // MODIFY VARIABLE: playSound volume (для sweep/crit/knockback)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Модифицирует громкость vanilla звуков атаки.
     *
     * <p>1:1 с оригиналом {@code modifySoundVolume(...)} из {@code ClientWorldMixin}.</p>
     *
     * <p>Захватывает первый {@code float} аргумент (volume = ordinal 0) метода
     * {@code ClientWorld.playSound(double, double, double, SoundEvent, SoundCategory, float, float, boolean, long)}.</p>
     *
     * @param volume исходная громкость
     * @param x      x координата (не используется)
     * @param y      y координата (не используется)
     * @param z      z координата (не используется)
     * @param event  SoundEvent (для определения типа звука)
     * @return модифицированная громкость
     */
    @ModifyVariable(
        method = "playSound(DDDLnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZJ)V",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 0
    )
    private float holo$modifySoundVolume(
        float volume,
        double x, double y, double z,
        SoundEvent event,
        SoundCategory category
    ) {
        HitSoundsSettings settings = holo$getSettings();
        if (settings == null || !settings.isEnabled()) {
            return volume;
        }

        // 1:1: switch/if по типу звука → умножаем на множитель
        if (event == SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP) {
            return volume * settings.getSweepVolume();
        }
        if (event == SoundEvents.ENTITY_PLAYER_ATTACK_CRIT) {
            return volume * settings.getCritVolume();
        }
        if (event == SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK) {
            return volume * settings.getKnockbackVolume();
        }

        return volume;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает HitSoundsSettings из ServiceRegistry.
     *
     * @return настройки или null если недоступны
     */
    @Unique
    @Nullable
    private HitSoundsSettings holo$getSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        Optional<HitSoundsSettings> opt = core.services().get(HitSoundsSettings.class);
        return opt.orElse(null);
    }
}
