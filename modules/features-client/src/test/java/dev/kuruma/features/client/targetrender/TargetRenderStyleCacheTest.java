package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.perf.AllocationProbe;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

class TargetRenderStyleCacheTest {
    private static volatile int sink;

    @Test
    void styleIsCachedUntilASettingChanges() {
        TargetRenderSettings settings = new TargetRenderSettings();
        TargetRenderStyle first = settings.style();

        assertSame(first, settings.style());

        Setting<TargetRenderType> renderType = setting(settings.all(), "rendertype");
        renderType.set(TargetRenderType.CIRCLE);
        TargetRenderStyle second = settings.style();

        assertNotSame(first, second);
        assertEquals(TargetRenderType.CIRCLE, second.renderType());
        assertSame(second, settings.style());
    }

    @Test
    void cachedStyleDoesNotAllocate() {
        TargetRenderSettings settings = new TargetRenderSettings();
        settings.style();

        AllocationProbe.assertNoAllocation(
            "TargetRenderSettings.style",
            () -> sink = settings.style().speedMod() > 0.0f ? 1 : 0
        );
    }

    @Test
    void friendsStyleIsCachedAndInvalidated() {
        FriendsTargetRenderSettings settings = new FriendsTargetRenderSettings();
        TargetRenderStyle first = settings.style();

        assertSame(first, settings.style());

        Setting<TargetRenderType> renderType = setting(settings.all(), "rendertype");
        renderType.set(TargetRenderType.GHOSTS);

        assertNotSame(first, settings.style());
        assertEquals(TargetRenderType.GHOSTS, settings.style().renderType());
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(Iterable<Setting<?>> settings, String id) {
        for (Setting<?> setting : settings) {
            if (setting.id().equals(id)) {
                return (Setting<T>) setting;
            }
        }
        throw new IllegalArgumentException("Unknown setting: " + id);
    }
}
