package dev.kuruma.api.runtime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.service.ServiceRegistry;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class KurumaRuntimeTest {

    /** A registry that stores nothing; the accessor only has to hand it back. */
    private record StubRegistry() implements ServiceRegistry {
        @Override
        public <T> void register(Class<T> serviceType, T implementation) {
        }

        @Override
        public <T> Optional<T> get(Class<T> serviceType) {
            return Optional.empty();
        }

        @Override
        public <T> T require(Class<T> serviceType) {
            throw new IllegalStateException("empty registry");
        }

        @Override
        public boolean isRegistered(Class<?> serviceType) {
            return false;
        }

        @Override
        public boolean isFrozen() {
            return false;
        }

        @Override
        public void freeze() {
        }
    }

    @AfterEach
    void forgetRuntime() {
        KurumaRuntime.clear();
    }

    @Test
    void publishingAloneDoesNotMakeTheServicesUsable() {
        ServiceRegistry registry = new StubRegistry();

        KurumaRuntime.publish(registry);

        assertFalse(KurumaRuntime.isReady());
        assertThrows(IllegalStateException.class, KurumaRuntime::services);

        KurumaRuntime.markReady();

        assertTrue(KurumaRuntime.isReady());
        assertSame(registry, KurumaRuntime.services());
    }

    @Test
    void startSequenceIsPublishedOnceAndReadyOnlyAfterPublish() {
        assertThrows(IllegalStateException.class, KurumaRuntime::markReady);

        KurumaRuntime.publish(new StubRegistry());

        assertThrows(IllegalStateException.class, () -> KurumaRuntime.publish(new StubRegistry()));
    }

    @Test
    void clearForgetsBothTheRegistryAndTheReadyFlag() {
        KurumaRuntime.publish(new StubRegistry());
        KurumaRuntime.markReady();

        KurumaRuntime.clear();

        assertFalse(KurumaRuntime.isReady());
        assertThrows(IllegalStateException.class, KurumaRuntime::services);
        KurumaRuntime.publish(new StubRegistry());
        assertFalse(KurumaRuntime.isReady());
    }
}
