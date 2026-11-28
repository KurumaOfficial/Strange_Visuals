package ru.pulse.mixin.render.access;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({GameRenderer.class})
public interface GameRendererFrameAccessor {
   @Accessor("guiRenderer")
   GuiRenderer pulse$guiRenderer();
}
