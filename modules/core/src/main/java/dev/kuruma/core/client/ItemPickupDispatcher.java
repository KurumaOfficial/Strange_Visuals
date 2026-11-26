package dev.kuruma.core.client;

import dev.kuruma.api.client.ItemPickups;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Delivers item pickup notices without interfering with vanilla's processing. */
public final class ItemPickupDispatcher implements ItemPickups {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/item-pickup");
    private final CopyOnWriteArrayList<Listener> listeners = new CopyOnWriteArrayList<>();

    @Override
    public void addListener(Listener listener) {
        listeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    @Override
    public void pickedUp(LocalPlayer player, ItemStack stack, int count) {
        if (listeners.isEmpty() || player == null || stack.isEmpty() || count <= 0) {
            return;
        }
        for (Listener listener : listeners) {
            try {
                listener.pickedUp(player, stack, count);
            } catch (RuntimeException e) {
                LOGGER.error("An item pickup listener failed", e);
            }
        }
    }
}
