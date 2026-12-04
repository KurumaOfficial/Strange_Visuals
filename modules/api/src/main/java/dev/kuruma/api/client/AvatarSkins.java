package dev.kuruma.api.client;

import net.minecraft.world.entity.player.PlayerSkin;

/** An optional replacement of the skin a player is drawn with. The picture is seen on the client only. */
@FunctionalInterface
public interface AvatarSkins {

    /**
     * The skin to draw the avatar with: {@code original} itself while it keeps its own.
     *
     * @param entityId the id of the avatar's entity
     * @param original the skin vanilla chose, which is never null
     */
    PlayerSkin forAvatar(int entityId, PlayerSkin original);
}
