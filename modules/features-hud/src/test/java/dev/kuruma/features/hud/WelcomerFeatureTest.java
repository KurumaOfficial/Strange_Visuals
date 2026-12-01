package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class WelcomerFeatureTest {

    @Test
    void theGreetingFollowsTheHour() {
        assertEquals("feature.welcomer.night", WelcomerFeature.greetingKey(LocalTime.of(4, 59)));
        assertEquals("feature.welcomer.morning", WelcomerFeature.greetingKey(LocalTime.of(5, 0)));
        assertEquals("feature.welcomer.morning", WelcomerFeature.greetingKey(LocalTime.of(11, 59)));
        assertEquals("feature.welcomer.day", WelcomerFeature.greetingKey(LocalTime.of(12, 0)));
        assertEquals("feature.welcomer.evening", WelcomerFeature.greetingKey(LocalTime.of(18, 0)));
        assertEquals("feature.welcomer.evening", WelcomerFeature.greetingKey(LocalTime.of(22, 59)));
        assertEquals("feature.welcomer.night", WelcomerFeature.greetingKey(LocalTime.of(23, 0)));
    }

    @Test
    void nothingShowsBeforeAJoin() {
        assertFalse(new WelcomerFeature().hasContent());
    }
}
