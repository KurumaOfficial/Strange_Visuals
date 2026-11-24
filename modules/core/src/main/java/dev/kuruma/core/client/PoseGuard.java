package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import org.slf4j.Logger;

/**
 * Puts a pose stack back after a listener: pops what the listener left pushed down to the entry it
 * started on, then that entry. The stack keeps one {@link PoseStack.Pose} object per depth, so the
 * entry is found by identity. A listener that returns normally is expected to be balanced; one that
 * failed may leave anything, and is the reason this exists. Allocation-free.
 */
final class PoseGuard {

    /** Deeper than any listener pushes; a stack still off after this many pops is left as it is. */
    private static final int LIMIT = 64;

    private PoseGuard() {
    }

    /**
     * @param mark {@code pose.last()} right after the caller's own {@code pushPose()}
     */
    static void restore(PoseStack pose, PoseStack.Pose mark, Logger logger) {
        int popped = 0;
        while (pose.last() != mark && !pose.isEmpty() && popped < LIMIT) {
            pose.popPose();
            popped++;
        }
        if (pose.last() != mark) {
            logger.error("A listener popped the pose stack below where it started; the stack is left as it is");
            return;
        }
        pose.popPose();
    }
}
