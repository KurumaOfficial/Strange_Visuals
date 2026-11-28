package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.HandItemLayers;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * HandsShader's sixth-style layers around the first-person item (ADR-0178), in the reference's
 * order: the trail and the outline mask under the item, then vanilla's item unless only the
 * pattern is shown, then the pattern over it; the outline is painted once the world is done.
 */
final class Style6HandLayers implements HandItemLayers {

    /** What the layers read each time, from the feature's settings. */
    interface Look {

        boolean pattern();

        boolean outline();

        boolean trail();

        dev.kuruma.render.HandSilhouettes.Pattern patternType();

        float speed();

        float opacity();

        boolean patternOnly();

        float trailLength();

        float trailDensity();
    }

    private final BooleanSupplier active;
    private final IntSupplier color;
    private final Look look;
    private boolean drawsItem = true;

    Style6HandLayers(BooleanSupplier active, IntSupplier color, Look look) {
        this.active = active;
        this.color = color;
        this.look = look;
    }

    /** Starts a frame of the hand pass. */
    void beginFrame() {
        dev.kuruma.render.HandSilhouettes.beginFrame();
    }

    private static int index(InteractionHand hand) {
        return hand == InteractionHand.MAIN_HAND ? 0 : 1;
    }

    @Override
    public void beforeItem(LivingEntity holder, ItemStack stack, ItemDisplayContext context, PoseStack pose,
                           SubmitNodeCollector collector, InteractionHand hand) {
        drawsItem = true;
        int index = index(hand);
        if (!active.getAsBoolean()) {
            dev.kuruma.render.HandSilhouettes.clearTrail(index);
            return;
        }
        boolean any = look.pattern() || look.outline() || look.trail();
        if (stack.isEmpty() || !any) {
            dev.kuruma.render.HandSilhouettes.clearTrail(index);
            return;
        }
        dev.kuruma.render.HandSilhouettes.prepare(index, holder, stack, context);
        int rgb = color.getAsInt();
        if (look.trail()) {
            dev.kuruma.render.HandSilhouettes.trail(index, pose, collector, rgb, look.trailLength(), look.trailDensity());
        } else {
            dev.kuruma.render.HandSilhouettes.clearTrail(index);
        }
        if (look.outline()) {
            dev.kuruma.render.HandSilhouettes.mask(index, pose);
        }
        drawsItem = !(look.pattern() && look.patternOnly());
    }

    @Override
    public boolean drawsItem() {
        return drawsItem;
    }

    @Override
    public void afterItem(LivingEntity holder, ItemStack stack, ItemDisplayContext context, PoseStack pose,
                          SubmitNodeCollector collector, InteractionHand hand) {
        drawsItem = true;
        if (!active.getAsBoolean() || stack.isEmpty() || !look.pattern()) {
            return;
        }
        dev.kuruma.render.HandSilhouettes.pattern(index(hand), pose, collector, look.patternType(), color.getAsInt(),
            look.opacity(), dev.kuruma.render.HandSilhouettes.packedTime(System.currentTimeMillis(), look.speed()));
    }

    @Override
    public void worldFinished() {
        dev.kuruma.render.HandSilhouettes.compositeOutline(color.getAsInt());
    }
}
