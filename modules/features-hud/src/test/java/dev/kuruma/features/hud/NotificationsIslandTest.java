package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.api.setting.EnumSetting;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.Test;

/** What the notifications feature gives style 5's island (ADR-0186). */
final class NotificationsIslandTest {

    @Test
    @SuppressWarnings("unchecked")
    void theLookIsASettingThatStartsAsTheStack() {
        NotificationsFeature feature = new NotificationsFeature(new HudIconStyle() {
            @Override public boolean visible() { return true; }
            @Override public boolean colored() { return false; }
            @Override public boolean gradient() { return false; }
        });
        var look = (EnumSetting<NotificationsView.Look>) feature.setting("look").orElseThrow();
        assertEquals(NotificationsView.Look.STACK, look.value());
        assertEquals(NotificationsView.Look.STACK, feature.look());
        look.set(NotificationsView.Look.ISLAND);
        assertEquals(NotificationsView.Look.ISLAND, feature.look());
        // Not started: nothing to show either way.
        assertFalse(feature.hasContent());
    }

    @Test
    void theIdleNameFollowsNameProtection() {
        assertEquals("Steve", NotificationsFeature.shownName("Steve", null));
        var protect = new NameProtectValue("Steve", "Protect", List.of(), "Friend", true);
        assertEquals("Protect", NotificationsFeature.shownName("Steve", protect));
        var off = new NameProtectValue("", "Protect", List.of(), "Friend", true);
        assertEquals("Steve", NotificationsFeature.shownName("Steve", off));
    }

    @Test
    void theClockIsHoursAndMinutes() {
        StringBuilder out = new StringBuilder();
        NotificationsFeature.clock(LocalTime.of(7, 5), out);
        assertEquals("07:05", out.toString());
        NotificationsFeature.clock(LocalTime.of(23, 59, 59), out);
        assertEquals("23:59", out.toString());
    }

    @Test
    void combatBossBarsAreReadAsTheReferenceReadsThem() {
        assertTrue(NotificationsFeature.isPvp("Режим ПВП - 25 сек."));
        assertTrue(NotificationsFeature.isPvp("PvP 0:30"));
        assertTrue(NotificationsFeature.isPvp("Вы в режиме боя: 12"));
        assertTrue(NotificationsFeature.isPvp("бой"));
        assertFalse(NotificationsFeature.isPvp("pvpzone"));
        assertFalse(NotificationsFeature.isPvp("Боец"));
        assertFalse(NotificationsFeature.isPvp("   "));
        StringBuilder digits = new StringBuilder();
        NotificationsFeature.digits("Режим ПВП - 1:25", digits);
        assertEquals("125", digits.toString());
        NotificationsFeature.digits("", digits);
        assertEquals("", digits.toString());
        assertEquals(150, NotificationsFeature.GOOD_LATENCY);
    }
}
