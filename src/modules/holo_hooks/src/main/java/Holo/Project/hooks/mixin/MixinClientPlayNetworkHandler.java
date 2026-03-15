/**
 * Mixin для ClientPlayNetworkHandler.
 *
 * <h2>Хуки:</h2>
 * <ul>
 *   <li><b>F015 PlayerInfo TPS</b>: перехватывает {@code onWorldTimeUpdate},
 *       пересылает в {@link Holo.Project.api.feature.settings.PlayerInfoHudSettings}</li>
 *   <li><b>F042 TotemParticles</b>: перехватывает {@code onEntityStatus},
 *       при статусе 35 (USE_TOTEM_OF_UNDYING) публикует {@link Holo.Project.api.event.events.TotemPopEvent}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.events.TotemPopEvent;
import Holo.Project.api.feature.settings.PlayerInfoHudSettings;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class MixinClientPlayNetworkHandler {

    @Shadow
    private ClientWorld world;

    // ═══════════════════════════════════════════════════════════════════════════════
    // F015 PlayerInfo — TPS via WorldTimeUpdateS2CPacket
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Intercepts {@link ClientPlayNetworkHandler#onWorldTimeUpdate(WorldTimeUpdateS2CPacket)}
     * to capture packet timing for TPS calculation.
     */
    @Inject(method = "onWorldTimeUpdate", at = @At("HEAD"))
    private void holo$onWorldTimeUpdate(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;

        core.services()
            .get(PlayerInfoHudSettings.class)
            .ifPresent(PlayerInfoHudSettings::onWorldTimeUpdate);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // F042 TotemParticles — TotemPopEvent via EntityStatusS2CPacket status=35
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Перехватывает {@code onEntityStatus} и публикует {@link TotemPopEvent}
     * при получении статуса {@code EntityStatuses.USE_TOTEM_OF_UNDYING} (35).
     *
     * <h2>1:1 с оригиналом:</h2>
     * <p>Оригинал: {@code TotemPop.playFakeTotemEffect(entity)} вызывался напрямую
     * из Mixin-а LivingEntity. В RECODE используется EventBus для развязки модулей.</p>
     *
     * <h2>MC 1.21.4 деталь:</h2>
     * <p>{@code EntityStatuses.USE_TOTEM_OF_UNDYING = 35} (byte).<br>
     * {@code EntityStatusS2CPacket.getEntity(World)} возвращает сущность по id
     * из текущего мира клиента.</p>
     */
    @Inject(method = "onEntityStatus", at = @At("HEAD"))
    private void holo$onEntityStatus(EntityStatusS2CPacket packet, CallbackInfo ci) {
        if (packet.getStatus() != EntityStatuses.USE_TOTEM_OF_UNDYING) return;
        if (this.world == null) return;

        Entity entity = packet.getEntity(this.world);
        if (entity == null) return;

        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;

        core.events().publish(new TotemPopEvent(entity));
    }
}
