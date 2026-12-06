package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.HandPass;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** A whole-frame listener wraps the others, whichever was added first (ADR-0484). */
class HandPassOrderTest {

    private final HandPassDispatcher pass = new HandPassDispatcher(new FeatureManager(new DefaultServiceRegistry()));
    private final List<String> calls = new ArrayList<>();

    private HandPass.Listener listener(String name, boolean wholeFrame) {
        return new HandPass.Listener() {
            @Override
            public void beforeHand() {
                calls.add(name + ".before");
            }

            @Override
            public void afterHand() {
                calls.add(name + ".after");
            }

            @Override
            public boolean wholeFrame() {
                return wholeFrame;
            }
        };
    }

    @Test
    void theFiltersGoFirstAheadOfTheHandAndLastBehindIt() {
        pass.add(listener("hands", false));
        pass.add(listener("filters", true));
        pass.add(listener("weather", false));
        pass.beforeHand();
        pass.afterHand();
        assertEquals(List.of("filters.before", "hands.before", "weather.before",
            "hands.after", "weather.after", "filters.after"), calls);
    }

    @Test
    void theOrderDoesNotDependOnWhichWasTurnedOnFirst() {
        pass.add(listener("filters", true));
        pass.add(listener("hands", false));
        pass.beforeHand();
        pass.afterHand();
        assertEquals(List.of("filters.before", "hands.before", "hands.after", "filters.after"), calls);
    }
}
