package dev.kuruma.core.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServerTpsServiceImplTest {
    private static final long SECOND = 1_000_000_000L;

    @Test
    void firstPacketKeepsDefaultTps() {
        ServerTpsServiceImpl meter = new ServerTpsServiceImpl();

        meter.record(5L * SECOND);

        assertEquals(20.0f, meter.tps(), 0.0001f);
    }

    @Test
    void oneSecondCadenceReportsFullTps() {
        ServerTpsServiceImpl meter = new ServerTpsServiceImpl();

        meter.record(SECOND);
        meter.record(SECOND * 2L);

        assertEquals(20.0f, meter.tps(), 0.0001f);
    }

    @Test
    void slowerCadenceReportsLowerTps() {
        ServerTpsServiceImpl meter = new ServerTpsServiceImpl();

        meter.record(SECOND);
        meter.record(SECOND + 2L * SECOND);

        assertEquals(10.0f, meter.tps(), 0.0001f);
    }

    @Test
    void tpsIsClampedToRange() {
        ServerTpsServiceImpl meter = new ServerTpsServiceImpl();

        meter.record(SECOND);
        meter.record(SECOND + 50L * SECOND);
        assertEquals(0.4f, meter.tps(), 0.0001f);

        meter.record(51L * SECOND + 10L);
        assertEquals(20.0f, meter.tps(), 0.0001f);
    }

    @Test
    void nonIncreasingTimestampIsIgnored() {
        ServerTpsServiceImpl meter = new ServerTpsServiceImpl();

        meter.record(SECOND);
        meter.record(SECOND + 2L * SECOND);
        meter.record(SECOND + 2L * SECOND);

        assertEquals(10.0f, meter.tps(), 0.0001f);
    }
}
