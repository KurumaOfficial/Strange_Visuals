package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** The arithmetic of the eighth style's downpour (ADR-0290): where the drops fall, how many, how they are tinted and when the ground wets. */
class Style8DownpourTest {

    @Test
    void theHashOfADropIsTheReferencesAtControlSeeds() {
        // Worked out apart from the Java, from the reference's expression, with 32-bit wrap-around.
        assertEquals(0.5068131532768749F, Style8Downpour.noise(1), 1e-6F);
        assertEquals(0.788586251621271F, Style8Downpour.noise(2), 1e-6F);
        assertEquals(0.06684977492942702F, Style8Downpour.noise(3), 1e-6F);
        assertEquals(0.20234988937209125F, Style8Downpour.noise(100), 1e-6F);
        assertEquals(0.48297856107423515F, Style8Downpour.noise(661), 1e-6F);
        for (int seed = -50; seed < 5000; seed++) {
            float value = Style8Downpour.noise(seed);
            assertTrue(value >= 0.0F && value <= 1.0F, "seed " + seed);
        }
    }

    @Test
    void theNumberOfDropsFollowsTheLookAndHowHardItPours() {
        assertEquals(220, Style8Downpour.count(false, 1.0F));
        assertEquals(620, Style8Downpour.count(true, 1.0F));
        assertEquals(110, Style8Downpour.count(false, 0.5F));
        assertEquals(0, Style8Downpour.count(true, 0.0F));
    }

    @Test
    void aColourIsMovedTowardsBlackOrWhiteAndAnAlphaIsPutBackIn() {
        assertEquals(0xBFD4FF, Style8Downpour.mix(0xBFD4FF, 0xFFFFFF, 0.0F));
        assertEquals(0xFFFFFF, Style8Downpour.mix(0xBFD4FF, 0xFFFFFF, 1.0F));
        assertEquals(0x000000, Style8Downpour.mix(0xBFD4FF, 0x000000, 5.0F), "the amount is kept within 0 and 1");
        // 0xBF = 191, a quarter of the way to 0: 143.25 -> 143 = 0x8F; 0xD4 = 212 -> 159; 0xFF -> 191.
        assertEquals(0x8F9FBF, Style8Downpour.mix(0xBFD4FF, 0x000000, 0.25F));
        assertEquals(0x52 << 24 | 0x8F9FBF, Style8Downpour.argb(0x8F9FBF, 0.32F));
        assertEquals(0xFF << 24, Style8Downpour.argb(0, 4.0F));
        assertEquals(0, Style8Downpour.argb(0, -1.0F));
    }

    @Test
    void aDropSeenEdgeOnIsThickerAndOneFacingTheLightIsBrighter() {
        // A quad across the view, facing the camera at the origin: thickness 1.
        Vector3f a = new Vector3f(-0.1F, 1.0F, -5.0F);
        Vector3f b = new Vector3f(0.1F, 1.0F, -5.0F);
        Vector3f c = new Vector3f(0.1F, 0.0F, -5.0F);
        Vector3f d = new Vector3f(-0.1F, 0.0F, -5.0F);
        float faced = Style8Downpour.surface(a, b, c, d);
        assertTrue(faced > 0.6F && faced < 1.01F, "faced: " + faced);
        // A quad seen from the side: thickness grows, capped at 2.7 before the light.
        Vector3f e = new Vector3f(-5.0F, 1.0F, -0.1F);
        Vector3f f = new Vector3f(-5.0F, 1.0F, 0.1F);
        Vector3f g = new Vector3f(-5.0F, 0.0F, 0.1F);
        Vector3f h = new Vector3f(-5.0F, 0.0F, -0.1F);
        assertTrue(Style8Downpour.surface(e, f, g, h) > 0.6F);
        // A quad folded to nothing is left as it is.
        Vector3f p = new Vector3f(1, 1, -3);
        assertEquals(1.0F, Style8Downpour.surface(p, p, p, p));
    }

    @Test
    void aDropStandsWhereTheDiscOfThirteenBlocksPutsIt() {
        int[] column = new int[2];
        for (int index : new int[] {0, 1, 7, 100, 219, 619}) {
            Style8Downpour.column(index, 100.3, -40.7, column);
            double angle = Style8Downpour.noise(index * 3 + 2) * Math.PI * 2.0;
            double radius = Math.sqrt(Style8Downpour.noise(index * 3 + 1)) * 13.0;
            assertEquals((int) Math.floor(100.3 + Math.cos(angle) * radius), column[0], "x of " + index);
            assertEquals((int) Math.floor(-40.7 + Math.sin(angle) * radius), column[1], "z of " + index);
            double away = Math.hypot(column[0] + 0.5 - 100.3, column[1] + 0.5 - -40.7);
            assertTrue(away <= 13.0 + 1.0, "inside the disc: " + away);
        }
    }

    @Test
    void aDropFallsThroughNineBlocksAtItsOwnPaceAndItsCornersAreTheReferencesQuad() {
        Vec3 eye = new Vec3(10.5, 70.0, -3.5);
        int[] column = {14, -9};
        int ground = 64;
        for (int index : new int[] {0, 5, 42, 300}) {
            float seed = Style8Downpour.noise(index * 3 + 3);
            float time = 3.25F;
            float roof = 70.0F + 9.0F;
            float travelled = (time * (14.0F + seed * 7.0F) + seed * 97.0F) % Math.max(1.0F, roof - ground);
            float altitude = roof - travelled;
            Style8Downpour.Streak streak = new Style8Downpour.Streak();
            boolean inAir = Style8Downpour.shape(index, eye, column, ground, time, streak);
            assertEquals(altitude >= ground, inAir, "in the air " + index);
            if (!inAir) {
                continue;
            }
            float head = altitude - 70.0F;
            float tail = head + 0.85F * (0.7F + seed * 0.6F);
            float half = 0.012F * (1.0F + seed);
            float dx = 14.5F - 10.5F;
            float dz = -8.5F - -3.5F;
            float length = (float) Math.sqrt(dx * dx + dz * dz);
            float sideX = -dz / length * half;
            float sideZ = dx / length * half;
            float[][] expected = {
                {dx - sideX, tail, dz - sideZ}, {dx + sideX, tail, dz + sideZ},
                {dx + sideX * 0.35F, head, dz + sideZ * 0.35F}, {dx - sideX * 0.35F, head, dz - sideZ * 0.35F}};
            for (int corner = 0; corner < 4; corner++) {
                assertEquals(expected[corner][0], streak.corner[corner].x, 1e-5F, "x " + index + "/" + corner);
                assertEquals(expected[corner][1], streak.corner[corner].y, 1e-5F, "y " + index + "/" + corner);
                assertEquals(expected[corner][2], streak.corner[corner].z, 1e-5F, "z " + index + "/" + corner);
            }
            assertEquals(Style8Downpour.surface(streak.corner[0], streak.corner[1], streak.corner[2], streak.corner[3]),
                streak.shade, 1e-6F);
        }
    }

    @Test
    void aDropThatHasReachedTheGroundIsNotDrawn() {
        // Ground at the top of the nine blocks: whatever the drop does it is below or at the ground.
        Style8Downpour.Streak streak = new Style8Downpour.Streak();
        int[] column = {3, 3};
        assertEquals(false, Style8Downpour.shape(0, new Vec3(0.5, 70.0, 0.5), column, 200, 1.0F, streak));
    }

    @Test
    void theGroundWetsAndDriesAtTheReferencesRateAndAStepRippleEnds() {
        float present = 0.0F;
        for (int frame = 0; frame < 60; frame++) {
            present = Style8WetPass.follow(present, 1.0F, 1.0F / 60.0F);
        }
        // One second at 1.4 a second: 1 - (1 - 1.4/60)^60.
        assertEquals(1.0F - (float) Math.pow(1.0 - 1.4 / 60.0, 60), present, 1e-4F);
        assertEquals(1.0F, Style8WetPass.follow(0.0F, 1.0F, 10.0F), "never past what is wanted, however long the frame");
        assertEquals(0.0F, Style8WetPass.stepAge(10.0, 10.0));
        assertEquals(0.5F, Style8WetPass.stepAge(10.4, 10.0), 1e-5F);
        assertTrue(Style8WetPass.stepAge(11.0, 10.0) > 1.0F, "a step ripple is over after 0.8 s");
    }

    @Test
    void theUniformBlockIsFourVectorsAndTwoMatrices() {
        assertEquals(192, Style8WetPass.UNIFORM_SIZE);
    }
}
