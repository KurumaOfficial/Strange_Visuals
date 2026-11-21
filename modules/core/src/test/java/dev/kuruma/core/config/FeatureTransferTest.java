package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.feature.QuietToggles;
import dev.kuruma.core.gui.MenuMemoryImpl;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** A feature copied as text comes back whole on paste, quietly, and nothing else is touched. */
class FeatureTransferTest {

    @TempDir
    Path directory;

    private static final class Probe extends Feature {
        private final FloatSetting level = settings().floating("level", 1.0f, 0.0f, 2.0f);

        private Probe(String id) {
            super(id, FeatureCategory.WORLD);
        }
    }

    private FeatureManager features;
    private Probe probe;
    private Probe other;
    private FeatureTransferImpl transfer;

    private void start() {
        features = new FeatureManager(new DefaultServiceRegistry());
        probe = new Probe("probe");
        other = new Probe("other");
        features.register(probe);
        features.register(other);
        ConfigService config = new ConfigService(
            directory.resolve("client.json"), features, Map.<String, StyleSelection<?>>of(), Runnable::run, () -> 0L);
        config.load();
        features.freeze();
        transfer = new FeatureTransferImpl(features, config);
    }

    @Test
    void pasteRestoresWhatWasCopied() {
        start();
        features.setEnabled("probe", true);
        features.setBind("probe", 82);
        probe.level.set(0.25f);
        String text = transfer.copy("probe");

        features.setEnabled("probe", false);
        features.setBind("probe", -1);
        probe.level.set(1.5f);
        assertEquals(Optional.of("probe"), transfer.paste(text));

        assertTrue(features.isEnabled("probe"));
        assertEquals(82, features.bind("probe"));
        assertEquals(0.25f, probe.level.get());
        assertEquals(1.0f, other.level.get());
    }

    @Test
    void pasteIsQuiet() {
        start();
        String text = transfer.copy("probe").replace("\"enabled\":false", "\"enabled\":true");
        List<Boolean> quietWhenToggled = new ArrayList<>();
        features.addListener(new FeatureListener() {
            @Override
            public void onEnabledChanged(Feature feature, boolean enabled) {
                quietWhenToggled.add(QuietToggles.active());
            }
        });
        transfer.paste(text);
        assertEquals(List.of(true), quietWhenToggled);
        assertFalse(QuietToggles.active());
    }

    @Test
    void foreignTextIsIgnored() {
        start();
        assertEquals(Optional.empty(), transfer.paste("hello"));
        assertEquals(Optional.empty(), transfer.paste("{\"moduleId\":\"probe\",\"config\":{}}"));
        assertEquals(Optional.empty(), transfer.paste("{\"kuruma\":\"feature\",\"feature\":\"missing\",\"config\":{}}"));
        assertEquals(Optional.empty(), transfer.paste(""));
    }

    @Test
    void menuMemoryKeepsOpenCards() {
        MenuMemoryImpl memory = new MenuMemoryImpl();
        int[] changes = {0};
        memory.listen(() -> changes[0]++);
        memory.setExpanded("probe", true);
        memory.setExpanded("probe", true);
        JsonObject block = new JsonObject();
        memory.write(block);

        MenuMemoryImpl restored = new MenuMemoryImpl();
        restored.read(block);
        assertTrue(restored.expanded("probe"));
        assertFalse(restored.expanded("other"));
        assertEquals(1, changes[0]);
    }

    @Test
    void menuMemoryKeepsFavourites() {
        MenuMemoryImpl memory = new MenuMemoryImpl();
        int[] changes = {0};
        memory.listen(() -> changes[0]++);
        memory.setFavourite("probe", true);
        memory.setFavourite("probe", true);
        memory.setFavourite("other", true);
        memory.setFavourite("other", false);
        JsonObject block = new JsonObject();
        memory.write(block);

        MenuMemoryImpl restored = new MenuMemoryImpl();
        restored.read(block);
        assertTrue(restored.favourite("probe"));
        assertFalse(restored.favourite("other"));
        assertFalse(restored.expanded("probe"));
        assertEquals(3, changes[0]);
    }
}
