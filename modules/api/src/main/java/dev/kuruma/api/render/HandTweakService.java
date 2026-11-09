package dev.kuruma.api.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

/**
 * First-person hand bridge shared between the HandTweaks feature and the item-in-hand hook.
 *
 * <p>The feature owns settings and animation math; the mixin only calls these methods around the
 * vanilla render calls.</p>
 */
public interface HandTweakService {
    /**
     * Returns whether the feature is enabled.
     *
     * @return {@code true} while hand tweaks are active
     */
    boolean active();

    /**
     * Applies the configured position and rotation offsets for one hand.
     *
     * @param hand  rendered hand
     * @param stack rendered item stack
     * @param pose  current hand pose
     */
    void applyOffsets(InteractionHand hand, ItemStack stack, PoseStack pose);

    /**
     * Returns the configured scale for one hand.
     *
     * @param hand rendered hand
     * @return scale in {@code [0.1, 2]}
     */
    float scale(InteractionHand hand);

    /**
     * Returns whether the vanilla swing animation is replaced for the given hand.
     *
     * @param hand rendered hand
     * @return {@code true} when the feature supplies a custom swing
     */
    boolean overridesSwing(InteractionHand hand);

    /**
     * Applies the selected custom swing animation.
     *
     * @param pose          current hand pose
     * @param swingProgress vanilla swing progress in {@code [0, 1]}
     */
    void applySwing(PoseStack pose, float swingProgress);

    /**
     * Scales the vanilla hand swing duration.
     *
     * @param vanillaDuration vanilla duration in ticks
     * @return adjusted duration in ticks, at least {@code 1}
     */
    int swingDuration(int vanillaDuration);
}
