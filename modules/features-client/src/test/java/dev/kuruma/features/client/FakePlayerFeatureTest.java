package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.Setting;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FakePlayerFeatureTest {

    @BeforeAll
    static void minecraftRegistries() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void style4SnapshotHidesTrainingOptionsAndStyle1RemainsTheDefault() {
        FakePlayerFeature feature = new FakePlayerFeature();
        @SuppressWarnings("unchecked")
        Setting<FakePlayerFeature.Variant> variant =
            (Setting<FakePlayerFeature.Variant>) feature.setting("variant").orElseThrow();
        List<Setting<?>> training = List.of("autototem", "regen", "armor", "invisibility").stream()
            .<Setting<?>>map(id -> feature.setting(id).orElseThrow()).toList();
        assertEquals(FakePlayerFeature.Variant.STYLE1, variant.value());
        assertTrue(training.stream().allMatch(Setting::isVisible));
        variant.set(FakePlayerFeature.Variant.STYLE4);
        assertFalse(training.stream().anyMatch(Setting::isVisible));
        variant.reset();
        assertTrue(training.stream().allMatch(Setting::isVisible));
    }
}
