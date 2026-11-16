package dev.kuruma.hooks;

/** What the hooks keep of a dropped item between taking its render state and drawing it. */
public interface ItemGroundState {

    boolean kuruma$onGround();

    void kuruma$onGround(boolean onGround);

    /** The dropped stack, kept for the item preview's look of dropped items. */
    net.minecraft.world.item.ItemStack kuruma$stack();

    void kuruma$stack(net.minecraft.world.item.ItemStack stack);
}
