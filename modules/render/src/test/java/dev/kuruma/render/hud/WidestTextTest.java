package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.render.Fonts;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class WidestTextTest {

    @AfterEach
    void restoreFilterState() {
        Fonts.textFilterState(() -> null);
    }

    private static List<String> names(int count) {
        List<String> names = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            names.add("Module " + "x".repeat(i % 7) + i);
        }
        return names;
    }

    @Test
    void measuresEveryNameOnceAndThenNoneWhileNothingChanges() {
        AtomicInteger calls = new AtomicInteger();
        WidestText widest = new WidestText();
        List<String> names = names(250);
        Object look = new Object();
        float first = widest.of(names, look, name -> {
            calls.incrementAndGet();
            return name.length();
        });
        assertEquals(250, calls.get());
        // The list is the feature's own, cleared and filled again every tick: equal, not the same.
        for (int frame = 0; frame < 1000; frame++) {
            List<String> refilled = new ArrayList<>(names(250));
            assertEquals(first, widest.of(refilled, look, name -> {
                calls.incrementAndGet();
                return name.length();
            }), 0.0f);
        }
        assertEquals(250, calls.get(), "width calls over 1001 frames (250 per frame before)");
    }

    @Test
    void measuresAgainWhenTheNamesTheLookOrTheFilterChange() {
        AtomicInteger calls = new AtomicInteger();
        WidestText widest = new WidestText();
        Object look = new Object();
        List<String> names = names(10);
        widest.of(names, look, name -> {
            calls.incrementAndGet();
            return name.length();
        });
        int base = calls.get();
        names.set(3, "A much longer name than the rest");
        assertEquals(32.0f, widest.of(names, look, name -> {
            calls.incrementAndGet();
            return name.length();
        }), 0.0f);
        assertEquals(base + 10, calls.get(), "a name changed");
        widest.of(names, new Object(), name -> {
            calls.incrementAndGet();
            return name.length();
        });
        assertEquals(base + 20, calls.get(), "the look changed");
        Object state = new Object();
        Fonts.textFilterState(() -> state);
        Object sameLook = new Object();
        widest.of(names, sameLook, name -> {
            calls.incrementAndGet();
            return name.length();
        });
        assertEquals(base + 30, calls.get(), "the look and the filter changed");
        Fonts.textFilterState(() -> new Object());
        widest.of(names, sameLook, name -> {
            calls.incrementAndGet();
            return name.length();
        });
        assertEquals(base + 40, calls.get(), "the filter changed");
    }

    @Test
    void anEmptyListIsZero() {
        assertEquals(0.0f, new WidestText().of(List.of(), new Object(), name -> 5), 0.0f);
    }
}
