package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.hooks.ClientResourcePacks;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.gui.QaScreens;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Ends every vanilla client tick with a runtime tick, adds the client's built-in resource packs (sounds, fonts)
 * and puts the chosen start screens in place of vanilla's title and pause menus.
 */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/server/packs/repository/PackRepository;<init>([Lnet/minecraft/server/packs/repository/RepositorySource;)V"))
    private RepositorySource[] kuruma$builtInPacks(RepositorySource[] sources) {
        RepositorySource[] extended = java.util.Arrays.copyOf(sources, sources.length + 1);
        extended[sources.length] = new ClientResourcePacks();
        return extended;
    }

    /** Shows the chosen start screens in place of vanilla's title and pause menus. */
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen kuruma$startScreen(Screen screen) {
        return RuntimeBridge.startScreen(screen);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void kuruma$tick(CallbackInfo callbackInfo) {
        RuntimeBridge.tick();
        QaScreens.tick();
    }

    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
    private void kuruma$playerGlow(Entity entity, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (entity instanceof Player && RuntimeBridge.hideVanillaOverlay(OverlayEffect.PLAYER_GLOW)
            || RuntimeBridge.hideVanillaOverlay(OverlayEffect.ENTITY_GLOW)) {
            callbackInfo.setReturnValue(false);
        }
    }
}
