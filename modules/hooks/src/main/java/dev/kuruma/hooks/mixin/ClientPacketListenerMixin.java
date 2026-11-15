package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.TimeOverride;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Keeps the client clock at the value the feature pinned.
 *
 * <p>The server keeps sending its own time; setting the level time once is not enough, the next
 * packet overwrites it within a second (measured in a live client). The packet is therefore consumed
 * here and replaced by the pinned value, with the client's own day-time advance switched off.
 *
 * <p>With the override inactive the handler returns before cancelling anything: the packet takes the
 * vanilla path untouched.
 */
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {

    @Inject(method = "handleSetTime", at = @At("HEAD"), cancellable = true)
    private void kuruma$pinTime(ClientboundSetTimePacket packet, CallbackInfo callbackInfo) {
        TimeOverride override = KurumaRuntime.isReady()
            ? KurumaRuntime.services().get(TimeOverride.class).orElse(null)
            : null;
        if (override == null || !override.isActive()) {
            return;
        }
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        callbackInfo.cancel();
        level.setTimeFromServer(level.getGameTime(), override.dayTime(), false);
    }
}
