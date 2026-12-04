package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ReconnectBackoffTest {

    @Test
    void theStandardPauseDoublesFromFiveSecondsToAMinute() {
        ReconnectBackoff backoff = ReconnectBackoff.STANDARD;
        assertEquals(5_000, backoff.delayMillis(1));
        assertEquals(10_000, backoff.delayMillis(2));
        assertEquals(20_000, backoff.delayMillis(3));
        assertEquals(40_000, backoff.delayMillis(4));
        assertEquals(60_000, backoff.delayMillis(5));
        assertEquals(60_000, backoff.delayMillis(1_000_000));
        assertEquals(5_000, backoff.delayMillis(0));
    }

    @Test
    void thePauseNeedsSaneBounds() {
        assertThrows(IllegalArgumentException.class, () -> new ReconnectBackoff(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new ReconnectBackoff(10, 5));
    }
}
