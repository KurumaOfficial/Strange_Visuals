package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.core.config.FeatureDefaults;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.feature.QuietToggles;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** {@code .reset} changes nothing until confirmed in time, then puts features (and with {@code all} styles) back. */
class ResetCommandTest {

    private static final class Probe extends Feature {
        private final FloatSetting level = settings().floating("level", 1.0f, 0.0f, 2.0f);
        private final BooleanSetting outline = settings().bool("outline", true);
        private final boolean startsOn;

        private Probe(String id, boolean startsOn) {
            super(id, FeatureCategory.WORLD);
            this.startsOn = startsOn;
        }

        @Override
        public boolean enabledByDefault() {
            return startsOn;
        }
    }

    /** Hands back the key and its arguments, so a reply is checked without a translation. */
    private static final class Keys implements LocalizationService {
        @Override
        public String get(String key) {
            return key.contains(".armed.") ? key + "|%s|%s" : key.contains(".done.") ? key + "|%s" : key;
        }

        @Override
        public boolean has(String key) {
            return true;
        }

        @Override
        public String language() {
            return "en_us";
        }

        @Override
        public boolean setLanguage(String language) {
            return false;
        }

        @Override
        public void addListener(Runnable listener) {
        }

        @Override
        public void removeListener(Runnable listener) {
        }
    }

    private final List<String> replies = new ArrayList<>();
    private final Probe off = new Probe("off", false);
    private final Probe on = new Probe("on", true);
    private final Probe untouched = new Probe("untouched", false);
    private FeatureManager features;
    private ResetCommand reset;
    private long now;
    private int styleResets;

    @BeforeEach
    void start() {
        features = new FeatureManager(new DefaultServiceRegistry());
        features.register(off);
        features.register(on);
        features.register(untouched);
        features.freeze();
        features.setBind("off", 82);
        Keys keys = new Keys();
        reset = new ResetCommand(new FeatureDefaults(features), () -> styleResets++, () -> keys, replies::add, () -> now);
    }

    private void changeThings() {
        features.setEnabled("off", true);
        off.level.set(0.25f);
        features.setEnabled("on", false);
        on.outline.set(false);
    }

    private String lastReply() {
        return replies.getLast();
    }

    @Test
    void armingChangesNothingAndSaysHowManyDiffer() {
        changeThings();
        reset.accept(List.of("features"));
        assertEquals("message.reset.armed.features|2|" + ResetCommand.CONFIRM_SECONDS, lastReply());
        assertTrue(features.isEnabled("off"));
        assertEquals(0.25f, off.level.get());
    }

    @Test
    void confirmPutsEveryFeatureBackAndKeepsKeys() {
        changeThings();
        reset.accept(List.of("features"));
        now += 5_000;
        reset.accept(List.of("CONFIRM"));
        assertEquals("message.reset.done.features|2", lastReply());
        assertFalse(features.isEnabled("off"));
        assertEquals(1.0f, off.level.get());
        assertTrue(features.isEnabled("on"));
        assertTrue(on.outline.get());
        assertFalse(features.isEnabled("untouched"));
        assertEquals(82, features.bind("off"), "toggle keys stay");
        assertEquals(0, styleResets, "features only");
    }

    @Test
    void allResetsTheStylesToo() {
        reset.accept(List.of("all"));
        reset.accept(List.of("confirm"));
        assertEquals("message.reset.done.all|0", lastReply());
        assertEquals(1, styleResets);
    }

    @Test
    void confirmingIsNeededAndOnlyOnce() {
        changeThings();
        reset.accept(List.of("confirm"));
        assertEquals("message.reset.nothing", lastReply());
        reset.accept(List.of("features"));
        reset.accept(List.of("confirm"));
        changeThings();
        reset.accept(List.of("confirm"));
        assertEquals("message.reset.nothing", lastReply());
        assertTrue(features.isEnabled("off"), "a second confirm resets nothing");
    }

    @Test
    void lateConfirmAndCancelResetNothing() {
        changeThings();
        reset.accept(List.of("features"));
        now += ResetCommand.CONFIRM_SECONDS * 1_000L + 1;
        reset.accept(List.of("confirm"));
        assertEquals("message.reset.expired", lastReply());
        reset.accept(List.of("all"));
        reset.accept(List.of("cancel"));
        assertEquals("message.reset.cancelled", lastReply());
        reset.accept(List.of("confirm"));
        assertTrue(features.isEnabled("off"));
        assertEquals(0, styleResets);
    }

    @Test
    void anythingElseShowsTheUsage() {
        reset.accept(List.of());
        assertEquals("message.reset.usage", lastReply());
        reset.accept(List.of("features", "confirm"));
        assertEquals("message.reset.usage", lastReply());
    }

    @Test
    void togglesOfAResetAreQuiet() {
        changeThings();
        List<Boolean> quiet = new ArrayList<>();
        features.addListener(new FeatureListener() {
            @Override
            public void onEnabledChanged(Feature feature, boolean enabled) {
                quiet.add(QuietToggles.active());
            }
        });
        reset.accept(List.of("features"));
        reset.accept(List.of("confirm"));
        assertEquals(List.of(true, true), quiet);
    }
}
