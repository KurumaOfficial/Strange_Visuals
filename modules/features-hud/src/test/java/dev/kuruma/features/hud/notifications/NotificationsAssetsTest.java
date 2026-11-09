package dev.kuruma.features.hud.notifications;

import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class NotificationsAssetsTest {
    @Test
    void bellIconIsPackaged() {
        try (InputStream stream = NotificationsAssetsTest.class.getResourceAsStream(
            "/assets/kuruma_features_hud/textures/hud/notifications/bell.png"
        )) {
            assertNotNull(stream, "missing notification bell icon");
        } catch (java.io.IOException exception) {
            throw new AssertionError("cannot read notification bell icon", exception);
        }
    }
}
