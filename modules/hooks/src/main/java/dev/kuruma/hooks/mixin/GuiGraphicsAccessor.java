package dev.kuruma.hooks.mixin;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the GUI render state so {@code GuiRenderBridgeImpl} can submit custom elements.
 *
 * <p>This is the only widened GUI-render field: the bridge needs the state list of the current
 * frame, nothing else. The mixin contains no logic and never caches the state.</p>
 */
@Mixin(GuiGraphics.class)
public interface GuiGraphicsAccessor {
    @Accessor("guiRenderState")
    GuiRenderState kuruma$getGuiRenderState();
}
