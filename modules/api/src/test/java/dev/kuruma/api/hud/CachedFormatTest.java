package dev.kuruma.api.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Locale;
import org.junit.jupiter.api.Test;

class CachedFormatTest {

    @Test
    void matchesStringFormatForFloats() {
        CachedFormat one = new CachedFormat(Locale.ROOT, "%.1f");
        CachedFormat none = new CachedFormat(Locale.ROOT, "%.0f");
        float[] values = {0, 0.05f, 0.15f, 0.25f, 0.35f, 0.45f, 1.95f, 2.5f, 3.5f, 19.95f, 20, 7.849999f, -0.05f, 1e-7f};
        for (float value : values) {
            assertEquals(String.format(Locale.ROOT, "%.1f", value), one.of(value), "%.1f of " + value);
            assertEquals(String.format(Locale.ROOT, "%.0f", value), none.of(value), "%.0f of " + value);
        }
    }

    @Test
    void reusesTextWhileTheValueStays() {
        CachedFormat format = new CachedFormat(Locale.ROOT, "%.1fm");
        String first = format.of(12.34);
        assertSame(first, format.of(12.34));
        assertEquals("12.4m", format.of(12.36));
    }

    @Test
    void finishRunsWithTheFormat() {
        CachedFormat format = new CachedFormat(Locale.ROOT, "%.1f", text -> "HP / " + text.replace('.', ','));
        assertEquals("HP / 7,5", format.of(7.5f));
        assertEquals("HP / 20,0", format.of(20f));
    }

    @Test
    void wholeNumbersMatchToString() {
        CachedFormat whole = new CachedFormat(Locale.ROOT, "%d");
        for (long value : new long[] {0, 7, -3, 1234567, Long.MIN_VALUE}) {
            assertEquals(Long.toString(value), whole.of(value));
        }
        CachedFormat pair = new CachedFormat(Locale.ROOT, "%d/%d");
        assertEquals("1561/1561", pair.of(1561, 1561));
        assertEquals("1560/1561", pair.of(1560, 1561));
    }

    @Test
    void secondArgumentByIdentity() {
        CachedFormat speed = new CachedFormat(Locale.ROOT, "%.2f %s");
        String bps = "BPS";
        String first = speed.of(4.317, bps);
        assertEquals("4.32 BPS", first);
        assertSame(first, speed.of(4.317, bps));
        assertEquals("4.32 km/h", speed.of(4.317, "km/h"));
    }
}
