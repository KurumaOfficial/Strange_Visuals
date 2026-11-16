package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Reports the player's attacks before and after they are sent. */
@Mixin(MultiPlayerGameMode.class)
abstract class MultiPlayerGameModeMixin {

    @Inject(method = "attack", at = @At("HEAD"))
    private void kuruma$beforeAttack(Player player, Entity target, CallbackInfo callbackInfo) {
        RuntimeBridge.attack(target, true);
    }

    @Inject(method = "attack", at = @At("TAIL"))
    private void kuruma$afterAttack(Player player, Entity target, CallbackInfo callbackInfo) {
        RuntimeBridge.attack(target, false);
    }
}
