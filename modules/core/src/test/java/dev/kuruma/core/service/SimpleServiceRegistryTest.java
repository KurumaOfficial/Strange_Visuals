package dev.kuruma.core.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SimpleServiceRegistryTest {
    @Test
    void registersAndResolvesService() {
        SimpleServiceRegistry registry = new SimpleServiceRegistry();
        Service service = new ServiceImpl();

        registry.register(Service.class, service);

        assertSame(service, registry.get(Service.class));
    }

    @Test
    void rejectsDuplicateRegistration() {
        SimpleServiceRegistry registry = new SimpleServiceRegistry();
        registry.register(Service.class, new ServiceImpl());

        assertThrows(IllegalStateException.class, () -> registry.register(Service.class, new ServiceImpl()));
    }

    @Test
    void rejectsUnknownService() {
        SimpleServiceRegistry registry = new SimpleServiceRegistry();

        assertThrows(IllegalStateException.class, () -> registry.get(Service.class));
    }

    private interface Service {
    }

    private static final class ServiceImpl implements Service {
    }
}
