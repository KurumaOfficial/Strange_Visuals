package ru.method.linkenvisuals.screen.linkgui;

import com.mojang.blaze3d.systems.RenderSystem;
import lombok.Getter;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.ShaderProgramKeys;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import ru.method.linkenvisuals.utils.Wrapper;
import ru.method.linkenvisuals.utils.animations.Easing;

/**
 * «GUI остаётся в мире» при закрытии: на последнем кадре рендерим Link GUI в отдельный фреймбуфер (FBO),
 * захватываем позицию/поворот камеры — и рисуем эту текстуру billboard-квадом в мире из onRenderWorld,
 * со схлопывающей анимацией. Порт идеи из реф-клиента (Forge), адаптированный под DrawContext-рендер.
 */
public final class LinkGuiWorldClose implements Wrapper {
    @Getter
    private static final LinkGuiWorldClose instance = new LinkGuiWorldClose();

    private static final long DURATION_MS = 520L;
    // Мировой размер билборда (блоков по ширине) — масштаб подбирается от ширины захвата.
    private static final float WORLD_WIDTH = 2.6f;

    private SimpleFramebuffer fbo;
    private int fboW, fboH;

    private boolean active;
    private long startMs;
    private Vec3d anchor;
    private float yaw, pitch;

    private LinkGuiWorldClose() {}

    public boolean isActive() {
        return active;
    }

    /** Прервать (например, GUI переоткрыли). */
    public void cancel() {
        active = false;
    }

    /**
     * Вызывается из render() закрывающегося экрана (GUI-орто проекция активна): рендерит канвас в FBO
     * и захватывает камеру. После этого экран можно закрывать.
     */
    public void capture(DrawContext context, LinkGuiScreen screen) {
        if (mc == null || mc.getWindow() == null) return;
        int w = mc.getWindow().getFramebufferWidth();
        int h = mc.getWindow().getFramebufferHeight();
        if (w <= 0 || h <= 0) return;

        if (fbo == null || fboW != w || fboH != h) {
            if (fbo != null) fbo.delete();
            fbo = new SimpleFramebuffer(w, h, false);
            fboW = w;
            fboH = h;
        }

        Framebuffer main = mc.getFramebuffer();
        fbo.setClearColor(0f, 0f, 0f, 0f);
        fbo.clear();
        fbo.beginWrite(true);
        try {
            // Рендер канваса как при полностью открытом GUI, но БЕЗ фонового затемнения — только окна.
            screen.renderWorldCaptureCanvas(context);
            context.draw();
        } finally {
            main.beginWrite(true);
        }

        // Точка в мире: позиция камеры + взгляд (как в реф-клиенте), и её поворот для billboard.
        var camera = mc.gameRenderer.getCamera();
        Vec3d camPos = camera.getPos();
        double offset = 4.0 * (mc.getWindow().getFramebufferHeight() / 1080.0);
        Vec3d look = Vec3d.fromPolar(camera.getPitch(), camera.getYaw()).multiply(offset);
        anchor = camPos.add(look);
        yaw = camera.getYaw();
        pitch = camera.getPitch();
        startMs = System.currentTimeMillis();
        active = true;
    }

    /** Рисует billboard захваченной текстуры в мире (вызывается из onRenderWorld, перспектива активна). */
    public void renderWorld(MatrixStack matrices) {
        if (!active || fbo == null || mc == null) return;
        if (mc.world == null) { active = false; return; }

        long now = System.currentTimeMillis();
        float t = Math.min(1f, (now - startMs) / (float) DURATION_MS);
        if (t >= 1f) {
            active = false;
            return;
        }
        // Схлопывание: масштаб 1→0.85 и затухание (как BACK_OUT в обратную сторону — здесь просто ease).
        float anim = 1f - (float) Easing.EASE_OUT_CUBIC.apply(t);
        float scaleAnim = 0.6f + 0.4f * anim;
        int alpha = Math.max(0, Math.min(255, Math.round(255f * anim)));
        if (alpha <= 2) return;

        Vec3d cam = mc.gameRenderer.getCamera().getPos();

        matrices.push();
        matrices.translate(anchor.x - cam.x, anchor.y - cam.y, anchor.z - cam.z);
        // Billboard по сохранённому повороту камеры (GUI «висит» там, куда смотрел игрок).
        // Знаки/180° как в реф-клиенте — лицевой стороной к точке съёмки.
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw + 180f));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));

        float worldW = WORLD_WIDTH * scaleAnim;
        float worldH = worldW * (fboH / (float) fboW);
        float hw = worldW / 2f;
        float hh = worldH / 2f;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        RenderSystem.enableBlend();
        RenderSystem.blendFunc(com.mojang.blaze3d.platform.GlStateManager.SrcFactor.SRC_ALPHA,
                com.mojang.blaze3d.platform.GlStateManager.DstFactor.ONE_MINUS_SRC_ALPHA);
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
        RenderSystem.setShaderTexture(0, fbo.getColorAttachment());

        // FBO снизу-вверх → V переворачиваем (top=1, bottom=0), чтобы GUI был не вверх ногами.
        BufferBuilder buffer = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, -hw, -hh, 0f).texture(0f, 1f).color(255, 255, 255, alpha);
        buffer.vertex(matrix, hw, -hh, 0f).texture(1f, 1f).color(255, 255, 255, alpha);
        buffer.vertex(matrix, hw, hh, 0f).texture(1f, 0f).color(255, 255, 255, alpha);
        buffer.vertex(matrix, -hw, hh, 0f).texture(0f, 0f).color(255, 255, 255, alpha);
        BufferRenderer.drawWithGlobalProgram(buffer.end());

        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();

        matrices.pop();
    }
}
