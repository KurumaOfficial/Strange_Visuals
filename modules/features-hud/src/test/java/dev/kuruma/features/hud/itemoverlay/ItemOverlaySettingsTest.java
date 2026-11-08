package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemOverlaySettingsTest {
    private static final List<String> IDS = List.of(
        "enableitemscale",
        "itemscale",
        "customdurabilitybar",
        "durabilitybarshadow",
        "barcolormode",
        "barcolorcount",
        "bargradientcolors",
        "barcoloranimation",
        "customstackcount",
        "usecustomfont",
        "addprefix",
        "enablecustomcolor",
        "stackcountcolor",
        "customcooldown",
        "cooldownstyle",
        "showcooldownnumber",
        "cooldowncolormode",
        "cooldowncolor",
        "cooldownalpha"
    );

    @Test
    void mirrorsSoupDefaults() {
        ItemOverlaySettings settings = new ItemOverlaySettings();

        assertEquals(19, settings.all().size());
        assertFalse(settings.enableItemScale());
        assertEquals(1.0f, settings.itemScale());
        assertTrue(settings.customDurabilityBar());
        assertTrue(settings.durabilityBarShadow());
        assertEquals(BarColorMode.SYNC, settings.barColorMode());
        assertEquals(BarColorCount.SOLO, settings.customBarColorsCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.customBarColors()
        );
        assertEquals(BarColorAnimation.WAVE, settings.barColorAnimation());
        assertTrue(settings.customStackCount());
        assertTrue(settings.useCustomFont());
        assertTrue(settings.addPrefix());
        assertFalse(settings.enableCustomColor());
        assertEquals(0xFFFFFFFF, settings.stackCountColor());
        assertTrue(settings.customCooldown());
        assertEquals(CooldownStyle.BAR, settings.cooldownStyle());
        assertFalse(settings.showCooldownNumber());
        assertEquals(CooldownColorMode.SYNC, settings.cooldownColorMode());
        assertEquals(0xFFFFFFFF, settings.cooldownColor());
        assertEquals(0.5f, settings.cooldownAlpha());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new ItemOverlaySettings().all().stream().map(Setting::id).toList();

        assertEquals(IDS, ids);
    }

    @Test
    void itemScaleIsVisibleOnlyWithScaling() {
        ItemOverlaySettings settings = new ItemOverlaySettings();
        Setting<?> enable = setting(settings, "enableitemscale");
        Setting<?> scale = setting(settings, "itemscale");

        assertFalse(scale.isVisible());
        set(enable, true);
        assertTrue(scale.isVisible());
    }

    @Test
    void customBarColorsFollowBarMode() {
        ItemOverlaySettings settings = new ItemOverlaySettings();
        Setting<?> customBar = setting(settings, "customdurabilitybar");
        Setting<?> mode = setting(settings, "barcolormode");
        Setting<?> count = setting(settings, "barcolorcount");
        Setting<?> colors = setting(settings, "bargradientcolors");
        Setting<?> animation = setting(settings, "barcoloranimation");
        Setting<?> shadow = setting(settings, "durabilitybarshadow");

        assertTrue(shadow.isVisible());
        assertTrue(mode.isVisible());
        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());

        set(mode, BarColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(animation.isVisible());

        set(customBar, false);
        assertFalse(shadow.isVisible());
        assertFalse(mode.isVisible());
        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());
    }

    @Test
    void stackCountChildrenFollowCustomCount() {
        ItemOverlaySettings settings = new ItemOverlaySettings();
        Setting<?> custom = setting(settings, "customstackcount");
        Setting<?> font = setting(settings, "usecustomfont");
        Setting<?> prefix = setting(settings, "addprefix");
        Setting<?> customColor = setting(settings, "enablecustomcolor");
        Setting<?> color = setting(settings, "stackcountcolor");

        assertTrue(font.isVisible());
        assertTrue(prefix.isVisible());
        assertTrue(customColor.isVisible());
        assertFalse(color.isVisible());

        set(customColor, true);
        assertTrue(color.isVisible());

        set(custom, false);
        assertFalse(font.isVisible());
        assertFalse(prefix.isVisible());
        assertFalse(customColor.isVisible());
        assertFalse(color.isVisible());
    }

    @Test
    void cooldownChildrenFollowCooldownState() {
        ItemOverlaySettings settings = new ItemOverlaySettings();
        Setting<?> custom = setting(settings, "customcooldown");
        Setting<?> style = setting(settings, "cooldownstyle");
        Setting<?> number = setting(settings, "showcooldownnumber");
        Setting<?> mode = setting(settings, "cooldowncolormode");
        Setting<?> color = setting(settings, "cooldowncolor");
        Setting<?> alpha = setting(settings, "cooldownalpha");

        assertTrue(style.isVisible());
        assertTrue(number.isVisible());
        assertTrue(mode.isVisible());
        assertTrue(alpha.isVisible());
        assertFalse(color.isVisible());

        set(mode, CooldownColorMode.CUSTOM);
        assertTrue(color.isVisible());

        set(custom, false);
        assertFalse(style.isVisible());
        assertFalse(number.isVisible());
        assertFalse(mode.isVisible());
        assertFalse(color.isVisible());
        assertFalse(alpha.isVisible());
    }

    private static Setting<?> setting(ItemOverlaySettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
