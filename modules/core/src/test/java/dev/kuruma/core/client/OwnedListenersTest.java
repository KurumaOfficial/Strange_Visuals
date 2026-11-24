package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.HandPass;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** A failed dispatcher listener turns its own feature off, visibly, and only that one (ADR-0146). */
class OwnedListenersTest {

    private final FeatureManager features = new FeatureManager(new DefaultServiceRegistry());
    private final HandPassDispatcher pass = new HandPassDispatcher(features);
    private final List<String> calls = new ArrayList<>();
    private final List<String> announced = new ArrayList<>();

    /** Adds a hand pass listener when it turns on, as features do; removes it when it turns off. */
    private final class Hands extends Feature {
        private final HandPass.Listener listener;

        Hands(String id, boolean failing) {
            super(id, FeatureCategory.VISUALS);
            listener = () -> {
                calls.add(id);
                if (failing) {
                    throw new IllegalStateException("hand pass failure under test");
                }
            };
        }

        @Override
        public void onEnable(ServiceRegistry services) {
            pass.add(listener);
        }

        @Override
        public void onDisable(ServiceRegistry services) {
            pass.remove(listener);
        }
    }

    @Test
    void theOwnerOfAFailedListenerIsSuspendedOnTheNextTick() {
        features.register(new Hands("broken", true));
        features.register(new Hands("steady", false));
        features.onSuspended(feature -> announced.add(feature.id()));
        features.freeze();
        features.setEnabled("broken", true);
        features.setEnabled("steady", true);

        pass.afterHand();
        pass.afterHand();
        assertEquals(List.of("broken", "steady", "steady"), calls, "the failed listener is not called again");
        assertTrue(features.isEnabled("broken"), "turned off on the tick, not in the middle of a frame");

        features.tick();
        assertFalse(features.isEnabled("broken"));
        assertTrue(features.isSuspended("broken"));
        assertTrue(features.isEnabled("steady"));
        assertEquals(List.of("broken"), announced);
    }

    @Test
    void aListenerAddedOutsideFeatureCodeIsOnlyDropped() {
        features.freeze();
        pass.add(() -> {
            calls.add("loose");
            throw new IllegalStateException("hand pass failure under test");
        });
        pass.afterHand();
        pass.afterHand();
        features.tick();
        assertEquals(List.of("loose"), calls);
        assertTrue(announced.isEmpty());
    }
}
