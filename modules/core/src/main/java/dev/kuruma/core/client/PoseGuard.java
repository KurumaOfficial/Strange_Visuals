package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;

/** Reusable render-listener stack seeded from the vanilla pose without exposing its stack. */
final class PoseGuard {

    private final PoseStack scratch = new PoseStack();

    PoseStack begin(PoseStack source) {
        while (!scratch.isEmpty()) {
            scratch.popPose();
        }
        scratch.last().set(source.last());
        return scratch;
    }
}
