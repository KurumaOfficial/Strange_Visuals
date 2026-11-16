package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.InventoryView;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** The reference's Inventory: the main inventory's 27 slots in a panel. */
public final class InventoryFeature extends Feature implements InventoryView {

    /** The main inventory starts after the nine hotbar slots. */
    private static final int FIRST_SLOT = 9;

    private final HeaderSettings header = new HeaderSettings(settings());
    private final HudIconStyle icons;

    public InventoryFeature(HudIconStyle icons) {
        super("inventory", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.INVENTORY, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.INVENTORY);
    }

    @Override
    public boolean showHeader() {
        return header.show.get();
    }

    @Override
    public boolean darkenHeader() {
        return header.darken.get();
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public ItemStack stack(int index) {
        Player player = Minecraft.getInstance().player;
        return player == null ? ItemStack.EMPTY : player.getInventory().getItem(FIRST_SLOT + index);
    }
}
