package dev.kuruma.api.service;

import java.util.Optional;

/**
 * Typed registry of runtime services, keyed by the contract interface.
 *
 * <p>The registry is filled while the client starts and is then {@linkplain #freeze() frozen}; a
 * frozen registry rejects every further registration. Lookups are safe from any thread.
 */
public interface ServiceRegistry {

    /**
     * Registers the implementation of a service contract.
     *
     * @throws IllegalArgumentException if the type already has an implementation
     * @throws IllegalStateException if the registry is frozen
     */
    <T> void register(Class<T> serviceType, T implementation);

    /** Looks up a service that may legitimately be absent, such as one owned by an optional module. */
    <T> Optional<T> get(Class<T> serviceType);

    /**
     * Looks up a service that must be present. This is the allocation-free lookup.
     *
     * @throws IllegalStateException if the service is not registered
     */
    <T> T require(Class<T> serviceType);

    boolean isRegistered(Class<?> serviceType);

    boolean isFrozen();

    /** Ends the registration phase. Freezing twice is harmless. */
    void freeze();
}
