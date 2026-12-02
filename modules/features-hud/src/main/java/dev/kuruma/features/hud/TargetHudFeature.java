package dev.kuruma.features.hud;

import dev.kuruma.api.anim.ParticleKind;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.TargetHudView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * The reference's TargetHud: the player under the crosshair, kept for {@code livetime} seconds
 * after looking away, or the player themself while the chat is open.
 */
public final class TargetHudFeature extends Feature implements TargetHudView {

    private static final EquipmentSlot[] EQUIPMENT = {
        EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND,
        EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD
    };

    private final GroupSetting appearance = settings().group("appearance");
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final EnumSetting<Style> style = settings().in(appearance).enumValue("style", Style.class, Style.DEFAULT);
    private final EnumSetting<DisplayMode> displayMode = settings().in(appearance)
        .enumValue("displaymode", DisplayMode.class, DisplayMode.TWO_D);
    private final FloatSetting liveTime = settings().floating("livetime", 1, 0, 5);
    private final GroupSetting display = settings().group("display");
    private final FloatSetting scale = settings().in(display).floating("scale", 1, 0.5f, 2);
    private final FloatSetting backAlpha = settings().in(display).floating("backalpha", 0.5f, 0, 1);
    private final BooleanSetting showEquipment = settings().in(display).bool("showequipment", true);
    private final BooleanSetting showUseProgress = settings().in(display).bool("showuseprogress", true);
    private final EnumSetting<Easing> easing = settings().in(display).enumValue("animationtype", Easing.class, Easing.DECELERATE);
    private final EnumSetting<Motion> motion = settings().in(display).enumValue("animationmode", Motion.class, Motion.BOTH);
    private final IntSetting speed = settings().in(display).integer("animationspeed", 200, 50, 500);
    private final GroupSetting position3d = settings().when(() -> displayMode.value() == DisplayMode.THREE_D).group("position3d");
    private final EnumSetting<Anchor> anchor = settings().in(position3d).enumValue("anchor3d", Anchor.class, Anchor.HEAD);
    private final FloatSetting xOffset = settings().in(position3d).floating("xoffset3d", 0, -100, 100);
    private final GroupSetting particleGroup = settings().group("particlegroup");
    private final BooleanSetting particles = settings().in(particleGroup).bool("particles", true);
    private final EnumSetting<SpawnAt> spawnAt = settings().in(particleGroup).enumValue("particlespawnloc", SpawnAt.class, SpawnAt.FACE);
    private final MultiSelectSetting<ParticleKind> kinds = settings().in(particleGroup).multiSelect("particlemode",
        ParticleKind.class, List.of(ParticleKind.values()), List.of());
    private final IntSetting count = settings().in(particleGroup).integer("particlecount", 7, 1, 20);
    private final FloatSetting size = settings().in(particleGroup).floating("particlesize", 6, 4, 10);
    private final FloatSetting particleSpeed = settings().in(particleGroup).floating("particlespeed", 3, 1, 10);
    private final FloatSetting maxRadius = settings().in(particleGroup).floating("particlemaxradius", 50, 20, 100);
    private final FloatSetting lifetime = settings().in(particleGroup).floating("particlelifetime", 2, 0.5f, 5);
    private final GroupSetting colorGroup = settings().group("particlecolor");
    private final EnumSetting<ParticleColors> colorMode =
        settings().in(colorGroup).enumValue("particlecolormode", ParticleColors.class, ParticleColors.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colorGroup)
        .when(() -> colorMode.value() == ParticleColors.CUSTOM).enumValue("particlecolorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting colors = settings().in(colorGroup).when(() -> colorMode.value() == ParticleColors.CUSTOM)
        .multiColor("particlecolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorCycle> cycle = settings().in(colorGroup)
        .when(() -> colorMode.value() == ParticleColors.CUSTOM).enumValue("particlecoloranimation", ColorCycle.class, ColorCycle.WAVE);
    private final GroupSetting network = settings().group("network");
    private final FloatSetting linkDistance = settings().in(network).floating("linkdistance", 50, 10, 150);
    private final IntSetting maxLinks = settings().in(network).integer("maxlinks", 3, 1, 10);

    private final List<ItemStack> equipment = new ArrayList<>();
    private Player target;
    private Player shown;
    private long lostAt;
    private boolean showing;
    private int hits;
    private int lastHurtTime;
    private boolean burst;
    private ItemStack usedItem = ItemStack.EMPTY;

    private final Vector3f point = new Vector3f();
    private WorldProjection projection;

    public TargetHudFeature() {
        super("targethud", FeatureCategory.HUD);
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        style6Blur.install(services);
    }

    @Override
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        projection = services.require(WorldProjection.class);
        services.require(Hud.class).show(HudElements.TARGET_HUD, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.TARGET_HUD);
        target = null;
        shown = null;
        showing = false;
    }

    private static boolean alive(Player player) {
        return player != null && player.isAlive() && !player.isDeadOrDying();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        Player previous = target;
        target = minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof Player player
            && alive(player) ? player : null;
        if (previous != null && target == null) {
            lostAt = System.currentTimeMillis();
        }
        Player display = target;
        if (display == null && shown != null && liveTime.get() > 0
            && System.currentTimeMillis() - lostAt < liveTime.get() * 1000 && alive(shown)) {
            display = shown;
        }
        if (display != null) {
            shown = display;
        }
        if (minecraft.screen instanceof ChatScreen && alive(minecraft.player)) {
            shown = minecraft.player;
            showing = true;
        } else {
            // In 3D the panel shows only while the player can see the target close by, as the reference.
            showing = display != null && (displayMode.value() == DisplayMode.TWO_D || seen(minecraft, display));
        }
        // The reference bursts only for a looked-at target; counting the previewed player too lets
        // the particle settings be tried in the chat screen.
        Player hurtSource = showing ? shown : null;
        if (hurtSource != null) {
            int hurt = hurtSource.hurtTime;
            if (hurt == 9 && !burst && hurt != lastHurtTime) {
                hits++;
                burst = true;
            }
            if (hurt == 8) {
                burst = false;
            }
            lastHurtTime = hurt;
        }
        equipment.clear();
        if (shown != null) {
            for (EquipmentSlot slot : EQUIPMENT) {
                ItemStack stack = shown.getItemBySlot(slot);
                if (!stack.isEmpty()) {
                    equipment.add(stack);
                }
            }
            if (!shown.getUseItem().isEmpty()) {
                usedItem = shown.getUseItem();
            }
        }
    }

    @Override
    public Style style() {
        return style.value();
    }

    @Override
    public boolean showEquipment() {
        return showEquipment.get();
    }

    @Override
    public boolean showUseProgress() {
        return showUseProgress.get();
    }

    @Override
    public float scale() {
        return scale.get();
    }

    @Override
    public float backAlpha() {
        return backAlpha.get();
    }

    @Override
    public Easing easing() {
        return easing.value();
    }

    @Override
    public Motion motion() {
        return motion.value();
    }

    @Override
    public int animationMillis() {
        return speed.get();
    }

    @Override
    public boolean showing() {
        return showing && shown != null;
    }

    @Override
    public boolean hasContent() {
        return shown != null && (displayMode.value() == DisplayMode.TWO_D || !Float.isNaN(worldCenterX()));
    }

    private static boolean seen(Minecraft minecraft, Player target) {
        return minecraft.player != null && minecraft.player.position().distanceTo(target.position()) <= 16
            && minecraft.player.hasLineOfSight(target);
    }

    @Override
    public boolean worldAnchored() {
        return displayMode.value() == DisplayMode.THREE_D;
    }

    private float partial() {
        return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
    }

    /**
     * The middle of the target's box on screen: its eight corners, grown by a tenth of a block,
     * projected; NaN unless the anchor point itself is in front of the camera.
     */
    @Override
    public float worldCenterX() {
        if (shown == null || projection == null) {
            return Float.NaN;
        }
        float partial = partial();
        Vec3 at = shown.getPosition(partial);
        AABB box = shown.getBoundingBox().move(at.x - shown.getX(), at.y - shown.getY(), at.z - shown.getZ())
            .inflate(0.1);
        if (!projection.project(at.x, at.y + anchorHeight(box.getYsize() - 0.2), at.z, point)) {
            return Float.NaN;
        }
        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        for (int corner = 0; corner < 8; corner++) {
            double x = (corner & 1) == 0 ? box.minX : box.maxX;
            double y = (corner & 2) == 0 ? box.minY : box.maxY;
            double z = (corner & 4) == 0 ? box.minZ : box.maxZ;
            if (projection.project(x, y, z, point)) {
                min = Math.min(min, point.x);
                max = Math.max(max, point.x);
            }
        }
        return min > max ? Float.NaN : (min + max) / 2 + xOffset.get();
    }

    @Override
    public float worldCenterY(float height) {
        if (shown == null || projection == null) {
            return Float.NaN;
        }
        Vec3 at = shown.getPosition(partial());
        if (!projection.project(at.x, at.y + anchorHeight(shown.getBoundingBox().getYsize()), at.z, point)) {
            return Float.NaN;
        }
        return switch (anchor.value()) {
            case HEAD -> point.y - height / 2 - 5;
            case BODY -> point.y;
            case FEET -> point.y + height / 2 + 5;
        };
    }

    /** The anchor's height above the feet, as the reference: 85 % of the box, its middle, or a tenth of a block. */
    private double anchorHeight(double boxHeight) {
        return switch (anchor.value()) {
            case HEAD -> boxHeight * 0.85;
            case BODY -> boxHeight * 0.5;
            case FEET -> 0.1;
        };
    }

    @Override
    public String name() {
        return shown == null ? "" : shown.getName().getString();
    }

    @Override
    public Identifier skin() {
        return shown instanceof AbstractClientPlayer player ? player.getSkin().body().texturePath() : null;
    }

    @Override
    public float health() {
        return shown == null ? 0 : Math.min(Math.max(shown.getHealth() + shown.getAbsorptionAmount(), 0), shown.getMaxHealth());
    }

    @Override
    public float maxHealth() {
        return shown == null ? 20 : shown.getMaxHealth();
    }

    @Override
    public int hurtTime() {
        return shown == null ? 0 : shown.hurtTime;
    }

    @Override
    public List<ItemStack> equipment() {
        return equipment;
    }

    private static final EquipmentSlot[] ARMOR =
        {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    @Override
    public ItemStack armor(int slot) {
        return shown == null ? ItemStack.EMPTY : shown.getItemBySlot(ARMOR[slot]);
    }

    @Override
    public ItemStack hand(int hand) {
        return shown == null ? ItemStack.EMPTY
            : shown.getItemBySlot(hand == 0 ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
    }

    @Override
    public float baseHealth() {
        return shown == null ? 0 : shown.getHealth();
    }

    @Override
    public float absorption() {
        return shown == null ? 0 : shown.getAbsorptionAmount();
    }

    @Override
    public boolean usingItem() {
        return shown != null && shown.isUsingItem();
    }

    @Override
    public ItemStack usedItem() {
        return usedItem;
    }

    @Override
    public float useProgress() {
        if (shown == null || usedItem.isEmpty()) {
            return 0;
        }
        int max = switch (usedItem.getUseAnimation()) {
            case EAT, DRINK -> 32;
            case CROSSBOW, SPEAR -> 10;
            case BOW -> 20;
            case BLOCK -> 0;
            default -> usedItem.getUseDuration(shown);
        };
        if (max <= 0) {
            return 1;
        }
        float ticks = shown.getTicksUsingItem(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false));
        return Math.min(1, ticks / max);
    }

    @Override
    public int hits() {
        return hits;
    }

    @Override
    public boolean particles() {
        return particles.get();
    }

    @Override
    public SpawnAt spawnAt() {
        return spawnAt.value();
    }

    @Override
    public List<ParticleKind> particleKinds() {
        return kinds.value().selected();
    }

    @Override
    public int particleCount() {
        return count.get();
    }

    @Override
    public float particleSize() {
        return size.get();
    }

    @Override
    public float particleSpeed() {
        return particleSpeed.get();
    }

    @Override
    public float particleMaxRadius() {
        return maxRadius.get();
    }

    @Override
    public float particleLifetime() {
        return lifetime.get();
    }

    @Override
    public ParticleColors particleColors() {
        return colorMode.value();
    }

    @Override
    public int[] customColors() {
        if (colorMode.value() != ParticleColors.CUSTOM) {
            return new int[0];
        }
        MultiColor value = colors.value();
        int used = colorCount.value().ordinal() + 1;
        int[] result = new int[used];
        for (int i = 0; i < used; i++) {
            result[i] = value.get(i);
        }
        return result;
    }

    @Override
    public ColorCycle colorCycle() {
        return cycle.value();
    }

    @Override
    public float linkDistance() {
        return linkDistance.get();
    }

    @Override
    public int maxLinks() {
        return maxLinks.get();
    }
}
