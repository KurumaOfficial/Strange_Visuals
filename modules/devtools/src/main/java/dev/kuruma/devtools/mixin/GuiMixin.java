package dev.kuruma.devtools.mixin;

import dev.kuruma.devtools.debug.DebugTabList;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Forces the vanilla tab list visible while the debug API asks for a TabList golden.
 */
@Mixin(Gui.class)
public abstract class GuiMixin {
    @Inject(method = "renderTabList", at = @At("HEAD"))
    private void kuruma$forceTabList(
        GuiGraphics graphics,
        DeltaTracker deltaTracker,
        CallbackInfo callbackInfo
    ) {
        if (DebugTabList.forced()) {
            Minecraft.getInstance().options.keyPlayerList.setDown(true);
        }
    }
}
