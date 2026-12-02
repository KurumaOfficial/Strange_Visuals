package dev.kuruma.hooks.mixin;

import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Reads the widgets a screen draws, for the status screens a start screen style paints around them, and
 * draws the screen's blur, for the backdrops it paints under it.
 */
@Mixin(Screen.class)
public interface ScreenAccessor {

    @Accessor("renderables")
    List<Renderable> kuruma$renderables();

    @Invoker("renderBlurredBackground")
    void kuruma$renderBlurredBackground(GuiGraphics graphics);
}
