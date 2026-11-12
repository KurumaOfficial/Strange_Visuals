package dev.kuruma.features.client.endcrystal;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.render.EndCrystalService;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible end-crystal renderer.
 *
 * <p>The service captures the animated model poses per crystal, submits a custom-geometry pass
 * with the selected colors and keeps short-lived break phantoms after a crystal is removed.</p>
 *
 * <p>Poses are stored as raw model channels (position, rotation and scale) in reusable slots.
 * Copying all nine channels keeps the model-layer scales ({@code 0.875} and {@code 0.765625} on
 * the inner glass and cube) intact, which a {@code PartPose}-based round trip would reset to one.
 * The animation math runs into reusable JOML scratch objects instead of
 * {@link EndCrystalModel#setupAnim(EndCrystalRenderState)}, which allocates three quaternions, a
 * matrix and a vector per part per crystal. Slots, color buffers and the deferred submission
 * callbacks are reused per crystal, so a steady frame with unchanged crystals allocates nothing in
 * this service.</p>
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
    private static final int PART_CHANNELS = 9;
    static final int POSE_CHANNELS = 4 * PART_CHANNELS;
    private static final float GLASS_TILT = 1.0471976F;
    private static final float SIN_45 = (float) Math.sin(Math.PI / 4.0);
    private static final float DEG_TO_RAD = 0.017453292F;

    private final EndCrystalSettings settings;
    private final ThemeService theme;
    private final int[] palette = new int[4];
    private final List<CrystalSlot> activeCrystals = new ArrayList<>();
    private final List<BreakPhantom> phantoms = new ArrayList<>();
    private final PoseStack localPose = new PoseStack();
    private final float[] initialPose = new float[POSE_CHANNELS];
    private final Matrix3f rotationMatrix = new Matrix3f();
    private final Vector3f rotationEuler = new Vector3f();
    private final Quaternionf outerRotation = new Quaternionf();
    private final Quaternionf glassRotation = new Quaternionf();
    private boolean active;
    private EndCrystalModel lastModel;
    private EndCrystalModel poseModel;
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
        animateModel(model, state.ageInTicks * settings.animationSpeed());

        CrystalSlot slot = slotFor(state.x, state.y, state.z);
        capturePose(model, slot.pose);
        int paletteSize = updatePalette();
        long nowMs = System.currentTimeMillis();
        boolean vertex = settings.vertexMode();
        int baseOffset = baseOffset(state.x, state.y, state.z);
        if (vertex) {
            writeVertexColors(slot.colors, baseOffset, paletteSize, nowMs);
        } else {
            slot.colors[0] = normalColor(paletteSize, nowMs);
        }
        slot.model = model;
        slot.vertex = vertex;
        slot.light = state.lightCoords;

        pose.pushPose();
        try {
            applyTransform(pose, settings.size());
            collector.submitCustomGeometry(pose, CRYSTAL_RENDER_TYPE, slot);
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
        float size = settings.size();
        float breakScale = settings.breakScaleMultiplier();
        boolean vertex = settings.vertexMode();
        for (BreakPhantom phantom : phantoms) {
            float progress = phantom.progress(now);
            if (progress >= 1.0f) {
                continue;
            }
            float fade = 1.0f - progress;
            float scale = size * (1.0f + breakScale * progress);
            int baseOffset = baseOffset(phantom.x, phantom.y, phantom.z);
            int colorLimit = 1;
            if (vertex) {
                writeVertexColors(phantom.colors, baseOffset, paletteSize, now);
                colorLimit = 4;
            } else {
                phantom.colors[0] = normalColor(paletteSize, now);
            }
            for (int channel = 0; channel < colorLimit; channel++) {
                phantom.colors[channel] = applyAlpha(phantom.colors[channel], fade);
            }
            phantom.model = lastModel;
            phantom.vertex = vertex;
            phantom.light = light;

            pose.pushPose();
            try {
                pose.translate(
                    phantom.x - cameraPos.x,
                    phantom.y - cameraPos.y,
                    phantom.z - cameraPos.z
                );
                applyTransform(pose, scale);
                collector.submitCustomGeometry(pose, CRYSTAL_RENDER_TYPE, phantom);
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
        int closestIndex = -1;
        double best = REMOVAL_MATCH_DISTANCE;
        for (int index = 0; index < activeCrystals.size(); index++) {
            CrystalSlot slot = activeCrystals.get(index);
            double dx = slot.x - x;
            double dy = slot.y - y;
            double dz = slot.z - z;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance < best) {
                best = distance;
                closestIndex = index;
            }
        }
        if (closestIndex >= 0) {
            CrystalSlot removed = activeCrystals.remove(closestIndex);
            long duration = (long) (PHANTOM_BASE_MS / settings.breakDuration());
            phantoms.add(new BreakPhantom(removed, System.currentTimeMillis(), duration));
        }
    }

    @Override
    public void clearTracking() {
        activeCrystals.clear();
        phantoms.clear();
        lastModel = null;
        poseModel = null;
        lastLevel = null;
    }

    /**
     * Records the current pose of one crystal, reusing its position slot when possible.
     *
     * <p>Package-private for the allocation probe: after the first frame for a position this
     * method must not allocate.</p>
     *
     * @param x     crystal x
     * @param y     crystal y
     * @param z     crystal z
     * @param model crystal model with the current animation pose
     */
    void trackPose(double x, double y, double z, EndCrystalModel model) {
        capturePose(model, slotFor(x, y, z).pose);
    }

    /**
     * Returns the number of tracked crystal positions.
     *
     * @return tracked positions
     */
    int trackedCrystals() {
        return activeCrystals.size();
    }

    private CrystalSlot slotFor(double x, double y, double z) {
        for (int index = 0; index < activeCrystals.size(); index++) {
            CrystalSlot slot = activeCrystals.get(index);
            if (slot.matches(x, y, z)) {
                return slot;
            }
        }
        CrystalSlot slot = new CrystalSlot(x, y, z);
        activeCrystals.add(slot);
        return slot;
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

    /**
     * Applies Soup's crystal animation without the allocations of
     * {@link EndCrystalModel#setupAnim(EndCrystalRenderState)}.
     *
     * <p>The vanilla path resets every part, builds three {@code Quaternionf}s and runs
     * {@code ModelPart.rotateBy}, which allocates a {@code Matrix3f} and a {@code Vector3f} per
     * part. This method restores the cached baked pose and performs the same JOML operations into
     * reusable scratch objects. The unit test compares every channel against the vanilla path.</p>
     *
     * @param model crystal model to animate
     * @param age   animation age in ticks, already scaled by the speed setting
     */
    void animateModel(EndCrystalModel model, float age) {
        ensureInitialPose(model);
        restorePose(model, initialPose);

        float spin = age * 3.0f;
        float bob = bobOffset(age) * 16.0f;
        model.outerGlass.y += bob / 2.0f;

        outerRotation.rotationY(spin * DEG_TO_RAD);
        outerRotation.rotateAxis(GLASS_TILT, SIN_45, 0.0f, SIN_45);
        applyRotation(model.outerGlass, outerRotation);

        glassRotation.setAngleAxis(GLASS_TILT, SIN_45, 0.0f, SIN_45);
        glassRotation.rotateY(spin * DEG_TO_RAD);
        applyRotation(model.innerGlass, glassRotation);
        applyRotation(model.cube, glassRotation);
    }

    private void ensureInitialPose(EndCrystalModel model) {
        if (model == poseModel) {
            return;
        }
        copyInitialPose(model.base, initialPose, 0);
        copyInitialPose(model.outerGlass, initialPose, PART_CHANNELS);
        copyInitialPose(model.innerGlass, initialPose, 2 * PART_CHANNELS);
        copyInitialPose(model.cube, initialPose, 3 * PART_CHANNELS);
        poseModel = model;
    }

    private static void copyInitialPose(ModelPart part, float[] out, int offset) {
        PartPose pose = part.getInitialPose();
        out[offset] = pose.x();
        out[offset + 1] = pose.y();
        out[offset + 2] = pose.z();
        out[offset + 3] = pose.xRot();
        out[offset + 4] = pose.yRot();
        out[offset + 5] = pose.zRot();
        out[offset + 6] = pose.xScale();
        out[offset + 7] = pose.yScale();
        out[offset + 8] = pose.zScale();
    }

    private void applyRotation(ModelPart part, Quaternionf rotation) {
        rotationMatrix.rotationZYX(part.zRot, part.yRot, part.xRot);
        rotationMatrix.rotate(rotation);
        rotationMatrix.getEulerAnglesZYX(rotationEuler);
        part.setRotation(rotationEuler.x, rotationEuler.y, rotationEuler.z);
    }

    private static float bobOffset(float age) {
        float value = Mth.sin(age * 0.2f) / 2.0f + 0.5f;
        return (value * value + value) * 0.4f - 1.4f;
    }

    private void applyTransform(PoseStack pose, float scale) {
        pose.translate(0.0f, -0.5f + settings.yOffset(), 0.0f);
        pose.translate(0.0f, 0.5f, 0.0f);
        pose.scale(scale, scale, scale);
        pose.translate(0.0f, -0.5f, 0.0f);
    }

    private void renderModel(
        PoseStack.Pose poseEntry,
        VertexConsumer consumer,
        EndCrystalModel model,
        float[] pose,
        boolean vertex,
        int[] colors,
        int light
    ) {
        PoseStack local = localPose;
        local.last().set(poseEntry);
        restorePose(model, pose);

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

    /**
     * Captures every animatable channel of the four crystal parts.
     *
     * @param model crystal model with the current animation pose
     * @param out   destination with room for {@value #POSE_CHANNELS} floats
     */
    static void capturePose(EndCrystalModel model, float[] out) {
        if (out.length < POSE_CHANNELS) {
            throw new IllegalArgumentException(
                "Pose buffer needs " + POSE_CHANNELS + " floats, got " + out.length
            );
        }
        capturePart(model.base, out, 0);
        capturePart(model.outerGlass, out, PART_CHANNELS);
        capturePart(model.innerGlass, out, 2 * PART_CHANNELS);
        capturePart(model.cube, out, 3 * PART_CHANNELS);
    }

    /**
     * Restores every animatable channel of the four crystal parts.
     *
     * @param model crystal model to update
     * @param pose  pose captured by {@link #capturePose(EndCrystalModel, float[])}
     */
    static void restorePose(EndCrystalModel model, float[] pose) {
        if (pose.length < POSE_CHANNELS) {
            throw new IllegalArgumentException(
                "Pose buffer needs " + POSE_CHANNELS + " floats, got " + pose.length
            );
        }
        restorePart(model.base, pose, 0);
        restorePart(model.outerGlass, pose, PART_CHANNELS);
        restorePart(model.innerGlass, pose, 2 * PART_CHANNELS);
        restorePart(model.cube, pose, 3 * PART_CHANNELS);
    }

    private static void capturePart(ModelPart part, float[] out, int offset) {
        out[offset] = part.x;
        out[offset + 1] = part.y;
        out[offset + 2] = part.z;
        out[offset + 3] = part.xRot;
        out[offset + 4] = part.yRot;
        out[offset + 5] = part.zRot;
        out[offset + 6] = part.xScale;
        out[offset + 7] = part.yScale;
        out[offset + 8] = part.zScale;
    }

    private static void restorePart(ModelPart part, float[] pose, int offset) {
        part.x = pose[offset];
        part.y = pose[offset + 1];
        part.z = pose[offset + 2];
        part.xRot = pose[offset + 3];
        part.yRot = pose[offset + 4];
        part.zRot = pose[offset + 5];
        part.xScale = pose[offset + 6];
        part.yScale = pose[offset + 7];
        part.zScale = pose[offset + 8];
    }

    private int normalColor(int count, long nowMs) {
        if (settings.colorMode() == CrystalColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        return PaletteColor.wave(palette, count, nowMs, 1.0f, 0);
    }

    private void writeVertexColors(int[] out, int baseOffset, int count, long nowMs) {
        out[0] = PaletteColor.vertex(palette, count, baseOffset, nowMs, 1.0f);
        out[1] = PaletteColor.vertex(palette, count, baseOffset + 90, nowMs, 1.0f);
        out[2] = PaletteColor.vertex(palette, count, baseOffset + 180, nowMs, 1.0f);
        out[3] = PaletteColor.vertex(palette, count, baseOffset + 270, nowMs, 1.0f);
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

    /**
     * Reusable per-position crystal state and deferred geometry callback.
     */
    private final class CrystalSlot implements SubmitNodeCollector.CustomGeometryRenderer {
        private final double x;
        private final double y;
        private final double z;
        private final float[] pose = new float[POSE_CHANNELS];
        private final int[] colors = new int[4];
        private EndCrystalModel model;
        private boolean vertex;
        private int light;

        private CrystalSlot(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        private boolean matches(double x, double y, double z) {
            return this.x == x && this.y == y && this.z == z;
        }

        @Override
        public void render(PoseStack.Pose poseEntry, VertexConsumer consumer) {
            renderModel(poseEntry, consumer, model, pose, vertex, colors, light);
        }
    }

    /**
     * Reusable fading copy of a removed crystal.
     */
    private final class BreakPhantom implements SubmitNodeCollector.CustomGeometryRenderer {
        private final double x;
        private final double y;
        private final double z;
        private final float[] pose = new float[POSE_CHANNELS];
        private final int[] colors = new int[4];
        private final long startMs;
        private final long durationMs;
        private EndCrystalModel model;
        private boolean vertex;
        private int light;

        private BreakPhantom(CrystalSlot source, long startMs, long durationMs) {
            this.x = source.x;
            this.y = source.y;
            this.z = source.z;
            this.startMs = startMs;
            this.durationMs = durationMs;
            System.arraycopy(source.pose, 0, pose, 0, POSE_CHANNELS);
        }

        private float progress(long nowMs) {
            float t = Math.max(0.0f, Math.min(1.0f, (nowMs - startMs) / (float) durationMs));
            return 1.0f - (1.0f - t) * (1.0f - t);
        }

        private boolean finished(long nowMs) {
            return nowMs - startMs >= durationMs;
        }

        @Override
        public void render(PoseStack.Pose poseEntry, VertexConsumer consumer) {
            renderModel(poseEntry, consumer, model, pose, vertex, colors, light);
        }
    }
}
