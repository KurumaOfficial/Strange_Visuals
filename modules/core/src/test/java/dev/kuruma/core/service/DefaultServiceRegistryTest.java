package dev.kuruma.core.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.service.ServiceRegistry;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class DefaultServiceRegistryTest {

    private interface Greeter {
        String greet();
    }

    private static final Greeter GREETER = () -> "hello";

    @Test
    void registeredServiceIsReturnedByBothLookups() {
        ServiceRegistry registry = new DefaultServiceRegistry();
        registry.register(Greeter.class, GREETER);

        assertTrue(registry.isRegistered(Greeter.class));
        assertSame(GREETER, registry.require(Greeter.class));
        assertEquals(Optional.of(GREETER), registry.get(Greeter.class));
    }

    @Test
    void missingServiceIsEmptyForGetAndFailsForRequire() {
        ServiceRegistry registry = new DefaultServiceRegistry();

        assertFalse(registry.isRegistered(Greeter.class));
        assertEquals(Optional.empty(), registry.get(Greeter.class));
        IllegalStateException failure = assertThrows(IllegalStateException.class, () -> registry.require(Greeter.class));
        assertEquals("Service not registered: " + Greeter.class.getName(), failure.getMessage());
    }

    @Test
    void duplicateRegistrationIsRejectedAndKeepsTheFirstImplementation() {
        ServiceRegistry registry = new DefaultServiceRegistry();
        registry.register(Greeter.class, GREETER);

        assertThrows(IllegalArgumentException.class, () -> registry.register(Greeter.class, () -> "other"));
        assertSame(GREETER, registry.require(Greeter.class));
    }

    @Test
    void nullArgumentsAreRejected() {
        ServiceRegistry registry = new DefaultServiceRegistry();

        assertThrows(NullPointerException.class, () -> registry.register(null, GREETER));
        assertThrows(NullPointerException.class, () -> registry.register(Greeter.class, null));
        assertThrows(NullPointerException.class, () -> registry.require(null));
    }

    @Test
    @SuppressWarnings({"unchecked", "rawtypes"}) // the raw call is the misuse under test
    void implementationOfTheWrongTypeIsRejected() {
        ServiceRegistry registry = new DefaultServiceRegistry();

        assertThrows(IllegalArgumentException.class, () -> registry.register((Class) Greeter.class, "not a greeter"));
        assertFalse(registry.isRegistered(Greeter.class));
    }

    @Test
    void frozenRegistryRejectsRegistrationButStillAnswersLookups() {
        ServiceRegistry registry = new DefaultServiceRegistry();
        registry.register(Greeter.class, GREETER);
        registry.freeze();
        registry.freeze();

        assertTrue(registry.isFrozen());
        assertThrows(IllegalStateException.class, () -> registry.register(Runnable.class, () -> { }));
        assertSame(GREETER, registry.require(Greeter.class));
    }
}
