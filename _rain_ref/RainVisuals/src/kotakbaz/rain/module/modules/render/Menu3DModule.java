package kotakbaz.rain.module.modules.render;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.textures.GpuTexture;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.ChromaRenderer;
import kotakbaz.rain.render.ChromaRendererFramebufferState;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.ui.menu.ClickGuiScreen;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3fc;
import org.lwjgl.opengl.GL11;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Menu3DModule extends ClientModule {
    private static boolean completingClose;
    private static final Logger logger;
    @Nullable private static Menu3DModulePlacement pendingPlacement;
    @Nullable private static NativeImageBackedTexture snapshotTexture;
    private static int snapshotHeight;
    @NotNull private static final SliderSetting distance;
    private static final int BUFFER_SIZE = 262144;
    @NotNull private static final SliderSetting holdTime;
    @NotNull private static final SliderSetting fadeTime;
    @Nullable private static Menu3DModuleGhost ghost;
    private static int snapshotWidth;
    @NotNull private static final Identifier SNAPSHOT_TEXTURE_ID;
    @NotNull public static final Menu3DModule INSTANCE;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void capturePendingFrame() {
        Menu3DModulePlacement menu3DModulePlacement = pendingPlacement;
        if (menu3DModulePlacement == null) {
            return;
        }
        Menu3DModulePlacement menu3DModulePlacement2 = menu3DModulePlacement;
        if (!this.isEnabled() || RainClient.INSTANCE.getCustomScreen() != ClickGuiScreen.INSTANCE) {
            pendingPlacement = null;
            return;
        }
        ChromaRendererFramebufferState chromaRendererFramebufferState =
                ChromaRenderer.captureFramebufferState();
        boolean bl = false;
        try {
            ChromaRenderer.bindMainFramebuffer();
            Framebuffer framebuffer = MinecraftAccess.getMc().getFramebuffer();
            Intrinsics.checkNotNullExpressionValue(framebuffer, "getMainRenderTarget(...)");
            bl = this.copyMenuPanel(framebuffer);
            ChromaRenderer.restoreFramebufferState(chromaRendererFramebufferState);
            pendingPlacement = null;
            if (bl) {
                ghost =
                        new Menu3DModuleGhost(
                                menu3DModulePlacement2,
                                System.nanoTime(),
                                this.secondsToNanos(((Number) holdTime.getValue()).floatValue()),
                                this.secondsToNanos(((Number) fadeTime.getValue()).floatValue()));
            }
            completingClose = true;
        } catch (Exception exception) {
            logger.error("Unable to capture 3D menu snapshot", exception);
            return;
        }
        try {
            ClickGuiScreen.INSTANCE.close();
            if (!bl) return;
            if (RainClient.INSTANCE.getCustomScreen() != ClickGuiScreen.INSTANCE) return;
            RainClient.INSTANCE.setCustomScreen(null);
            return;
        } finally {
            ChromaRenderer.restoreFramebufferState(chromaRendererFramebufferState);
            pendingPlacement = null;
            completingClose = true;
            try {
                ClickGuiScreen.INSTANCE.close();
            } finally {
                completingClose = false;
            }
        }
    }

    private final Menu3DModulePlacement createPlacement() {
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            return null;
        }
        ClientWorld clientWorld2 = clientWorld;
        GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNullExpressionValue(gameRenderer, "gameRenderer");
        Camera camera = EntityUtils.getCamera(gameRenderer);
        if (!camera.isReady()) {
            return null;
        }
        double d = ((Number) distance.getValue()).floatValue();
        Vector3fc vector3fc = camera.getHorizontalPlane();
        Intrinsics.checkNotNullExpressionValue(vector3fc, "forwardVector(...)");
        Vector3fc vector3fc2 = vector3fc;
        Vec3d vec3d =
                EntityUtils.getPos(camera)
                        .add(
                                (double) vector3fc2.x() * d,
                                (double) vector3fc2.y() * d,
                                (double) vector3fc2.z() * d);
        Intrinsics.checkNotNullExpressionValue(vec3d, "add(...)");
        Vec3d vec3d2 = vec3d;
        float f =
                RangesKt.coerceIn(
                        MinecraftAccess.getMc().gameRenderer.getFov(camera, 1.0f, true),
                        20.0f,
                        150.0f);
        float f2 =
                RangesKt.coerceAtLeast(
                        (float) MinecraftAccess.getMc().getWindow().getScaledHeight(), 1.0f);
        double d2 = 2.0 * d * Math.tan(Math.toRadians((double) f * 0.5));
        float f3 = ClickGuiScreen.INSTANCE.renderedScale();
        float f4 = (float) (d2 * (double) (ClickGuiScreen.INSTANCE.getHeight() * f3 / f2));
        float f5 = f4 * (ClickGuiScreen.INSTANCE.getWidth() / ClickGuiScreen.INSTANCE.getHeight());
        return new Menu3DModulePlacement(
                clientWorld2, vec3d2, new Quaternionf(camera.getRotation()), f5, f4);
    }

    static {
        INSTANCE = new Menu3DModule();
        holdTime = INSTANCE.slider("Время показа", 2.5f, 0.5f, 5.0f, 0.1f, "holdTime");
        fadeTime = INSTANCE.slider("Время затухания", 1.0f, 0.25f, 3.0f, 0.05f, "fadeTime");
        distance = INSTANCE.slider("Дистанция", 2.0f, 1.0f, 4.0f, 0.1f, "distance");
        logger = LoggerFactory.getLogger("Rain 3D Menu");
        Identifier identifier = Identifier.of("rain", "menu_3d_snapshot");
        Intrinsics.checkNotNullExpressionValue(identifier, "fromNamespaceAndPath(...)");
        SNAPSHOT_TEXTURE_ID = identifier;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void renderGhost(
            Render3DEvent render3DEvent, Menu3DModulePlacement menu3DModulePlacement, float f) {
        GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNullExpressionValue(gameRenderer, "gameRenderer");
        Vec3d vec3d = EntityUtils.getPos(EntityUtils.getCamera(gameRenderer));
        float f2 = menu3DModulePlacement.getWidth() * 0.5f;
        float f3 = menu3DModulePlacement.getHeight() * 0.5f;
        int n = RangesKt.coerceIn(MathKt.roundToInt(f * 255.0f), 0, 255);
        RenderLayer renderLayer = RainRenderLayers.getMenu3D(SNAPSHOT_TEXTURE_ID);
        AutoCloseable autoCloseable = new BufferAllocator(262144);
        Throwable throwable = null;
        try {
            Object object = (BufferAllocator) autoCloseable;
            boolean bl = false;
            VertexConsumerProvider.Immediate immediate =
                    VertexConsumerProvider.immediate((BufferAllocator) object);
            Intrinsics.checkNotNullExpressionValue(immediate, "immediate(...)");
            VertexConsumerProvider.Immediate immediate2 = immediate;
            VertexConsumer vertexConsumer = immediate2.getBuffer(renderLayer);
            Intrinsics.checkNotNullExpressionValue(vertexConsumer, "getBuffer(...)");
            VertexConsumer vertexConsumer2 = vertexConsumer;
            render3DEvent.getMatrices().push();
            render3DEvent
                    .getMatrices()
                    .translate(
                            menu3DModulePlacement.getCenter().x - vec3d.x,
                            menu3DModulePlacement.getCenter().y - vec3d.y,
                            menu3DModulePlacement.getCenter().z - vec3d.z);
            render3DEvent.getMatrices().multiply(menu3DModulePlacement.getRotation());
            MatrixStack.Entry entry = render3DEvent.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(entry, "last(...)");
            MatrixStack.Entry entry2 = entry;
            vertexConsumer2
                    .vertex(entry2, -f2, f3, 0.0f)
                    .color(255, 255, 255, n)
                    .texture(0.0f, 1.0f);
            vertexConsumer2
                    .vertex(entry2, f2, f3, 0.0f)
                    .color(255, 255, 255, n)
                    .texture(1.0f, 1.0f);
            vertexConsumer2
                    .vertex(entry2, f2, -f3, 0.0f)
                    .color(255, 255, 255, n)
                    .texture(1.0f, 0.0f);
            vertexConsumer2
                    .vertex(entry2, -f2, -f3, 0.0f)
                    .color(255, 255, 255, n)
                    .texture(0.0f, 0.0f);
            render3DEvent.getMatrices().pop();
            VertexConsumerProvider.Immediate immediate3 = immediate2;
            Intrinsics.checkNotNull(renderLayer);
            RenderLayer renderLayer2 = renderLayer;
            boolean bl2 = false;
            immediate3.draw(renderLayer2);
            object = Unit.INSTANCE;
        } catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        } finally {
            AutoCloseableKt.closeFinally(autoCloseable, throwable);
        }
    }

    private final long secondsToNanos(float f) {
        return RangesKt.coerceAtLeast(
                (long) (RangesKt.coerceAtLeast(f, 0.0f) * (float) 1000000000L), 1L);
    }

    private Menu3DModule() {
        super(
                "3DMenu",
                ModuleCategories.getRENDER(),
                "Оставляет закрытое меню в мире и плавно скрывает его",
                "Menu3DModule");
    }

    @Override
    public void onDisable() {
        pendingPlacement = null;
        ghost = null;
        this.releaseResources();
    }

    private final void releaseResources() {
        NativeImageBackedTexture nativeImageBackedTexture = snapshotTexture;
        if (nativeImageBackedTexture != null) {
            NativeImageBackedTexture nativeImageBackedTexture2 = nativeImageBackedTexture;
            boolean bl = false;
            MinecraftAccess.getMc().getTextureManager().destroyTexture(SNAPSHOT_TEXTURE_ID);
        }
        snapshotTexture = null;
        snapshotWidth = 0;
        snapshotHeight = 0;
    }

    private final NativeImageBackedTexture prepareSnapshotTexture(int n, int n2) {
        NativeImageBackedTexture nativeImageBackedTexture;
        NativeImageBackedTexture nativeImageBackedTexture2 = snapshotTexture;
        if (nativeImageBackedTexture2 != null && snapshotWidth == n && snapshotHeight == n2) {
            return nativeImageBackedTexture2;
        }
        if (nativeImageBackedTexture2 != null) {
            MinecraftAccess.getMc().getTextureManager().destroyTexture(SNAPSHOT_TEXTURE_ID);
        }
        NativeImageBackedTexture nativeImageBackedTexture3 =
                nativeImageBackedTexture =
                        new NativeImageBackedTexture("rain_menu_3d_snapshot", n, n2, false);
        boolean bl = false;
        MinecraftAccess.getMc()
                .getTextureManager()
                .registerTexture(SNAPSHOT_TEXTURE_ID, nativeImageBackedTexture3);
        snapshotTexture = nativeImageBackedTexture3;
        snapshotWidth = n;
        snapshotHeight = n2;
        return nativeImageBackedTexture;
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkNotNullParameter(render3DEvent, "event");
        Menu3DModuleGhost menu3DModuleGhost = ghost;
        if (menu3DModuleGhost == null) {
            return;
        }
        Menu3DModuleGhost menu3DModuleGhost2 = menu3DModuleGhost;
        if (MinecraftAccess.getMc().world != menu3DModuleGhost2.getPlacement().getLevel()
                || snapshotTexture == null) {
            ghost = null;
            return;
        }
        float f = menu3DModuleGhost2.alpha(System.nanoTime());
        if (f <= 0.0f) {
            ghost = null;
            return;
        }
        this.renderGhost(render3DEvent, menu3DModuleGhost2.getPlacement(), f);
    }

    public final void onMenuOpened() {
        pendingPlacement = null;
        ghost = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean copyMenuPanel(Framebuffer framebuffer) {
        float f = MinecraftAccess.getMc().getWindow().getScaleFactor();
        float f2 = ClickGuiScreen.INSTANCE.renderedScale();
        float f3 = ClickGuiScreen.INSTANCE.getWidth() * f2;
        float f4 = ClickGuiScreen.INSTANCE.getHeight() * f2;
        float f5 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f - f3 * 0.5f;
        float f6 = (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f - f4 * 0.5f;
        int n = MathKt.roundToInt(f5 * f);
        int n2 = MathKt.roundToInt(f6 * f);
        int n3 = RangesKt.coerceAtLeast(MathKt.roundToInt(f3 * f), 1);
        int n4 = RangesKt.coerceAtLeast(MathKt.roundToInt(f4 * f), 1);
        int n5 = framebuffer.textureHeight - n2 - n4;
        if (n < 0
                || n5 < 0
                || n + n3 > framebuffer.textureWidth
                || n5 + n4 > framebuffer.textureHeight) {
            return false;
        }
        NativeImageBackedTexture nativeImageBackedTexture = this.prepareSnapshotTexture(n3, n4);
        GpuTexture gpuTexture = nativeImageBackedTexture.getGlTexture();
        GlTexture glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
        if (glTexture == null) {
            return false;
        }
        GlTexture glTexture2 = glTexture;
        int n6 = GL11.glGetInteger(32873);
        int n7 = GL11.glGetInteger(3074);
        try {
            GL11.glReadBuffer(36064);
            GlStateManager._bindTexture(glTexture2.getGlId());
            GL11.glTexParameteri(3553, 36421, 1);
            GL11.glCopyTexSubImage2D(3553, 0, 0, 0, n, n5, n3, n4);
        } finally {
            GlStateManager._bindTexture(n6);
            GL11.glReadBuffer(n7);
        }
        return true;
    }

    public final boolean requestCloseSnapshot() {
        if (!this.isEnabled()
                || completingClose
                || MinecraftAccess.getMc().world == null
                || MinecraftAccess.getMc().player == null) {
            return false;
        }
        if (pendingPlacement != null) {
            return true;
        }
        Menu3DModulePlacement menu3DModulePlacement = this.createPlacement();
        if (menu3DModulePlacement == null) {
            return false;
        }
        pendingPlacement = menu3DModulePlacement;
        return true;
    }
}
