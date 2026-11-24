package dev.kuruma.api.client;

import net.minecraft.world.entity.LivingEntity;

/** Optional model tint for a living entity: after the local player's hit, or while it flashes hurt. */
public interface HitColor {

    /** The active tint for this exact entity instance, or {@code null}. */
    Flash forEntity(LivingEntity entity);

    /** A short-lived tint shared with the entity's render snapshot. */
    @FunctionalInterface
    interface Flash {

        /** Blends the model's RGB and keeps its original alpha. */
        int tint(int argb);

        /** Blends the equipped armor's RGB when armor tint is enabled. */
        default int tintArmor(int argb) {
            return argb;
        }

        /**
         * Whether the body is drawn as a flat silhouette: a plain white texture, translucent, in the
         * colour {@link #tint} returns, keeping vanilla's red hurt overlay.
         */
        default boolean solid() {
            return false;
        }
    }
}
