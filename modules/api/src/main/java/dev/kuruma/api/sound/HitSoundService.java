package dev.kuruma.api.sound;

/**
 * Volume bridge for the Soup-style hit sounds.
 *
 * <p>The feature publishes its three vanilla attack volume multipliers through this service so the
 * client-world sound hook does not depend on the feature module.</p>
 */
public interface HitSoundService {
    /**
     * Returns whether the feature is enabled.
     *
     * @return {@code true} while hit sounds are active
     */
    boolean active();

    /**
     * Returns the sweep attack volume multiplier.
     *
     * @return multiplier in {@code [0, 2]}
     */
    float sweepVolume();

    /**
     * Returns the critical hit volume multiplier.
     *
     * @return multiplier in {@code [0, 2]}
     */
    float critVolume();

    /**
     * Returns the knockback attack volume multiplier.
     *
     * @return multiplier in {@code [0, 2]}
     */
    float knockbackVolume();
}
