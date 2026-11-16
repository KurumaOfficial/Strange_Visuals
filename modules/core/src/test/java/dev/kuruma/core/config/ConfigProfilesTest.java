package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Profiles switch the features' settings, follow the active one and survive a restart. */
class ConfigProfilesTest {

    @TempDir
    Path directory;

    private final AtomicLong clock = new AtomicLong(10_000);

    private static final class Probe extends Feature {
        private final FloatSetting level = settings().floating("level", 1.0f, 0.0f, 2.0f);

        private Probe() {
            super("probe", FeatureCategory.WORLD);
        }
    }

    private record Session(FeatureManager features, ConfigService config, ConfigProfilesImpl profiles, Probe probe) {
        void flush(AtomicLong clock) {
            clock.addAndGet(10_000);
            config.tick();
        }
    }

    private Session start() {
        FeatureManager features = new FeatureManager(new DefaultServiceRegistry());
        Probe probe = new Probe();
        features.register(probe);
        ConfigService config = new ConfigService(
            directory.resolve("client.json"), features, Map.<String, StyleSelection<?>>of(), Runnable::run, clock::get);
        ConfigProfilesImpl profiles = new ConfigProfilesImpl(config, features, Runnable::run);
        config.addSection(profiles);
        config.load();
        profiles.start();
        features.freeze();
        config.start();
        return new Session(features, config, profiles, probe);
    }

    @Test
    void firstStartHasTheDefaultProfile() {
        Session session = start();
        assertEquals(List.of("default"), session.profiles.names());
        assertEquals("default", session.profiles.active());
        assertTrue(Files.exists(directory.resolve("profiles/default.json")));
    }

    @Test
    void loadingSwitchesSettingsAndKeepsTheActiveOne() {
        Session session = start();
        session.probe.level.set(0.5f);
        assertTrue(session.profiles.create("PvP"));
        session.probe.level.set(1.5f);
        session.flush(clock);

        assertTrue(session.profiles.load("default"));
        assertEquals(0.5f, session.probe.level.get());
        assertEquals("default", session.profiles.active());

        assertTrue(session.profiles.load("pvp"));
        assertEquals(1.5f, session.probe.level.get());
        assertEquals("PvP", session.profiles.active());
    }

    @Test
    void namesAreCheckedAndUniqueWhateverTheCase() {
        Session session = start();
        assertFalse(session.profiles.create("DEFAULT"));
        assertFalse(session.profiles.create("two words"));
        assertFalse(session.profiles.create(""));
        assertFalse(session.profiles.create("a".repeat(17)));
        assertTrue(session.profiles.create("Кит_1"));
    }

    @Test
    void theLastProfileStaysAndDeletingTheActiveLoadsAnother() {
        Session session = start();
        assertFalse(session.profiles.delete("default"));
        session.probe.level.set(0.25f);
        session.profiles.create("b");
        session.probe.level.set(1.75f);
        session.flush(clock);
        assertTrue(session.profiles.delete("b"));
        assertEquals("default", session.profiles.active());
        assertEquals(0.25f, session.probe.level.get());
        assertFalse(Files.exists(directory.resolve("profiles/b.json")));
    }

    @Test
    void renameMovesTheFileAndKeepsTheActiveName() {
        Session session = start();
        assertTrue(session.profiles.rename("default", "Main"));
        assertEquals("Main", session.profiles.active());
        assertTrue(Files.exists(directory.resolve("profiles/main.json")));
        assertFalse(Files.exists(directory.resolve("profiles/default.json")));
        session.flush(clock);

        Session again = start();
        assertEquals(List.of("Main"), again.profiles.names());
        assertEquals("Main", again.profiles.active());
    }
}
