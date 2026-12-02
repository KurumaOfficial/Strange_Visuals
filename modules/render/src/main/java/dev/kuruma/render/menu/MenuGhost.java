package dev.kuruma.render.menu;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The closed style 7 menu left hanging in the world (ADR-0399): one cropped capture of the menu as it was on
 * screen, put on a flat sheet that stands still in the world at a chosen distance in front of where the camera
 * looked, whole for a while and then fading out.
 *
 * <p>Nothing is made until a menu asks, one capture at a time; the sheet is drawn only while it lives, through a
 * listener that exists only then. In a frame without a ghost and without a request, {@link #afterGui()} is two
 * null checks. Everything drawn each frame is done with fields made once, so a frame allocates nothing.
 */
public final class MenuGhost implements WorldRender.Listener {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/menu-ghost");
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("kuruma", "menu/ghost");
    /** Any depth inside the view volume does: only the direction of the ray through a pixel is used. */
    private static final float DEPTH = 0.969f;
    private static final MenuGhost EFFECT = new MenuGhost();

    private final Vector3f right = new Vector3f();
    private final Vector3f down = new Vector3f();
    private final Vector3f ray = new Vector3f();
    private final Vector3f forward = new Vector3f();
    private Request request;
    private WorldRender world;
    private ClientLevel level;
    private Vec3 origin;
    private RenderType type;
    private long started;
    private float hold;
    private float fade;
    /** Where the menu lies in the snapshot texture (set with each capture). */
    private float uLeft;
    private float uRight;
    private float vTop;
    private float vBottom;

    private MenuGhost() {
    }

    /**
     * Asks for a copy of the menu when the queued GUI elements reach the main target; {@code close} runs when the
     * copy is made, and not when it could not be.
     */
    static void request(Screen screen, WorldRender world, WorldProjection projection, float x, float y, float width,
                        float height, float hold, float fade, float distance, Runnable close) {
        EFFECT.request = new Request(screen, world, projection, x, y, width, height, hold, fade, distance, close);
    }

    static void cancel(Screen screen) {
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
        if (EFFECT.world != null && (game.level != EFFECT.level || EFFECT.elapsed() >= EFFECT.hold + EFFECT.fade)) {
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
                LOGGER.warn("Could not capture the closing style 7 menu", failure);
            }
        }
    }

    private boolean capture(Minecraft game, Request request) {
        var target = game.getMainRenderTarget();
        var source = target.getColorTexture();
        var window = game.getWindow();
        var area = MenuShatter.crop(request.x, request.y, request.width, request.height, window.getGuiScaledWidth(),
            window.getGuiScaledHeight(), target.width, target.height);
        if (source == null || area.width() <= 0 || area.height() <= 0) {
            return false;
        }
        finish(game);
        WorldProjection projection = request.projection;
        if (!projection.unprojectRelative(window.getGuiScaledWidth() / 2.0f, window.getGuiScaledHeight() / 2.0f, DEPTH,
            forward) || forward.lengthSquared() == 0) {
            return false;
        }
        forward.normalize();
        Vector3f topLeft = new Vector3f();
        if (!onSheet(projection, request.x, request.y, request.distance, topLeft)
            || !onSheet(projection, request.x + request.width, request.y, request.distance, right)
            || !onSheet(projection, request.x, request.y + request.height, request.distance, down)) {
            return false;
        }
        right.sub(topLeft);
        down.sub(topLeft);
        Vec3 camera = game.gameRenderer.getMainCamera().position();
        origin = camera.add(topLeft.x, topLeft.y, topLeft.z);
        if (type == null) {
            type = WorldPipelines.texture(TEXTURE, WorldPipelines.Blend.TRANSLUCENT, true,
                () -> RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
        }
        var copy = new MenuShatter.Snapshot(source, area, target.height);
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
        started = System.nanoTime();
        hold = request.hold;
        fade = request.fade;
        level = game.level;
        world = request.world;
        world.addListener(this);
        return true;
    }

    /** The camera-relative point where the ray through a GUI point meets the sheet {@code distance} ahead. */
    private boolean onSheet(WorldProjection projection, float x, float y, float distance, Vector3f out) {
        if (!projection.unprojectRelative(x, y, DEPTH, ray)) {
            return false;
        }
        float along = ray.dot(forward);
        if (along <= 1.0e-6f) {
            return false;
        }
        out.set(ray).mul(distance / along);
        return out.isFinite();
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft game = Minecraft.getInstance();
        float time = elapsed();
        if (game.level != level || time >= hold + fade) {
            finish(game);
            return;
        }
        int alpha = Math.round(255 * alpha(time, hold, fade));
        if (alpha <= 0) {
            return;
        }
        Vec3 camera = context.camera();
        float x = (float) (origin.x - camera.x);
        float y = (float) (origin.y - camera.y);
        float z = (float) (origin.z - camera.z);
        Matrix4f pose = context.pose().last().pose();
        VertexConsumer buffer = context.buffers().getBuffer(type);
        int color = alpha << 24 | 0xFFFFFF;
        buffer.addVertex(pose, x, y, z).setColor(color).setUv(uLeft, vTop);
        buffer.addVertex(pose, x + right.x, y + right.y, z + right.z).setColor(color).setUv(uRight, vTop);
        buffer.addVertex(pose, x + right.x + down.x, y + right.y + down.y, z + right.z + down.z).setColor(color)
            .setUv(uRight, vBottom);
        buffer.addVertex(pose, x + down.x, y + down.y, z + down.z).setColor(color).setUv(uLeft, vBottom);
    }

    private void finish(Minecraft game) {
        if (world != null) {
            world.removeListener(this);
            world = null;
            game.getTextureManager().release(TEXTURE);
            level = null;
            origin = null;
        }
    }

    private float elapsed() {
        return (System.nanoTime() - started) / 1_000_000_000f;
    }

    /** One while the sheet is held, then down to nothing over {@code fade} seconds along a smoothstep. */
    static float alpha(float time, float hold, float fade) {
        if (time <= hold) {
            return 1;
        }
        float t = Math.clamp((time - hold) / Math.max(fade, 1.0e-4f), 0, 1);
        return 1 - t * t * (3 - 2 * t);
    }

    private record Request(Screen screen, WorldRender world, WorldProjection projection, float x, float y,
                           float width, float height, float hold, float fade, float distance, Runnable close) {
    }
}
