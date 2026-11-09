package dev.kuruma.core.input;

import dev.kuruma.api.input.KeyInputListener;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KeyInputServiceImplTest {
    @Test
    void dispatchesToRegisteredListeners() {
        KeyInputServiceImpl service = new KeyInputServiceImpl();
        service.addListener((key, action) -> key == 1 && action == 1);

        assertTrue(service.dispatch(1, 1));
        assertFalse(service.dispatch(2, 1));
    }

    @Test
    void removesListeners() {
        KeyInputServiceImpl service = new KeyInputServiceImpl();
        KeyInputListener listener = (key, action) -> true;
        service.addListener(listener);
        service.removeListener(listener);

        assertFalse(service.dispatch(1, 1));
    }

    @Test
    void isolatesFailingListeners() {
        KeyInputServiceImpl service = new KeyInputServiceImpl();
        service.addListener((key, action) -> {
            throw new IllegalStateException("boom");
        });
        service.addListener((key, action) -> true);

        assertTrue(service.dispatch(1, 1));
    }
}
