package dev.kuruma.api.client;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.network.chat.Component;

/** Appearance and observed equipment for vanilla-eligible player nameplates. */
public interface PlayerNameplates {

    Format format();

    /** The observed player's nameplate data, or null while no custom label should be drawn. */
    PlayerTag visibleTag(int playerId);

    record Format(float size, float backgroundAlpha, boolean fixedSize, boolean serverPrefix) {
    }

    interface PlayerTag {

        Component name();

        boolean friend();

        int iconCount();

        ItemStackRenderState icon(int index);
    }
}
