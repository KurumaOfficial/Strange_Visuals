package ru.pulse.mixin.accessor;

import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientLevel.class})
public interface ClientWorldAccessor {
   @Accessor("players")
   List<AbstractClientPlayer> getPlayers();
}
