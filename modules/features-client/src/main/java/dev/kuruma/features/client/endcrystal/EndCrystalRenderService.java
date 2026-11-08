package dev.kuruma.features.client.endcrystal;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Soup-compatible end-crystal renderer.
 *
 * <p>The service snapshots the animated model poses per crystal, submits a custom-geometry pass
 * with the selected colors and keeps short-lived break phantoms after a crystal is removed.</p>
 */
final class EndCrystalRenderService implements EndCrystalService {
    private static final RenderType CRYSTAL_RENDER_TYPE = RenderTypes.beaconBeam(
        Identifier.fromNamespaceAndPath(
            "kuruma_features_client",
            "textures/entity/alt_crystal.png"
        ),
        true
    );
    private static final long PHANTOM_BASE_MS = 600L;
    private static final double REMOVAL_MATCH_DISTANCE = 0.1;

    private final EndCrystalSettings settings;
    private final ThemeService theme;
    private final Map<Vec3, CrystalModelState> activeCrystals = new HashMap<>();
    private final List<BreakPhantom> phantoms = new ArrayList<>();
    private boolean active;
    private EndCrystalModel lastModel;
    private Object lastLevel;

    EndCrystalRenderService(EndCrystalSettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void setActive(boolean active) {
        this.active = active;
        if (!active) {
            clearTracking();
        }
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public void renderCrystal(
        EndCrystalRenderState state,
        PoseStack pose,
        SubmitNodeCollector collector,
        EndCrystalModel model
    ) {
        if (!active) {
            return;
        }
        ensureLevel();
        lastModel = model;
        float originalAge = state.ageInTicks;
        state.ageInTicks = originalAge * settings.animationSpeed();
        model.setupAnim(state);
        state.ageInTicks = originalAge;

        CrystalModelState poses = snapshots(model);
        activeCrystals.put(new Vec3(state.x, state.y, state.z), poses);
        int baseOffset = baseOffset(state.x, state.y, state.z);
        boolean vertex = settings.vertexMode();
        int[] colors = vertex ? vertexColors(baseOffset) : new int[]{normalColor()};

        pose.pushPose();
        try {
            applyTransform(pose, settings.size());
            int light = state.lightCoords;
            collector.submitCustomGeometry(
                pose,
                CRYSTAL_RENDER_TYPE,
                (poseEntry, consumer) -> renderModel(
                    poseEntry,
                    consumer,
                    model,
                    poses,
                    settings,
                    vertex,
                    colors,
                    light
                )
            );
        } finally {
            pose.popPose();
        }
    }

    @Override
    public void renderPhantoms(
        PoseStack pose,
        SubmitNodeCollector collector,
        Vec3 cameraPos,
        int light
    ) {
        if (!active) {
            return;
        }
        ensureLevel();
        if (lastModel == null) {
            return;
        }
        long now = System.currentTimeMillis();
        phantoms.removeIf(phantom -> phantom.finished(now));
        for (BreakPhantom phantom : phantoms) {
            float progress = phantom.progress(now);
            if (progress >= 1.0f) {
                continue;
            }
            float fade = 1.0f - progress;
            float scale = settings.size()
                * (1.0f + settings.breakScaleMultiplier() * progress);
            boolean vertex = settings.vertexMode();
            int baseOffset = baseOffset(phantom.pos.x, phantom.pos.y, phantom.pos.z);
            int[] colors = vertex ? vertexColors(baseOffset) : new int[]{normalColor()};
            for (int i = 0; i < colors.length; i++) {
                colors[i] = applyAlpha(colors[i], fade);
            }

            pose.pushPose();
            try {
                pose.translate(
                    phantom.pos.x - cameraPos.x,
                    phantom.pos.y - cameraPos.y,
                    phantom.pos.z - cameraPos.z
                );
                applyTransform(pose, scale);
                collector.submitCustomGeometry(
                    pose,
                    CRYSTAL_RENDER_TYPE,
                    (poseEntry, consumer) -> renderModel(
                        poseEntry,
                        consumer,
                        lastModel,
                        phantom.state,
                        settings,
                        vertex,
                        colors,
                        light
                    )
                );
            } finally {
                pose.popPose();
            }
        }
    }

    @Override
    public void crystalRemoved(double x, double y, double z) {
        if (!active) {
            return;
        }
        ensureLevel();
        Vec3 crystalPos = new Vec3(x, y, z);
        Vec3 closest = null;
        CrystalModelState closestState = null;
        double best = REMOVAL_MATCH_DISTANCE;
        for (Map.Entry<Vec3, CrystalModelState> entry : activeCrystals.entrySet()) {
            double distance = entry.getKey().distanceTo(crystalPos);
            if (distance < best) {
                best = distance;
                closest = entry.getKey();
                closestState = entry.getValue();
            }
        }
        if (closest != null && closestState != null) {
            activeCrystals.remove(closest);
            long duration = (long) (PHANTOM_BASE_MS / settings.breakDuration());
            phantoms.add(
                new BreakPhantom(closest, closestState, System.currentTimeMillis(), duration)
            );
        }
    }

    @Override
    public void clearTracking() {
        activeCrystals.clear();
        phantoms.clear();
        lastModel = null;
        lastLevel = null;
    }

    private void ensureLevel() {
        Object level = Minecraft.getInstance().level;
        if (level != lastLevel) {
            activeCrystals.clear();
            phantoms.clear();
            lastModel = null;
            lastLevel = level;
        }
    }

    private void applyTransform(PoseStack pose, float scale) {
        pose.translate(0.0f, -0.5f + settings.yOffset(), 0.0f);
        pose.translate(0.0f, 0.5f, 0.0f);
        pose.scale(scale, scale, scale);
        pose.translate(0.0f, -0.5f, 0.0f);
    }

    private static void renderModel(
        PoseStack.Pose poseEntry,
        VertexConsumer consumer,
        EndCrystalModel model,
        CrystalModelState poses,
        EndCrystalSettings settings,
        boolean vertex,
        int[] colors,
        int light
    ) {
        PoseStack local = new PoseStack();
        local.last().set(poseEntry);
        model.base.loadPose(poses.base());
        model.outerGlass.loadPose(poses.outerGlass());
        model.innerGlass.loadPose(poses.innerGlass());
        model.cube.loadPose(poses.cube());

        if (vertex) {
            renderPass(
                local,
                consumer,
                model,
                light,
                colors[0],
                true,
                false,
                false,
                false,
                false,
                false
            );
            if (settings.partVisible(CrystalPart.OUTER_GLASS)) {
                renderPass(
                    local,
                    consumer,
                    model,
                    light,
                    colors[1],
                    false,
                    true,
                    false,
                    false,
                    false,
                    false
                );
            }
            if (settings.partVisible(CrystalPart.INNER_GLASS)) {
                renderPass(
                    local,
                    consumer,
                    model,
                    light,
                    colors[2],
                    false,
                    true,
                    true,
                    false,
                    true,
                    false
                );
            }
            if (settings.partVisible(CrystalPart.CUBE)) {
                renderPass(
                    local,
                    consumer,
                    model,
                    light,
                    colors[3],
                    false,
                    true,
                    true,
                    true,
                    true,
                    true
                );
            }
        } else {
            model.base.visible = true;
            model.outerGlass.visible = settings.partVisible(CrystalPart.OUTER_GLASS);
            model.innerGlass.visible = settings.partVisible(CrystalPart.INNER_GLASS);
            model.cube.visible = settings.partVisible(CrystalPart.CUBE);
            model.base.skipDraw = false;
            model.outerGlass.skipDraw = false;
            model.innerGlass.skipDraw = false;
            model.cube.skipDraw = false;
            model.renderToBuffer(local, consumer, light, OverlayTexture.NO_OVERLAY, colors[0]);
        }
        model.base.visible = true;
        model.outerGlass.visible = true;
        model.innerGlass.visible = true;
        model.cube.visible = true;
        model.base.skipDraw = false;
        model.outerGlass.skipDraw = false;
        model.innerGlass.skipDraw = false;
        model.cube.skipDraw = false;
    }

    private static void renderPass(
        PoseStack local,
        VertexConsumer consumer,
        EndCrystalModel model,
        int light,
        int color,
        boolean base,
        boolean outer,
        boolean inner,
        boolean cube,
        boolean skipOuter,
        boolean skipInner
    ) {
        model.base.visible = base;
        model.base.skipDraw = false;
        model.outerGlass.visible = outer;
        model.outerGlass.skipDraw = skipOuter;
        model.innerGlass.visible = inner;
        model.innerGlass.skipDraw = skipInner;
        model.cube.visible = cube;
        model.cube.skipDraw = false;
        model.renderToBuffer(local, consumer, light, OverlayTexture.NO_OVERLAY, color);
    }

    private CrystalModelState snapshots(EndCrystalModel model) {
        return new CrystalModelState(
            model.base.storePose(),
            model.outerGlass.storePose(),
            model.innerGlass.storePose(),
            model.cube.storePose()
        );
    }

    private int normalColor() {
        if (settings.colorMode() == CrystalColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        return waveColor(palette(), System.currentTimeMillis(), 0);
    }

    private int[] vertexColors(int baseOffset) {
        int[] palette = palette();
        return new int[]{
            vertexColor(palette, baseOffset, System.currentTimeMillis()),
            vertexColor(palette, baseOffset + 90, System.currentTimeMillis()),
            vertexColor(palette, baseOffset + 180, System.currentTimeMillis()),
            vertexColor(palette, baseOffset + 270, System.currentTimeMillis())
        };
    }

    private int[] palette() {
        MultiColor colors = settings.customColors();
        return switch (settings.customColorsCount()) {
            case SOLO -> new int[]{colors.color1()};
            case DUO -> new int[]{colors.color1(), colors.color2()};
            case TRIPLE -> new int[]{colors.color1(), colors.color2(), colors.color3()};
            case QUARTET -> colors.toArray();
        };
    }

    static int waveColor(int[] colors, long nowMs, int offset) {
        if (colors.length == 1) {
            return colors[0];
        }
        if (colors.length == 2) {
            int angle = (int) ((nowMs / 8L + offset) % 360L);
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return mix(colors[0], colors[1], angle / 180.0f);
        }
        float timeProgress = (float) ((nowMs / 10L + offset) % (colors.length * 360L)) / 360.0f;
        int index1 = (int) Math.floor(timeProgress) % colors.length;
        int index2 = (index1 + 1) % colors.length;
        float lerp = timeProgress - (float) Math.floor(timeProgress);
        return mix(colors[index1], colors[index2], lerp);
    }

    static int vertexColor(int[] colors, int angleOffset, long nowMs) {
        if (colors.length == 1) {
            return colors[0];
        }
        int angle = (int) ((nowMs / 8L + angleOffset) % 360L);
        if (colors.length == 2) {
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return mix(colors[0], colors[1], angle / 180.0f);
        }
        float progress = angle / 360.0f;
        float colorIndex = progress * colors.length;
        int index1 = (int) colorIndex % colors.length;
        int index2 = (index1 + 1) % colors.length;
        float lerp = colorIndex - (int) colorIndex;
        return mix(colors[index1], colors[index2], lerp);
    }

    static int applyAlpha(int color, float fade) {
        int alpha = Math.round(((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, fade)));
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    private static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = channel(first, second, clamped, 24);
        int r = channel(first, second, clamped, 16);
        int g = channel(first, second, clamped, 8);
        int b = channel(first, second, clamped, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        return Math.round(start + (end - start) * progress);
    }

    private static int baseOffset(double x, double y, double z) {
        return (int) ((x + y + z) * 100.0) % 360;
    }

    private record CrystalModelState(
        PartPose base,
        PartPose outerGlass,
        PartPose innerGlass,
        PartPose cube
    ) {
    }

    private record BreakPhantom(
        Vec3 pos,
        CrystalModelState state,
        long startMs,
        long durationMs
    ) {
        float progress(long nowMs) {
            float t = Math.max(0.0f, Math.min(1.0f, (nowMs - startMs) / (float) durationMs));
            return 1.0f - (1.0f - t) * (1.0f - t);
        }

        boolean finished(long nowMs) {
            return nowMs - startMs >= durationMs;
        }
    }
}
