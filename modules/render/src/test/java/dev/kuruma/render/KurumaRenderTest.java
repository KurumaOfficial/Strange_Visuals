package dev.kuruma.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class KurumaRenderTest {
    @Test
    void zeroSizedFillIsRejectedBeforeTouchingMinecraft() {
        assertFalse(KurumaRender.fill(null, 0, 0, 0, 1, 0xFFFFFFFF));
        assertFalse(KurumaRender.fill(null, 0, 0, 1, 0, 0xFFFFFFFF));
    }
}
