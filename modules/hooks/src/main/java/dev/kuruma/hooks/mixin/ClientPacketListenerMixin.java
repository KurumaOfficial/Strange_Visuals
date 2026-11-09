package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.TotemParticleService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundCooldownPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Records server timing packets for Kuruma features.
 *
 * <p>The hooks are read-only and do not alter packet handling.</p>
 */
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @Inject(method = "handleSetTime", at = @At("HEAD"))
    private void kuruma$recordServerTime(ClientboundSetTimePacket packet, CallbackInfo callbackInfo) {
        KurumaCore.recordServerTimePacket();
    }

    @Inject(method = "handleItemCooldown", at = @At("HEAD"))
    private void kuruma$recordCooldown(ClientboundCooldownPacket packet, CallbackInfo callbackInfo) {
        KurumaCore.recordCooldownPacket(packet.cooldownGroup(), packet.duration());
    }

    @Inject(method = "handleEntityEvent", at = @At("HEAD"), cancellable = true)
    private void kuruma$totemParticles(
        ClientboundEntityEventPacket packet,
        CallbackInfo callbackInfo
    ) {
        if (packet.getEventId() != 35) {
            return;
        }
        TotemParticleService service = KurumaCore.totemParticleService();
        if (service == null || !service.active()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (level == null) {
            return;
        }
        Entity entity = packet.getEntity(level);
        if (entity == null) {
            return;
        }
        level.playLocalSound(
            entity.getX(),
            entity.getY(),
            entity.getZ(),
            SoundEvents.TOTEM_USE,
            entity.getSoundSource(),
            1.0f,
            1.0f,
            false
        );
        if (entity == minecraft.player) {
            minecraft.gameRenderer.displayItemActivation(
                new ItemStack(Items.TOTEM_OF_UNDYING)
            );
        }
        service.onTotem(entity);
        callbackInfo.cancel();
    }
}
