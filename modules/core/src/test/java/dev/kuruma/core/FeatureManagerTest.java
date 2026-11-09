package dev.kuruma.core;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureStatus;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FeatureManagerTest {
    @Test
    void registerInvokesOnRegisterAndRejectsDuplicateIds() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("alpha");

        manager.register(feature);

        assertEquals(1, feature.registered);
        assertEquals(1, manager.size());
        assertThrows(IllegalArgumentException.class, () -> manager.register(new RecordingFeature("alpha")));
    }

    @Test
    void enableAndDisableDriveLifecycleAndTick() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("alpha");
        manager.register(feature);
        manager.freeze();

        assertTrue(manager.enable("alpha"));
        assertEquals(FeatureStatus.ENABLED, manager.status("alpha"));
        manager.tick();
        assertEquals(1, feature.ticks);

        assertTrue(manager.disable("alpha"));
        assertEquals(FeatureStatus.DISABLED, manager.status("alpha"));
        manager.tick();
        assertEquals(1, feature.ticks);
    }

    @Test
    void failedEnableIsIsolatedAndDoesNotTick() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("broken");
        feature.failOnEnable = true;
        manager.register(feature);
        manager.freeze();

        assertFalse(manager.enable("broken"));
        assertEquals(FeatureStatus.FAILED, manager.status("broken"));
        manager.tick();
        assertEquals(0, feature.ticks);
        assertEquals(1, feature.disabled);
    }

    @Test
    void threeConsecutiveTickFailuresDisableFeature() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("flaky");
        manager.register(feature);
        manager.freeze();
        assertTrue(manager.enable("flaky"));
        feature.failOnTick = true;

        manager.tick();
        manager.tick();
        manager.tick();
        manager.tick();

        assertEquals(FeatureStatus.FAILED, manager.status("flaky"));
        assertEquals(1, feature.disabled);
        assertEquals(3, feature.ticks);
    }

    @Test
    void defaultEnabledFeatureStartsAfterFreeze() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("default-on");
        feature.enabledByDefault = true;
        manager.register(feature);

        manager.freeze();

        assertEquals(FeatureStatus.ENABLED, manager.status("default-on"));
        assertEquals(1, feature.enabled);
    }

    @Test
    void disableFailureReturnsFalseAndMarksFailed() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("sticky");
        manager.register(feature);
        manager.freeze();
        assertTrue(manager.enable("sticky"));
        feature.failOnDisable = true;

        assertFalse(manager.disable("sticky"));
        assertEquals(FeatureStatus.FAILED, manager.status("sticky"));
    }

    @Test
    void toggleReturnsActualState() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("toggle");
        manager.register(feature);
        manager.freeze();

        assertTrue(manager.toggle("toggle"));
        assertFalse(manager.toggle("toggle"));
        assertFalse(manager.isEnabled("toggle"));
    }

    @Test
    void persistedStatesOverrideDefaultsBeforeFreeze() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature defaultOn = new RecordingFeature("default-on");
        defaultOn.enabledByDefault = true;
        RecordingFeature defaultOff = new RecordingFeature("default-off");
        manager.register(defaultOn);
        manager.register(defaultOff);

        manager.applyInitialState("default-on", false);
        manager.applyInitialState("default-off", true);
        manager.freeze();

        assertEquals(FeatureStatus.DISABLED, manager.status("default-on"));
        assertEquals(FeatureStatus.ENABLED, manager.status("default-off"));
        assertEquals(0, defaultOn.enabled);
        assertEquals(1, defaultOff.enabled);
    }

    @Test
    void stateListenerReceivesUserToggles() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("toggle");
        manager.register(feature);
        manager.freeze();
        List<String> events = new ArrayList<>();
        manager.setStateListener((id, enabled) -> events.add(id + ":" + enabled));

        manager.enable("toggle");
        manager.disable("toggle");
        manager.disable("toggle");

        assertEquals(List.of("toggle:true", "toggle:false"), events);
    }

    @Test
    void notificationListenerReceivesUserToggles() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("toggle");
        manager.register(feature);
        manager.freeze();
        List<String> events = new ArrayList<>();
        manager.setNotificationListener((id, enabled) -> events.add(id + ":" + enabled));

        manager.enable("toggle");
        manager.disable("toggle");
        manager.disable("toggle");

        assertEquals(List.of("toggle:true", "toggle:false"), events);
    }

    @Test
    void registeredFeaturesAreAvailableBeforeFreeze() {
        FeatureManager manager = new FeatureManager();
        RecordingFeature feature = new RecordingFeature("early");
        manager.register(feature);

        assertEquals(List.of(feature), manager.registeredFeatures());
        assertTrue(manager.features().isEmpty());

        manager.freeze();
        assertEquals(List.of(feature), manager.features());
    }

    @Test
    void registrationClosesAfterFreeze() {
        FeatureManager manager = new FeatureManager();
        manager.freeze();

        assertThrows(IllegalStateException.class, () -> manager.register(new RecordingFeature("late")));
    }

    private static final class RecordingFeature implements Feature {
        private final String id;
        int registered;
        int enabled;
        int disabled;
        int ticks;
        boolean enabledByDefault;
        boolean failOnEnable;
        boolean failOnDisable;
        boolean failOnTick;

        private RecordingFeature(String id) {
            this.id = id;
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public boolean isEnabledByDefault() {
            return enabledByDefault;
        }

        @Override
        public void onRegister() {
            registered++;
        }

        @Override
        public void onEnable() {
            enabled++;
            if (failOnEnable) {
                throw new IllegalStateException("enable failed");
            }
        }

        @Override
        public void onDisable() {
            disabled++;
            if (failOnDisable) {
                throw new IllegalStateException("disable failed");
            }
        }

        @Override
        public void onTick() {
            ticks++;
            if (failOnTick) {
                throw new IllegalStateException("tick failed");
            }
        }
    }
}
