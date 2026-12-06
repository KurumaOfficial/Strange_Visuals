package dev.kuruma.render.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import java.util.SplittableRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** One cropped GPU capture, broken into world-space fragments when style 3 closes. */
public final class MenuShatter implements WorldRender.Listener {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/menu-shatter");
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("kuruma", "menu/shatter");
    private static final float DEPTH = 0.969f;
    private static final float DURATION = 2.6f;
    private static final int COLUMNS = 8;
    private static final int ROWS = 5;
    private static final MenuShatter EFFECT = new MenuShatter();

    private final Vector3f right = new Vector3f();
    private final Vector3f down = new Vector3f();
    private final Vector3f forward = new Vector3f();
    private final Vector3f corner = new Vector3f();
    private final Quaternionf rotation = new Quaternionf();
    private Request request;
    private WorldRender world;
    private ClientLevel level;
    private Vec3 origin;
    private RenderType type;
    private Tile[] tiles;
    private long started;
    /** Where the cropped menu lies in the snapshot, set with each capture (see {@link Snapshot}). */
    private float uLeft;
    private float uRight;
    private float vTop;
    private float vBottom;

    private MenuShatter() {
    }

    /** Requests a copy of the current menu when the queued GUI elements reach the main target. */
    public static void request(Screen screen, WorldRender world, WorldProjection projection, float x, float y, float width,
                        float height, Runnable close) {
        EFFECT.request = new Request(screen, world, projection, x, y, width, height, close);
    }

    public static void cancel(Screen screen) {
        if (EFFECT.request != null && EFFECT.request.screen == screen) {
            EFFECT.request = null;
        }
    }

    /** Called after vanilla executes the GUI draw range on the render thread. */
    public static void afterGui() {
        if (EFFECT.request == null && EFFECT.world == null) {
            return;
        }
        Minecraft game = Minecraft.getInstance();
        if (EFFECT.world != null && (game.level != EFFECT.level || EFFECT.elapsed() >= DURATION)) {
            EFFECT.finish(game);
        }
        Request request = EFFECT.request;
        EFFECT.request = null;
        if (request != null && game.level != null && game.screen == request.screen) {
            try {
                if (EFFECT.capture(game, request)) {
                    request.close.run();
                }
            } catch (RuntimeException failure) {
                EFFECT.finish(game);
                LOGGER.warn("Could not capture the closing style 3 menu", failure);
            }
        }
    }

    private boolean capture(Minecraft game, Request request) {
        var target = game.getMainRenderTarget();
        var source = target.getColorTexture();
        var window = game.getWindow();
        var area = crop(request.x, request.y, request.width, request.height, window.getGuiScaledWidth(),
            window.getGuiScaledHeight(), target.width, target.height);
        if (source == null || area.width() <= 0 || area.height() <= 0) {
            return false;
        }
        finish(game);
        Vector3f topLeft = new Vector3f();
        if (!request.projection.unprojectRelative(request.x, request.y, DEPTH, topLeft)
            || !request.projection.unprojectRelative(request.x + request.width, request.y, DEPTH, right)
            || !request.projection.unprojectRelative(request.x, request.y + request.height, DEPTH, down)) {
            return false;
        }
        right.sub(topLeft).cross(down.sub(topLeft), forward).normalize();
        if (!forward.isFinite()) {
            return false;
        }
        Vec3 camera = game.gameRenderer.getMainCamera().position();
        origin = camera.add(topLeft.x, topLeft.y, topLeft.z);
        if (type == null) {
            type = WorldPipelines.texture(TEXTURE, WorldPipelines.Blend.TRANSLUCENT, true,
                () -> RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
        }
        started = System.nanoTime();
        tiles = buildTiles(started);
        var copy = new Snapshot(source, area, target.height);
        try {
            game.getTextureManager().register(TEXTURE, copy);
        } catch (RuntimeException failure) {
            copy.close();
            throw failure;
        }
        uLeft = copy.uLeft;
        uRight = copy.uRight;
        vTop = copy.vTop;
        vBottom = copy.vBottom;
        level = game.level;
        world = request.world;
        world.addListener(this);
        return true;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft game = Minecraft.getInstance();
        float time = elapsed();
        if (game.level != level || time >= DURATION) {
            finish(game);
            return;
        }
        Vec3 camera = context.camera();
        float x = (float) (origin.x - camera.x);
        float y = (float) (origin.y - camera.y);
        float z = (float) (origin.z - camera.z);
        Matrix4f pose = context.pose().last().pose();
        VertexConsumer buffer = context.buffers().getBuffer(type);
        for (Tile tile : tiles) {
            float age = Math.max(0, time - tile.delay);
            int color = fade(age) << 24 | 0xFFFFFF;
            rotation.rotationXYZ(tile.spinX * age, tile.spinY * age, tile.spinZ * age);
            float u = (tile.u0 + tile.u1) / 2;
            float v = (tile.v0 + tile.v1) / 2;
            float dx = u + tile.velocityX * age;
            float dy = v + tile.velocityY * age;
            float dz = tile.velocityZ * age;
            float cx = x + right.x * dx + down.x * dy + forward.x * dz;
            float cy = y + right.y * dx + down.y * dy + forward.y * dz - 0.44f * age * age;
            float cz = z + right.z * dx + down.z * dy + forward.z * dz;
            vertex(buffer, pose, color, cx, cy, cz, tile.u0, tile.v0, u, v);
            vertex(buffer, pose, color, cx, cy, cz, tile.u1, tile.v0, u, v);
            vertex(buffer, pose, color, cx, cy, cz, tile.u1, tile.v1, u, v);
            vertex(buffer, pose, color, cx, cy, cz, tile.u0, tile.v1, u, v);
        }
    }

    private void vertex(VertexConsumer buffer, Matrix4f pose, int color, float cx, float cy, float cz,
                        float u, float v, float centerU, float centerV) {
        corner.set(right).mul(u - centerU).fma(v - centerV, down).rotate(rotation);
        buffer.addVertex(pose, cx + corner.x, cy + corner.y, cz + corner.z).setColor(color)
            .setUv(uLeft + u * (uRight - uLeft), vTop - v * (vTop - vBottom));
    }

    private void finish(Minecraft game) {
        if (world != null) {
            world.removeListener(this);
            world = null;
            game.getTextureManager().release(TEXTURE);
            level = null;
            origin = null;
            tiles = null;
        }
    }

    private float elapsed() {
        return (System.nanoTime() - started) / 1_000_000_000f;
    }

    static int fade(float age) {
        float t = Math.clamp((age / DURATION - 0.57f) / 0.43f, 0, 1);
        return Math.round(255 * (1 - t * t * (3 - 2 * t)));
    }

    static Crop crop(float x, float y, float width, float height, int guiWidth, int guiHeight,
                     int targetWidth, int targetHeight) {
        float sx = targetWidth / (float) guiWidth;
        float sy = targetHeight / (float) guiHeight;
        return new Crop(Math.clamp(Math.round(x * sx), 0, targetWidth),
            Math.clamp(Math.round(y * sy), 0, targetHeight),
            Math.clamp(Math.round((x + width) * sx), 0, targetWidth),
            Math.clamp(Math.round((y + height) * sy), 0, targetHeight));
    }

    private static Tile[] buildTiles(long seed) {
        var random = new SplittableRandom(seed);
        float[] columns = edges(random, COLUMNS);
        float[] rows = edges(random, ROWS);
        Tile[] result = new Tile[COLUMNS * ROWS];
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                float u = (columns[col] + columns[col + 1]) / 2 - 0.5f;
                float v = (rows[row] + rows[row + 1]) / 2 - 0.5f;
                result[row * COLUMNS + col] = new Tile(columns[col], rows[row], columns[col + 1], rows[row + 1],
                    u * 0.43f + random.nextFloat(-0.12f, 0.12f), v * 0.24f - random.nextFloat(0, 0.16f),
                    random.nextFloat(-0.17f, 0.62f), random.nextFloat(-1.8f, 1.8f), random.nextFloat(-1.4f, 1.4f),
                    random.nextFloat(-1.0f, 1.0f), random.nextFloat(0, 0.19f));
            }
        }
        return result;
    }

    private static float[] edges(SplittableRandom random, int count) {
        float[] edges = new float[count + 1];
        edges[count] = 1;
        for (int i = 1; i < count; i++) {
            edges[i] = (i + random.nextFloat(-0.20f, 0.20f)) / count;
        }
        return edges;
    }

    record Crop(int left, int top, int right, int bottom) {
        int width() { return right - left; }
        int height() { return bottom - top; }
    }

    private record Request(Screen screen, WorldRender world, WorldProjection projection, float x, float y,
                           float width, float height, Runnable close) {
    }

    private record Tile(float u0, float v0, float u1, float v1, float velocityX, float velocityY, float velocityZ,
                        float spinX, float spinY, float spinZ, float delay) {
    }

    /**
     * A GPU copy of the main target from its bottom left corner up to the far corner of the crop, with the crop's
     * place in it given as texture coordinates ({@link #uLeft}…{@link #vBottom}; texture row 0 is the bottom of the
     * screen).
     *
     * <p>The copy starts at the corner on purpose. Vanilla's GL {@code copyTextureToTexture} hands the width and the
     * height to {@code glBlitNamedFramebuffer} where that call wants the far corner, so a copy that starts anywhere
     * but (0, 0) in the source or the destination reads a smaller rectangle and stretches it over the destination
     * (ADR-0404): the menu picture came out enlarged by about a tenth and cut at the top and right. A copy from
     * (0, 0) to (0, 0) is the same call whether that bug is there or not.
     */
    static final class Snapshot extends AbstractTexture {
        final float uLeft;
        final float uRight;
        final float vTop;
        final float vBottom;

        Snapshot(GpuTexture source, Crop area, int targetHeight) {
            Window window = Window.of(area, targetHeight);
            uLeft = window.uLeft;
            uRight = window.uRight;
            vTop = window.vTop;
            vBottom = window.vBottom;
            var device = RenderSystem.getDevice();
            texture = device.createTexture(() -> "kuruma menu snapshot",
                GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, source.getFormat(), window.width,
                window.height, 1, 1);
            try {
                textureView = device.createTextureView(texture);
                sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                device.createCommandEncoder().copyTextureToTexture(source, texture, 0, 0, 0, 0, 0, window.width,
                    window.height);
            } catch (RuntimeException failure) {
                close();
                throw failure;
            }
        }
    }

    /** The size of the snapshot texture for a crop, and where the crop lies in it (see {@link Snapshot}). */
    record Window(int width, int height, float uLeft, float uRight, float vTop, float vBottom) {
        static Window of(Crop area, int targetHeight) {
            int width = area.right;
            int height = targetHeight - area.top;
            return new Window(width, height, area.left / (float) width, 1, 1,
                (targetHeight - area.bottom) / (float) height);
        }
    }
}
