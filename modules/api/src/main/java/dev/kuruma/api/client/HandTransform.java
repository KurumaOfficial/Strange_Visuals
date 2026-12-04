package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Changes to how the first-person hands are held and swung, set through
 * {@link OverrideSlots#HAND_TRANSFORM}. All methods run on the render thread for each hand drawn.
 */
public interface HandTransform {

    /** The active mode's saved first-person pose, expressed in the rendered hand's frame. */
    interface EditablePose {
        float x();
        float y();
        float z();
        float size();
        void place(float x, float y);
        void depth(double wheel);
        void resize(double wheel, int axis);
        default boolean axisScale() { return false; }
        default boolean rotating() { return false; }
        default float pitch() { return 0; }
        default float yaw() { return 0; }
        default void rotate(float pitch, float yaw) { }
        default void roll(double wheel) { }
        void reset();
    }

    /** Returns controls for a hand, or null when this transform has no editable model. */
    default EditablePose editablePose(InteractionHand hand, HumanoidArm renderedArm) {
        return null;
    }

    /** Samples any motion that needs to be shared by both first-person hands this frame. */
    default void beginFrame(LocalPlayer player) {
    }

    /** Whether this hand pose supplies its own walking motion for this frame. */
    default boolean replacesViewBob(LocalPlayer player) {
        return false;
    }

    /** The side used by first-person drawing for the item in the main hand. */
    default HumanoidArm renderedMainArm(HumanoidArm original) {
        return original;
    }

    /** Moves the hand before vanilla places it. */
    default void offset(PoseStack pose, InteractionHand hand, ItemStack stack) {
    }

    /** Moves the rendered hand, including changes linked to its physical side on screen. */
    default void offset(PoseStack pose, InteractionHand hand, ItemStack stack, HumanoidArm renderedArm) {
        offset(pose, hand, stack);
    }

    /** Moves the rendered hand with vanilla's current equipment transition available. */
    default void offset(PoseStack pose, InteractionHand hand, ItemStack stack, HumanoidArm renderedArm,
                        float equipProgress) {
        offset(pose, hand, stack, renderedArm);
    }

    /** The size the held item is drawn at; 1 for vanilla. */
    default float scale(InteractionHand hand) {
        return 1;
    }

    /**
     * Transforms the item after the hand pose, immediately before it is rendered.
     *
     * @param activeItem the player's item in use, or {@link ItemStack#EMPTY}
     */
    default void itemPose(PoseStack pose, InteractionHand hand, ItemStack stack, HumanoidArm renderedArm,
                          ItemStack activeItem) {
        float scale = scale(hand);
        if (scale != 1) {
            pose.scale(scale, scale, scale);
        }
    }

    /**
     * Places a hand holding an ordinary item in place of vanilla's raise-and-swing.
     *
     * @param side 1 for the right arm, -1 for the left
     * @return {@code true} when it placed the hand and vanilla's transform is to be skipped
     */
    default boolean swing(PoseStack pose, InteractionHand hand, float swingProgress, int side, HumanoidArm arm) {
        return false;
    }

    /** Places the hand using both the swing progress and vanilla's equip progress. */
    default boolean swing(PoseStack pose, InteractionHand hand, float swingProgress, float equipProgress,
                          int side, HumanoidArm arm) {
        return swing(pose, hand, swingProgress, side, arm);
    }

    /** How many times longer a swing lasts than vanilla's; 1 for vanilla. */
    default float swingDuration() {
        return 1;
    }

    /**
     * The local player's swing length in ticks.
     *
     * @param vanilla vanilla's length, with haste and mining fatigue
     * @param itemTicks the length the item in the main hand gives before those effects
     */
    default int swingDuration(int vanilla, int itemTicks) {
        return (int) (vanilla * swingDuration());
    }

    /** One first-person hand that a transform may draw itself, with what vanilla would have drawn it with. */
    interface HandDraw {
        AbstractClientPlayer player();

        InteractionHand hand();

        /** The side of the screen the hand is on (the main hand's, swapped when the hands are). */
        HumanoidArm arm();

        ItemStack stack();

        /** Vanilla's swing progress of this hand, 0 when it is not swinging. */
        float swingProgress();

        /** Vanilla's equip progress of this hand: 0 raised, 1 lowered. */
        float equipProgress();

        PoseStack pose();

        SubmitNodeCollector collector();

        int light();

        /**
         * Draws {@link #stack()} at the pose as it stands, through the layers and the fade vanilla's own item
         * goes through ({@link OverrideSlots#HAND_ITEM_LAYERS}, {@link OverrideSlots#HAND_ITEM_FADE}) and
         * after {@link HandTransform#itemPose}.
         */
        void item(ItemDisplayContext context);

        /**
         * As {@link #item(ItemDisplayContext)}, for {@code shown} instead of {@link #stack()}: the item a hand clip puts in
         * the hand for its time (ADR-0441).
         */
        void item(ItemStack shown, ItemDisplayContext context);

        /**
         * Draws {@link #stack()}, a filled map, as vanilla draws a map held in one hand (the canvas and its frame), at the
         * pose as it stands. The transform lays the pose; vanilla's own map placement is not made (ADR-0388).
         */
        void map();
    }

    /** Whether this transform draws a hand that holds a map itself ({@link HandDraw#map()}). */
    default boolean drawsMaps() {
        return false;
    }

    /**
     * Whether both hands are drawn this frame although the game would draw one (it leaves the off hand out while a bow or
     * crossbow is used with the main hand): a transform that moves both arms asks for the off hand's arm too.
     */
    default boolean drawsBothHands(LocalPlayer player) {
        return false;
    }

    /** Whether this transform draws the hands itself this frame ({@link #drawHand}); asked before each hand. */
    default boolean drawsHands() {
        return false;
    }

    /**
     * Draws the hand and the item in it in place of vanilla's: the transform places and draws both through
     * {@code draw}. Asked for each hand drawn before vanilla places it, except for a hand holding a map unless {@link #drawsMaps()}.
     *
     * @return {@code true} when the hand was drawn and vanilla's drawing is to be skipped
     */
    default boolean drawHand(HandDraw draw) {
        return false;
    }
}
