package dev.kuruma.core.style;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.style.Style;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class StyleSlotTest {

    private record Look(String id, String nameKey) implements Style {
        Look(String id) {
            this(id, "gui.style." + id + ".name");
        }
    }

    private static final Look SOUP = new Look("soup");
    private static final Look NEON = new Look("neon");
    private static final Look MINIMAL = new Look("minimal");

    private final StyleSlot<Look> slot = new StyleSlot<>("gui", "soup");

    @Test
    void emptySlotHasNoActiveStyleAndRejectsSelection() {
        assertEquals(Optional.empty(), slot.active());
        assertTrue(slot.available().isEmpty());
        assertTrue(slot.options().isEmpty());
        assertFalse(slot.select("soup"));
    }

    @Test
    void preferredDefaultWinsOverRegistrationOrderAndFirstRegisteredIsTheFallback() {
        slot.register(NEON);
        assertEquals(Optional.of(NEON), slot.active());
        slot.register(SOUP);
        assertEquals(Optional.of(SOUP), slot.active());

        StyleSlot<Look> withoutPreferred = new StyleSlot<>("gui", "soup");
        withoutPreferred.register(MINIMAL);
        withoutPreferred.register(NEON);
        assertEquals(Optional.of(MINIMAL), withoutPreferred.active());
    }

    @Test
    void availableStylesAndOptionsFollowRegistrationOrderAndAreReadOnly() {
        slot.register(NEON);
        slot.register(SOUP);

        assertEquals(List.of(NEON, SOUP), slot.available());
        assertEquals(
            List.of(new SelectOption("neon", "gui.style.neon.name"), new SelectOption("soup", "gui.style.soup.name")),
            slot.options());
        assertThrows(UnsupportedOperationException.class, () -> slot.available().clear());
        assertThrows(UnsupportedOperationException.class, () -> slot.options().clear());
    }

    @Test
    void registrationRejectsDuplicatesMalformedIdsAndLateStyles() {
        slot.register(SOUP);

        assertThrows(IllegalArgumentException.class, () -> slot.register(new Look("soup", "other.key")));
        assertThrows(IllegalArgumentException.class, () -> slot.register(new Look("Theme 1")));
        assertThrows(IllegalArgumentException.class, () -> slot.register(new Look("")));
        slot.freeze();
        assertTrue(slot.isFrozen());
        assertThrows(IllegalStateException.class, () -> slot.register(NEON));
        assertEquals(List.of(SOUP), slot.available());
    }

    @Test
    void selectionBeforeFreezeIsSilentAndAfterFreezeNotifiesOncePerChange() {
        List<String> heard = new ArrayList<>();
        slot.addListener(style -> heard.add(style.id()));
        slot.register(SOUP);
        slot.register(NEON);

        assertTrue(slot.select("neon"));
        assertEquals(Optional.of(NEON), slot.active());
        assertTrue(heard.isEmpty());

        slot.freeze();
        assertTrue(slot.select("neon"));
        assertTrue(slot.select("soup"));
        assertTrue(slot.select("soup"));
        assertTrue(slot.select("neon"));

        assertEquals(List.of("soup", "neon"), heard);
    }

    @Test
    void unknownIdKeepsTheActiveStyle() {
        slot.register(SOUP);
        slot.register(NEON);
        slot.select("neon");
        slot.freeze();

        assertFalse(slot.select("removed_style"));
        assertEquals(Optional.of(NEON), slot.active());
    }

    @Test
    void failingListenerDoesNotBlockTheOthersAndCanBeRemoved() {
        List<String> heard = new ArrayList<>();
        java.util.function.Consumer<Style> recorder = style -> heard.add(style.id());
        slot.addListener(style -> {
            throw new IllegalStateException("listener under test");
        });
        slot.addListener(recorder);
        slot.register(SOUP);
        slot.register(NEON);
        slot.freeze();

        slot.select("neon");
        slot.removeListener(recorder);
        slot.select("soup");

        assertEquals(List.of("neon"), heard);
        assertEquals(Optional.of(SOUP), slot.active());
    }
}
