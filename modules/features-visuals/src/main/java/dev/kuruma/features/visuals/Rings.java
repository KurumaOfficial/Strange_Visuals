package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.anim.Easing;
import java.util.Arrays;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * What the reference's glowing rings share (JumpCircles, HitBubbles): growing in, holding and
 * fading out on two easings; colouring by the accent or custom colours as one wave or round the
 * corners; and the textured square laid as the reference lays it.
 */
final class Rings {

    private final Vector3f corner = new Vector3f();

    /** Corner colours, in the reference's order. */
    final int[] colors = new int[4];

    /** The ring's strength at {@code seconds}: eases in, holds at 1, eases out. */
    static double strength(double seconds, double appear, double exist, double disappear, Easing in, Easing out) {
        if (seconds <= appear) {
            return in.apply(seconds / appear);
        }
        if (seconds <= appear + exist) {
            return 1;
        }
        return 1 - out.apply((seconds - appear - exist) / disappear);
    }

    /** How fast a ring turns at {@code seconds}: full while shown, slowing to nothing as it fades. */
    static float turnFactor(double seconds, double appear, double exist, double disappear) {
        return seconds <= appear + exist ? 1 : (float) (1 - (seconds - appear - exist) / disappear);
    }

    /** Fills {@link #colors}: the accent, the custom wave, or the custom colours round the corners. */
    void color(int accent, int[] palette, boolean cornered, float alpha, long now) {
        if (palette == null) {
            Arrays.fill(colors, ColorCycles.fade(accent | 0xFF000000, alpha));
        } else if (!cornered || palette.length == 1) {
            Arrays.fill(colors, ColorCycles.fade(ColorCycles.wave(palette, now), alpha));
        } else {
            for (int i = 0; i < 4; i++) {
                colors[i] = ColorCycles.fade(ColorCycles.around(palette, i * 90, now), alpha);
            }
        }
    }

    /**
     * A square of half-size {@code half} centred at camera-relative ({@code x}, {@code y}, {@code z}),
     * in the plane {@code orientation} turns local x and y into; texture corners and colours as the
     * reference places them.
     */
    void square(VertexConsumer consumer, PoseStack.Pose pose, Quaternionf orientation, float x, float y, float z, float half) {
        vertex(consumer, pose, orientation, x, y, z, -half, half, 0, 0, colors[0]);
        vertex(consumer, pose, orientation, x, y, z, half, half, 0, 1, colors[1]);
        vertex(consumer, pose, orientation, x, y, z, half, -half, 1, 1, colors[3]);
        vertex(consumer, pose, orientation, x, y, z, -half, -half, 1, 0, colors[2]);
    }

    private void vertex(VertexConsumer consumer, PoseStack.Pose pose, Quaternionf orientation, float x, float y, float z,
                        float u, float v, float texU, float texV, int color) {
        Vector3f at = orientation.transform(corner.set(u, v, 0));
        consumer.addVertex(pose, x + at.x, y + at.y, z + at.z).setUv(texU, texV).setColor(color);
    }
}
