package dev.kuruma.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ShaderAssetsTest {
    @Test
    void guiShadersArePackaged() {
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/gui_solid.vsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/gui_solid.fsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/sdf_rect.vsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/sdf_rect.fsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/sdf_outline.fsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/gui_text.vsh"));
        assertNotNull(getClass().getResource("/assets/kuruma/shaders/core/gui_text.fsh"));
    }

    @Test
    void bundledFontsArePackaged() {
        assertNotNull(getClass().getResource("/assets/kuruma/fonts/inter_14.png"));
        assertNotNull(getClass().getResource("/assets/kuruma/fonts/inter_14.json"));
        assertNotNull(getClass().getResource("/assets/kuruma/fonts/inter_bold_14.png"));
        assertNotNull(getClass().getResource("/assets/kuruma/fonts/inter_bold_14.json"));
    }
}
