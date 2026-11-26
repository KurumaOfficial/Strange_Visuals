package dev.kuruma.api.hud;

/** Optional local scaling carried by a HUD element drawn in Style 6 units. */
public interface Style6Scalable {

    default float style6Scale() {
        return 1;
    }
}
