package ru.method.linkenvisuals.api.mixins;

import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.method.linkenvisuals.utils.network.ClientPacketEvents;

@Mixin(NetworkThreadUtils.class)
public abstract class NetworkThreadUtilsMixin {
    // Vanilla's queued task: after its disconnected-listener check, inside its exception handler.
    @Redirect(method = "method_11072", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/packet/Packet;apply(Lnet/minecraft/network/listener/PacketListener;)V"))
    private static <T extends PacketListener> void linkenvisuals$receive(Packet<T> packet, T listener) {
        ClientPacketEvents.apply(packet, listener);
    }
}
