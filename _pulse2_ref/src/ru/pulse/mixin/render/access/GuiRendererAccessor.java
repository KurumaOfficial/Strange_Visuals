package ru.pulse.mixin.render.access;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.CubeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({GuiRenderer.class})
public interface GuiRendererAccessor {
   @Accessor("cubeMap")
   CubeMap pulse$cubeMap();
}
