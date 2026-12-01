package dev.kuruma.api.hud;

import net.minecraft.resources.Identifier;

/**
 * The player's badge (ADR-0239): the face of the player's own skin, the player's name (the alias
 * while names are protected) and the player's role. Roles come from the file the build was made with;
 * a player without one is a user.
 *
 * <p>Texts are prepared on the client tick, so a style reads them in a frame without building strings.
 */
public interface PlayerBadgeView extends HudView {

    boolean showAvatar();

    boolean showName();

    boolean showRole();

    /** The name to show. */
    CharSequence name();

    /** The role's name. */
    CharSequence role();

    /** The colour of the role, ARGB, or {@code 0} to take the layout's accent. */
    int roleColor();

    /** The texture of the player's skin, or {@code null} while there is no player to take it from. */
    Identifier skin();

    @Override
    default boolean hasContent() {
        return showAvatar() || showName() || showRole();
    }
}
