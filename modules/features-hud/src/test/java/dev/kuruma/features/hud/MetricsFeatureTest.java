package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

class MetricsFeatureTest {

    @Test
    void speedIsTheMeanStepTimesTwenty() {
        assertEquals(0, MetricsFeature.meanSpeed(new double[10], 0));
        double[] steps = {0.2, 0.2, 0.4, 0, 0, 0, 0, 0, 0, 0};
        assertEquals(0.8 / 3 * 20, MetricsFeature.meanSpeed(steps, 3), 1e-9);
        assertEquals(0.8 / 10 * 20, MetricsFeature.meanSpeed(steps, 10), 1e-9);
    }

    @Test
    void defaultsAreTheReadingsTheGameShowsAndNothingElse() {
        var feature = new MetricsFeature();
        for (String id : new String[] {"fps", "ping", "tps", "speed", "serverbrand"}) {
            assertTrue(((BooleanSetting) feature.setting(id).orElseThrow()).get(), id);
        }
        assertFalse(((BooleanSetting) feature.setting("durability").orElseThrow()).get());
        assertFalse(((BooleanSetting) feature.setting("bps").orElseThrow()).get());
        // The counters of containers are off until the player asks (ADR-0394).
        assertFalse(((BooleanSetting) feature.setting("chests").orElseThrow()).get());
        assertFalse(((BooleanSetting) feature.setting("shulkers").orElseThrow()).get());
        assertTrue(((BooleanSetting) feature.setting("doublechests").orElseThrow()).get());
        assertEquals("metrics", HudElements.METRICS.id());
        assertFalse(feature.hasContent());
        assertEquals(0, feature.size());
    }

    @Test
    void aDoubleChestIsOneChestWhenMerged() {
        assertEquals(0, ContainerTally.chestCount(0, 0, true));
        assertEquals(3, ContainerTally.chestCount(3, 0, true));
        // Two chests that are one double chest, and a lone barrel.
        assertEquals(2, ContainerTally.chestCount(3, 2, true));
        assertEquals(3, ContainerTally.chestCount(3, 2, false));
        // A half whose partner is out of view or out of range still is a chest.
        assertEquals(1, ContainerTally.chestCount(1, 1, true));
        assertEquals(3, ContainerTally.chestCount(5, 4, true));
    }

    @Test
    void containersAreCountedOnlyWithinTheMarkRange() throws Exception {
        String source = java.nio.file.Files.readString(java.nio.file.Path.of(
            "src/main/java/dev/kuruma/features/hud/ContainerTally.java"));
        assertTrue(source.contains("MarkRange.within("), "the radius is the shared one");
        assertTrue(source.contains("MarkRange.BLOCKS"), "the chunks scanned are the shared radius");
        assertFalse(source.matches("(?s).*\\b(20 \\* 20|400)\\b.*"), "no radius of its own");
    }
}
