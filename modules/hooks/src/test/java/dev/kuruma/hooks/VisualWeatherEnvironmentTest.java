package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.SpatialAttributeInterpolator;
import net.minecraft.world.attribute.WeatherAttributes;
import net.minecraft.world.attribute.WeatherAttributes.WeatherAccess;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class VisualWeatherEnvironmentTest {
    @BeforeAll
    static void bootstrapAttributes() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void weatherOverrideUsesVanillaLayersOnlyForTheIntendedBuilder() {
        int sky = 0xFF5894E8;
        WeatherAccess vanilla = new WeatherAccess() {
            @Override
            public float rainLevel() {
                return 1f;
            }

            @Override
            public float thunderLevel() {
                return 1f;
            }
        };
        var other = EnvironmentAttributeSystem.builder();
        var weather = new VisualWeatherEnvironment(VisualWeather.CLEAR, builder -> {
            assertSame(vanilla, VisualWeatherEnvironment.weatherAccess(other, vanilla));
            builder.addConstantLayer(EnvironmentAttributeMap.builder().set(EnvironmentAttributes.SKY_COLOR, sky).build());
            WeatherAttributes.addBuiltinLayers(builder, VisualWeatherEnvironment.weatherAccess(builder, vanilla));
        });
        var interpolator = new SpatialAttributeInterpolator();
        var attributes = weather.attributes(VisualWeather.CLEAR);
        assertEquals(sky, attributes.getValue(EnvironmentAttributes.SKY_COLOR, Vec3.ZERO, interpolator));

        assertSame(attributes, weather.attributes(VisualWeather.RAIN));
        int rainy = WeatherAttributes.RAIN.get(EnvironmentAttributes.SKY_COLOR).applyModifier(sky);
        assertNotEquals(sky, rainy);
        assertEquals(rainy, attributes.getValue(EnvironmentAttributes.SKY_COLOR, Vec3.ZERO, interpolator));
        assertSame(attributes, weather.attributes(VisualWeather.CLEAR));
        assertEquals(sky, attributes.getValue(EnvironmentAttributes.SKY_COLOR, Vec3.ZERO, interpolator));
        assertSame(vanilla, VisualWeatherEnvironment.weatherAccess(other, vanilla));
        assertFalse(VisualWeatherEnvironment.affects(EnvironmentAttributes.BEES_STAY_IN_HIVE));
    }
}
