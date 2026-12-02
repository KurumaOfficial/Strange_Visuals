package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

/** The world drawing runs at once, or waits for the late stage when a feature holds it back (ADR-0379). */
class WorldRenderDispatcherTest {

    private final WorldRenderDispatcher world = new WorldRenderDispatcher(new FeatureManager(new DefaultServiceRegistry()));
    private final List<String> calls = new ArrayList<>();

    private void listen() {
        world.addListener(context -> calls.add(context.camera().x + "/" + context.partialTick() + "/" + context.frameId()));
    }

    @Test
    void withNothingHeldBackTheListenersDrawAtOnce() {
        listen();
        assertFalse(world.deferred());
        world.render(new PoseStack(), null, new Vec3(1, 2, 3), null, 0.25f);
        assertEquals(List.of("1.0/0.25/1"), calls);
    }

    @Test
    void aHeldFrameIsDrawnOnceWithTheNotedCameraAndPartialTick() {
        listen();
        Object owner = new Object();
        world.deferToLate(owner, true);
        assertTrue(world.deferred());

        world.hold(new Vec3(5, 0, 0), null, 0.5f);
        assertTrue(calls.isEmpty(), "nothing is drawn in the main pass");
        assertTrue(world.renderHeld(new PoseStack(), null));
        assertEquals(List.of("5.0/0.5/1"), calls);
        assertFalse(world.renderHeld(new PoseStack(), null), "a frame is drawn once");
        assertEquals(1, calls.size());
    }

    @Test
    void aFrameThatWasNotDrawnCanBeDropped() {
        listen();
        world.deferToLate(this, true);
        world.hold(Vec3.ZERO, null, 0f);
        world.dropHeld();
        assertFalse(world.renderHeld(new PoseStack(), null));
        assertTrue(calls.isEmpty());
    }

    @Test
    void theDrawingStaysHeldBackUntilEveryOwnerHasTakenItsRequestBack() {
        Object first = new Object();
        Object second = new Object();
        world.deferToLate(first, true);
        world.deferToLate(second, true);
        world.deferToLate(first, true);
        world.deferToLate(first, false);
        assertTrue(world.deferred());
        world.deferToLate(second, false);
        assertFalse(world.deferred());
        world.deferToLate(second, false);
        assertFalse(world.deferred(), "taking back a request twice changes nothing");
    }

    @Test
    void takingTheLastRequestBackForgetsAHeldFrame() {
        listen();
        Object owner = new Object();
        world.deferToLate(owner, true);
        world.hold(Vec3.ZERO, null, 0f);
        world.deferToLate(owner, false);
        assertFalse(world.renderHeld(new PoseStack(), null));
        assertTrue(calls.isEmpty());
    }

    @Test
    void aFailingListenerIsDroppedAndTheOthersStillDrawInTheLateStage() {
        world.addListener(context -> {
            throw new IllegalStateException("broken");
        });
        listen();
        world.deferToLate(this, true);
        world.hold(Vec3.ZERO, null, 0f);
        assertTrue(world.renderHeld(new PoseStack(), null));
        assertEquals(1, calls.size());
        world.hold(Vec3.ZERO, null, 0f);
        world.renderHeld(new PoseStack(), null);
        assertEquals(2, calls.size(), "the broken one is not called again");
    }

    @Test
    void theLateStageKnowsTheStageAfterTheBlur() {
        var stages = dev.kuruma.api.client.LatePasses.Stage.values();
        assertEquals(dev.kuruma.api.client.LatePasses.Stage.AFTER_BLUR, stages[stages.length - 1]);
        assertEquals(dev.kuruma.api.client.LatePasses.Stage.BLUR, stages[stages.length - 2]);
    }
}
