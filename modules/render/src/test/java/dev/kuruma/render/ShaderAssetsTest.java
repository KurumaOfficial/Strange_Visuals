package dev.kuruma.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ShaderAssetsTest {
    @Test
    void guiSolidShadersArePackaged() {
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/gui_solid.vsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/gui_solid.fsh"));
    }
}
