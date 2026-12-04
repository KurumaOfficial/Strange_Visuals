package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.MarkRange;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Every visual that marks another player or thing reads the owner's 20 blocks from one place (ADR-0347 section 3). */
final class MarkRangeUsersTest {

    /** The visuals whose limit is a constant of their own; each must be the shared one. */
    @Test
    void theConstantsOfTheMarksAreTheSharedBorder() {
        assertEquals(MarkRange.SQUARED, Style5TargetEsp.MAX_DISTANCE_SQUARED);
        assertEquals(MarkRange.SQUARED, Style6TargetEsp.MAX_DISTANCE_SQUARED);
        assertEquals(MarkRange.BLOCKS, Style9Trail.RANGE);
        assertEquals(MarkRange.BLOCKS, PearlTrail.RANGE);
        assertEquals(MarkRange.BLOCKS, Style2Boxes.LIMITED_RANGE);
        assertEquals(MarkRange.BLOCKS, TrajectoriesFeature.RANGE);
        assertEquals(MarkRange.BLOCKS, ArrowNametagFeature.MAX_RANGE);
        assertEquals(MarkRange.BLOCKS, BreakHighlightFeature.MAX_RANGE);
    }

    /** The visuals that name the border by value or through the helper: the source must say so, not a number of its own. */
    @Test
    void theSourcesNameTheSharedBorderNotANumber() throws IOException {
        List<String> users = List.of("Style5TargetEsp", "Style6TargetEsp", "Style9Trail", "PearlTrail", "Style2Boxes",
            "TrajectoriesFeature", "ArrowNametagFeature", "BreakHighlightFeature", "PlayerOutlinesFeature",
            // the places the review's list missed (ADR-0353)
            "ItemRadiusFeature", "Style4TargetEsp", "SoulEffect", "TargetRig", "PlayerAura", "Style4Hitboxes",
            "SpiritKillEffect", "Style7TargetEsp", "HitParticlesFeature", "DroppedItemsFeature", "TntTimerFeature",
            "Style6WorldParticles", "HitboxesFeature", "Style7Boxes",
            // the hit range circles of other players (ADR-0427)
            "HitRangeFeature");
        List<String> ownTwenties = List.of("20.0 * 20.0", "20 * 20", "<= 400", "> 400", "RANGE = 20", "RANGE_SQ = 400",
            "\"range\", 20", "2f, 20f");
        Path directory = Path.of("src/main/java/dev/kuruma/features/visuals");
        for (String user : users) {
            String source = Files.readString(directory.resolve(user + ".java"));
            assertTrue(source.contains("MarkRange."), user + " does not read MarkRange");
            for (String own : ownTwenties) {
                assertTrue(!source.contains(own), user + " keeps a twenty of its own: " + own);
            }
        }
    }
}
