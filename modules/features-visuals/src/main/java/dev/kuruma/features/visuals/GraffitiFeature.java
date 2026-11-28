package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.HudOverlays;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.LookCapture;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.features.visuals.graffiti.Decals;
import dev.kuruma.features.visuals.graffiti.GraffitiBar;
import dev.kuruma.features.visuals.graffiti.GraffitiLibrary;
import dev.kuruma.render.WorldPipelines;
import java.util.function.IntPredicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;

/**
 * Local graffiti: holding the key shows the graffiti bar and a preview on the block one looks at
 * within five blocks; letting it go puts the chosen graffiti there. Only this client sees them;
 * nothing is sent. The right mouse button switches the bar to picking, where the mouse moves a
 * cursor and the left button picks a graffiti or turns the page.
 *
 * <p>A graffiti is a block-sized image, fitted by its aspect, 0.508 blocks out from the block's
 * centre on the face, its top up on a wall and the way the player faced on a floor or ceiling,
 * drawn with depth like the world. It shows up to 64 blocks away, fading over the last 8, fades out
 * over its last 5 of 90 seconds, and goes with its block. The preview glides to the aimed face
 * (rate 18 per second) at 0.55 of full opacity.
 */
public final class GraffitiFeature extends Feature implements WorldRender.Listener, HudOverlays.Overlay, LookCapture {

    private static final double REACH = 5.0;
    private static final double LIFT = 0.5080000078305602;
    private static final double SEEN = 64.0;
    private static final double SEEN_FADE = 8.0;
    private static final long FADE_OUT_MILLIS = 5_000;
    private static final float PREVIEW = 0.55f;
    private static final double GLIDE = 18.0;

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_G);
    private final Decals decals = new Decals();
    private final GraffitiBar bar = new GraffitiBar();
    private final IntPredicate buttons = this::button;
    private final Matrix4f matrix = new Matrix4f();
    private GraffitiLibrary library;
    private Overrides overrides;
    private WorldRender world;
    private HudOverlays overlays;
    private KeyPresses keys;
    private LocalizationService localization;
    private ClientTheme theme;
    private boolean held;
    private int ticks;
    private BlockPos target;
    private Direction face;
    private Vec3 glideAt;
    private Vec3 glideNormal;
    private Vec3 glideUp;
    private long glideNanos;

    public GraffitiFeature() {
        super("graffiti", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        if (library == null) {
            library = GraffitiLibrary.load();
        }
        overrides = services.require(Overrides.class);
        world = services.require(WorldRender.class);
        overlays = services.require(HudOverlays.class);
        keys = services.require(KeyPresses.class);
        localization = services.require(LocalizationService.class);
        theme = services.require(ClientTheme.class);
        world.addListener(this);
        overlays.add(this);
        keys.addListener(buttons);
        held = false;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        closeBar(false);
        bar.reset();
        decals.clear();
        if (world != null) {
            world.removeListener(this);
            overlays.remove(this);
            keys.removeListener(buttons);
        }
        world = null;
        overlays = null;
        keys = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer self = minecraft.player;
        if (self == null || minecraft.level == null) {
            closeBar(false);
            bar.reset();
            held = false;
            return;
        }
        if (++ticks >= 20) {
            ticks = 0;
            var level = minecraft.level;
            decals.prune(Util.getMillis(), worldKey(minecraft),
                block -> level.hasChunk(block.getX() >> 4, block.getZ() >> 4) && level.getBlockState(block).isAir());
        }
        boolean down = key.isDown(minecraft.getWindow());
        if (down && !held && minecraft.screen == null && !bar.isOpen() && overrides.get(OverrideSlots.LOOK_CAPTURE) == null) {
            bar.open(library.entries(), Util.getMillis());
            overrides.set(OverrideSlots.LOOK_CAPTURE, this);
        } else if (!down && held && bar.isOpen()) {
            closeBar(true);
        }
        held = down;
        if (bar.isOpen() && minecraft.screen != null) {
            closeBar(false);
        }
        if (bar.isOpen()) {
            aim(minecraft, self);
        }
    }

    private void aim(Minecraft minecraft, LocalPlayer self) {
        target = null;
        face = null;
        Vec3 eye = self.getEyePosition(1.0f);
        Vec3 end = eye.add(self.getViewVector(1.0f).scale(REACH));
        var hit = minecraft.level.clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, self));
        if (hit.getType() == HitResult.Type.BLOCK) {
            target = hit.getBlockPos();
            face = hit.getDirection();
        }
    }

    private void closeBar(boolean place) {
        if (!bar.isOpen()) {
            return;
        }
        boolean picking = bar.picking();
        bar.close(Util.getMillis());
        if (overrides != null && overrides.get(OverrideSlots.LOOK_CAPTURE) == this) {
            overrides.clear(OverrideSlots.LOOK_CAPTURE);
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer self = minecraft.player;
        GraffitiLibrary.Entry chosen = bar.chosen();
        if (!place || picking || target == null || face == null || chosen == null || self == null) {
            return;
        }
        Direction up = face.getAxis().isVertical() ? self.getDirection() : null;
        decals.place(new Decals.Decal(worldKey(minecraft), target.immutable(), face, up, chosen, Util.getMillis()));
        minecraft.level.playLocalSound(self.getX(), self.getY(), self.getZ(), SoundEvents.FIRE_EXTINGUISH,
            SoundSource.PLAYERS, 0.5f, 1.5f, false);
    }

    /** While the bar is open the mouse buttons are its own: right switches picking, left picks. */
    private boolean button(int code) {
        if (!bar.isOpen() || code > GLFW.GLFW_MOUSE_BUTTON_LAST) {
            return false;
        }
        if (code == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            bar.togglePicking();
        } else if (code == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            bar.click();
        }
        return true;
    }

    @Override
    public void turn(double yawDelta, double pitchDelta) {
        if (bar.picking()) {
            bar.moveCursor(yawDelta, pitchDelta);
        } else if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.turn(yawDelta, pitchDelta);
        }
    }

    @Override
    public void render(GuiGraphics graphics) {
        bar.render(graphics, theme, localization, key, target != null, Util.getMillis());
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer self = minecraft.player;
        if (self == null || minecraft.level == null) {
            return;
        }
        String here = worldKey(minecraft);
        long now = Util.getMillis();
        Vec3 camera = context.camera();
        matrix.set(context.pose().last().pose());
        for (Decals.Decal decal : decals.all()) {
            long age = now - decal.placedAt();
            if (!decal.world().equals(here) || age > Decals.LIFETIME_MILLIS) {
                continue;
            }
            Vec3 at = center(decal.block(), decal.face());
            double distance = self.position().distanceTo(at);
            if (distance > SEEN) {
                continue;
            }
            float alpha = (float) Math.min(1.0, (SEEN - distance) / SEEN_FADE);
            long left = Decals.LIFETIME_MILLIS - age;
            if (left < FADE_OUT_MILLIS) {
                alpha *= (float) left / FADE_OUT_MILLIS;
            }
            quad(context, camera, at, normal(decal.face()), up(decal.face(), decal.up()), decal.face() == Direction.DOWN,
                decal.entry(), alpha, now);
        }
        GraffitiLibrary.Entry chosen = bar.chosen();
        if (bar.isOpen() && target != null && face != null && chosen != null) {
            Direction up = face.getAxis().isVertical() ? self.getDirection() : null;
            glide(center(target, face), normal(face), up(face, up));
            float shown = (float) Math.clamp(bar.openness(now), 0.0, 1.0);
            quad(context, camera, glideAt, glideNormal, glideUp, face == Direction.DOWN, chosen, PREVIEW * shown, now);
        } else {
            glideAt = null;
        }
    }

    /** Eases the preview towards the aimed face, as the source does, by the time since the last frame. */
    private void glide(Vec3 at, Vec3 normal, Vec3 up) {
        long nanos = System.nanoTime();
        if (glideAt == null) {
            glideAt = at;
            glideNormal = normal;
            glideUp = up;
            glideNanos = nanos;
            return;
        }
        double step = Math.min(0.1000000029985075, (nanos - glideNanos) / 1.0e9);
        glideNanos = nanos;
        double k = 1.0 - Math.exp(-step * GLIDE);
        glideAt = glideAt.lerp(at, k);
        Vec3 n = glideNormal.lerp(normal, k);
        Vec3 u = glideUp.lerp(up, k);
        if (n.lengthSqr() < 0.010000004308315486 || u.lengthSqr() < 0.010000004308315486) {
            glideAt = at;
            glideNormal = normal;
            glideUp = up;
            return;
        }
        glideNormal = n.normalize();
        Vec3 flat = u.subtract(glideNormal.scale(u.dot(glideNormal)));
        glideUp = flat.lengthSqr() < 0.010000004308315486 ? up : flat.normalize();
    }

    private void quad(WorldRender.Context context, Vec3 camera, Vec3 at, Vec3 normal, Vec3 up, boolean ceiling,
                      GraffitiLibrary.Entry entry, float alpha, long now) {
        if (alpha <= 0.01f) {
            return;
        }
        var type = entry.world(now).type(WorldPipelines.Blend.TRANSLUCENT, true);
        if (type == null) {
            return;
        }
        Vec3 right = up.cross(normal);
        if (ceiling) {
            right = right.scale(-1);
        }
        float aspect = entry.aspect();
        double halfWidth = (aspect >= 1 ? 1.0 : aspect) / 2;
        double halfHeight = (aspect >= 1 ? 1.0 / aspect : 1.0) / 2;
        Vec3 middle = at.subtract(camera);
        int a = (int) (Math.clamp(alpha, 0.0f, 1.0f) * 255.0f);
        VertexConsumer buffer = context.buffers().getBuffer(type);
        corner(buffer, middle, right, -halfWidth, up, halfHeight, 0, 0, a);
        corner(buffer, middle, right, halfWidth, up, halfHeight, 1, 0, a);
        corner(buffer, middle, right, halfWidth, up, -halfHeight, 1, 1, a);
        corner(buffer, middle, right, -halfWidth, up, -halfHeight, 0, 1, a);
    }

    private void corner(VertexConsumer buffer, Vec3 middle, Vec3 right, double across, Vec3 up, double along,
                        float u, float v, int alpha) {
        buffer.addVertex(matrix, (float) (middle.x + right.x * across + up.x * along),
                (float) (middle.y + right.y * across + up.y * along), (float) (middle.z + right.z * across + up.z * along))
            .setUv(u, v)
            .setColor(255, 255, 255, alpha);
    }

    private static Vec3 center(BlockPos block, Direction face) {
        return Vec3.atCenterOf(block).add(normal(face).scale(LIFT));
    }

    private static Vec3 normal(Direction face) {
        return new Vec3(face.getStepX(), face.getStepY(), face.getStepZ());
    }

    private static Vec3 up(Direction face, Direction facing) {
        if (face.getAxis().isVertical()) {
            Direction top = facing != null ? facing : Direction.NORTH;
            return new Vec3(top.getStepX(), top.getStepY(), top.getStepZ());
        }
        return new Vec3(0, 1, 0);
    }

    /** The server (or this computer's worlds) and dimension the graffiti belong to. */
    private static String worldKey(Minecraft minecraft) {
        var server = minecraft.getCurrentServer();
        return (server != null ? server.ip : "singleplayer") + "|" + minecraft.level.dimension().identifier();
    }
}
