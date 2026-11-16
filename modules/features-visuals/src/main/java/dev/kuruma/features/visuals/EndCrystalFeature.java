package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.CrystalLook;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's EndCrystal: end crystals drawn glowing in the accent or custom colours (one
 * colour, or each part its own as the colours run round), any of their three spinning parts left
 * out, larger or smaller, faster or slower, raised or lowered; and a broken crystal swells and fades
 * where it stood. Vanilla's beam stays.
 */
public final class EndCrystalFeature extends Feature implements CrystalLook, WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    public enum Part { OUTER_GLASS, INNER_GLASS, CUBE }

    private static final WorldTexture TEXTURE = WorldTexture.classpath("/assets/kuruma/textures/endcrystal/alt_crystal.png");
    private static final int FULL_BRIGHT = 15728880;
    private static final long FORGET_MILLIS = 1000;

    private final GroupSetting colors = settings().group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting modelGroup = settings().group("model");
    private final MultiSelectSetting<Part> parts = settings().in(modelGroup).multiSelect("modelparts", Part.class,
        List.of(Part.values()), List.of(Part.values()));
    private final FloatSetting yOffset = settings().in(modelGroup).floating("yoffset", 0, -2, 2);
    private final FloatSetting size = settings().in(modelGroup).floating("size", 2, 0.5f, 3);
    private final GroupSetting animations = settings().group("animations");
    private final FloatSetting animationSpeed = settings().in(animations).floating("animationspeed", 1, 0.1f, 3);
    private final FloatSetting breakDuration = settings().in(animations).floating("breakduration", 1, 0.1f, 3);
    private final FloatSetting breakScale = settings().in(animations).floating("breakscalemultiplier", 0.5f, 0, 2);

    /** Each drawn crystal's last part poses, by where it stands, for its break. */
    private final Map<Vec3, Snapshot> seen = new HashMap<>();
    private final List<Phantom> phantoms = new ArrayList<>();
    private final PoseStack scratch = new PoseStack();
    private EndCrystalModel model;
    private Overrides overrides;
    private WorldRender world;
    private ClientTheme theme;

    public EndCrystalFeature() {
        super("endcrystal", FeatureCategory.OTHER);
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        overrides = services.require(Overrides.class);
        world = services.require(WorldRender.class);
        overrides.set(OverrideSlots.CRYSTAL_LOOK, this);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.CRYSTAL_LOOK);
        }
        if (world != null) {
            world.removeListener(this);
        }
        overrides = null;
        world = null;
        seen.clear();
        phantoms.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        overrides.set(OverrideSlots.CRYSTAL_LOOK, this);
        long now = System.currentTimeMillis();
        seen.values().removeIf(snapshot -> now - snapshot.at > FORGET_MILLIS);
    }

    private RenderType type() {
        Identifier id = TEXTURE.id();
        return id == null ? null : RenderTypes.beaconBeam(id, true);
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    /** A part's colour, {@code offset} degrees round the colours when each part has its own. */
    private int color(int[] palette, int offset, long now) {
        if (palette == null) {
            return theme.accent() | 0xFF000000;
        }
        if (colorAnimation.value() == ColorAnimation.WAVE) {
            return ColorCycles.wave(palette, now);
        }
        return ColorCycles.around(palette, offset, now);
    }

    /** Vanilla's scale, with the reference's size and height. */
    private void place(PoseStack pose, float scale) {
        pose.translate(0, yOffset.get(), 0);
        pose.scale(scale, scale, scale);
        pose.translate(0, -0.5f, 0);
    }

    @Override
    public void submit(EndCrystalRenderState state, PoseStack pose, SubmitNodeCollector collector, EndCrystalModel crystalModel,
                       int light) {
        RenderType type = type();
        if (type == null) {
            return;
        }
        model = crystalModel;
        Vec3 at = new Vec3(state.x, state.y, state.z);
        float age = state.ageInTicks * animationSpeed.get();
        boolean bottom = state.showsBottom;
        int[] palette = palette();
        boolean cornered = palette != null && colorAnimation.value() == ColorAnimation.VERTEX;
        int offset = (int) ((state.x + state.y + state.z) * 100) % 360;
        pose.pushPose();
        place(pose, size.get());
        // Drawn when the frame's entities are: the model is shared, so it is posed right then.
        collector.submitCustomGeometry(pose, type, (drawPose, consumer) -> {
            float savedAge = state.ageInTicks;
            state.ageInTicks = age;
            state.showsBottom = bottom;
            crystalModel.setupAnim(state);
            state.ageInTicks = savedAge;
            seen.put(at, new Snapshot(crystalModel, System.currentTimeMillis()));
            scratch.last().set(drawPose);
            draw(scratch, consumer, crystalModel, light, palette, cornered, offset, 1, System.currentTimeMillis());
        });
        pose.popPose();
    }

    /**
     * The model's parts, each left out as chosen; one colour for all, or each part its own (the
     * reference then draws every part's own cubes in turn).
     */
    private void draw(PoseStack pose, VertexConsumer consumer, EndCrystalModel crystal, int light, int[] palette,
                      boolean cornered, int offset, float alpha, long now) {
        boolean outer = parts.contains(Part.OUTER_GLASS);
        boolean inner = parts.contains(Part.INNER_GLASS);
        boolean cube = parts.contains(Part.CUBE);
        int overlay = OverlayTexture.NO_OVERLAY;
        crystal.base.visible = true;
        if (!cornered) {
            crystal.outerGlass.skipDraw = !outer;
            crystal.innerGlass.skipDraw = !inner;
            crystal.cube.visible = cube;
            crystal.root().render(pose, consumer, light, overlay, fade(color(palette, offset, now), alpha));
        } else {
            crystal.base.render(pose, consumer, light, overlay, fade(color(palette, offset, now), alpha));
            crystal.innerGlass.visible = false;
            if (outer) {
                crystal.outerGlass.render(pose, consumer, light, overlay, fade(color(palette, offset + 90, now), alpha));
            }
            crystal.innerGlass.visible = true;
            crystal.cube.visible = false;
            if (inner) {
                pose.pushPose();
                crystal.outerGlass.translateAndRotate(pose);
                crystal.innerGlass.render(pose, consumer, light, overlay, fade(color(palette, offset + 180, now), alpha));
                pose.popPose();
            }
            crystal.cube.visible = true;
            if (cube) {
                pose.pushPose();
                crystal.outerGlass.translateAndRotate(pose);
                crystal.innerGlass.translateAndRotate(pose);
                crystal.cube.render(pose, consumer, light, overlay, fade(color(palette, offset + 270, now), alpha));
                pose.popPose();
            }
        }
        crystal.outerGlass.skipDraw = false;
        crystal.innerGlass.skipDraw = false;
        crystal.innerGlass.visible = true;
        crystal.cube.visible = true;
    }

    private static int fade(int argb, float alpha) {
        return (int) ((argb >>> 24) * Math.clamp(alpha, 0, 1)) << 24 | argb & 0x00FFFFFF;
    }

    @Override
    public void removed(Entity crystal) {
        Vec3 at = crystal.position();
        Vec3 closest = null;
        double best = 0.1;
        for (Vec3 position : seen.keySet()) {
            double distance = position.distanceTo(at);
            if (distance < best) {
                best = distance;
                closest = position;
            }
        }
        if (closest != null) {
            phantoms.add(new Phantom(closest, seen.remove(closest), System.nanoTime(), (long) (600 / breakDuration.get())));
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        if (phantoms.isEmpty() || model == null) {
            return;
        }
        long nanos = System.nanoTime();
        phantoms.removeIf(phantom -> (nanos - phantom.born) / 1e6 >= phantom.millis);
        RenderType type = type();
        if (phantoms.isEmpty() || type == null) {
            return;
        }
        int[] palette = palette();
        boolean cornered = palette != null && colorAnimation.value() == ColorAnimation.VERTEX;
        long now = System.currentTimeMillis();
        Vec3 camera = context.camera();
        PoseStack pose = context.pose();
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (Phantom phantom : phantoms) {
            float t = (float) Math.min(1, (nanos - phantom.born) / 1e6 / phantom.millis);
            float progress = t * (2 - t);
            pose.pushPose();
            pose.translate(phantom.at.x - camera.x, phantom.at.y - camera.y, phantom.at.z - camera.z);
            place(pose, size.get() * (1 + breakScale.get() * progress));
            phantom.snapshot.apply(model);
            int offset = (int) ((phantom.at.x + phantom.at.y + phantom.at.z) * 100) % 360;
            draw(pose, consumer, model, FULL_BRIGHT, palette, cornered, offset, 1 - progress, now);
            pose.popPose();
        }
    }

    /** The posed parts of one crystal as last drawn. */
    private static final class Snapshot {
        final PartPose outer;
        final PartPose inner;
        final PartPose cube;
        final long at;

        Snapshot(EndCrystalModel model, long at) {
            outer = model.outerGlass.storePose();
            inner = model.innerGlass.storePose();
            cube = model.cube.storePose();
            this.at = at;
        }

        void apply(EndCrystalModel model) {
            model.outerGlass.loadPose(outer);
            model.innerGlass.loadPose(inner);
            model.cube.loadPose(cube);
        }
    }

    private record Phantom(Vec3 at, Snapshot snapshot, long born, long millis) {
    }
}
