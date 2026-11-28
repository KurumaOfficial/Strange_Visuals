package dev.kuruma.render.hud;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reads two pixels of the frame back from the GPU without waiting for it: style 5's island picks
 * its side text black or white from the scene behind (ADR-0186). Each pixel is read straight from
 * the frame into an eight-byte stretch of a buffer; the colours arrive with the copies' completion,
 * a frame or more later, and a new request waits for them. The HUD is drawn after the request, so
 * the pixels are the scene's.
 *
 * <p>The game checks a read-back buffer against the whole source texture even when one pixel is
 * read, so the buffer is as large as the frame (8.3 MB at 1920 by 1080) and is made again when the
 * frame's size changes; only eight bytes of it are written and read. Copying the pixels into a
 * small texture first is not possible: the game's texture copy takes its size as the far corner.
 */
final class ScenePicker {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");
    /** A failed copy is tried again after this long. */
    private static final long RETRY_MILLIS = 5_000;

    private final int[] colors = new int[2];
    private GpuBuffer buffer;
    private long bufferSize;
    private int waiting;
    private boolean answered;
    private long failedAt = Long.MIN_VALUE / 2;
    private boolean reported;

    /** The colour, ARGB, last read at point {@code index}; black until the first answer. */
    int color(int index) {
        return colors[index];
    }

    /** Whether colours have arrived since the last {@link #answered()} call. */
    boolean answered() {
        boolean was = answered;
        answered = false;
        return was;
    }

    /** Asks for the colours at two points in GUI units, unless an answer is still due. */
    void request(float x0, float y0, float x1, float y1, long now) {
        if (waiting > 0 || now - failedAt < RETRY_MILLIS) {
            return;
        }
        var window = Minecraft.getInstance().getWindow();
        GpuTexture texture = Minecraft.getInstance().getMainRenderTarget().getColorTexture();
        if (texture == null || texture.getFormat() != TextureFormat.RGBA8) {
            return;
        }
        double scale = window.getGuiScale();
        try {
            long size = (long) texture.getWidth(0) * texture.getHeight(0) * 4 + 4;
            if (buffer == null || bufferSize != size) {
                if (buffer != null) {
                    buffer.close();
                }
                buffer = RenderSystem.getDevice().createBuffer(() -> "kuruma island picker",
                    GpuBuffer.USAGE_COPY_DST | GpuBuffer.USAGE_MAP_READ, size);
                bufferSize = size;
            }
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            waiting = 2;
            copy(encoder, texture, 0, x0, y0, scale);
            copy(encoder, texture, 4, x1, y1, scale);
            reported = false;
        } catch (RuntimeException failure) {
            waiting = 0;
            failedAt = now;
            if (!reported) {
                reported = true;
                LOGGER.warn("The island could not read the scene's colour; its side text stays as it was", failure);
            }
        }
    }

    private void copy(CommandEncoder encoder, GpuTexture texture, int offset, float x, float y, double scale) {
        int width = texture.getWidth(0);
        int height = texture.getHeight(0);
        int px = Math.clamp((int) (x * scale), 0, width - 1);
        // The read counts rows from the frame's bottom.
        int py = Math.clamp(height - 1 - (int) (y * scale), 0, height - 1);
        encoder.copyTextureToBuffer(texture, buffer, offset, this::arrived, 0, px, py, 1, 1);
    }

    private void arrived() {
        if (--waiting > 0) {
            return;
        }
        try (GpuBuffer.MappedView view = RenderSystem.getDevice().createCommandEncoder().mapBuffer(buffer.slice(0, 8), true, false)) {
            // Only the eight bytes written are mapped, not the frame-sized buffer.
            ByteBuffer data = view.data();
            for (int i = 0; i < 2; i++) {
                int r = data.get(i * 4) & 0xFF;
                int g = data.get(i * 4 + 1) & 0xFF;
                int b = data.get(i * 4 + 2) & 0xFF;
                colors[i] = 0xFF000000 | r << 16 | g << 8 | b;
            }
            answered = true;
        }
    }

    /** The luminance of an ARGB colour, 0 to 1, with the weights the reference uses. */
    static float luminance(int color) {
        return (0.299f * (color >> 16 & 0xFF) + 0.587f * (color >> 8 & 0xFF) + 0.114f * (color & 0xFF)) / 255f;
    }
}
