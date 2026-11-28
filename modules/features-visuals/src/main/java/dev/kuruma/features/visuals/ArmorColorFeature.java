package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ArmorTint;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.Vec3;

/**
 * Colours the armor players wear (ADR-0241): one colour, a gradient from the helmet to the boots that can
 * shimmer along the body, or, for the player's own armor only, green through yellow to red as it wears
 * out. The colour is multiplied into the armor's own texture, as much as the strength says. Other
 * players' wear is never shown: what the durability mode reads is the local player's own stacks.
 */
public final class ArmorColorFeature extends Feature implements ArmorTint {

    /** What colours the armor. */
    public enum Mode { STATIC, GRADIENT, DURABILITY }

    /** Whose armor is coloured by the static and gradient modes. */
    public enum Whose { EVERYONE, SELF, OTHERS }

    private static final int GREEN = 0x55FF55;
    private static final int YELLOW = 0xFFFF55;
    private static final int RED = 0xFF5555;
    private static final double SELF_DISTANCE_SQUARED = 0.01;

    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.STATIC);
    private final ColorSetting color = settings().when(() -> mode.value() != Mode.DURABILITY).color("color", 0xFF55AAFF);
    private final ColorSetting endColor = settings().when(() -> mode.value() == Mode.GRADIENT).color("endcolor", 0xFFFF55AA);
    private final BooleanSetting shimmer = settings().when(() -> mode.value() == Mode.GRADIENT).bool("shimmer", false);
    private final FloatSetting shimmerSpeed = settings().when(() -> mode.value() == Mode.GRADIENT && shimmer.get())
        .steppedFloat("shimmerspeed", 0.5f, 0.1f, 3.0f, 0.1f);
    private final EnumSetting<Whose> whose = settings().when(() -> mode.value() != Mode.DURABILITY)
        .enumValue("whose", Whose.class, Whose.EVERYONE);
    private final IntSetting strength = settings().integer("strength", 70, 0, 100);
    private final BooleanSetting netheriteOnly = settings().bool("netherite", false);

    public ArmorColorFeature() {
        super("armorcolor", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Overrides.class).set(OverrideSlots.ARMOR_TINT, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.ARMOR_TINT);
    }

    @Override
    public int tint(HumanoidRenderState state, ItemStack piece, int argb) {
        Equippable worn = piece.get(DataComponents.EQUIPPABLE);
        if (worn == null || netheriteOnly.get() && !netherite(worn)) {
            return argb;
        }
        boolean self = isSelf(state);
        int target;
        switch (mode.value()) {
            case DURABILITY -> {
                if (!self) {
                    return argb;
                }
                target = wear(piece);
            }
            case GRADIENT -> {
                if (!whoseApplies(self)) {
                    return argb;
                }
                target = gradient(worn.slot(), System.nanoTime() / 1.0e9, shimmer.get() ? shimmerSpeed.get() : 0.0f,
                    color.get(), endColor.get());
            }
            default -> {
                if (!whoseApplies(self)) {
                    return argb;
                }
                target = color.get();
            }
        }
        return strengthen(argb, target, strength.get() / 100.0f);
    }

    private boolean whoseApplies(boolean self) {
        return switch (whose.value()) {
            case EVERYONE -> true;
            case SELF -> self;
            case OTHERS -> !self;
        };
    }

    /** The armor's asset names its material; netherite pieces are the ones the toggle keeps. */
    private static boolean netherite(Equippable worn) {
        return worn.assetId().map(key -> key.identifier().getPath().equals("netherite")).orElse(false);
    }

    private static boolean isSelf(HumanoidRenderState state) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return false;
        }
        Vec3 at = player.getPosition(minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false));
        double dx = state.x - at.x;
        double dy = state.y - at.y;
        double dz = state.z - at.z;
        return dx * dx + dy * dy + dz * dz < SELF_DISTANCE_SQUARED;
    }

    /** Green when whole, yellow at half, red when about to break; undamaged items stay green. */
    static int wear(ItemStack piece) {
        if (!piece.isDamageableItem()) {
            return GREEN;
        }
        float left = 1.0f - piece.getDamageValue() / (float) piece.getMaxDamage();
        return wearColor(left);
    }

    static int wearColor(float left) {
        float clamped = Math.clamp(left, 0.0f, 1.0f);
        return clamped >= 0.5f ? mix(YELLOW, GREEN, (clamped - 0.5f) * 2.0f) : mix(RED, YELLOW, clamped * 2.0f);
    }

    /**
     * The gradient colour for a slot: the helmet takes the first colour and the boots the second;
     * with a speed the whole ramp runs back and forth along the body.
     */
    static int gradient(EquipmentSlot slot, double seconds, float speed, int from, int to) {
        float place = switch (slot) {
            case HEAD -> 0.0f;
            case CHEST -> 1.0f / 3.0f;
            case LEGS -> 2.0f / 3.0f;
            default -> 1.0f;
        };
        double position = place * 0.5 + seconds * speed;
        double wrapped = position % 2.0;
        float t = (float) (wrapped < 1.0 ? wrapped : 2.0 - wrapped);
        if (speed == 0.0f) {
            t = place;
        }
        return mix(from, to, t);
    }

    /** {@code argb} with its colour pulled towards {@code target} by {@code amount}; its alpha is kept. */
    static int strengthen(int argb, int target, float amount) {
        int pulled = mix(0xFFFFFF, target, amount);
        int red = (argb >> 16 & 0xFF) * (pulled >> 16 & 0xFF) / 255;
        int green = (argb >> 8 & 0xFF) * (pulled >> 8 & 0xFF) / 255;
        int blue = (argb & 0xFF) * (pulled & 0xFF) / 255;
        return argb & 0xFF000000 | red << 16 | green << 8 | blue;
    }

    private static int mix(int from, int to, float t) {
        int red = Math.round((from >> 16 & 0xFF) * (1.0f - t) + (to >> 16 & 0xFF) * t);
        int green = Math.round((from >> 8 & 0xFF) * (1.0f - t) + (to >> 8 & 0xFF) * t);
        int blue = Math.round((from & 0xFF) * (1.0f - t) + (to & 0xFF) * t);
        return red << 16 | green << 8 | blue;
    }
}
