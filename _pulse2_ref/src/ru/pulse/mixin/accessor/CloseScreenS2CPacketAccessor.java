package ru.pulse.mixin.accessor;

import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientboundContainerClosePacket.class})
public interface CloseScreenS2CPacketAccessor {
   @Accessor("containerId")
   int getSyncId();
}
