package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL11;

/**
 * Restores depth-test GL state after 2D HUD draws that need depth ordering.
 */
public final class DepthRenderScope implements AutoCloseable {

    private final boolean depthTestEnabled;
    private final int previousDepthFunc;

    private DepthRenderScope() {
        depthTestEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        previousDepthFunc = depthTestEnabled ? GL11.glGetInteger(GL11.GL_DEPTH_FUNC) : GL11.GL_LEQUAL;
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
    }

    public static DepthRenderScope lequal() {
        return new DepthRenderScope();
    }

    @Override
    public void close() {
        if (depthTestEnabled) {
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(previousDepthFunc);
        } else {
            RenderSystem.disableDepthTest();
        }
    }
}
