package dev.kuruma.features.hud.targethud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TargetHudStateTest {
    @Test
    void decelerateAnimationReachesTarget() {
        TargetHudState state = new TargetHudState();
        state.updateAnimation(true, TargetHudAnimationType.DECELERATE, 200, 0L);

        assertEquals(0.0f, state.value(0L), 0.001f);
        assertEquals(0.75f, state.value(100L), 0.001f);
        assertEquals(1.0f, state.value(200L), 0.001f);
    }

    @Test
    void fadeOutStartsFromCurrentValue() {
        TargetHudState state = new TargetHudState();
        state.updateAnimation(true, TargetHudAnimationType.LINEAR, 100, 0L);
        state.updateAnimation(false, TargetHudAnimationType.LINEAR, 100, 100L);

        assertEquals(1.0f, state.value(100L), 0.001f);
        assertEquals(0.5f, state.value(150L), 0.001f);
        assertEquals(0.0f, state.value(200L), 0.001f);
    }

    @Test
    void healthStartsFullAndDeceleratesToTarget() {
        TargetHudState state = new TargetHudState();
        state.updateHealth(20.0f, 20.0f, 0L);
        assertEquals(61.0f, state.health(), 0.001f);

        state.updateHealth(10.0f, 20.0f, 100L);
        state.tickHealth(175L);
        assertEquals(38.125f, state.animatedHealth(), 0.01f);

        state.tickHealth(250L);
        assertEquals(30.5f, state.health(), 0.001f);
    }

    @Test
    void resetClearsTargetAndHealth() {
        TargetHudState state = new TargetHudState();
        state.updateHealth(20.0f, 20.0f, 0L);
        state.updateAnimation(true, TargetHudAnimationType.LINEAR, 100, 0L);
        state.reset();

        assertEquals(0.0f, state.health(), 0.001f);
        assertEquals(0.0f, state.value(100L), 0.001f);
    }
}
