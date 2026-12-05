package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class PresenceArtTest {

    @Test
    void framesStepEveryIntervalAndWrapAround() {
        assertEquals(0, PresenceArt.frameAt(0, 20, true));
        assertEquals(0, PresenceArt.frameAt(19_999, 20, true));
        assertEquals(1, PresenceArt.frameAt(20_000, 20, true));
        assertEquals(3, PresenceArt.frameAt(79_999, 20, true));
        assertEquals(0, PresenceArt.frameAt(80_000, 20, true));
        assertEquals(1, PresenceArt.frameAt(100_000, 20, true));
        assertEquals(2, PresenceArt.frameAt(3_600_000L * 24 * 40 + 40_000, 20, true));
    }

    @Test
    void withoutAnimationItIsAlwaysTheFirstFrame() {
        assertEquals(0, PresenceArt.frameAt(1_000_000, 20, false));
        assertEquals(0, PresenceArt.frameAt(-5, 20, true));
    }

    @Test
    void pictureKeysAreSeasonAndFrameNumber() {
        assertEquals("winter_1", PresenceArt.largeImage(Season.WINTER, 0));
        assertEquals("spring_2", PresenceArt.largeImage(Season.SPRING, 1));
        assertEquals("summer_3", PresenceArt.largeImage(Season.SUMMER, 2));
        assertEquals("autumn_4", PresenceArt.largeImage(Season.AUTUMN, 3));
        List<String> keys = PresenceArt.allImageKeys();
        assertEquals(20, keys.size());
        assertEquals(20, new HashSet<>(keys).size());
        assertTrue(keys.containsAll(List.of("newyear", "state_menu", "state_single", "state_server")));
    }

    @Test
    void theNewYearLinksItsAnimatedPictureFromTheBuildForEveryFrame() {
        String picture = PresenceArt.largeImage(Season.NEW_YEAR, 0);
        assertTrue(picture.startsWith("https://") && picture.endsWith("/tools/discord/newyear.webp"), picture);
        for (int frame = 1; frame < PresenceArt.FRAMES; frame++) {
            assertEquals(picture, PresenceArt.largeImage(Season.NEW_YEAR, frame));
        }
    }

    @Test
    void withoutAUsableLinkTheUploadedStillPictureIsUsed() {
        assertEquals("newyear", PresenceArt.linkOr("/no/such/pictures.properties", "newyear", "newyear"));
        assertEquals("newyear", PresenceArt.linkOr(PresenceArt.PICTURES_RESOURCE, "missing", "newyear"));
    }
}
