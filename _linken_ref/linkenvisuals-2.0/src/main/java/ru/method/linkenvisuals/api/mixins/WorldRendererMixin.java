package ru.method.linkenvisuals.api.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.events.impl.EventRender3D;
import ru.method.linkenvisuals.utils.world.WorldUtils;
import ru.method.linkenvisuals.utils.render.ClickGuiRenderContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {

    @Inject(method = "render", at = @At("HEAD"))
    public void render(ObjectAllocator allocator, RenderTickCounter tickCounter, boolean renderBlockOutline, Camera camera, GameRenderer gameRenderer, Matrix4f positionMatrix, Matrix4f projectionMatrix, CallbackInfo ci) {
        // Defensive: collapse leaked model-view stack depth while keeping current matrix value.
        // If something forgets to popMatrix(), vanilla will crash here with "max stack size of 16 reached".
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        Matrix4f current = new Matrix4f(modelViewStack);
        while (true) {
            try {
                modelViewStack.popMatrix();
            } catch (Exception ignored) {
                break;
            }
        }
        modelViewStack.set(current);

        if (ClickGuiRenderContext.isClickGuiOpen()) {
            return;
        }

        EventRender3D.World event = new EventRender3D.World(camera, positionMatrix, tickCounter);
        LinkenVisuals.getInstance().getEventHandler().post(event);
        WorldUtils.lastWorld.get().set(positionMatrix);
        WorldUtils.lastProj.get().set(RenderSystem.getProjectionMatrix());
        WorldUtils.lastModelView.get().set(RenderSystem.getModelViewMatrix());
    }

}
