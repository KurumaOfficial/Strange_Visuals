package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ServerTickMeterTest {

    private long now;
    private final ServerTickMeter meter = new ServerTickMeter(() -> now);

    @Test
    void silenceCountsFromTheLastUpdate() {
        assertEquals(0, meter.millisSinceUpdate());
        now = 5000;
        meter.timeUpdate();
        now = 7300;
        assertEquals(2300, meter.millisSinceUpdate());
        meter.reset();
        assertEquals(0, meter.millisSinceUpdate());
    }

    @Test
    void twentyBeforeTwoUpdates() {
        assertEquals(20, meter.tps());
        meter.timeUpdate();
        assertEquals(20, meter.tps());
    }

    @Test
    void halfSpeedGapsGiveTen() {
        for (int i = 0; i < 4; i++) {
            meter.timeUpdate();
            now += 2000;
        }
        assertEquals(10, meter.tps(), 1e-4);
    }

    @Test
    void fastGapsAreCappedAtTwenty() {
        meter.timeUpdate();
        now += 500;
        meter.timeUpdate();
        assertEquals(20, meter.tps());
    }

    @Test
    void longPauseStartsOver() {
        meter.timeUpdate();
        now += 2000;
        meter.timeUpdate();
        now += 60_000;
        meter.timeUpdate();
        assertEquals(20, meter.tps());
    }
}
