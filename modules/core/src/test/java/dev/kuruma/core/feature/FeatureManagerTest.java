package dev.kuruma.core.feature;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class FeatureManagerTest {

    /** Records lifecycle calls into a shared journal and fails on demand. */
    private static final class Probe extends Feature {
        private final List<String> journal;
        private boolean onByDefault;
        private boolean alwaysOn;
        private boolean canBind = true;
        private boolean failEnable;
        private int failingTicks;

        Probe(String id, List<String> journal) {
            super(id, FeatureCategory.CLIENT);
            this.journal = journal;
        }

        @Override
        public boolean enabledByDefault() {
            return onByDefault;
        }

        @Override
        public boolean alwaysEnabled() {
            return alwaysOn;
        }

        @Override
        public boolean bindable() {
            return canBind;
        }

        @Override
        public void onEnable(ServiceRegistry services) {
            journal.add(id() + ":enable");
            if (failEnable) {
                throw new IllegalStateException("enable failure under test");
            }
        }

        @Override
        public void onDisable(ServiceRegistry services) {
            journal.add(id() + ":disable");
        }

        @Override
        public void onTick(ServiceRegistry services) {
            journal.add(id() + ":tick");
            if (failingTicks > 0) {
                failingTicks--;
                throw new IllegalStateException("tick failure under test");
            }
        }
    }

    private final List<String> journal = new ArrayList<>();
    private final List<String> events = new ArrayList<>();
    private final FeatureManager manager = new FeatureManager(new DefaultServiceRegistry());

    private Probe probe(String id) {
        Probe probe = new Probe(id, journal);
        manager.register(probe);
        return probe;
    }

    private void listen() {
        manager.addListener(new FeatureListener() {
            @Override
            public void onEnabledChanged(Feature feature, boolean enabled) {
                events.add(feature.id() + "=" + enabled);
            }

            @Override
            public void onBindChanged(Feature feature, int code) {
                events.add(feature.id() + "@" + code);
            }
        });
    }

    @Test
    void featureDerivesItsKeysAndExposesItsSettings() {
        Feature fog = new Feature("fog", FeatureCategory.WORLD) {
            private final Object distance = settings().floating("fogdistance", 100.0f, 20.0f, 200.0f);
        };

        assertEquals("feature.fog.name", fog.nameKey());
        assertEquals("feature.fog.desc", fog.descriptionKey());
        assertEquals("category.world", fog.category().nameKey());
        assertEquals("setting.fog.fogdistance.name", fog.settingList().get(0).nameKey());
        assertThrows(IllegalArgumentException.class, () -> new Probe("Fog", journal));
    }

    @Test
    void registrationRejectsDuplicatesAndLateFeatures() {
        Probe fog = probe("fog");

        assertThrows(IllegalArgumentException.class, () -> manager.register(new Probe("fog", journal)));
        assertEquals(List.of(fog), manager.all());
        assertThrows(UnsupportedOperationException.class, () -> manager.all().clear());
        manager.freeze();
        assertTrue(manager.isFrozen());
        assertThrows(IllegalStateException.class, () -> manager.register(new Probe("late", journal)));
        assertEquals(Optional.of(fog), manager.find("fog"));
        assertEquals(Optional.empty(), manager.find("late"));
    }

    @Test
    void freezeTurnsOnDefaultsRequestsAndAlwaysEnabledFeaturesInOrderAndSilently() {
        listen();
        Probe byDefault = probe("bydefault");
        byDefault.onByDefault = true;
        Probe defaultButRequestedOff = probe("requestedoff");
        defaultButRequestedOff.onByDefault = true;
        Probe requestedOn = probe("requestedon");
        Probe always = probe("always");
        always.alwaysOn = true;
        probe("idle");

        assertTrue(manager.setEnabled("requestedoff", false));
        assertTrue(manager.setEnabled("requestedon", true));
        assertFalse(manager.setEnabled("always", false));
        assertTrue(journal.isEmpty());
        assertFalse(manager.isEnabled("requestedon"));

        manager.freeze();
        manager.freeze();

        assertEquals(List.of("bydefault:enable", "requestedon:enable", "always:enable"), journal);
        assertTrue(manager.isEnabled("bydefault"));
        assertFalse(manager.isEnabled("requestedoff"));
        assertTrue(manager.isEnabled("always"));
        assertFalse(manager.isEnabled("idle"));
        assertTrue(events.isEmpty());
    }

    @Test
    void freezeInstallsEveryFeatureOnceBeforeTurningAnyOnAndSurvivesAFailingOne() {
        Feature failing = new Feature("failing", FeatureCategory.CLIENT) {
            @Override
            public void onInstalled(ServiceRegistry services) {
                journal.add("failing:install");
                throw new IllegalStateException("install failure under test");
            }
        };
        manager.register(failing);
        Feature listening = new Feature("listening", FeatureCategory.CLIENT) {
            @Override
            public boolean enabledByDefault() {
                return true;
            }

            @Override
            public void onInstalled(ServiceRegistry services) {
                journal.add("listening:install");
            }

            @Override
            public void onEnable(ServiceRegistry services) {
                journal.add("listening:enable");
            }
        };
        manager.register(listening);

        manager.freeze();
        manager.freeze();

        assertEquals(List.of("failing:install", "listening:install", "listening:enable"), journal);
        assertFalse(manager.isEnabled("failing"));
        assertTrue(manager.isEnabled("listening"));
    }

    @Test
    void stateChangesAfterFreezeRunTheLifecycleAndNotifyOnce() {
        listen();
        probe("fog");
        manager.freeze();

        assertTrue(manager.setEnabled("fog", true));
        assertTrue(manager.setEnabled("fog", true));
        assertFalse(manager.toggle("fog"));
        assertTrue(manager.toggle("fog"));

        assertEquals(List.of("fog:enable", "fog:disable", "fog:enable"), journal);
        assertEquals(List.of("fog=true", "fog=false", "fog=true"), events);
    }

    @Test
    void alwaysEnabledFeatureCannotBeTurnedOff() {
        listen();
        Probe theme = probe("theme");
        theme.alwaysOn = true;
        manager.freeze();

        assertFalse(manager.setEnabled("theme", false));
        assertTrue(manager.toggle("theme"));
        assertTrue(manager.isEnabled("theme"));
        assertEquals(List.of("theme:enable"), journal);
        assertTrue(events.isEmpty());
    }

    @Test
    void featureThatFailsToTurnOnStaysOffAndIsCleanedUp() {
        listen();
        Probe broken = probe("broken");
        broken.failEnable = true;
        manager.freeze();

        assertFalse(manager.setEnabled("broken", true));

        assertFalse(manager.isEnabled("broken"));
        assertEquals(List.of("broken:enable", "broken:disable"), journal);
        assertTrue(events.isEmpty());
    }

    @Test
    void onlyEnabledFeaturesTickAndThreeFailuresInARowTurnAFeatureOff() {
        listen();
        Probe flaky = probe("flaky");
        probe("idle");
        Probe steady = probe("steady");
        manager.freeze();
        manager.setEnabled("flaky", true);
        manager.setEnabled("steady", true);
        journal.clear();
        events.clear();

        flaky.failingTicks = 2;
        manager.tick();
        manager.tick();
        manager.tick();
        assertTrue(manager.isEnabled("flaky"));

        flaky.failingTicks = FeatureManager.MAX_CONSECUTIVE_TICK_FAILURES;
        manager.tick();
        manager.tick();
        assertTrue(manager.isEnabled("flaky"));
        manager.tick();
        assertFalse(manager.isEnabled("flaky"));
        // Suspended, not the user's choice: nobody is told it turned off, so the config keeps it on.
        assertTrue(manager.isSuspended("flaky"));
        assertTrue(events.isEmpty());

        journal.clear();
        manager.tick();
        assertEquals(List.of("steady:tick"), journal);
        assertTrue(manager.isEnabled("steady"));
    }

    @Test
    void aSuspendedFeatureIsAnnouncedAndTheUserDecidesAgain() {
        listen();
        Probe flaky = probe("flaky");
        List<String> announced = new ArrayList<>();
        manager.onSuspended(feature -> announced.add(feature.id()));
        manager.freeze();
        manager.setEnabled("flaky", true);
        events.clear();
        flaky.failingTicks = FeatureManager.MAX_CONSECUTIVE_TICK_FAILURES;
        for (int tick = 0; tick < FeatureManager.MAX_CONSECUTIVE_TICK_FAILURES; tick++) {
            manager.tick();
        }
        assertEquals(List.of("flaky"), announced);
        assertTrue(manager.isSuspended("flaky"));

        assertTrue(manager.toggle("flaky"));
        assertFalse(manager.isSuspended("flaky"));
        assertEquals(List.of("flaky=true"), events);

        flaky.failingTicks = FeatureManager.MAX_CONSECUTIVE_TICK_FAILURES;
        for (int tick = 0; tick < FeatureManager.MAX_CONSECUTIVE_TICK_FAILURES; tick++) {
            manager.tick();
        }
        events.clear();
        assertTrue(manager.setEnabled("flaky", false));
        assertFalse(manager.isSuspended("flaky"));
        assertEquals(List.of("flaky=false"), events);
    }

    @Test
    void aFailedListenerSuspendsItsOwnerOnTheNextTick() {
        listen();
        List<Feature> owners = new ArrayList<>();
        Feature drawing = new Feature("drawing", FeatureCategory.VISUALS) {
            @Override
            public void onEnable(ServiceRegistry services) {
                owners.add(manager.running());
            }

            @Override
            public void onDisable(ServiceRegistry services) {
                journal.add(id() + ":disable");
            }
        };
        manager.register(drawing);
        manager.freeze();
        manager.setEnabled("drawing", true);
        assertEquals(List.of(drawing), owners);
        assertEquals(null, manager.running());
        events.clear();
        journal.clear();

        manager.failed(drawing, "world drawing", new IllegalStateException("draw failure under test"));
        manager.failed(drawing, "world drawing", new IllegalStateException("second failure in the same frame"));
        manager.failed(null, "world drawing", new IllegalStateException("no owner"));
        assertTrue(manager.isEnabled("drawing"));
        manager.tick();
        assertFalse(manager.isEnabled("drawing"));
        assertTrue(manager.isSuspended("drawing"));
        assertEquals(List.of("drawing:disable"), journal);
        assertTrue(events.isEmpty());
    }

    @Test
    void restartingAFeatureBeforeTheNextTickDropsItsOldListenerFailure() {
        Probe drawing = probe("drawing");
        manager.freeze();
        assertTrue(manager.setEnabled("drawing", true));
        manager.failed(drawing, "world drawing", new IllegalStateException("draw failure under test"));

        assertTrue(manager.setEnabled("drawing", false));
        assertTrue(manager.setEnabled("drawing", true));
        manager.tick();
        assertTrue(manager.isEnabled("drawing"));
        assertFalse(manager.isSuspended("drawing"));
    }

    @Test
    void aFailedRetryKeepsTheSuspendedChoiceUntilTheUserDisablesIt() {
        listen();
        Probe drawing = probe("drawing");
        manager.freeze();
        assertTrue(manager.setEnabled("drawing", true));
        manager.failed(drawing, "world drawing", new IllegalStateException("draw failure under test"));
        manager.tick();
        drawing.failEnable = true;
        events.clear();

        assertFalse(manager.setEnabled("drawing", true));
        assertFalse(manager.isEnabled("drawing"));
        assertTrue(manager.isSuspended("drawing"));
        assertTrue(events.isEmpty());

        assertTrue(manager.setEnabled("drawing", false));
        assertFalse(manager.isSuspended("drawing"));
        assertEquals(List.of("drawing=false"), events);
    }

    @Test
    void bindsAreValidatedStoredAndReportedOnlyAfterFreeze() {
        listen();
        probe("fog");
        Probe passive = probe("passive");
        passive.canBind = false;

        assertEquals(KeyBindSetting.UNBOUND, manager.bind("fog"));
        manager.setBind("fog", 70);
        assertTrue(events.isEmpty());
        manager.freeze();
        manager.setBind("fog", 70);
        manager.setBind("fog", 3);

        assertEquals(3, manager.bind("fog"));
        assertEquals(List.of("fog@3"), events);
        assertThrows(IllegalArgumentException.class, () -> manager.setBind("fog", 20));
        assertThrows(IllegalArgumentException.class, () -> manager.setBind("passive", 70));
        assertEquals(3, manager.bind("fog"));
    }

    @Test
    void shutdownTurnsFeaturesOffInReverseOrderWithoutNotifying() {
        listen();
        probe("first");
        probe("second");
        probe("idle");
        manager.freeze();
        manager.setEnabled("first", true);
        manager.setEnabled("second", true);
        journal.clear();
        events.clear();

        manager.disableAll();

        assertEquals(List.of("second:disable", "first:disable"), journal);
        assertFalse(manager.isEnabled("first"));
        assertTrue(events.isEmpty());
    }

    @Test
    void unknownIdsFailFastAndBrokenListenersAreContained() {
        Probe fog = probe("fog");
        manager.freeze();
        List<String> seen = new ArrayList<>();
        FeatureListener broken = new FeatureListener() {
            @Override
            public void onEnabledChanged(Feature feature, boolean enabled) {
                throw new IllegalStateException("listener under test");
            }
        };
        FeatureListener healthy = new FeatureListener() {
            @Override
            public void onEnabledChanged(Feature feature, boolean enabled) {
                seen.add(feature.id());
            }
        };
        manager.addListener(broken);
        manager.addListener(healthy);

        assertTrue(manager.setEnabled("fog", true));
        manager.removeListener(healthy);
        manager.setEnabled("fog", false);

        assertEquals(List.of("fog"), seen);
        assertSame(fog, manager.find("fog").orElseThrow());
        assertThrows(IllegalArgumentException.class, () -> manager.isEnabled("ghost"));
        assertThrows(IllegalArgumentException.class, () -> manager.setEnabled("ghost", true));
        assertThrows(IllegalArgumentException.class, () -> manager.bind("ghost"));
    }
}
