package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.KeystrokesView.Key;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

class KeystrokesFeatureTest {

    @Test
    void clicksStayInTheCountForOneSecond() {
        var window = new KeystrokesFeature.ClickWindow();
        window.add(1000);
        window.add(1500);
        window.add(1999);
        window.trim(1999);
        assertEquals(3, window.count());
        window.trim(2000);
        assertEquals(2, window.count());
        window.trim(2999);
        assertEquals(0, window.count());
    }

    @Test
    void theWindowGrowsPastItsFirstSizeKeepingTheOrder() {
        var window = new KeystrokesFeature.ClickWindow();
        for (int i = 0; i < 100; i++) {
            window.add(i * 5L);
        }
        assertEquals(100, window.count());
        window.trim(1000 + 49 * 5L);
        assertEquals(50, window.count());
        window.clear();
        assertEquals(0, window.count());
    }

    @Test
    void clicksPerSecondNeedTheMouseButtonsAndHiddenRowsTakeNoRoom() {
        var feature = new KeystrokesFeature();
        var mouse = (BooleanSetting) feature.setting("mousebuttons").orElseThrow();
        var cps = (BooleanSetting) feature.setting("cps").orElseThrow();
        var space = (BooleanSetting) feature.setting("space").orElseThrow();
        var scale = (FloatSetting) feature.setting("scale").orElseThrow();
        assertEquals(0.8f, scale.min());
        assertEquals(2.0f, scale.max());
        assertTrue(feature.showCps());
        assertEquals(4, feature.rows());
        mouse.set(false);
        assertFalse(cps.isVisible());
        assertFalse(feature.showCps());
        assertFalse(feature.shown(Key.ATTACK));
        assertEquals(3, feature.rows());
        space.set(false);
        assertFalse(feature.shown(Key.JUMP));
        assertEquals(2, feature.rows());
        assertEquals(0, feature.cps(Key.FORWARD));
        assertEquals("keystrokes", HudElements.KEYSTROKES.id());
    }
}
