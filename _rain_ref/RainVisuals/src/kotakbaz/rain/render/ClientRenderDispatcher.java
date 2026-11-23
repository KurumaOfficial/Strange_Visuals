package kotakbaz.rain.render;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.avatar.AvatarPreviewRenderer;
import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.config.DraggableConfigStore;
import kotakbaz.rain.event.ClientListener;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.input.KeybindDispatcher;
import kotakbaz.rain.module.modules.render.ColorSaturationModule;
import kotakbaz.rain.module.modules.render.Menu3DModule;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.matrix.RenderMatrices;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.pipeline.FrameGate;
import kotakbaz.rain.render.pipeline.RenderPipelineRegistry;
import kotakbaz.rain.render.pipeline.Renderable;
import kotakbaz.rain.render.shader.GlShaderLibrary;
import kotakbaz.rain.render.shader.ProgramSnippet;
import kotakbaz.rain.render.shader.ShaderCompiler;
import kotakbaz.rain.render.shader.ShaderSources;
import kotakbaz.rain.render.state.BlendEquation;
import kotakbaz.rain.render.state.BlendFactor;
import kotakbaz.rain.render.texture.TextureFiltering;
import kotakbaz.rain.render.texture.TextureLoader;
import kotakbaz.rain.render.ui.GuiRenderQueue;
import kotakbaz.rain.ui.api.CustomScreen;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.hud.HudAlignment;
import kotakbaz.rain.ui.mainmenu.MainMenuBackgrounds;
import kotakbaz.rain.ui.mainmenu.RainMainMenuScreen;
import kotakbaz.rain.ui.menu.ClickGuiScreen;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.waypoint.WaypointManager;

import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;

import net.minecraft.client.gl.GlGpuBuffer;
import net.minecraft.client.gui.screen.ChatScreen;

import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Collection;

public final class ClientRenderDispatcher extends ClientListener {
    @NotNull private static final ChromaRendererFramebufferState framebufferState;
    @NotNull private static final OverlayRenderEvent overlayRenderEvent;
    private static boolean loaded;
    @NotNull public static final ClientRenderDispatcher INSTANCE;
    @NotNull private static final FrameGate frameGate;

    public final void ensureLoaded() {
        if (loaded) {
            return;
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(4);
        spreadBuilder.add(Renderers.INSTANCE.getADVANCED_RECT());
        spreadBuilder.add(Renderers.INSTANCE.getKAWASE());
        spreadBuilder.add(Renderers.INSTANCE.getBLURRED_POLYGON());
        Collection collection = FontRegistry.INSTANCE.getAll();
        boolean bl = false;
        Collection collection2 = collection;
        spreadBuilder.addSpread(collection2.toArray(new MsdfFont[0]));
        RenderPipelineRegistry.INSTANCE.loadShaders(
                (Renderable[]) spreadBuilder.toArray(new Renderable[spreadBuilder.size()]));
        RenderPipelineRegistry.INSTANCE.loadRender();
        TextureLoader.INSTANCE.load();
        loaded = true;
    }

    public final void setLoaded(boolean bl) {
        loaded = bl;
    }

    private static final int init$lambda$1() {
        return MinecraftAccess.getMc().getWindow().getScaleFactor();
    }

    public final void hookRender(float f, ClientRenderPipeline... clientRenderPipelineArray) {
        Intrinsics.checkNotNullParameter(clientRenderPipelineArray, "pipelines");
        boolean bl = ArraysKt.contains(clientRenderPipelineArray, ClientRenderPipeline.HUD_RECT);
        boolean bl2 = ArraysKt.contains(clientRenderPipelineArray, ClientRenderPipeline.GUI_RECT);
        this.hookRenderInternal(f, clientRenderPipelineArray, bl, bl2);
    }

    @Override
    public void init() {
        ChromaRenderer.init(
                ClientRenderDispatcher::init$lambda$0, ClientRenderDispatcher::init$lambda$1);
        this.registerShaderLibs();
        TextureLoader.register$default(
                TextureLoader.INSTANCE, "interface_hue", "textures/gui/hue.png", null, 4, null);
        TextureLoader.INSTANCE.register(
                "interface_avatar", "textures/gui/avatar.png", TextureFiltering.MIPMAPPED);
        Iterable iterable = MainMenuBackgrounds.getMAIN_MENU_BACKGROUND_TEXTURE_KEYS();
        boolean bl = false;
        int n = 0;
        for (Object t : iterable) {
            int n2;
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string = (String) t;
            int n3 = n2;
            boolean bl2 = false;
            String string2 = StringsKt.padStart(String.valueOf(n3 + 1), 2, '0');
            TextureLoader.register$default(
                    TextureLoader.INSTANCE,
                    string,
                    "textures/gui/mainmenu/background_" + string2 + ".png",
                    null,
                    4,
                    null);
        }
    }

    private ClientRenderDispatcher() {
        super();
    }

    private final GlShaderLibrary registerShaderLib(String string) {
        GlShaderLibrary glShaderLibrary =
                ShaderSources.IN_JAR
                        .createShaderLibraryBuilder(new ProgramSnippet[0])
                        .name(string)
                        .library(Renderable.Companion.getSHADER_INCLUDE_PATH() + string + ".glsl")
                        .build();
        Intrinsics.checkNotNullExpressionValue(glShaderLibrary, "build(...)");
        return glShaderLibrary;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void hookRenderInternal(
            float f, ClientRenderPipeline[] clientRenderPipelineArray, boolean bl, boolean bl2) {
        ChromaRendererFramebufferState chromaRendererFramebufferState;
        Object object;
        this.ensureLoaded();
        if (MinecraftAccess.getMc().player == null || MinecraftAccess.getMc().world == null) {
            if (bl2 && MinecraftAccess.getMc().currentScreen instanceof RainMainMenuScreen) {
                this.flushMainMenuPipelines(clientRenderPipelineArray);
            } else {
                this.flushFramePipelines(
                        Arrays.copyOf(clientRenderPipelineArray, clientRenderPipelineArray.length));
            }
            return;
        }
        if (bl) {
            ColorSaturationModule.INSTANCE.renderWorldIfNeeded();
        }
        int n = KeybindDispatcher.INSTANCE.mouseX();
        int n2 = KeybindDispatcher.INSTANCE.mouseY();
        RenderSystem.backupProjectionMatrix();
        ChromaRendererFramebufferState chromaRendererFramebufferState2 = null;
        try {
            RenderMatrices.INSTANCE.unscaledProjection();
            RenderMatrices.INSTANCE.reset();
            GlStateManager._disableDepthTest();
            if (ArraysKt.contains(clientRenderPipelineArray, ClientRenderPipeline.LOW)
                    && (Renderers.INSTANCE.getKAWASE().needsUpdate()
                            || frameGate.shouldExecute(30))) {
                Renderers.INSTANCE.getKAWASE().applyBlur();
            }
            chromaRendererFramebufferState2 = this.beginFramePipelines();
            if (bl) {
                WaypointManager.INSTANCE.renderHud(f);
            }
            if (bl && MinecraftAccess.getMc().currentScreen instanceof ChatScreen) {
                Collection<DraggableElement> collection =
                        DraggableConfigStore.INSTANCE.getDraggables().values();
                Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
                Iterable iterable = collection;
                boolean bl3 = false;
                for (Object e : iterable) {
                    DraggableElement draggableElement = (DraggableElement) e;
                    boolean bl4 = false;
                    if (!draggableElement.getModule().isEnabled()) continue;
                    draggableElement.onDraw();
                }
            }
            if (bl) {
                EventBus.INSTANCE.post(overlayRenderEvent);
                HudAlignment.INSTANCE.render();
            }
            if (bl2) {
                CustomScreen customScreen = RainClient.INSTANCE.getCustomScreen();
                if (customScreen != null) {
                    object = customScreen;
                    boolean bl5 = false;
                    ((CustomScreen) object).render(n, n2, f);
                    if (((CustomScreen) object).shouldRemove()) {
                        RainClient.INSTANCE.setCustomScreen(null);
                    }
                }
            }
            GuiRenderQueue.INSTANCE.renderQueuedFrom(clientRenderPipelineArray);
            RenderPipelineRegistry.INSTANCE.flushPipelineArray(clientRenderPipelineArray);
            if (bl2
                    && (ClickGuiScreen.INSTANCE.canRenderModelPreviews()
                            || AvatarPreviewRenderer.hasPendingWork())) {
                AvatarPreviewRenderer.renderQueued();
            } else {
                AvatarPreviewRenderer.clear();
            }
            if (bl2) {
                Menu3DModule.INSTANCE.capturePendingFrame();
            }
            chromaRendererFramebufferState = chromaRendererFramebufferState2;
        } catch (Throwable throwable) {
            ChromaRendererFramebufferState chromaRendererFramebufferState3 =
                    chromaRendererFramebufferState2;
            if (chromaRendererFramebufferState3 != null) {
                ChromaRendererFramebufferState chromaRendererFramebufferState4 =
                        chromaRendererFramebufferState3;
                boolean bl6 = false;
                this.endFramePipelines(chromaRendererFramebufferState4);
            }
            RenderSystem.restoreProjectionMatrix();
            throw throwable;
        }
        if (chromaRendererFramebufferState != null) {
            object = chromaRendererFramebufferState;
            boolean bl7 = false;
            this.endFramePipelines((ChromaRendererFramebufferState) object);
        }
        RenderSystem.restoreProjectionMatrix();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void flushFramePipelines(ClientRenderPipeline... clientRenderPipelineArray) {
        RenderSystem.backupProjectionMatrix();
        ChromaRendererFramebufferState chromaRendererFramebufferState = null;
        try {
            RenderMatrices.INSTANCE.unscaledProjection();
            RenderMatrices.INSTANCE.reset();
            GlStateManager._disableDepthTest();
            chromaRendererFramebufferState = this.beginFramePipelines();
            GuiRenderQueue.INSTANCE.renderQueuedFrom(clientRenderPipelineArray);
            RenderPipelineRegistry.INSTANCE.flushPipelineArray(clientRenderPipelineArray);
        } finally {
            ChromaRendererFramebufferState chromaRendererFramebufferState2 =
                    chromaRendererFramebufferState;
            if (chromaRendererFramebufferState2 != null) {
                ChromaRendererFramebufferState chromaRendererFramebufferState3 =
                        chromaRendererFramebufferState2;
                boolean bl = false;
                this.endFramePipelines(chromaRendererFramebufferState3);
            }
            RenderSystem.restoreProjectionMatrix();
        }
    }

    private final ChromaRendererFramebufferState beginFramePipelines() {
        ChromaRenderer.captureFramebufferState(framebufferState);
        ChromaRenderer.bindMainFramebuffer();
        ChromaRenderer.applyBlend(
                BlendEquation.SRC_ALPHA,
                BlendFactor.ONE_MINUS_SRC_ALPHA,
                BlendEquation.ONE,
                BlendFactor.ZERO);
        return framebufferState;
    }

    static {
        INSTANCE = new ClientRenderDispatcher();
        frameGate = new FrameGate(null, 1, null);
        overlayRenderEvent = new OverlayRenderEvent();
        framebufferState = new ChromaRendererFramebufferState();
    }

    public final boolean getLoaded() {
        return loaded;
    }

    private static final int init$lambda$0(GlGpuBuffer glGpuBuffer) {
        return glGpuBuffer.id;
    }

    private final void registerShaderLibs() {
        GlShaderLibrary[] glShaderLibraryArray = new GlShaderLibrary[4];
        glShaderLibraryArray[0] = this.registerShaderLib("math_utils");
        glShaderLibraryArray[1] = this.registerShaderLib("shapes");
        glShaderLibraryArray[2] = this.registerShaderLib("matrices");
        glShaderLibraryArray[3] = this.registerShaderLib("scissor_check");
        ShaderCompiler.registerShaderLibraries(glShaderLibraryArray);
    }

    private final void endFramePipelines(
            ChromaRendererFramebufferState chromaRendererFramebufferState) {
        ChromaRenderer.restoreFramebufferState(chromaRendererFramebufferState);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void flushMainMenuPipelines(ClientRenderPipeline[] clientRenderPipelineArray) {
        RenderSystem.backupProjectionMatrix();
        ChromaRendererFramebufferState chromaRendererFramebufferState = null;
        try {
            RenderMatrices.INSTANCE.unscaledProjection();
            RenderMatrices.INSTANCE.reset();
            GlStateManager._disableDepthTest();
            chromaRendererFramebufferState = this.beginFramePipelines();
            ClientRenderPipeline[] clientRenderPipelineArray2 =
                    new ClientRenderPipeline[] {ClientRenderPipeline.GUI_RECT};
            RenderPipelineRegistry.INSTANCE.flushPipelines(clientRenderPipelineArray2);
            Renderers.INSTANCE.getKAWASE().applyBlur();
            ChromaRenderer.bindMainFramebuffer();
            ChromaRenderer.applyBlend(
                    BlendEquation.SRC_ALPHA,
                    BlendFactor.ONE_MINUS_SRC_ALPHA,
                    BlendEquation.ONE,
                    BlendFactor.ZERO);
            GuiRenderQueue.INSTANCE.renderQueuedFrom(clientRenderPipelineArray);
            RenderPipelineRegistry.INSTANCE.flushPipelineArray(clientRenderPipelineArray);
        } finally {
            ChromaRendererFramebufferState chromaRendererFramebufferState2 =
                    chromaRendererFramebufferState;
            if (chromaRendererFramebufferState2 != null) {
                ChromaRendererFramebufferState chromaRendererFramebufferState3 =
                        chromaRendererFramebufferState2;
                boolean bl = false;
                this.endFramePipelines(chromaRendererFramebufferState3);
            }
            RenderSystem.restoreProjectionMatrix();
        }
    }
}
