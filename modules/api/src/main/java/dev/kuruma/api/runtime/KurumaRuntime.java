package dev.kuruma.api.runtime;

import dev.kuruma.api.service.ServiceRegistry;
import java.util.Objects;

/**
 * The handle on the running client: the services the composition root registered and whether it
 * finished starting.
 *
 * <p>{@link #publish} runs early in the client start, before any module may need a service;
 * {@link #markReady()} runs at the very end of the start sequence. Until then {@link #services()}
 * refuses to hand out a half-filled registry, and {@link #isReady()} is the cheap check that keeps
 * vanilla callbacks inert while the client is still loading.
 *
 * <p>This is an accessor, not a state holder: nothing but the registry and the ready flag lives
 * here.
 */
public final class KurumaRuntime {

    private static volatile ServiceRegistry services;
    private static volatile boolean ready;

    private KurumaRuntime() {
    }

    /**
     * Makes the service registry reachable. Called exactly once, by the composition root.
     *
     * @throws IllegalStateException if a registry was already published
     */
    public static synchronized void publish(ServiceRegistry registry) {
        Objects.requireNonNull(registry, "registry");
        if (services != null) {
            throw new IllegalStateException("The Kuruma runtime is already published");
        }
        services = registry;
    }

    /**
     * Marks the start sequence complete. Called exactly once, by the composition root, after the
     * services are frozen.
     *
     * @throws IllegalStateException if nothing was published
     */
    public static synchronized void markReady() {
        if (services == null) {
            throw new IllegalStateException("The Kuruma runtime must be published before it is marked ready");
        }
        ready = true;
    }

    /** Whether the composition root finished starting and the services may be used. */
    public static boolean isReady() {
        return ready;
    }

    /**
     * The services of the running client. This is the lookup used from vanilla callbacks.
     *
     * @throws IllegalStateException if the runtime is not {@linkplain #isReady() ready} yet
     */
    public static ServiceRegistry services() {
        if (!ready) {
            throw new IllegalStateException("The Kuruma runtime is not ready yet");
        }
        return services;
    }

    /** Forgets the registry and the ready flag, so the next start begins from scratch. */
    public static synchronized void clear() {
        ready = false;
        services = null;
    }
}
