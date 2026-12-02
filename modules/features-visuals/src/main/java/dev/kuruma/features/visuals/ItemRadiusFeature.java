package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.Argb;
import dev.kuruma.render.WorldVolume;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** The placement or radius preview of style 4's recognised items in the local player's hands. */
public final class ItemRadiusFeature extends Feature implements WorldRender.Listener {

    enum ItemKind {
        DISORIENT(Items.ENDER_EYE, 'Я', 10.0),
        REVEAL(Items.SUGAR, 'Я', 10.0),
        FIRE_CHARGE(Items.FIRE_CHARGE, 'С', 10.0),
        AURA(Items.PHANTOM_MEMBRANE, 'У', 2.0),
        TRAP(Items.NETHERITE_SCRAP, 'А', 2.5),
        PLATE(Items.DRIED_KELP, 'П', 2.5);

        private final Item item;
        private final char marker;
        private final double radius;

        ItemKind(Item item, char marker, double radius) {
            this.item = item;
            this.marker = marker;
            this.radius = radius;
        }

        boolean matches(ItemStack stack) {
            return stack.is(item) && stack.getHoverName().getString().toUpperCase(Locale.ROOT).indexOf(marker) >= 0;
        }
    }

    private static final ItemKind[] KINDS = ItemKind.values();
    private static final double RING_LIFT = 0.10;
    private static final double TRAP_LIFT = 2.125;
    private static final double PLATE_HALF_DEPTH = 0.75;

    private final GroupSetting items = settings().group("items", true, true);
    private final BooleanSetting[] previews = new BooleanSetting[KINDS.length];
    private final ColorSetting occupiedColor = settings().color("color", 0xC800FF00);
    private final FloatSetting width = settings().steppedFloat("linewidth", 2.0f, 0.5f, 6.0f, 0.5f);
    private final FloatSetting smoothing = settings().when(() -> items.get() && previews[ItemKind.PLATE.ordinal()].get())
        .steppedFloat("smoothing", 12.0f, 4.0f, 24.0f, 1.0f);

    private final WorldVolume volume = new WorldVolume();
    private final List<AbstractClientPlayer> nearby = new ArrayList<>();
    private WorldRender renderer;
    private LocalPlayer local;
    private ClientLevel level;
    private ItemKind active;
    private Plate previousPlate;
    private Plate plate;

    public ItemRadiusFeature() {
        super("itemradius", FeatureCategory.VISUALS);
        var choices = settings().in(items);
        for (int index = 0; index < KINDS.length; index++) {
            previews[index] = choices.bool(KINDS[index].name().toLowerCase(Locale.ROOT), true);
        }
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        renderer = services.require(WorldRender.class);
        renderer.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (renderer != null) {
            renderer.removeListener(this);
            renderer = null;
        }
        clear();
    }

    private void clear() {
        local = null;
        level = null;
        active = null;
        previousPlate = null;
        plate = null;
        nearby.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null || mc.level == null || mc.getCameraEntity() != player) {
            clear();
            return;
        }
        if (player != local || level != mc.level) {
            clear();
            local = player;
            level = mc.level;
        }

        active = held(player.getMainHandItem(), player.getOffhandItem());
        if (active == null) {
            previousPlate = null;
            plate = null;
            nearby.clear();
            return;
        }
        if (active == ItemKind.PLATE) {
            Plate next = aimPlate(player, level);
            previousPlate = plate == null ? next : plate;
            float weight = (float) -Math.expm1(-smoothing.get() * 0.05f);
            plate = plate == null ? next : plate.approach(next, weight);
        } else {
            previousPlate = null;
            plate = null;
        }
        Vec3 center = plate == null ? player.position().add(0.0, active == ItemKind.TRAP ? TRAP_LIFT : RING_LIFT, 0.0)
            : plate.center();
        collectVisiblePlayers(center, active.radius);
    }

    private ItemKind held(ItemStack main, ItemStack off) {
        if (!items.get()) {
            return null;
        }
        for (int index = 0; index < KINDS.length; index++) {
            if (previews[index].get() && (KINDS[index].matches(main) || KINDS[index].matches(off))) {
                return KINDS[index];
            }
        }
        return null;
    }

    private void collectVisiblePlayers(Vec3 center, double radius) {
        nearby.clear();
        var players = level.players();
        for (int index = 0; index < players.size(); index++) {
            var other = players.get(index);
            if (other != local && !other.isInvisible() && !other.isInvisibleTo(local) && !other.isSpectator()
                && !ClientEntities.fakePlayer(other) && MarkRange.within(local.distanceToSqr(other)) && local.hasLineOfSight(other)
                && other.distanceToSqr(center) <= radius * radius) {
                nearby.add(other);
            }
        }
    }

    private boolean occupied(WorldRender.Context context) {
        for (int index = 0; index < nearby.size(); index++) {
            var player = nearby.get(index);
            if (!player.isRemoved() && context.frustum().isVisible(player.getBoundingBox())) {
                return true;
            }
        }
        return false;
    }

    private static Plate aimPlate(LocalPlayer player, ClientLevel world) {
        Vec3 eye = player.getEyePosition();
        Vec3 limit = eye.add(player.getLookAngle().scale(4.0));
        var hit = world.clip(new ClipContext(eye, limit, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (hit.getType() == HitResult.Type.MISS) {
            return new Plate(limit, -player.getYRot(), 0.0f);
        }
        Direction face = hit.getDirection();
        Vec3 center = Vec3.atCenterOf(hit.getBlockPos()).add(face.getStepX() * 0.75, face.getStepY() * 0.75,
            face.getStepZ() * 0.75);
        float yaw = switch (face) {
            case EAST -> 90.0f;
            case WEST -> -90.0f;
            case NORTH -> 180.0f;
            case SOUTH -> 0.0f;
            case UP, DOWN -> -player.getYRot();
        };
        float pitch = face == Direction.UP ? 90.0f : face == Direction.DOWN ? -90.0f : 0.0f;
        return new Plate(center, yaw, pitch);
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft mc = Minecraft.getInstance();
        if (active == null || mc.player != local || mc.level != level || mc.getCameraEntity() != local) {
            return;
        }
        float frame = context.partialTick();
        boolean occupied = occupied(context);
        int edge = occupied ? occupiedColor.get() : 0xFFFFFFFF;
        float lineWidth = width.get();
        if (active == ItemKind.PLATE) {
            Vec3 from = previousPlate.center();
            Vec3 to = plate.center();
            volume.box(context, Mth.lerp(frame, from.x, to.x), Mth.lerp(frame, from.y, to.y), Mth.lerp(frame, from.z, to.z),
                Mth.rotLerp(frame, previousPlate.yaw(), plate.yaw()), Mth.rotLerp(frame, previousPlate.pitch(), plate.pitch()),
                2.0, 2.0, PLATE_HALF_DEPTH, lineWidth, edge, occupied ? Argb.fade(edge, 0.15f) : 0);
            return;
        }
        double x = Mth.lerp(frame, local.xo, local.getX());
        double y = Mth.lerp(frame, local.yo, local.getY());
        double z = Mth.lerp(frame, local.zo, local.getZ());
        if (active == ItemKind.TRAP) {
            volume.box(context, x, y + TRAP_LIFT, z, 0.0f, 0.0f, 2.0, 2.0, 2.0, lineWidth, edge, 0);
        } else {
            volume.disc(context, x, y + RING_LIFT, z, active.radius, lineWidth, edge,
                occupied ? Argb.fade(edge, 0.12f) : 0);
        }
    }

    private record Plate(Vec3 center, float yaw, float pitch) {

        Plate approach(Plate next, float weight) {
            return new Plate(center.lerp(next.center(), weight), Mth.rotLerp(weight, yaw, next.yaw()),
                Mth.rotLerp(weight, pitch, next.pitch()));
        }
    }
}
