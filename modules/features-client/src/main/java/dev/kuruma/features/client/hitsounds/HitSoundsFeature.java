package dev.kuruma.features.client.hitsounds;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.sound.HitSoundService;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

import java.util.List;

/**
 * Soup-compatible HitSounds feature.
 *
 * <p>Disabled by default. Custom hit sounds are played from the client attack callback, while the
 * three vanilla attack volume multipliers are published through {@link HitSoundService} for the
 * client-world sound hook.</p>
 */
public final class HitSoundsFeature implements Feature, HitSoundService {
    /** Stable feature identifier. */
    public static final String ID = "hitsounds";

    private final HitSoundsSettings settings;
    private boolean active;

    /**
     * Creates the HitSounds feature.
     */
    public HitSoundsFeature() {
        this.settings = new HitSoundsSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        HitSoundRegistry.register();
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (!active || player != minecraft.player) {
                return InteractionResult.PASS;
            }
            boolean crit = isCritical(player);
            if (shouldPlay(settings.customSound(), settings.onlyCrits(), crit)
                && world instanceof ClientLevel level) {
                level.playLocalSound(
                    player,
                    settings.soundType().soundEvent(),
                    SoundSource.MASTER,
                    settings.volume(),
                    settings.pitch()
                );
            }
            return InteractionResult.PASS;
        });
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public float sweepVolume() {
        return active ? settings.sweepVolume() : 1.0f;
    }

    @Override
    public float critVolume() {
        return active ? settings.critVolume() : 1.0f;
    }

    @Override
    public float knockbackVolume() {
        return active ? settings.knockbackVolume() : 1.0f;
    }

    /**
     * Returns whether the custom sound gate allows playback.
     *
     * @param customSound custom sound enabled
     * @param onlyCrits   only play on critical hits
     * @param crit        whether the current attack is critical
     * @return {@code true} when a hit sound should play
     */
    static boolean shouldPlay(boolean customSound, boolean onlyCrits, boolean crit) {
        return customSound && (!onlyCrits || crit);
    }

    /**
     * Mirrors Soup's critical-hit check at the pre-attack point.
     *
     * @param player local player
     * @return {@code true} when the attack is critical
     */
    static boolean isCritical(Player player) {
        return player.getAttackStrengthScale(0.5f) > 0.9f
            && player.fallDistance > 0.0
            && !player.onGround()
            && !player.onClimbable()
            && !player.isInWater()
            && !player.hasEffect(MobEffects.BLINDNESS)
            && !player.isSprinting()
            && player.getVehicle() == null;
    }
}
