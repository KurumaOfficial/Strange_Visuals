package dev.kuruma.render;

import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reuses GUI elements from one frame to the next.
 *
 * <p>Vanilla keeps every submitted element until the GUI renderer has drawn the frame, then resets
 * its render state. The hooks module reports that reset through {@link GuiFrame#reset()}, after
 * which every element of the pool may be handed out again. In steady state a frame therefore
 * allocates nothing: the pool grows to the largest frame seen and stays there.
 *
 * <p>Should the reset never arrive - a broken hook - the pool stops growing at {@link #LIMIT},
 * reports it once and hands out fresh elements, which is correct, only slower.
 */
final class ElementPool<T> {

    /** More elements than any real frame uses; reaching it means the frame reset is missing. */
    static final int LIMIT = 1 << 16;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");

    private final String name;
    private final Supplier<T> factory;
    private T[] items;
    private int created;
    private int used;
    private boolean overflowReported;

    ElementPool(String name, Supplier<T> factory, IntFunction<T[]> arrays) {
        this.name = name;
        this.factory = factory;
        this.items = arrays.apply(64);
    }

    /** An element no one uses in the current frame. */
    T next() {
        if (used < created) {
            return items[used++];
        }
        if (created == LIMIT) {
            if (!overflowReported) {
                overflowReported = true;
                LOGGER.warn("The {} pool reached {} elements without a frame reset; the GUI frame "
                    + "hook is not running, elements are now allocated per draw", name, LIMIT);
            }
            return factory.get();
        }
        if (created == items.length) {
            items = Arrays.copyOf(items, items.length * 2);
        }
        T item = factory.get();
        items[created++] = item;
        used++;
        return item;
    }

    /** Makes every element available again; called once the frame has been drawn. */
    void reset() {
        used = 0;
    }
}
