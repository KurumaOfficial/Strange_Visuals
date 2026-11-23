package kotakbaz.rain.mixin;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.ChatMessageEvent;
import kotakbaz.rain.event.impl.TotemPopEvent;
import kotakbaz.rain.inventory.InventoryLayoutManager;
import kotakbaz.rain.module.modules.player.ChatTranslationModule;
import kotakbaz.rain.module.modules.player.FakePlayerModule;
import kotakbaz.rain.module.modules.player.PickUpLoggerModule;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class MixinClientPlayNetworkHandler {
    @Unique private static final ThreadLocal<Boolean> RAIN_SKIP_MESSAGE_REWRITE;
    @Unique private static final ThreadLocal<Boolean> RAIN_SKIP_COMMAND_REWRITE;

    @Inject(method = "onExplosion", at = @At("TAIL"))
    private void rain$onExplosion(
            ExplosionS2CPacket explosions2cpacket, CallbackInfo callbackinfo) {
        FakePlayerModule.INSTANCE.handleExplosion(explosions2cpacket);
    }

    @Inject(method = "onPlayerPositionLook", at = @At("HEAD"))
    private void rain$unloadInventoryOnTeleport(
            PlayerPositionLookS2CPacket playerpositionlooks2cpacket, CallbackInfo callbackinfo) {
        if (MinecraftClient.getInstance().isOnThread()) {
            RainClient.INSTANCE.closeCustomScreenImmediately();
            InventoryLayoutManager.INSTANCE.unload();
        }
    }

    @Inject(method = "sendChatCommand", at = @At("HEAD"), cancellable = true)
    private void rain$onSendChatCommand(String s, CallbackInfo callbackinfo) {
        if (RAIN_SKIP_COMMAND_REWRITE.get()) {
            RAIN_SKIP_COMMAND_REWRITE.set(false);
        } else {
            String s1 = "/" + s;
            ChatMessageEvent chatMessageEvent = new ChatMessageEvent(s1, true);
            EventBus.INSTANCE.post(chatMessageEvent);
            if (chatMessageEvent.getCancel()) {
                callbackinfo.cancel();
            } else {
                String s2 = chatMessageEvent.getText();
                if (!s1.equals(s2)) {
                    callbackinfo.cancel();
                    ClientPlayNetworkHandler clientplaynetworkhandler =
                            (ClientPlayNetworkHandler) (Object) this;
                    if (s2.startsWith("/")) {
                        RAIN_SKIP_COMMAND_REWRITE.set(true);
                        clientplaynetworkhandler.sendChatCommand(s2.substring(1));
                    } else {
                        RAIN_SKIP_MESSAGE_REWRITE.set(true);
                        clientplaynetworkhandler.sendChatMessage(s2);
                    }
                }
            }
        }
    }

    @Inject(method = "onPlayerRespawn", at = @At("HEAD"))
    private void rain$unloadInventoryOnWorldChange(
            PlayerRespawnS2CPacket playerrespawns2cpacket, CallbackInfo callbackinfo) {
        if (MinecraftClient.getInstance().isOnThread()) {
            RainClient.INSTANCE.closeCustomScreenImmediately();
            InventoryLayoutManager.INSTANCE.unload();
        }
    }

    @Inject(method = "onItemPickupAnimation", at = @At("HEAD"))
    private void rain$logPickedUpItem(
            ItemPickupAnimationS2CPacket itempickupanimations2cpacket, CallbackInfo callbackinfo) {
        PickUpLoggerModule.INSTANCE.handlePickup(itempickupanimations2cpacket);
    }

    @Inject(method = "onEntityStatus", at = @At("TAIL"))
    private void rain$onEntityStatus(
            EntityStatusS2CPacket entitystatuss2cpacket, CallbackInfo callbackinfo) {
        if (entitystatuss2cpacket.getStatus() == 35) {
            MinecraftClient minecraftclient = MinecraftClient.getInstance();
            if (minecraftclient.world != null) {
                if (entitystatuss2cpacket.getEntity(minecraftclient.world)
                        instanceof PlayerEntity playerentity) {
                    EventBus.INSTANCE.post(new TotemPopEvent(playerentity));
                }
            }
        }
    }

    @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
    private void onSendChatMessage(String s, CallbackInfo callbackinfo) {
        if (RAIN_SKIP_MESSAGE_REWRITE.get()) {
            RAIN_SKIP_MESSAGE_REWRITE.set(false);
            CommandManager.INSTANCE.createCommands(s, callbackinfo);
        } else {
            ChatMessageEvent chatMessageEvent = new ChatMessageEvent(s, true);
            EventBus.INSTANCE.post(chatMessageEvent);
            if (chatMessageEvent.getCancel()) {
                callbackinfo.cancel();
            } else {
                String s1 = chatMessageEvent.getText();
                ClientPlayNetworkHandler clientplaynetworkhandler =
                        (ClientPlayNetworkHandler) (Object) this;
                if (ChatTranslationModule.INSTANCE.interceptOutgoingMessage(
                        s1,
                        rewrittenMessage -> {
                            if (MinecraftClient.getInstance().getNetworkHandler()
                                    == clientplaynetworkhandler) {
                                RAIN_SKIP_MESSAGE_REWRITE.set(true);
                                clientplaynetworkhandler.sendChatMessage(rewrittenMessage);
                            }
                        })) {
                    callbackinfo.cancel();
                } else if (!s.equals(s1)) {
                    callbackinfo.cancel();
                    RAIN_SKIP_MESSAGE_REWRITE.set(true);
                    clientplaynetworkhandler.sendChatMessage(s1);
                } else {
                    CommandManager.INSTANCE.createCommands(s1, callbackinfo);
                }
            }
        }
    }

    static {
        RAIN_SKIP_MESSAGE_REWRITE = ThreadLocal.withInitial(() -> false);
        RAIN_SKIP_COMMAND_REWRITE = ThreadLocal.withInitial(() -> false);
    }
}
