package dev.kuruma.features.client.balancer;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BalancerFeatureTest {
    @Test
    void fixTypeOptionsMatchSoupOrder() {
        assertEquals(
            List.of("Vanilla", "UHC", "Pot", "NethOP", "SMP", "Sword", "Axe", "Mace"),
            Arrays.stream(BalancerFixType.values()).map(BalancerFixType::displayName).toList()
        );
        assertEquals(
            List.of("vanilla", "uhc", "pot", "nethop", "smp", "sword", "axe", "mace"),
            Arrays.stream(BalancerFixType.values()).map(BalancerFixType::id).toList()
        );
    }

    @Test
    void featureExposesSoupMetadata() {
        BalancerFeature feature = new BalancerFeature();

        assertEquals("balancer", feature.id());
        assertEquals(FeatureCategory.MCTIERS, feature.category());
        assertEquals(1, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertFalse(feature.active());
    }

    @Test
    void defaultFixTypeIsVanilla() {
        BalancerFeature feature = new BalancerFeature();
        Setting<?> setting = feature.settings().get(0);

        assertEquals("fixtype", setting.id());
        assertEquals(BalancerFixType.VANILLA, setting.value());
        assertEquals(BalancerFixType.VANILLA, feature.fixType());
    }

    @Test
    void fixTypeCanBeChanged() {
        BalancerFeature feature = new BalancerFeature();

        set(feature.settings().get(0), BalancerFixType.NETH_OP);

        assertEquals(BalancerFixType.NETH_OP, feature.fixType());
        assertEquals("nethop", feature.fixType().id());
    }

    @Test
    void lifecycleTracksTheModuleState() {
        BalancerFeature feature = new BalancerFeature();

        feature.onEnable();
        assertTrue(feature.active());
        feature.onDisable();
        assertFalse(feature.active());
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
