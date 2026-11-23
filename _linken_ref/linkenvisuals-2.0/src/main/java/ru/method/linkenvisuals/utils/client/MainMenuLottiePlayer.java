package ru.method.linkenvisuals.utils.client;

import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.utils.render.Render2D;
import org.jetbrains.skija.Canvas;
import org.jetbrains.skija.Data;
import org.jetbrains.skija.Image;
import org.jetbrains.skija.Rect;
import org.jetbrains.skija.Surface;
import org.jetbrains.skija.skottie.Animation;

import java.awt.Color;
import java.io.InputStream;
import java.nio.ByteBuffer;

final class MainMenuLottiePlayer implements AutoCloseable {
    private static final Identifier LOTTIE_ID = LinkenVisuals.id("mainmenu/welcome.json");
    private static final Identifier TEXTURE_ID = LinkenVisuals.id("mainmenu/welcome_lottie");
    private static final float MAX_WIDTH_SCALE = 0.62f;
    private static final float CENTER_Y_RATIO = 0.5f;
    private static final float RENDER_SCALE = 2.0f;

    private Animation animation;
    private Surface surface;
    private NativeImageBackedTexture texture;
    private int surfaceWidth;
    private int surfaceHeight;
    private boolean failed;

    boolean ensureLoaded(MinecraftClient client) {
        if (animation != null || failed) return animation != null;
        if (client == null) {
            failed = true;
            return false;
        }
        try (InputStream stream = client.getResourceManager().open(LOTTIE_ID)) {
            byte[] bytes = stream.readAllBytes();
            Data data = Data.makeFromBytes(bytes);
            animation = Animation.makeFromData(data);
            data.close();
            if (animation == null) {
                failed = true;
                return false;
            }
            return true;
        } catch (Throwable t) {
            LinkenVisuals.LOGGER.warn("[MainMenuLottiePlayer] Skija unavailable, skipping Lottie animation: {}", t.getMessage());
            failed = true;
            return false;
        }
    }

    float getDurationSeconds() {
        return animation != null ? animation.getDuration() : 0f;
    }

    void render(DrawContext context, int screenWidth, int screenHeight, float progress) {
        if (animation == null || context == null) return;
        float baseWidth = Math.max(1f, animation.getWidth());
        float baseHeight = Math.max(1f, animation.getHeight());
        float targetWidth = Math.min(screenWidth * MAX_WIDTH_SCALE, baseWidth * 2.0f);
        float scale = targetWidth / baseWidth;
        float targetHeight = baseHeight * scale;
        float centerX = screenWidth * 0.5f;
        float centerY = screenHeight * CENTER_Y_RATIO;
        float x = centerX - targetWidth / 2f;
        float y = centerY - targetHeight / 2f;

        int renderWidth = Math.max(1, Math.round(targetWidth * RENDER_SCALE));
        int renderHeight = Math.max(1, Math.round(targetHeight * RENDER_SCALE));
        ensureSurface(renderWidth, renderHeight);
        if (surface == null || texture == null) return;

        progress = Math.max(0f, Math.min(1f, progress));
        Canvas canvas = surface.getCanvas();
        canvas.clear(0x00000000);
        animation.seek(progress);
        animation.render(canvas, new Rect(0f, 0f, renderWidth, renderHeight));

        Image snapshot = surface.makeImageSnapshot();
        updateTexture(snapshot);
        snapshot.close();

        Render2D.drawTexture(context.getMatrices(), x, y, targetWidth, targetHeight, 0f, texture, Color.WHITE);
    }

    @Override
    public void close() {
        if (texture != null) {
            texture.close();
            texture = null;
        }
        if (surface != null) {
            surface.close();
            surface = null;
        }
        if (animation != null) {
            animation.close();
            animation = null;
        }
    }

    private void ensureSurface(int width, int height) {
        if (width == surfaceWidth && height == surfaceHeight && surface != null && texture != null) return;
        closeSurfaceOnly();
        surfaceWidth = width;
        surfaceHeight = height;
        surface = Surface.makeRasterN32Premul(width, height);

        NativeImage image = new NativeImage(NativeImage.Format.RGBA, width, height, false);
        texture = new NativeImageBackedTexture(image);
        texture.setFilter(true, false);
        MinecraftClient client = MinecraftClient.getInstance();
        TextureManager manager = client != null ? client.getTextureManager() : null;
        if (manager != null) {
            manager.registerTexture(TEXTURE_ID, texture);
        }
    }

    /**
     * Кадр Skija → GL-текстура одним glTexSubImage2D с форматом GL_BGRA: свизлинг BGRA→RGBA делает
     * драйвер, попиксельный CPU-конверт не нужен. Копировать в NativeImage нельзя — у него нет
     * публичного доступа к памяти (pointer приватный), поэтому грузим в текстуру напрямую.
     */
    private void updateTexture(Image snapshot) {
        if (snapshot == null || texture == null) return;
        ByteBuffer pixels = snapshot.peekPixels();
        if (pixels == null) return;
        pixels.rewind();
        GlStateManager._bindTexture(texture.getGlId());
        GlStateManager._pixelStore(GL11.GL_UNPACK_ROW_LENGTH, 0);
        GlStateManager._pixelStore(GL11.GL_UNPACK_SKIP_PIXELS, 0);
        GlStateManager._pixelStore(GL11.GL_UNPACK_SKIP_ROWS, 0);
        GlStateManager._pixelStore(GL11.GL_UNPACK_ALIGNMENT, 4);
        GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0, surfaceWidth, surfaceHeight,
                GL12.GL_BGRA, GL11.GL_UNSIGNED_BYTE, pixels);
    }

    private void closeSurfaceOnly() {
        if (texture != null) {
            texture.close();
            texture = null;
        }
        if (surface != null) {
            surface.close();
            surface = null;
        }
    }
}
