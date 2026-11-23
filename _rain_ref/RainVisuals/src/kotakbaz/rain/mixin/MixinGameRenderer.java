package kotakbaz.rain.mixin;

import kotakbaz.rain.avatar.AvatarPreviewRenderer;
import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.emote.EmoteController;
import kotakbaz.rain.input.KeybindDispatcher;
import kotakbaz.rain.render.ClientRenderDispatcher;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.RenderPipelineRegistry;
import kotakbaz.rain.render.ui.GuiRenderQueue;
import kotakbaz.rain.ui.inventory.InventoryManagerScreen;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
    @Final @Shadow private GuiRenderState guiState;
    @Unique private boolean rain$renderedInventoryManagerGui;

    @Inject(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/MinecraftClient;getOverlay()Lnet/minecraft/client/gui/screen/Overlay;",
                            ordinal = 0))
    public void renderHudAndBelow(
            RenderTickCounter rendertickcounter, boolean flag, CallbackInfo callbackinfo) {
        float f = rendertickcounter.getTickProgress(false);
        ClientRenderDispatcher.INSTANCE.hookRender(
                f,
                new ClientRenderPipeline[] {
                    ClientRenderPipeline.LOW,
                    ClientRenderPipeline.MEDIUM,
                    ClientRenderPipeline.HIGH,
                    ClientRenderPipeline.HUD_WAYPOINT,
                    ClientRenderPipeline.HUD_RECT,
                    ClientRenderPipeline.HUD_SPECIAL,
                    ClientRenderPipeline.HUD_TEXT
                });
        this.guiState.createNewRootLayer();
    }

    @Inject(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
                            shift = Shift.BEFORE))
    private void rain$renderInventoryManagerGui(
            RenderTickCounter rendertickcounter, boolean flag, CallbackInfo callbackinfo) {
        this.rain$renderedInventoryManagerGui =
                RainClient.INSTANCE.getCustomScreen() == InventoryManagerScreen.INSTANCE;
        if (this.rain$renderedInventoryManagerGui) {
            this.guiState.clear();
            ((GuiRenderStateAccessor) (Object) this.guiState).rain$setLastElementBounds(null);
            ClientRenderDispatcher.INSTANCE.hookRender(
                    rendertickcounter.getTickProgress(false),
                    new ClientRenderPipeline[] {
                        ClientRenderPipeline.GUI_RECT,
                        ClientRenderPipeline.GUI_SPECIAL,
                        ClientRenderPipeline.GUI_TEXT,
                        ClientRenderPipeline.WINDOW_RECT,
                        ClientRenderPipeline.WINDOW_SPECIAL,
                        ClientRenderPipeline.WINDOW_TEXT
                    });
            if (RainClient.INSTANCE.getCustomScreen() == InventoryManagerScreen.INSTANCE) {
                int i = KeybindDispatcher.INSTANCE.mouseX();
                int j = KeybindDispatcher.INSTANCE.mouseY();
                DrawContext drawcontext =
                        new DrawContext(MinecraftClient.getInstance(), this.guiState, i, j);
                InventoryManagerScreen.INSTANCE.renderSavedInventoryItems(drawcontext, i, j);
            }
        }
    }

    @Unique
    private boolean rain$shouldRenderGuiPass() {
        MinecraftClient minecraftclient = MinecraftClient.getInstance();
        return RainClient.INSTANCE.getCustomScreen() != null
                || minecraftclient.currentScreen != null
                || minecraftclient.getOverlay() != null
                || AvatarPreviewRenderer.hasPendingWork()
                || GuiRenderQueue.hasPending()
                || RenderPipelineRegistry.hasQueuedGuiOrWindow();
    }

    @Inject(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
                            shift = Shift.AFTER))
    public void renderGuiOnly(
            RenderTickCounter rendertickcounter, boolean flag, CallbackInfo callbackinfo) {
        if (!this.rain$renderedInventoryManagerGui && this.rain$shouldRenderGuiPass()) {
            ClientRenderDispatcher.INSTANCE.hookRender(
                    rendertickcounter.getTickProgress(false),
                    new ClientRenderPipeline[] {
                        ClientRenderPipeline.GUI_RECT,
                        ClientRenderPipeline.GUI_SPECIAL,
                        ClientRenderPipeline.GUI_TEXT,
                        ClientRenderPipeline.WINDOW_RECT,
                        ClientRenderPipeline.WINDOW_SPECIAL,
                        ClientRenderPipeline.WINDOW_TEXT
                    });
        }

        if (EmoteController.hasPendingWork()) {
            EmoteController.renderQueued();
        }

        this.rain$renderedInventoryManagerGui = false;
    }
}
