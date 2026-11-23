package ru.method.linkenvisuals.api.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.events.impl.rotations.EventMotion;
import ru.method.linkenvisuals.api.events.impl.EventPlayerTick;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin extends AbstractClientPlayerEntity {
    public ClientPlayerEntityMixin(ClientWorld world, GameProfile profile) {
        super(world, profile);
    }

    @Final @Shadow public ClientPlayNetworkHandler networkHandler;
    @Shadow private double lastX, lastBaseY, lastZ;
    @Shadow protected boolean isCamera() {
        return false;
    }
    @Shadow private void sendSprintingPacket() {}
    @Final @Shadow protected MinecraftClient client;
    @Shadow private float lastYaw, lastPitch;
    @Shadow private boolean lastOnGround, lastHorizontalCollision, autoJumpEnabled;
    @Shadow private int ticksSinceLastPositionPacketSent;
    @Unique private final EventMotion event = new EventMotion(0f, 0f);

    @Inject(method = "tick", at = @At("HEAD"))
    public void tick(CallbackInfo ci) {
        EventPlayerTick event = new EventPlayerTick();
        LinkenVisuals.getInstance().getEventHandler().post(event);
    }

    

    @ModifyExpressionValue(method = "shouldStopSprinting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
    public boolean shouldStopSprinting(boolean original) {
        
        return original;
    }
}
