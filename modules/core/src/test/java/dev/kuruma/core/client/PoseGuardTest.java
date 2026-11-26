package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class PoseGuardTest {

    @Test
    void copiesVanillaPoseAndNormalsWithoutSharingTheStack() {
        PoseStack source = new PoseStack();
        source.pushPose();
        source.translate(3, 4, 5);
        source.scale(2, 3, 4);
        PoseStack.Pose vanilla = source.last().copy();
        PoseGuard guard = new PoseGuard();

        PoseStack listener = guard.begin(source);
        assertEquals(vanilla.pose(), listener.last().pose());
        assertEquals(vanilla.normal(), listener.last().normal());
        assertThrows(NoSuchElementException.class, listener::popPose);
        listener.pushPose();
        listener.translate(7, 8, 9);

        assertEquals(vanilla.pose(), source.last().pose());
        assertFalse(source.isEmpty());
        assertSame(listener, guard.begin(source));
        assertTrue(listener.isEmpty());
        assertEquals(vanilla.pose(), listener.last().pose());
        assertEquals(vanilla.normal(), listener.last().normal());
    }
}
