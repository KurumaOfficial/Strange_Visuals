package dev.kuruma.render.frame;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Things taken and given back within a frame, kept for the next one: a thing of the same size and kind a pass gives
 * back is the one the next pass takes, so features that need the same size share the memory. A thing nobody has
 * taken for {@code maxIdle} frames is closed. Taking and giving back allocate nothing once things exist. No GPU
 * here, so it is tested on its own. One thread.
 *
 * @param <T> the thing
 */
final class IdlePool<T extends IdlePool.Sized> {

    /** What makes two things interchangeable. */
    interface Sized {
        int width();

        int height();

        /** The texture format, or whatever else must match. */
        Object kind();
    }

    /** Makes a thing of a size and kind. */
    interface Factory<T> {
        T create(int width, int height, Object kind);
    }

    private final List<T> idle = new ArrayList<>();
    private long[] since = new long[8];
    private final Factory<T> create;
    private final Consumer<T> close;
    private final long maxIdle;
    private long frame;
    private int created;

    IdlePool(Factory<T> create, Consumer<T> close, long maxIdle) {
        this.create = create;
        this.close = close;
        this.maxIdle = maxIdle;
    }

    T take(int width, int height, Object kind) {
        for (int i = idle.size() - 1; i >= 0; i--) {
            T thing = idle.get(i);
            if (thing.width() == width && thing.height() == height && thing.kind().equals(kind)) {
                forget(i);
                return idle.remove(i);
            }
        }
        created++;
        return create.create(width, height, kind);
    }

    void give(T thing) {
        if (idle.size() == since.length) {
            since = java.util.Arrays.copyOf(since, since.length * 2);
        }
        since[idle.size()] = frame;
        idle.add(thing);
    }

    /** One frame is over: closes what has been idle too long. */
    void endFrame() {
        frame++;
        for (int i = idle.size() - 1; i >= 0; i--) {
            if (frame - since[i] > maxIdle) {
                forget(i);
                close.accept(idle.remove(i));
            }
        }
    }

    void clear() {
        for (T thing : idle) {
            close.accept(thing);
        }
        idle.clear();
    }

    /** Drops the idle time of entry {@code index}, which is about to be removed from the list. */
    private void forget(int index) {
        System.arraycopy(since, index + 1, since, index, idle.size() - index - 1);
    }

    int idleCount() {
        return idle.size();
    }

    /** How many things this pool has made, for tests. */
    int created() {
        return created;
    }
}
