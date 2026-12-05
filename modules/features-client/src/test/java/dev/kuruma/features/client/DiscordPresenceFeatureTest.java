package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.presence.IpcConnector;
import dev.kuruma.features.client.presence.PresenceApplication;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

/** ADR-0420: without an application id the function is in the menu and does nothing; with one it connects. */
class DiscordPresenceFeatureTest {

    private static final class Language implements LocalizationService {
        int listeners;

        @Override
        public String get(String key) {
            return key;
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
            listeners++;
        }

        @Override
        public void removeListener(Runnable listener) {
            listeners--;
        }
    }

    private static boolean workerThreadAlive() {
        return Thread.getAllStackTraces().keySet().stream()
            .anyMatch(thread -> thread.getName().equals("kuruma-discord-rpc") && thread.isAlive());
    }

    @Test
    void theBuiltInIdIsTheOwnersApplication() {
        assertEquals("1481201879961567264", PresenceApplication.BUILT_IN_ID);
        assertTrue(PresenceApplication.isValid(PresenceApplication.BUILT_IN_ID));
        assertEquals(PresenceApplication.BUILT_IN_ID, PresenceApplication.resolve("", PresenceApplication.BUILT_IN_ID));
    }

    @Test
    void withoutAnIdTheFeatureNeitherConnectsNorStartsAThread() {
        AtomicInteger opened = new AtomicInteger();
        IpcConnector connector = () -> {
            opened.incrementAndGet();
            throw new IOException("must not be called");
        };
        DiscordPresenceFeature feature = new DiscordPresenceFeature("", connector);
        TestServices services = new TestServices();
        Language language = new Language();
        services.put(LocalizationService.class, language);
        assertFalse(feature.enabledByDefault());
        assertTrue(feature.visibleInMenu());
        feature.onEnable(services);
        assertFalse(workerThreadAlive());
        feature.onTick(services);
        feature.onTick(services);
        assertEquals(0, opened.get());
        feature.onDisable(services);
        assertEquals(0, language.listeners);
    }

    @Test
    @SuppressWarnings("unchecked")
    void aNotValidIdTypedByThePlayerIsNotUsed() {
        AtomicInteger opened = new AtomicInteger();
        DiscordPresenceFeature feature = new DiscordPresenceFeature("", () -> {
            opened.incrementAndGet();
            throw new IOException("must not be called");
        });
        TestServices services = new TestServices();
        services.put(LocalizationService.class, new Language());
        ((Setting<String>) feature.setting("appid").orElseThrow()).set("not-an-id");
        feature.onEnable(services);
        assertFalse(workerThreadAlive());
        assertEquals(0, opened.get());
        feature.onDisable(services);
    }

    @Test
    void withAnIdTheFeatureConnectsAndTurningItOffStopsTheThread() throws Exception {
        AtomicInteger opened = new AtomicInteger();
        IpcConnector connector = () -> {
            opened.incrementAndGet();
            throw new IOException("no application in the test");
        };
        DiscordPresenceFeature feature = new DiscordPresenceFeature("123456789012345678", connector);
        TestServices services = new TestServices();
        services.put(LocalizationService.class, new Language());
        feature.onEnable(services);
        long deadline = System.currentTimeMillis() + 5_000;
        while (opened.get() == 0 && System.currentTimeMillis() < deadline) {
            Thread.sleep(5);
        }
        assertTrue(opened.get() >= 1);
        assertTrue(workerThreadAlive());
        feature.onDisable(services);
        deadline = System.currentTimeMillis() + 5_000;
        while (workerThreadAlive() && System.currentTimeMillis() < deadline) {
            Thread.sleep(5);
        }
        assertFalse(workerThreadAlive());
    }

    @Test
    void theSettingsHaveTheDocumentedDefaults() {
        DiscordPresenceFeature feature = new DiscordPresenceFeature("", () -> {
            throw new IOException("unused");
        });
        assertEquals(dev.kuruma.features.client.presence.SeasonChoice.AUTO, feature.season());
        assertTrue(feature.animated());
        assertEquals(20, feature.intervalSeconds());
        assertFalse(feature.showAddress());
        assertTrue(feature.showTime());
        assertEquals("", feature.setting("appid").orElseThrow().value());
    }

}
