/**
 * Mixin for ClientPlayNetworkHandler — forwards WorldTimeUpdateS2CPacket events
 * to {@code PlayerInfoFeature} for TPS calculation.
 *
 * <h2>F015 PlayerInfo TPS integration:</h2>
 * <p>Original: {@code ServerUtil.packet(PacketEvent e)} intercepted
 * {@code WorldTimeUpdateS2CPacket} via the custom PacketEvent bus.</p>
 *
 * <p>RECODE: inject at HEAD of
 * {@link net.minecraft.client.network.ClientPlayNetworkHandler#onWorldTimeUpdate},
 * look up {@code PlayerInfoHudSettings} from the service registry,
 * and call {@code onWorldTimeUpdate()} — semantically identical.</p>
 *
 * <h2>Thread safety:</h2>
 * <p>{@code onWorldTimeUpdate()} is called from the Netty network thread that
 * drives packet processing. {@code PlayerInfoFeature.rawTps} is {@code volatile},
 * so the write here is visible to the game thread in {@code onTick()}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.PlayerInfoHudSettings;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class MixinClientPlayNetworkHandler {

    /**
     * Intercepts {@link ClientPlayNetworkHandler#onWorldTimeUpdate(WorldTimeUpdateS2CPacket)}
     * to capture packet timing for TPS calculation.
     *
     * <p>Only forwards to {@code PlayerInfoFeature} when the service is registered
     * and the core is initialised. If the feature is disabled or not present,
     * the call silently no-ops.</p>
     */
    @Inject(method = "onWorldTimeUpdate", at = @At("HEAD"))
    private void holo$onWorldTimeUpdate(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;

        core.services()
            .get(PlayerInfoHudSettings.class)
            .ifPresent(PlayerInfoHudSettings::onWorldTimeUpdate);
    }
}
