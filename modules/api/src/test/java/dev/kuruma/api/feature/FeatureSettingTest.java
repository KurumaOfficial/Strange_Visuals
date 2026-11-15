package dev.kuruma.api.feature;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

class FeatureSettingTest {

    /** The shape the client reads the menu key from: one feature, one well-known setting. */
    private static final class WithSettings extends Feature {
        private final KeyBindSetting openMenu = settings().keyBind("openmenu", GLFW.GLFW_KEY_0);
        private final FloatSetting level = settings().floating("level", 1.0f, 0.0f, 1.0f);

        private WithSettings() {
            super("probe", FeatureCategory.CLIENT);
        }
    }

    private final WithSettings feature = new WithSettings();

    @Test
    void aDeclaredSettingIsFoundById() {
        Optional<Setting<?>> found = feature.setting("openmenu");

        assertTrue(found.isPresent());
        assertEquals(feature.openMenu, found.orElseThrow());
        assertEquals("level", feature.setting("level").orElseThrow().id());
    }

    @Test
    void anUnknownIdIsEmptyAndNotAnError() {
        assertEquals(Optional.empty(), feature.setting("ghost"));
    }

    @Test
    void lookupRequiresAnId() {
        assertThrows(NullPointerException.class, () -> feature.setting(null));
    }

    @Test
    void lookupSeesTheWholeDeclaredList() {
        for (Setting<?> setting : feature.settingList()) {
            assertEquals(setting, feature.setting(setting.id()).orElseThrow());
        }
    }
}
