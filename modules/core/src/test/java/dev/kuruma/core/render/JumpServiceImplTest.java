package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JumpServiceImplTest {
    @Test
    void listenerReceivesJumpsUntilCleared() {
        JumpServiceImpl service = new JumpServiceImpl();
        AtomicInteger calls = new AtomicInteger();
        service.listen((x, y, z) -> calls.incrementAndGet());

        service.onJump(1.0, 2.0, 3.0);
        assertEquals(1, calls.get());

        service.clear();
        service.onJump(4.0, 5.0, 6.0);
        assertEquals(1, calls.get());
    }

    @Test
    void jumpsWithoutListenerAreIgnored() {
        JumpServiceImpl service = new JumpServiceImpl();

        service.onJump(1.0, 2.0, 3.0);
    }
}
