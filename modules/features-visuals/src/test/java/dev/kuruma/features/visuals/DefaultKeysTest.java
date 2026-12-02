package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

/**
 * The default keys of this module's functions are the ones in {@code default-keys.txt}, no two functions
 * share a default, and a default that is also a key of the game is listed with its reason (ADR-0287).
 */
final class DefaultKeysTest {

    private static final Path FILE = Path.of("..", "..", "default-keys.txt").toAbsolutePath().normalize();

    @Test
    void defaultKeysAreListedAndDoNotCollide() throws IOException {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        Map<String, Integer> listed = new HashMap<>();
        Map<Integer, String> owner = new HashMap<>();
        Map<Integer, String> game = new HashMap<>();
        Set<String> shared = new HashSet<>();
        List<String> problems = new ArrayList<>();
        for (String line : Files.readAllLines(FILE)) {
            String[] part = line.trim().split("\\s+");
            if (part.length < 3 || line.startsWith("#")) {
                continue;
            }
            switch (part[0]) {
                case "kuruma" -> {
                    int code = code(part[1]);
                    if (listed.put(part[2], code) != null) {
                        problems.add("listed twice: " + part[2]);
                    }
                    String other = owner.put(code, part[2]);
                    if (other != null) {
                        problems.add(part[1] + " is the default of both " + other + " and " + part[2]);
                    }
                }
                case "vanilla" -> game.put(code(part[1]), part[2]);
                case "shares" -> shared.add(part[1] + " " + part[2]);
                default -> problems.add("unknown line: " + line);
            }
        }
        List<Feature> features = new ArrayList<>();
        new VisualsFeatureProvider().registerFeatures(features::add);
        Map<String, Integer> found = new HashMap<>();
        for (Feature feature : features) {
            collect(feature.id(), feature.settingList(), found);
        }
        for (Map.Entry<String, Integer> entry : found.entrySet()) {
            Integer expected = listed.get(entry.getKey());
            if (expected == null) {
                problems.add(entry.getKey() + " has a default key but is not in default-keys.txt");
            } else if (!expected.equals(entry.getValue())) {
                problems.add(entry.getKey() + " defaults to " + entry.getValue() + ", the file says " + expected);
            }
            String vanilla = game.get(entry.getValue());
            if (vanilla != null && !shared.contains(entry.getKey() + " " + vanilla)) {
                problems.add(entry.getKey() + " defaults to the game's key of '" + vanilla + "' without a shares line");
            }
        }
        Set<String> ids = new HashSet<>();
        for (Feature feature : features) {
            ids.add(feature.id());
        }
        for (String name : listed.keySet()) {
            if (ids.contains(name.substring(0, name.indexOf('.'))) && !found.containsKey(name)) {
                problems.add(name + " is in default-keys.txt but has no default key");
            }
        }
        assertTrue(problems.isEmpty(), String.join("\n", problems));
    }

    private static void collect(String prefix, List<Setting<?>> settings, Map<String, Integer> found) {
        for (Setting<?> setting : settings) {
            if (setting instanceof KeyBindSetting key && key.defaultValue() != KeyBindSetting.UNBOUND) {
                String id = prefix + "." + key.id();
                found.put(id, key.defaultValue());
            } else if (setting instanceof GroupSetting group) {
                collect(prefix, group.children(), found);
            }
        }
    }

    private static int code(String constant) {
        try {
            return GLFW.class.getField(constant).getInt(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(constant, e);
        }
    }

    @Test
    void theFileKeysAreReal() {
        assertEquals(GLFW.GLFW_KEY_0, code("GLFW_KEY_0"));
    }
}
