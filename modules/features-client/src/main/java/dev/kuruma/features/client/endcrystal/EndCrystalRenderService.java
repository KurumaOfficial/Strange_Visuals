package dev.kuruma.features.client.endcrystal;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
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
    private final int[] palette = new int[4];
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
        int paletteSize = updatePalette();
        long nowMs = System.currentTimeMillis();
        int[] colors = vertex
            ? vertexColors(baseOffset, paletteSize, nowMs)
            : new int[]{normalColor(paletteSize, nowMs)};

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
        int paletteSize = updatePalette();
        for (int index = phantoms.size() - 1; index >= 0; index--) {
            if (phantoms.get(index).finished(now)) {
                phantoms.remove(index);
            }
        }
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
            int[] colors = vertex
                ? vertexColors(baseOffset, paletteSize, now)
                : new int[]{normalColor(paletteSize, now)};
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

    private int normalColor(int count, long nowMs) {
        if (settings.colorMode() == CrystalColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        return PaletteColor.wave(palette, count, nowMs, 1.0f, 0);
    }

    private int[] vertexColors(int baseOffset, int count, long nowMs) {
        return new int[]{
            PaletteColor.vertex(palette, count, baseOffset, nowMs, 1.0f),
            PaletteColor.vertex(palette, count, baseOffset + 90, nowMs, 1.0f),
            PaletteColor.vertex(palette, count, baseOffset + 180, nowMs, 1.0f),
            PaletteColor.vertex(palette, count, baseOffset + 270, nowMs, 1.0f)
        };
    }

    private int updatePalette() {
        MultiColor colors = settings.customColors();
        int count = switch (settings.customColorsCount()) {
            case SOLO -> 1;
            case DUO -> 2;
            case TRIPLE -> 3;
            case QUARTET -> 4;
        };
        palette[0] = colors.color1();
        palette[1] = colors.color2();
        palette[2] = colors.color3();
        palette[3] = colors.color4();
        return count;
    }

    static int applyAlpha(int color, float fade) {
        return PaletteColor.multiplyAlphaTruncated(color, fade);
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
