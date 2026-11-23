package kotakbaz.rain.render.ui;

import net.minecraft.client.gl.Framebuffer;

public record GuiRenderTarget(
        Framebuffer target, int physicalWidth, int physicalHeight, int guiScale) {}
