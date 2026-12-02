package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/**
 * Chunk borders as thin grid walls round the player: the planes where one chunk ends and the next
 * begins, drawn as lines every four blocks, only as far as the chosen range (at most twenty blocks),
 * depth-tested and fading with the distance from the camera. It shows what the debug overlay of the
 * game shows, nothing about the world that is not already known.
 */
public final class BordersFeature extends Feature implements WorldRender.Listener {

    static final int CHUNK = 16;
    static final int GRID = 4;
    static final int MAX_RANGE = 20;

    private final IntSetting range = settings().integer("range", 12, 4, MAX_RANGE);
    private final IntSetting height = settings().integer("height", 8, 4, MAX_RANGE);
    private final FloatSetting width = settings().steppedFloat("width", 1.5f, 1.0f, 4.0f, 0.5f);
    private final BooleanSetting fade = settings().bool("fade", true);
    private final ColorSetting color = settings().color("color", 0xFFC794F4);

    private dev.kuruma.api.client.Overrides overrides;

    public BordersFeature() {
        super("borders", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(dev.kuruma.api.client.Overrides.class);
        services.require(WorldRender.class).addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(WorldRender.class).removeListener(this);
        overrides = null;
    }

    /** The opacity factor of a line {@code distance} blocks away with the walls drawn up to {@code reach}. */
    static float fadeFactor(double distance, double reach) {
        if (distance >= reach) {
            return 0.0f;
        }
        return (float) Mth.clamp(1.0 - distance / reach, 0.0, 1.0);
    }

    /** The first multiple of {@code step} that is not below {@code value}. */
    static int ceilTo(double value, int step) {
        return (int) Math.ceil(value / step) * step;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null || minecraft.getCameraEntity() != minecraft.player
            || minecraft.player.isSpectator() || EffectLimits.of(overrides).limitWorldEffects()) {
            return;
        }
        Vec3 camera = context.camera();
        double reach = range.get();
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
        PoseStack.Pose pose = context.pose().last();
        int rgb = color.get();
        for (int axis = 0; axis < 2; axis++) {
            double along = axis == 0 ? camera.x : camera.z;
            double other = axis == 0 ? camera.z : camera.x;
            int first = Math.floorDiv((int) Math.floor(along - reach), CHUNK) + 1;
            for (int plane = first * CHUNK; plane <= along + reach; plane += CHUNK) {
                wall(lines, pose, camera, axis == 0, plane, other, reach, rgb);
            }
        }
    }

    private void wall(VertexConsumer lines, PoseStack.Pose pose, Vec3 camera, boolean planeOnX, int plane, double other,
                      double reach, int rgb) {
        double planeDistance = Math.abs((planeOnX ? camera.x : camera.z) - plane);
        double low = other - reach;
        double high = other + reach;
        double yLow = camera.y - height.get();
        double yHigh = camera.y + height.get();
        for (int u = ceilTo(low, GRID); u <= high; u += GRID) {
            double across = Math.abs(u - other);
            double distance = Math.sqrt(planeDistance * planeDistance + across * across);
            int argb = shade(rgb, distance, reach);
            if (argb >>> 24 != 0) {
                put(lines, pose, camera, planeOnX, plane, u, yLow, u, yHigh, argb);
            }
        }
        for (int y = ceilTo(yLow, GRID); y <= yHigh; y += GRID) {
            double vertical = Math.abs(y - camera.y);
            double distance = Math.sqrt(planeDistance * planeDistance + vertical * vertical);
            int argb = shade(rgb, distance, reach);
            if (argb >>> 24 != 0) {
                put(lines, pose, camera, planeOnX, plane, low, y, high, y, argb);
            }
        }
    }

    private int shade(int rgb, double distance, double reach) {
        float factor = fade.get() ? fadeFactor(distance, reach) : (distance < reach ? 1.0f : 0.0f);
        int alpha = Math.round((rgb >>> 24) * factor);
        return (rgb & 0x00FFFFFF) | alpha << 24;
    }

    /** One line in the wall: {@code a0, b0} to {@code a1, b1}, along the free axis and up. */
    private void put(VertexConsumer lines, PoseStack.Pose pose, Vec3 camera, boolean planeOnX, int plane,
                     double a0, double b0, double a1, double b1, int argb) {
        double x0 = planeOnX ? plane : a0;
        double z0 = planeOnX ? a0 : plane;
        double x1 = planeOnX ? plane : a1;
        double z1 = planeOnX ? a1 : plane;
        WorldDraw.line(lines, pose, x0 - camera.x, b0 - camera.y, z0 - camera.z, x1 - camera.x, b1 - camera.y,
            z1 - camera.z, argb, width.get());
    }
}
