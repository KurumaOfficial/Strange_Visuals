package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Settings;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.jupiter.api.Test;

final class PlayerMarkersTest {

    @Test
    @SuppressWarnings("unchecked")
    void playerShapesAreOptInAndFollowTheStyle4Variant() {
        var settings = Settings.of("hitboxes");
        var style4 = new AtomicBoolean(false);
        var markers = new PlayerMarkers(settings, style4::get);
        var group = (GroupSetting) settings.list().getFirst();
        var shape = (EnumSetting<PlayerMarkers.Shape>) group.children().getFirst();
        var bones = (BooleanSetting) group.children().get(4);
        assertFalse(markers.active());
        group.set(true);
        bones.set(true);
        assertFalse(markers.skeleton());

        style4.set(true);
        assertTrue(markers.active());
        assertTrue(markers.skeleton());
        assertEquals(0.2f, markers.cornerLength());
        shape.set(PlayerMarkers.Shape.BOX);
        assertEquals(-1.0f, markers.cornerLength());
    }
}
