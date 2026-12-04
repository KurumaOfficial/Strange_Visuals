package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.world.item.WindChargeItem;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

/** A local, depth-tested preview of the flight of the held projectile. */
public final class TrajectoriesFeature extends Feature implements WorldRender.Listener {

    static final double RANGE = MarkRange.BLOCKS;
    private static final int MAX_TICKS = 60;
    private static final int RING_STEPS = 32;
    private static final double RING_RADIUS = 0.5;
    private static final int PATH_COLOR = 0xE0FFFFFF;

    /** The standard look, or the ninth style's: a coloured path and a filled disc where it lands. */
    public enum Variant { STYLE1, STYLE9 }

    static final float DISC_RADIUS = 0.25f;
    static final int DISC_ALPHA = 60;

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final BooleanSetting landing = settings().when(this::style1).bool("landing", true);
    private final ColorSetting color = settings().when(() -> style1() && landing.get()).color("landingcolor", 0xFF83C5FF);
    /** Which of the four launchers of the seventh style's Predicts have their path drawn (ADR-0402). */
    private final GroupSetting weapons = settings().group("weapons");
    private final BooleanSetting crossbow = settings().in(weapons).bool("weaponcrossbow", true);
    private final BooleanSetting bow = settings().in(weapons).bool("weaponbow", true);
    private final BooleanSetting pearl = settings().in(weapons).bool("weaponpearl", true);
    private final BooleanSetting trident = settings().in(weapons).bool("weapontrident", true);
    private final GroupSetting style9Group = settings().when(this::style9).group("style9trajectory");
    private final FloatSetting style9PathWidth = settings().in(style9Group).steppedFloat("style9pathwidth", 1.6f, 1.0f, 4.0f, 0.1f);
    private final ColorSetting style9PathColor = settings().in(style9Group).color("style9pathcolor", 0xFFFFFFFF);
    private final FloatSetting style9RingWidth = settings().in(style9Group).steppedFloat("style9ringwidth", 1.7f, 1.0f, 4.0f, 0.1f);
    private final ColorSetting style9RingColor = settings().in(style9Group).color("style9ringcolor", 0xFFC794F4);

    public TrajectoriesFeature() {
        super("trajectories", FeatureCategory.VISUALS);
    }

    private boolean style1() {
        return variant.value() == Variant.STYLE1;
    }

    private boolean style9() {
        return variant.value() == Variant.STYLE9;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(WorldRender.class).addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(WorldRender.class).removeListener(this);
    }

    @Override
    public void render(WorldRender.Context context) {
        var mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null || mc.level == null || mc.getCameraEntity() != player
            || !player.isAlive() || player.isSpectator() || mc.showOnlyReducedInfo()) {
            return;
        }
        Launch launch = launch(player);
        if (launch == null) {
            return;
        }

        float partial = context.partialTick();
        Vec3 origin = player.getEyePosition(partial);
        Vec3 shot = origin.add(0, launch.flight().eyeOffset, 0);
        Vec3 movement = player.getKnownMovement();
        Vec3 velocity = direction(player.getViewXRot(partial), player.getViewYRot(partial), launch.pitchOffset())
            .scale(launch.speed()).add(movement.x, player.onGround() ? 0 : movement.y, movement.z);
        drawFlight(context, mc.level, origin, shot, velocity, launch.flight());
    }

    private void drawFlight(WorldRender.Context context, ClientLevel level, Vec3 eye, Vec3 start,
                            Vec3 velocity, Flight flight) {
        Vec3 camera = context.camera();
        var pose = context.pose().last();
        var lines = context.buffers().getBuffer(RenderTypes.linesTranslucent());
        double remaining = RANGE - start.distanceTo(eye);
        Vec3 point = start;
        for (int tick = 0; tick < MAX_TICKS && remaining > 1e-6; tick++) {
            var block = BlockPos.containing(point);
            if (!loaded(level, block)) {
                return;
            }
            boolean water = flight != Flight.WIND && level.getFluidState(block).is(FluidTags.WATER);
            Vec3 motion = flight.beforeMove ? flight.accelerate(velocity, water) : velocity;
            double speed = motion.length();
            double travel = Math.min(remaining, speed);
            if (travel > 1e-6) {
                Vec3 next = point.add(motion.scale(travel / speed));
                if (!loaded(level, BlockPos.containing(next))) {
                    return;
                }
                BlockHitResult hit = clip(level, point, next);
                boolean impact = hit.getType() == HitResult.Type.BLOCK;
                Vec3 end = impact ? hit.getLocation() : next;
                // Keep the near clipping plane clear when the wind charge starts at the camera itself.
                if (tick == 0 && camera.distanceToSqr(point) < 0.2 * 0.2) {
                    point = point.lerp(end, Math.min(1.0, 0.2 / travel));
                }
                if (point.distanceToSqr(end) > 1e-8) {
                    segment(lines, pose, point, end, camera, style9() ? style9PathColor.get() : PATH_COLOR,
                        style9() ? style9PathWidth.get() : 1.6f);
                }
                if (impact && style9()) {
                    var face = hit.getDirection();
                    Vec3 surface = end.add(face.getStepX() * 0.01, face.getStepY() * 0.01, face.getStepZ() * 0.01);
                    if (clip(level, eye, surface).getType() == HitResult.Type.MISS) {
                        drawDisc(context, pose, surface, camera, face.getAxis());
                    }
                    return;
                }
                if (impact) {
                    if (landing.get() && color.get() >>> 24 != 0) {
                        var face = hit.getDirection();
                        Vec3 surface = end.add(face.getStepX() * 0.01, face.getStepY() * 0.01, face.getStepZ() * 0.01);
                        if (clip(level, eye, surface).getType() == HitResult.Type.MISS) {
                            drawRing(lines, pose, surface, camera, face.getAxis(), color.get());
                        }
                    }
                    return;
                }
                remaining -= travel;
                point = next;
            }
            velocity = flight.beforeMove ? motion : flight.accelerate(motion, water);
        }
    }

    private static BlockHitResult clip(ClientLevel level, Vec3 from, Vec3 to) {
        return level.clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE,
            CollisionContext.empty()));
    }

    private static boolean loaded(ClientLevel level, BlockPos block) {
        return level.hasChunk(SectionPos.blockToSectionCoord(block.getX()), SectionPos.blockToSectionCoord(block.getZ()));
    }

    private Launch launch(LocalPlayer player) {
        if (player.isUsingItem()) {
            return launch(player, player.getUseItem());
        }
        Launch main = launch(player, player.getMainHandItem());
        return main != null ? main : launch(player, player.getOffhandItem());
    }

    private Launch launch(LocalPlayer player, ItemStack item) {
        if (item.isEmpty() || player.getCooldowns().isOnCooldown(item)) {
            return null;
        }
        if (item.is(Items.ENDER_PEARL)) {
            return !pearl.get() ? null : new Launch(Flight.THROWN, EnderpearlItem.PROJECTILE_SHOOT_POWER, 0);
        }
        if (item.is(Items.SNOWBALL)) {
            return new Launch(Flight.THROWN, SnowballItem.PROJECTILE_SHOOT_POWER, 0);
        }
        if (item.is(Items.EGG) || item.is(Items.BLUE_EGG) || item.is(Items.BROWN_EGG)) {
            return new Launch(Flight.THROWN, 1.5, 0);
        }
        if (item.getItem() instanceof ThrowablePotionItem) {
            return new Launch(Flight.POTION, ThrowablePotionItem.PROJECTILE_SHOOT_POWER, -20);
        }
        if (item.is(Items.WIND_CHARGE)) {
            return new Launch(Flight.WIND, WindChargeItem.PROJECTILE_SHOOT_POWER, 0);
        }
        if (item.is(Items.CROSSBOW)) {
            if (!crossbow.get()) {
                return null;
            }
            var projectiles = item.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
            return projectiles.isEmpty() || projectiles.contains(Items.FIREWORK_ROCKET) ? null : new Launch(Flight.ARROW, 3.15, 0);
        }
        if (player.getUseItem() != item) {
            return null;
        }
        if (item.is(Items.BOW) && bow.get() && !player.getProjectile(item).isEmpty()) {
            float pull = BowItem.getPowerForTime(player.getTicksUsingItem());
            return pull >= 0.1f ? new Launch(Flight.ARROW, pull * 3.0, 0) : null;
        }
        if (item.is(Items.TRIDENT) && trident.get() && player.getTicksUsingItem() >= 10
            && EnchantmentHelper.getTridentSpinAttackStrength(item, player) <= 0) {
            return new Launch(Flight.TRIDENT, 2.5, 0);
        }
        return null;
    }

    static Vec3 direction(float pitch, float yaw, float pitchOffset) {
        double p = Math.toRadians(pitch);
        double y = Math.toRadians(yaw);
        double horizontal = Mth.cos(p);
        return new Vec3(-Mth.sin(y) * horizontal, -Mth.sin(Math.toRadians(pitch + pitchOffset)),
            Mth.cos(y) * horizontal).normalize();
    }

    private static void drawRing(VertexConsumer lines, PoseStack.Pose pose, Vec3 center, Vec3 camera,
                                 Direction.Axis axis, int color) {
        Vec3 previous = ringPoint(center, axis, 0.0);
        for (int i = 1; i <= RING_STEPS; i++) {
            var next = ringPoint(center, axis, i * Math.TAU / RING_STEPS);
            segment(lines, pose, previous, next, camera, color, 1.7f);
            previous = next;
        }
    }

    /** A translucent disc with a ring round it, flat on the face the flight ends on. */
    private void drawDisc(WorldRender.Context context, PoseStack.Pose pose, Vec3 center,
                          Vec3 camera, Direction.Axis axis) {
        int rgb = style9RingColor.get();
        int fill = (rgb & 0x00FFFFFF) | Math.round(DISC_ALPHA * (rgb >>> 24) / 255.0f) << 24;
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
        Vec3 middle = center.subtract(camera);
        Vec3 previous = ringPoint(center, axis, 0.0, DISC_RADIUS).subtract(camera);
        for (int i = 1; i <= RING_STEPS; i++) {
            Vec3 next = ringPoint(center, axis, i * Math.TAU / RING_STEPS, DISC_RADIUS).subtract(camera);
            quads.addVertex(pose, (float) middle.x, (float) middle.y, (float) middle.z).setColor(fill);
            quads.addVertex(pose, (float) previous.x, (float) previous.y, (float) previous.z).setColor(fill);
            quads.addVertex(pose, (float) next.x, (float) next.y, (float) next.z).setColor(fill);
            quads.addVertex(pose, (float) middle.x, (float) middle.y, (float) middle.z).setColor(fill);
            previous = next;
        }
        VertexConsumer ring = context.buffers().getBuffer(RenderTypes.linesTranslucent());
        Vec3 last = ringPoint(center, axis, 0.0, DISC_RADIUS);
        for (int i = 1; i <= RING_STEPS; i++) {
            Vec3 next = ringPoint(center, axis, i * Math.TAU / RING_STEPS, DISC_RADIUS);
            segment(ring, pose, last, next, camera, rgb, style9RingWidth.get());
            last = next;
        }
    }

    private static Vec3 ringPoint(Vec3 center, Direction.Axis axis, double angle) {
        return ringPoint(center, axis, angle, RING_RADIUS);
    }

    private static Vec3 ringPoint(Vec3 center, Direction.Axis axis, double angle, double radius) {
        double u = Mth.cos(angle) * radius;
        double v = Mth.sin(angle) * radius;
        return switch (axis) {
            case X -> center.add(0, u, v);
            case Y -> center.add(u, 0, v);
            case Z -> center.add(u, v, 0);
        };
    }

    private static void segment(VertexConsumer lines, PoseStack.Pose pose, Vec3 from, Vec3 to, Vec3 camera,
                                int color, float width) {
        WorldDraw.line(lines, pose, from.x - camera.x, from.y - camera.y, from.z - camera.z,
            to.x - camera.x, to.y - camera.y, to.z - camera.z, color, width);
    }

    enum Flight {
        THROWN(0.03, 0.8, -0.1, true),
        POTION(0.05, 0.8, -0.1, true),
        ARROW(0.05, 0.6, -0.1, false),
        TRIDENT(0.05, 0.99, -0.1, false),
        WIND(0, 1, 0, false);

        private final double gravity;
        private final double waterDrag;
        private final double eyeOffset;
        private final boolean beforeMove;

        Flight(double gravity, double waterDrag, double eyeOffset, boolean beforeMove) {
            this.gravity = gravity;
            this.waterDrag = waterDrag;
            this.eyeOffset = eyeOffset;
            this.beforeMove = beforeMove;
        }

        Vec3 accelerate(Vec3 motion, boolean water) {
            double drag = water ? waterDrag : this == WIND ? 1.0 : 0.99;
            return beforeMove ? motion.add(0, -gravity, 0).scale(drag) : motion.scale(drag).add(0, -gravity, 0);
        }
    }

    private record Launch(Flight flight, double speed, float pitchOffset) {}
}
