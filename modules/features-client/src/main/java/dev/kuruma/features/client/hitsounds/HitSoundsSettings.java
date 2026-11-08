package dev.kuruma.features.client.hitsounds;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the HitSounds feature.
 *
 * <p>Mirrors Soup's {@code HitSounds} module: custom sound disabled, {@code Hit} palette entry,
 * volume {@code 1.0} in {@code [0.1, 2.0]}, pitch {@code 1.0} in {@code [0.5, 2.0]}, crit-only
 * disabled, and unity sweep/crit/knockback volumes.</p>
 */
final class HitSoundsSettings {
    private final Setting<Boolean> customSound;
    private final Setting<HitSoundType> soundType;
    private final Setting<Float> volume;
    private final Setting<Float> pitch;
    private final Setting<Boolean> onlyCrits;
    private final Setting<Float> sweepVolume;
    private final Setting<Float> critVolume;
    private final Setting<Float> knockbackVolume;
    private final List<Setting<?>> all;

    HitSoundsSettings() {
        this.customSound = Settings.bool("enablecustomsound", false);
        this.soundType = Settings.enumValue(
            "soundtype",
            HitSoundType.class,
            HitSoundType.HIT
        ).visibleWhen(customSound::value);
        this.volume = Settings.floating("volume", 1.0f, 0.1f, 2.0f)
            .visibleWhen(customSound::value);
        this.pitch = Settings.floating("pitch", 1.0f, 0.5f, 2.0f)
            .visibleWhen(customSound::value);
        this.onlyCrits = Settings.bool("onlycrits", false)
            .visibleWhen(customSound::value);
        this.sweepVolume = Settings.floating("sweepvolume", 1.0f, 0.0f, 2.0f);
        this.critVolume = Settings.floating("critvolume", 1.0f, 0.0f, 2.0f);
        this.knockbackVolume = Settings.floating("knockbackvolume", 1.0f, 0.0f, 2.0f);
        this.all = List.of(
            customSound,
            soundType,
            volume,
            pitch,
            onlyCrits,
            sweepVolume,
            critVolume,
            knockbackVolume
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean customSound() {
        return customSound.value();
    }

    HitSoundType soundType() {
        return soundType.value();
    }

    float volume() {
        return volume.value();
    }

    float pitch() {
        return pitch.value();
    }

    boolean onlyCrits() {
        return onlyCrits.value();
    }

    float sweepVolume() {
        return sweepVolume.value();
    }

    float critVolume() {
        return critVolume.value();
    }

    float knockbackVolume() {
        return knockbackVolume.value();
    }
}
