package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.render.WorldFogBlur;
import java.lang.management.ManagementFactory;
import org.junit.jupiter.api.Test;

class FogBlurFocusTest {

    @Test
    void theFocusFollowsItsTargetSmoothly() {
        assertEquals(10.0f, FogBlurFeature.follow(Float.NaN, 10.0f, 0.016f), 0);
        assertEquals(5.0f, FogBlurFeature.follow(5.0f, 20.0f, 0.0f), 1e-6f);
        float step = FogBlurFeature.follow(5.0f, 20.0f, 0.016f);
        assertTrue(step > 5.0f && step < 20.0f);
        assertEquals(20.0f, FogBlurFeature.follow(5.0f, 20.0f, 10.0f), 1e-3f);
    }

    private static long allocated() {
        return ((com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean())
            .getThreadAllocatedBytes(Thread.currentThread().threadId());
    }

    @Test
    void aFocusThatHoldsStillMakesNothingAndAMovingOneMakesAnEqualLook() {
        WorldFogBlur.Look base = new WorldFogBlur.Look(6, 50, true, 0x4178AAFF, false, 0.3f, 0.7f, 1.0f);
        WorldFogBlur.Look first = FogBlurFeature.withFocus(base, null, null, 12.0f, 4.0f, 16.0f, true);
        assertEquals(new WorldFogBlur.Focus(12.0f, 4.0f, 16.0f, true), first.focus());
        // same focus, same base: the same object back
        assertTrue(first == FogBlurFeature.withFocus(base, base, first, 12.0f, 4.0f, 16.0f, true));
        // any change of the focus, or a new base after a setting changed, makes a new look
        assertTrue(first != FogBlurFeature.withFocus(base, base, first, 12.5f, 4.0f, 16.0f, true));
        assertTrue(first != FogBlurFeature.withFocus(base, base, first, 12.0f, 4.0f, 16.0f, false));
        WorldFogBlur.Look other = new WorldFogBlur.Look(7, 50, true, 0x4178AAFF, false, 0.3f, 0.7f, 1.0f);
        assertEquals(other.withFocus(first.focus()), FogBlurFeature.withFocus(other, base, first, 12.0f, 4.0f, 16.0f, true));
        assertTrue(first != FogBlurFeature.withFocus(other, base, first, 12.0f, 4.0f, 16.0f, true));

        WorldFogBlur.Look kept = first;
        for (int i = 0; i < 50_000; i++) {
            kept = FogBlurFeature.withFocus(base, base, kept, 12.0f, 4.0f, 16.0f, true);
        }
        long before = allocated();
        for (int i = 0; i < 100_000; i++) {
            kept = FogBlurFeature.withFocus(base, base, kept, 12.0f, 4.0f, 16.0f, true);
        }
        long bytes = allocated() - before;
        assertTrue(first == kept);
        assertTrue(bytes < 4_096, "a held focus made " + bytes + " bytes in 100000 frames");
    }
}
