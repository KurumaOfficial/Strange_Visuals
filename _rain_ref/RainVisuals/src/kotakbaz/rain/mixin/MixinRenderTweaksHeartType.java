package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.RenderTweaksModule;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.client.gui.hud.InGameHud$HeartType")
public class MixinRenderTweaksHeartType {
    @Redirect(
            method = "fromPlayerState",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/entity/player/PlayerEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z",
                            ordinal = 1))
    private static boolean rain$ignoreWitherHeartType(
            PlayerEntity playerentity, RegistryEntry<StatusEffect> registryentry) {
        return RenderTweaksModule.INSTANCE.isEnabled()
                        && RenderTweaksModule.INSTANCE.getNoBlackHearts().getValue()
                        && registryentry == StatusEffects.WITHER
                ? false
                : playerentity.hasStatusEffect(registryentry);
    }
}
