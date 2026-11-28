package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

class DirectionFeatureTest {

    @Test
    void theCompassFollowsTheGamesYaw() {
        // Yaw 0 looks south (+Z), 90 west (-X), 180 north (-Z), -90 east (+X).
        assertEquals(0, DirectionFeature.sector(0));
        assertEquals(2, DirectionFeature.sector(90));
        assertEquals(4, DirectionFeature.sector(180));
        assertEquals(4, DirectionFeature.sector(-180));
        assertEquals(6, DirectionFeature.sector(-90));
        assertEquals(6, DirectionFeature.sector(270));
        assertEquals(1, DirectionFeature.sector(45));
        assertEquals(7, DirectionFeature.sector(-45));
    }

    @Test
    void anEighthIsCenteredOnItsDirection() {
        assertEquals(0, DirectionFeature.sector(22.4f));
        assertEquals(1, DirectionFeature.sector(22.6f));
        assertEquals(0, DirectionFeature.sector(-22.4f));
        assertEquals(7, DirectionFeature.sector(-22.6f));
    }

    @Test
    void everySectorHasANameAndAnAxis() {
        assertEquals(8, DirectionFeature.NAME_KEYS.length);
        assertEquals(8, DirectionFeature.AXES.length);
        assertEquals("-X", DirectionFeature.AXES[DirectionFeature.sector(90)]);
        assertEquals("+X -Z", DirectionFeature.AXES[DirectionFeature.sector(-135)]);
    }

    @Test
    void settingsAndElementAreAsDocumented() {
        var feature = new DirectionFeature();
        assertFalse(((BooleanSetting) feature.setting("precise").orElseThrow()).get());
        assertEquals(true, ((BooleanSetting) feature.setting("name").orElseThrow()).get());
        assertEquals("direction", HudElements.DIRECTION.id());
        assertEquals("", feature.heading());
    }
}
