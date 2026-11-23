package ru.method.linkenvisuals.screen.windowgui;

import com.mojang.blaze3d.systems.RenderSystem;
import lombok.experimental.UtilityClass;
import ru.method.linkenvisuals.utils.Wrapper;

import static org.lwjgl.opengl.GL11.*;

/**
 * Stencil clip for module cards — ported from Drainwalk StencilService.
 * Uses the main framebuffer stencil buffer without modifying FBO attachments.
 */
@UtilityClass
public class WindowGuiStencil implements Wrapper {
    public void initStencilToWrite() {
        if (mc == null || mc.getFramebuffer() == null) return;
        mc.getFramebuffer().beginWrite(false);
        glClear(GL_STENCIL_BUFFER_BIT);
        glEnable(GL_STENCIL_TEST);
        glStencilFunc(GL_ALWAYS, 1, 0xFF);
        glStencilOp(GL_REPLACE, GL_REPLACE, GL_REPLACE);
        RenderSystem.colorMask(false, false, false, false);
    }

    public void readStencilBuffer(int ref) {
        RenderSystem.colorMask(true, true, true, true);
        glStencilFunc(GL_EQUAL, ref, 0xFF);
        glStencilOp(GL_KEEP, GL_KEEP, GL_KEEP);
    }

    public void uninitStencilBuffer() {
        glDisable(GL_STENCIL_TEST);
    }
}
