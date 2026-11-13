package dev.kuruma.features.hud.gps;

import dev.kuruma.render.Pipelines;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class GpsTextureQuadTest {
    @Test
    void boundsMatchVanillaRoundedTransform() {
        Matrix3x2f pose = new Matrix3x2f()
            .translate(12.5f, -7.25f)
            .rotate((float) Math.toRadians(37.0))
            .scale(1.75f, 0.8f);
        GpsTextureQuad quad = new GpsTextureQuad(
            Pipelines.GUI_TEXTURED_ADDITIVE,
            TextureSetup.noTexture(),
            pose,
            10.4f,
            20.6f,
            42.7f,
            61.2f,
            0.0f,
            0.0f,
            1.0f,
            1.0f,
            0xFFFFFFFF,
            0xFFFFFFFF,
            null
        );
        int left = Math.round(10.4f);
        int top = Math.round(20.6f);
        int right = Math.round(42.7f);
        int bottom = Math.round(61.2f);
        ScreenRectangle expected = new ScreenRectangle(
            left,
            top,
            right - left,
            bottom - top
        ).transformMaxBounds(pose);

        assertEquals(expected, quad.bounds());
        assertSame(quad.bounds(), quad.bounds());
    }
}
