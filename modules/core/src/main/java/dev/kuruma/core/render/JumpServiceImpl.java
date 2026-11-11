package dev.kuruma.core.render;

import dev.kuruma.api.render.JumpService;

/**
 * Single-listener jump bridge between the living-entity hook and the jump feature.
 *
 * <p>The listener is a plain volatile: the hook runs on the client thread, and the null check keeps
 * disabled-feature jumps allocation-free.</p>
 */
public final class JumpServiceImpl implements JumpService {
    private volatile JumpListener listener;

    @Override
    public void listen(JumpListener listener) {
        this.listener = listener;
    }

    @Override
    public void clear() {
        listener = null;
    }

    @Override
    public void onJump(double x, double y, double z) {
        JumpListener current = listener;
        if (current != null) {
            current.onJump(x, y, z);
        }
    }
}
