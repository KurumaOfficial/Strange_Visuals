package dev.kuruma.hooks;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.runtime.KurumaRuntime;

/**
 * The single crossing from vanilla into the runtime.
 *
 * <p>Mixins stay one line long and call this class; everything here checks the runtime once and
 * forwards. Before the runtime is ready the hooks are inert, which is what keeps the early loading
 * screens from touching half-built services.
 */
public final class RuntimeBridge {

    private RuntimeBridge() {
    }

    /** Runs one client tick. Called at the end of every vanilla client tick. */
    public static void tick() {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        KurumaRuntime.services().require(ClientTick.class).tick();
    }

    /**
     * Forwards a key press.
     *
     * @return whether the runtime acted on the press and vanilla must ignore it
     */
    public static boolean press(int code) {
        if (!KurumaRuntime.isReady()) {
            return false;
        }
        return KurumaRuntime.services().require(ClientInput.class).pressed(code);
    }
}
