package dev.kuruma.hooks.mixin;

import dev.kuruma.api.hud.BossBarSource;
import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.world.BossEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

/**
 * Exposes the live boss bars and suppresses the vanilla overlay when Kuruma replaces it.
 */
@Mixin(BossHealthOverlay.class)
public abstract class BossBarHudMixin implements BossBarSource {
    @Shadow
    @Final
    private Map<UUID, LerpingBossEvent> events;

    @Override
    public Collection<? extends BossEvent> bossBars() {
        return events.values();
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaBossBars(GuiGraphics graphics, CallbackInfo callbackInfo) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.BOSS_BARS)) {
            callbackInfo.cancel();
        }
    }
}
