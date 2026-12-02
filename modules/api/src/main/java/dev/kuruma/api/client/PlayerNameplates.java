package dev.kuruma.api.client;

import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.network.chat.Component;

/** Appearance and observed equipment for vanilla-eligible player nameplates. */
public interface PlayerNameplates {

    Format format();

    /** Whether to show the local avatar's own label in third person. */
    default boolean showSelf() {
        return false;
    }

    /** The observed player's nameplate data, or null while no custom label should be drawn. */
    PlayerTag visibleTag(int playerId);

    /** @param textShadow whether the name and the score are drawn with a dark shadow */
    record Format(float size, float backgroundAlpha, boolean fixedSize, boolean serverPrefix, boolean textShadow) {
    }

    interface PlayerTag {

        Component name();

        boolean friend();

        int iconCount();

        ItemStackRenderState icon(int index);
    }
}
