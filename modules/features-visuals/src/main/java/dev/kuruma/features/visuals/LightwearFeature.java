package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.visuals.lightwear.AuraShapes;
import dev.kuruma.features.visuals.lightwear.BackShapes;
import dev.kuruma.features.visuals.lightwear.CrownShapes;
import dev.kuruma.features.visuals.lightwear.WearMesh;
import dev.kuruma.features.visuals.lightwear.WearTube;
import dev.kuruma.features.visuals.lightwear.Wearer;
import dev.kuruma.render.WorldPipelines;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Pose;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Worn light: a crown, something on the back and an aura, drawn from geometry on one's own player
 * only (ADR-0191). Each of the nine shapes is an item of the cosmetics menu in its category
 * (crowns, backs, auras); one per slot is worn, and which one is kept in the slot's setting. All
 * shapes share a colour, a size and a clock speed.
 *
 * <p>The shapes stand upright in the wearer's body frame, feet at the origin, turned with the
 * body; a crown follows the body's turn a little late (7.5 per second of the remaining angle).
 * Speed and a fresh hurt open the back pieces and push the aura out. Each frame the geometry is
 * worked out once per slot, with the viewer's position for its shading, and drawn in three layers:
 * a translucent body that writes depth, a translucent sheet that does not, and added light.
 */
public final class LightwearFeature extends Feature {

    /** The crowns: drawn over the head. */
    public enum Crown { NONE, HALO, ORBIT, SPIRES }

    /** What is worn on the back. */
    public enum Back { NONE, KAGUNE, SERAPH, TENDRILS }

    /** What circles the wearer. */
    public enum Aura { NONE, SHARDS, EMBERS, RUNES }

    private static final float CROWN_CHASE = 7.5f;
    private static final float LONGEST_FRAME = 0.05f;
    private static final float MODEL_SCALE = 0.9375f;
    private static final float MODEL_LIFT = 1.501f;

    private final EnumSetting<Crown> crown = settings().enumValue("crown", Crown.class, Crown.NONE);
    private final EnumSetting<Back> back = settings().enumValue("back", Back.class, Back.NONE);
    private final EnumSetting<Aura> aura = settings().enumValue("aura", Aura.class, Aura.NONE);
    private final GroupSetting colors = settings().group("colors");
    private final BooleanSetting clientColor = settings().in(colors).bool("clientcolor", false);
    private final ColorSetting color = settings().in(colors).when(() -> !clientColor.get()).color("color", 0xFFAFC6FF);
    private final FloatSetting size = settings().steppedFloat("size", 1.0f, 0.6f, 1.5f, 0.05f);
    private final FloatSetting speed = settings().steppedFloat("speed", 1.0f, 0.2f, 3.0f, 0.05f);

    private final Target world = new Target();
    private final Target doll = new Target();
    private final Wearer wearer = new Wearer();
    private final Quaternionf turn = new Quaternionf();
    private final Matrix4f inverse = new Matrix4f();
    private ClientTheme theme;
    private float clock;
    private long clockNanos;

    public LightwearFeature() {
        super("lightwear", FeatureCategory.VISUALS);
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var cosmetics = services.require(Cosmetics.class);
        List<Setting<?>> shared = List.of(colors, size, speed);
        for (Crown option : Crown.values()) {
            if (option != Crown.NONE) {
                offer(cosmetics, "crowns", option.name(), shared, () -> crown.value() == option,
                    on -> crown.set(on ? option : crown.value() == option ? Crown.NONE : crown.value()), Slot.CROWN);
            }
        }
        for (Back option : Back.values()) {
            if (option != Back.NONE) {
                offer(cosmetics, "backs", option.name(), shared, () -> back.value() == option,
                    on -> back.set(on ? option : back.value() == option ? Back.NONE : back.value()), Slot.BACK);
            }
        }
        for (Aura option : Aura.values()) {
            if (option != Aura.NONE) {
                offer(cosmetics, "auras", option.name(), shared, () -> aura.value() == option,
                    on -> aura.set(on ? option : aura.value() == option ? Aura.NONE : aura.value()), Slot.AURA);
            }
        }
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        theme = null;
    }

    private void offer(Cosmetics cosmetics, String category, String option, List<Setting<?>> shared,
                       BooleanSupplier worn, Consumer<Boolean> wear, Slot slot) {
        String id = "lightwear_" + option.toLowerCase(Locale.ROOT);
        cosmetics.register(new Cosmetics.Category(category, "cosmetics.category." + category),
            new Cosmetics.Item(id, "cosmetics." + id, "cosmetics." + id + ".desc", shared, worn, wear,
                (pose, collector, light, state, model) -> {
                    if (worn.getAsBoolean()) {
                        submit(world, slot, pose, collector, state, model);
                    }
                },
                (pose, collector, light, state, model) -> {
                    if (worn.getAsBoolean()) {
                        submit(doll, slot, pose, collector, state, model);
                    }
                }));
    }

    private void submit(Target target, Slot slot, PoseStack pose, SubmitNodeCollector collector, AvatarRenderState state,
                        PlayerModel model) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || target == world && state.id != player.getId()) {
            return;
        }
        long now = Util.getNanos();
        float delta = target.tick(now);
        advanceClock(now);
        read(player);
        pose.pushPose();
        // Back out of the model frame (lift, model scale, upside-down flip), turn the half turn the
        // renderer adds, and undo the entity scale: what is left is the body frame.
        pose.translate(0.0f, MODEL_LIFT, 0.0f);
        pose.scale(-1.0f / MODEL_SCALE, -1.0f / MODEL_SCALE, 1.0f / MODEL_SCALE);
        pose.mulPose(turn.rotationY((float) Math.PI));
        if (state.scale != 0.0f && state.scale != 1.0f) {
            pose.scale(1.0f / state.scale, 1.0f / state.scale, 1.0f / state.scale);
        }
        Vector3f eye = inverse.set(pose.last().pose()).invert().transformPosition(target.eye.set(0.0f, 0.0f, 0.0f));
        Part part = target.parts[slot.ordinal()];
        part.mesh.clear(eye);
        switch (slot) {
            case CROWN -> {
                target.chase(state.bodyRot, delta);
                part.mesh.turn((float) Math.toRadians(state.bodyRot - target.crownYaw));
                switch (crown.value()) {
                    case HALO -> part.crowns.halo(wearer);
                    case ORBIT -> part.crowns.orbit(wearer);
                    case SPIRES -> part.crowns.spires(wearer);
                    case NONE -> { }
                }
            }
            case BACK -> {
                switch (back.value()) {
                    case KAGUNE -> part.backs.kagune(wearer);
                    case SERAPH -> part.backs.seraph(wearer);
                    case TENDRILS -> part.backs.tendrils(wearer);
                    case NONE -> { }
                }
            }
            case AURA -> {
                switch (aura.value()) {
                    case SHARDS -> part.auras.shards(wearer);
                    case EMBERS -> part.auras.embers(wearer);
                    case RUNES -> part.auras.runes(wearer);
                    case NONE -> { }
                }
            }
        }
        part.submit(pose, collector);
        pose.popPose();
    }

    /** One clock for every target: when the world and the menu doll both draw in a frame, it still runs at real time. */
    private void advanceClock(long now) {
        float delta = clockNanos == 0L ? 0.0f : Math.min(LONGEST_FRAME, (now - clockNanos) / 1.0e9f);
        clockNanos = now;
        clock += delta * speed.get();
    }

    private void read(LocalPlayer player) {
        wearer.time = clock;
        wearer.size = size.get();
        wearer.rgb = (clientColor.get() && theme != null ? theme.accent() : color.get()) & 0xFFFFFF;
        double dx = player.getX() - player.xo;
        double dz = player.getZ() - player.zo;
        wearer.speed((float) Math.sqrt(dx * dx + dz * dz) * 20.0f);
        wearer.hurt = player.hurtTime / (float) Math.max(1, player.hurtDuration);
        Pose bodyPose = player.getPose();
        boolean lying = bodyPose == Pose.SWIMMING || bodyPose == Pose.FALL_FLYING || bodyPose == Pose.SLEEPING
            || bodyPose == Pose.SPIN_ATTACK;
        wearer.height = lying ? player.getDimensions(Pose.STANDING).height() : player.getBbHeight();
        wearer.sneaking = player.isShiftKeyDown();
    }

    private enum Slot { CROWN, BACK, AURA }

    /** The world player or the menu doll: its own crown turn and one set of geometry per slot. */
    private static final class Target {
        final Part[] parts = {new Part(), new Part(), new Part()};
        final Vector3f eye = new Vector3f();
        float crownYaw;
        boolean crownPlaced;
        long lastNanos;

        float tick(long now) {
            float delta = lastNanos == 0L ? 0.0f : Math.min(LONGEST_FRAME, (now - lastNanos) / 1.0e9f);
            lastNanos = now;
            return delta;
        }

        void chase(float bodyYaw, float delta) {
            if (!crownPlaced) {
                crownYaw = bodyYaw;
                crownPlaced = true;
            }
            crownYaw += Mth.wrapDegrees(bodyYaw - crownYaw) * Math.min(1.0f, delta * CROWN_CHASE);
        }
    }

    /** The geometry of one slot and the three draws that hand it to the game. */
    private static final class Part {
        final WearMesh mesh = new WearMesh();
        final WearTube tube = new WearTube(mesh);
        final CrownShapes crowns = new CrownShapes(mesh, tube);
        final BackShapes backs = new BackShapes(mesh, tube);
        final AuraShapes auras = new AuraShapes(mesh, tube);
        final SubmitNodeCollector.CustomGeometryRenderer solid = (pose, consumer) -> mesh.emit(WearMesh.Layer.SOLID, pose, consumer);
        final SubmitNodeCollector.CustomGeometryRenderer sheet = (pose, consumer) -> mesh.emit(WearMesh.Layer.SHEET, pose, consumer);
        final SubmitNodeCollector.CustomGeometryRenderer glow = (pose, consumer) -> mesh.emit(WearMesh.Layer.GLOW, pose, consumer);

        void submit(PoseStack pose, SubmitNodeCollector collector) {
            if (mesh.vertices(WearMesh.Layer.SOLID) > 0) {
                collector.submitCustomGeometry(pose, WorldPipelines.TRANSLUCENT_QUADS_DEPTH, solid);
            }
            if (mesh.vertices(WearMesh.Layer.SHEET) > 0) {
                collector.submitCustomGeometry(pose, WorldPipelines.TRANSLUCENT_QUADS, sheet);
            }
            if (mesh.vertices(WearMesh.Layer.GLOW) > 0) {
                collector.submitCustomGeometry(pose, WorldPipelines.GLOW_QUADS, glow);
            }
        }
    }
}
