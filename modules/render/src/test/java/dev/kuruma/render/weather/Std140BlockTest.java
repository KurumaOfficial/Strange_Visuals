package dev.kuruma.render.weather;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/** The blocks are laid out from the shaders' own text; the numbers below are the std140 layout worked out by hand and by a second program. */
class Std140BlockTest {

    @Test
    void theSceneBlockHasTheLayoutTheDriverWillUse() {
        try (Std140Block b = Std140Block.parse(ShaderWeather.source("weather_scene.fsh"), "WeatherScene")) {
            assertEquals(1008, b.size());
            assertEquals(0, b.offset("ViewProj"));
            assertEquals(64, b.offset("InvViewProj"));
            // ivec3 and the vec3 after it take a 16 byte slot each; the ivec2 after the last vec3 starts at the next 8
            assertEquals(128, b.offset("CamBlock"));
            assertEquals(144, b.offset("CamFrac"));
            assertEquals(160, b.offset("CamWrap"));
            assertEquals(176, b.offset("HeightMin"));
            assertEquals(184, b.offset("Time"));
            assertEquals(192, b.offset("DeckScroll"));
            assertEquals(248, b.offset("Surface"));
            assertEquals(432, b.offset("Wisps"));
            assertEquals(704, b.offset("Splashes"));
            assertEquals(960, b.offset("SplashCount"));
            assertEquals(1000, b.offset("Masked"));
        }
    }

    @Test
    void theOtherBlocksHaveTheirSizes() {
        try (Std140Block volume = Std140Block.parse(ShaderWeather.source("weather_volume.fsh"), "WeatherVolume");
             Std140Block merge = Std140Block.parse(ShaderWeather.source("weather_merge.fsh"), "WeatherMerge");
             Std140Block post = Std140Block.parse(ShaderWeather.source("weather_post.fsh"), "WeatherPost");
             Std140Block bolt = Std140Block.parse(ShaderWeather.source("weather_bolt.vsh"), "WeatherBolt")) {
            assertEquals(848, volume.size());
            assertEquals(144, volume.offset("LayerCell"));
            assertEquals(400, volume.offset("DownpourLight"));
            assertEquals(832, volume.offset("WispCount"));
            assertEquals(80, merge.size());
            assertEquals(64, merge.offset("Scale"));
            assertEquals(64, post.size());
            assertEquals(80, bolt.size());
            assertEquals(64, bolt.offset("BoltColor"));
        }
    }

    @Test
    void fieldsLandWhereTheyAreWritten() {
        try (Std140Block merge = Std140Block.parse(ShaderWeather.source("weather_merge.fsh"), "WeatherMerge")) {
            merge.putMat4(merge.offset("InvViewProj"), new Matrix4f().translation(1.0f, 2.0f, 3.0f));
            merge.f("Scale", 2.0f);
            merge.f("Downpour", 0.5f);
            ByteBuffer bytes = merge.bytes();
            assertEquals(0, bytes.position());
            assertEquals(80, bytes.limit());
            assertEquals(1.0f, bytes.getFloat(48), 0.0f);
            assertEquals(3.0f, bytes.getFloat(56), 0.0f);
            assertEquals(2.0f, bytes.getFloat(64), 0.0f);
            assertEquals(0.5f, bytes.getFloat(76), 0.0f);
            assertTrue(merge.has("FogPass"));
        }
    }
}
