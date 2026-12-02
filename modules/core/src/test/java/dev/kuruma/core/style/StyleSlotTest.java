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

    private static final Look STYLE1 = new Look("style1");
    private static final Look NEON = new Look("neon");
    private static final Look MINIMAL = new Look("minimal");

    private final StyleSlot<Look> slot = new StyleSlot<>("gui", "style1");

    @Test
    void emptySlotHasNoActiveStyleAndRejectsSelection() {
        assertEquals(Optional.empty(), slot.active());
        assertTrue(slot.available().isEmpty());
        assertTrue(slot.options().isEmpty());
        assertFalse(slot.select("style1"));
    }

    @Test
    void preferredDefaultWinsOverRegistrationOrderAndFirstRegisteredIsTheFallback() {
        slot.register(NEON);
        assertEquals(Optional.of(NEON), slot.active());
        slot.register(STYLE1);
        assertEquals(Optional.of(STYLE1), slot.active());

        StyleSlot<Look> withoutPreferred = new StyleSlot<>("gui", "style1");
        withoutPreferred.register(MINIMAL);
        withoutPreferred.register(NEON);
        assertEquals(Optional.of(MINIMAL), withoutPreferred.active());
    }

    @Test
    void availableStylesAndOptionsFollowRegistrationOrderAndAreReadOnly() {
        slot.register(NEON);
        slot.register(STYLE1);

        assertEquals(List.of(NEON, STYLE1), slot.available());
        assertEquals(
            List.of(new SelectOption("neon", "gui.style.neon.name"), new SelectOption("style1", "gui.style.style1.name")),
            slot.options());
        assertThrows(UnsupportedOperationException.class, () -> slot.available().clear());
        assertThrows(UnsupportedOperationException.class, () -> slot.options().clear());
    }

    @Test
    void registrationRejectsDuplicatesMalformedIdsAndLateStyles() {
        slot.register(STYLE1);

        assertThrows(IllegalArgumentException.class, () -> slot.register(new Look("style1", "other.key")));
        assertThrows(IllegalArgumentException.class, () -> slot.register(new Look("Theme 1")));
        assertThrows(IllegalArgumentException.class, () -> slot.register(new Look("")));
        slot.freeze();
        assertTrue(slot.isFrozen());
        assertThrows(IllegalStateException.class, () -> slot.register(NEON));
        assertEquals(List.of(STYLE1), slot.available());
    }

    @Test
    void selectionBeforeFreezeIsSilentAndAfterFreezeNotifiesOncePerChange() {
        List<String> heard = new ArrayList<>();
        slot.addListener(style -> heard.add(style.id()));
        slot.register(STYLE1);
        slot.register(NEON);

        assertTrue(slot.select("neon"));
        assertEquals(Optional.of(NEON), slot.active());
        assertTrue(heard.isEmpty());

        slot.freeze();
        assertTrue(slot.select("neon"));
        assertTrue(slot.select("style1"));
        assertTrue(slot.select("style1"));
        assertTrue(slot.select("neon"));

        assertEquals(List.of("style1", "neon"), heard);
    }

    @Test
    void unknownIdKeepsTheActiveStyle() {
        slot.register(STYLE1);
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
        slot.register(STYLE1);
        slot.register(NEON);
        slot.freeze();

        slot.select("neon");
        slot.removeListener(recorder);
        slot.select("style1");

        assertEquals(List.of("neon"), heard);
        assertEquals(Optional.of(STYLE1), slot.active());
    }

    @Test
    void stylesStandInTheOrderOfTheirIdsWhateverTheRegistrationOrder() {
        for (String id : List.of("style9", "style2_new", "style10", "style5_panel", "style1", "style2", "style5")) {
            slot.register(new Look(id));
        }
        assertEquals(List.of("style1", "style2", "style2_new", "style5", "style5_panel", "style9", "style10"),
            slot.available().stream().map(Look::id).toList());
        assertEquals(slot.available().stream().map(Look::id).toList(),
            slot.options().stream().map(SelectOption::id).toList());
    }
}
