package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ModulesListRowStateTest {
    @Test
    void fadeInReachesTargetAfterSoupDuration() {
        ModulesListRowState row = ModulesListRowState.feature(new StubFeature("theme", 12));

        row.target(true, 1000L);
        assertEquals(0.0f, row.value(1000L));
        assertEquals(0.5f, row.value(1050L));
        assertEquals(1.0f, row.value(1100L));
        assertEquals(1.0f, row.value(1200L));
    }

    @Test
    void fadeOutStartsAtCurrentValue() {
        ModulesListRowState row = ModulesListRowState.feature(new StubFeature("theme", 12));
        row.target(true, 0L);

        row.target(false, 50L);
        assertEquals(0.5f, row.value(50L));
        assertEquals(0.375f, row.value(75L));
        assertEquals(0.25f, row.value(100L));
        assertEquals(0.0f, row.value(150L));
    }

    @Test
    void newRowStartsHidden() {
        ModulesListRowState row = ModulesListRowState.feature(new StubFeature("theme", 12));

        row.target(false, 500L);
        assertEquals(0.0f, row.value(500L));
        assertEquals(0.0f, row.value(700L));
    }

    @Test
    void verticalPositionInterpolatesPerTick() {
        ModulesListRowState row = ModulesListRowState.feature(new StubFeature("theme", 12));
        row.targetY(100.0f);

        row.interpolateY();
        assertEquals(30.0f, row.currentY(), 0.001f);

        row.interpolateY();
        assertEquals(51.0f, row.currentY(), 0.001f);
    }

    @Test
    void countsFeatureSettings() {
        ModulesListRowState row = ModulesListRowState.feature(new StubFeature("theme", 12));

        assertEquals(12, row.settingsCount());
        assertNull(row.categoryLabel());
    }

    private static final class StubFeature implements Feature {
        private final String id;
        private final List<Setting<?>> settings;

        private StubFeature(String id, int settingsCount) {
            this.id = id;
            Setting<?>[] values = new Setting<?>[settingsCount];
            for (int i = 0; i < settingsCount; i++) {
                values[i] = dev.kuruma.api.setting.Settings.bool("value" + i, false);
            }
            this.settings = List.of(values);
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public FeatureCategory category() {
            return FeatureCategory.CLIENT;
        }

        @Override
        public List<Setting<?>> settings() {
            return settings;
        }
    }
}
