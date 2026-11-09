package dev.kuruma.features.hud.notifications;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NotificationsFeatureTest {
    @Test
    void featureRegistersAndUnregistersElement() {
        TestHud hud = new TestHud();
        NotificationsFeature feature = feature(hud, new TestPositions(), sound -> {
        });

        assertEquals("notifications", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertTrue(feature.settings().isEmpty());
        assertFalse(feature.isEnabledByDefault());

        feature.onEnable();
        assertEquals(1, hud.elements.size());
        assertEquals(NotificationsHudElement.ID, hud.elements.get(0).id());
        assertEquals(50, feature.y());

        feature.onFeatureToggled("totempop", true);
        assertEquals(1, feature.notifications().size());

        feature.onDisable();
        assertTrue(hud.elements.isEmpty());
        assertTrue(feature.notifications().isEmpty());
    }

    @Test
    void toggleCreatesSoupRowsAndSounds() {
        TestHud hud = new TestHud();
        List<NotificationSound> sounds = new ArrayList<>();
        NotificationsFeature feature = feature(hud, new TestPositions(), sounds::add);
        feature.onEnable();

        feature.onFeatureToggled("totempop", true);

        NotificationItem enabled = feature.notifications().get(0);
        assertEquals("Module ", enabled.prefix());
        assertEquals("TotemPop", enabled.name());
        assertEquals(" - enabled!", enabled.suffix());
        assertEquals(0xFF55FF55, enabled.highlightColor());
        assertEquals(List.of(NotificationSound.ENABLE), sounds);

        feature.onFeatureToggled("totempop", false);

        NotificationItem disabled = feature.notifications()
            .stream()
            .filter(item -> item.highlightColor() == 0xFFFF5555)
            .findFirst()
            .orElseThrow();
        assertEquals("TotemPop", disabled.name());
        assertEquals(
            List.of(NotificationSound.ENABLE, NotificationSound.DISABLE),
            sounds
        );
    }

    @Test
    void disabledFeatureIgnoresToggles() {
        NotificationsFeature feature = feature(new TestHud(), new TestPositions(), sound -> {
        });

        feature.onFeatureToggled("totempop", true);

        assertTrue(feature.notifications().isEmpty());
    }

    @Test
    void soundEventsUseSoupIdentifiers() {
        assertEquals(2, NotificationSound.values().length);
        assertEquals("module_enable", NotificationSound.ENABLE.path());
        assertEquals(
            "minecraft:module_enable",
            NotificationSound.ENABLE.soundEvent().location().toString()
        );
        assertEquals(
            "minecraft:module_disable",
            NotificationSound.DISABLE.soundEvent().location().toString()
        );
    }

    private static NotificationsFeature feature(
        TestHud hud,
        TestPositions positions,
        NotificationsFeature.NotificationSoundPlayer soundPlayer
    ) {
        return new NotificationsFeature(
            new TestCatalog(),
            hud,
            positions,
            new TestTheme(),
            new TestLocalization(),
            new IconStyle(),
            soundPlayer
        );
    }

    private static final class TestFeature implements Feature {
        @Override
        public String id() {
            return "totempop";
        }

        @Override
        public String nameKey() {
            return "module.totempop.name";
        }
    }

    private static final class TestHud implements HudRenderService {
        private final List<HudElement> elements = new ArrayList<>();

        @Override
        public void register(HudElement element) {
            elements.add(element);
        }

        @Override
        public void unregister(String id) {
            elements.removeIf(element -> element.id().equals(id));
        }

        @Override
        public List<HudElement> elements() {
            return List.copyOf(elements);
        }
    }

    private static final class TestCatalog implements FeatureCatalog {
        private final Feature feature = new TestFeature();

        @Override
        public List<Feature> features() {
            return List.of(feature);
        }

        @Override
        public boolean isEnabled(String id) {
            return false;
        }

        @Override
        public boolean setEnabled(String id, boolean enabled) {
            return false;
        }
    }

    private static final class TestPositions implements HudPositionService {
        @Override
        public HudPosition position(String elementId, int defaultX, int defaultY) {
            return new HudPosition(defaultX, defaultY);
        }

        @Override
        public void setPosition(String elementId, int x, int y) {
        }
    }

    private static final class TestLocalization implements LocalizationService {
        @Override
        public KurumaLocale locale() {
            return KurumaLocale.EN_US;
        }

        @Override
        public void setLocale(KurumaLocale locale) {
        }

        @Override
        public String get(String key, Object... args) {
            return switch (key) {
                case "module.totempop.name" -> "TotemPop";
                case "notification.module.enabled" -> "Module " + args[0] + " - enabled!";
                case "notification.module.disabled" -> "Module " + args[0] + " - disabled!";
                case "notification.sample" -> "Example Notification";
                default -> key;
            };
        }

        @Override
        public String get(KurumaLocale locale, String key, Object... args) {
            return get(key, args);
        }

        @Override
        public boolean hasTranslation(String key) {
            return true;
        }
    }

    private static final class TestTheme implements ThemeService {
        @Override
        public ThemePalette palette() {
            return ThemePalettes.DARK;
        }

        @Override
        public int[] clientColors() {
            return new int[]{0xFFE91E63};
        }

        @Override
        public int primaryClientColor() {
            return 0xFFE91E63;
        }

        @Override
        public float fadeSpeed() {
            return 1.0f;
        }

        @Override
        public void apply(
            ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
