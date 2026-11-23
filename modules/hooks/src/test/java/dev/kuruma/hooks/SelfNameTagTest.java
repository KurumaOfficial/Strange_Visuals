package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.client.CameraType;
import net.minecraft.world.scores.Team.Visibility;
import org.junit.jupiter.api.Test;

final class SelfNameTagTest {

    @Test
    void showsInEitherThirdPersonView() {
        assertFalse(SelfNameTag.eligible(CameraType.FIRST_PERSON, 4, false, Visibility.ALWAYS));
        assertTrue(SelfNameTag.eligible(CameraType.THIRD_PERSON_BACK, 4, false, Visibility.ALWAYS));
        assertTrue(SelfNameTag.eligible(CameraType.THIRD_PERSON_FRONT, 4, false, Visibility.ALWAYS));
    }

    @Test
    void keepsVanillaDistanceLimits() {
        var camera = CameraType.THIRD_PERSON_BACK;
        assertTrue(SelfNameTag.eligible(camera, 4095, false, Visibility.ALWAYS));
        assertFalse(SelfNameTag.eligible(camera, 4096, false, Visibility.ALWAYS));
        assertTrue(SelfNameTag.eligible(camera, 1023, true, Visibility.ALWAYS));
        assertFalse(SelfNameTag.eligible(camera, 1024, true, Visibility.ALWAYS));
    }

    @Test
    void appliesTheLocalTeamsOwnVisibility() {
        var camera = CameraType.THIRD_PERSON_BACK;
        assertTrue(SelfNameTag.eligible(camera, 4, false, Visibility.HIDE_FOR_OTHER_TEAMS));
        assertFalse(SelfNameTag.eligible(camera, 4, false, Visibility.HIDE_FOR_OWN_TEAM));
        assertFalse(SelfNameTag.eligible(camera, 4, false, Visibility.NEVER));
    }
}
