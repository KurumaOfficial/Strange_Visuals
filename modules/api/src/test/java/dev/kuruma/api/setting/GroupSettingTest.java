package dev.kuruma.api.setting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GroupSettingTest {

    private final Settings settings = Settings.of("fog");
    private final GroupSetting group = settings.group("fog");
    private final FloatSetting distance = settings.in(group).floating("fogdistance", 100, 20, 200);
    private final BooleanSetting custom = settings.in(group).bool("customfogcolor", false);
    private final BooleanSetting outside = settings.bool("outside", false);

    @Test
    void settingsDeclaredInAGroupJoinItAndStayInTheFlatList() {
        assertEquals(List.of(distance, custom), group.children());
        assertSame(group, distance.group().orElseThrow());
        assertTrue(outside.group().isEmpty());
        assertEquals(List.of(group, distance, custom, outside), settings.list());
        assertEquals("setting.fog.fog.name", group.nameKey());
    }

    @Test
    void aGroupIsChangedWhenAnyChildIsAndResetsThemAll() {
        assertTrue(group.isDefault());
        custom.set(true);
        assertFalse(group.isDefault());
        group.reset();
        assertFalse(custom.get());
        assertTrue(group.isDefault());
    }

    @Test
    void onlyAGroupWithAToggleHasAValueToStore() {
        assertFalse(group.isPersistent());
        assertThrows(IllegalStateException.class, () -> group.set(true));
        GroupSetting toggled = settings.group("extra", true, true);
        assertTrue(toggled.isPersistent());
        assertTrue(toggled.get());
        toggled.set(false);
        assertFalse(toggled.isDefault());
    }

    @Test
    void aGroupOfAnotherOwnerIsRefused() {
        GroupSetting foreign = Settings.of("light").group("light");
        assertThrows(IllegalArgumentException.class, () -> settings.in(foreign));
    }
}
