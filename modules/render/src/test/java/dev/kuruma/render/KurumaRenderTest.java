package dev.kuruma.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class KurumaRenderTest {
    @Test
    void zeroSizedPrimitivesAreRejectedBeforeTouchingMinecraft() {
        assertFalse(KurumaRender.fill(null, 0, 0, 0, 1, 0xFFFFFFFF));
        assertFalse(KurumaRender.fill(null, 0, 0, 1, 0, 0xFFFFFFFF));
        assertFalse(KurumaRender.roundedRect(null, 0, 0, 0, 1, 4, 1.0f, 0xFFFFFFFF));
        assertFalse(KurumaRender.roundedRect(null, 0, 0, 1, 0, 4, 1.0f, 0xFFFFFFFF));
        assertFalse(KurumaRender.gradientRoundedRect(null, 0, 0, 0, 1, 4, 1.0f, 0, 0, 0, 0));
        assertFalse(KurumaRender.gradientRoundedRect(null, 0, 0, 1, 0, 4, 1.0f, 0, 0, 0, 0));
        assertFalse(KurumaRender.outlineRoundedRect(null, 0, 0, 0, 1, 4, 2.0f, 0xFFFFFFFF));
        assertFalse(KurumaRender.outlineRoundedRect(null, 0, 0, 1, 0, 4, 2.0f, 0xFFFFFFFF));
        assertFalse(KurumaRender.solidQuad(null, 0, 0, 0, 1, 0xFFFFFFFF));
        assertFalse(KurumaRender.solidQuad(null, 0, 0, 1, 0, 0xFFFFFFFF));
        assertFalse(KurumaRender.arc(null, 0, 0, 0, 1, 0.5f, 0.2f, 360, 0xFFFFFFFF, 0xFFFFFFFF));
        assertFalse(KurumaRender.arc(null, 0, 0, 1, 0, 0.5f, 0.2f, 360, 0xFFFFFFFF, 0xFFFFFFFF));
        assertFalse(KurumaRender.arc(null, 0, 0, 18, 18, 0.5f, 0.0f, 360, 0xFFFFFFFF, 0xFFFFFFFF));
        assertFalse(KurumaRender.arc(null, 0, 0, 18, 18, 0.5f, 0.2f, 0, 0xFFFFFFFF, 0xFFFFFFFF));
        assertFalse(KurumaRender.line(null, 0, 0, 0, 0, 1.0f, 0xFFFFFFFF));
        assertFalse(KurumaRender.line(null, 0, 0, 1, 1, 0.0f, 0xFFFFFFFF));
        assertFalse(KurumaRender.line(null, 0, 0, 1, 1, 1.0f, 0xFFFFFFFF));
    }
}
