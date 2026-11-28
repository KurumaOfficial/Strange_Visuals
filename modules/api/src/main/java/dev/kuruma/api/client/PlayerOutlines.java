package dev.kuruma.api.client;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/** Settings and eligibility for the depth-tested player outline. */
public interface PlayerOutlines {

    boolean allows(AvatarRenderState avatar);

    Look look();

    /**
     * How the captured players are drawn.
     *
     * @param color the tint; its alpha scales the glow
     * @param radius the contour search radius (the silhouette look)
     * @param intensity the halo brightness of the silhouette look, or the strength of the mask glow
     * @param sharpness the contour brightness (the silhouette look)
     * @param glow true for the mask glow (ADR-0210): a halo from the mips of the visible-player
     *             mask instead of the silhouette contour
     */
    record Look(int color, float radius, float intensity, float sharpness, boolean glow) {

        /** A silhouette look. */
        public Look(int color, float radius, float intensity, float sharpness) {
            this(color, radius, intensity, sharpness, false);
        }
    }
}
