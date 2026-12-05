package dev.kuruma.api.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class IntTextsTest {

    @Test
    void makesEachNumberOnceInsideTheTable() {
        AtomicInteger calls = new AtomicInteger();
        IntTexts texts = new IntTexts(10, value -> {
            calls.incrementAndGet();
            return value + "s";
        });
        String first = texts.of(3);
        assertSame(first, texts.of(3));
        assertEquals("3s", first);
        assertEquals(1, calls.get());
        assertEquals("12s", texts.of(12));
        assertEquals("12s", texts.of(12));
        assertEquals("-1s", texts.of(-1));
        assertEquals(4, calls.get());
    }
}
