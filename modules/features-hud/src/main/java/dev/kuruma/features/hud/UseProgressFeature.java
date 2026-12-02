package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.UseProgressView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.BlocksAttacks;

/**
 * Use Progress of style 6's 2.0 reference: the item the player is using in a circle that fills
 * while the use goes on - food and drink to their use time, a bow to full draw, a crossbow to its
 * charge, a trident to throwing strength, a shield until it blocks - and flashes when the use
 * completes. The circle fades in when a use starts and out after it ends; the scale is the
 * reference's 0.8..2.0.
 */
public final class UseProgressFeature extends Feature implements UseProgressView {

    /** Seconds to fade in, to fade out, and the length of the completion flash. */
    static final double SHOW = 0.15;
    static final double HIDE = 0.3;
    static final double FLASH = 0.45;
    /** A bow reaches full draw after 20 ticks ({@code BowItem.getPowerForTime}). */
    static final int BOW_TICKS = 20;

    private final FloatSetting scale = settings().steppedFloat("scale", 1.0f, 0.8f, 2.0f, 0.1f);
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final Tween shown = new Tween(0);
    private ItemStack item = ItemStack.EMPTY;
    private boolean using;
    private boolean completed;
    private float progress;
    private long flashStart;
    private float appear;
    private float flash;
    private int lastTicks;
    private int fullTicks;

    public UseProgressFeature() {
        super("useprogress", FeatureCategory.HUD);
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
        reset();
        services.require(Hud.class).show(HudElements.USE_PROGRESS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.USE_PROGRESS);
        reset();
    }

    private void reset() {
        item = ItemStack.EMPTY;
        using = false;
        completed = false;
        progress = 0;
        flashStart = 0;
        appear = 0;
        flash = 0;
        lastTicks = 0;
        fullTicks = 0;
        shown.set(0);
    }

    /**
     * Ticks a use of {@code stack} by {@code user} takes to fill the circle: the use time of food,
     * drink and the rest, full draw for a bow, the charge time of a crossbow (quick charge included),
     * throwing strength for a trident and the block delay of a shield. Zero when the use is full at once.
     */
    static int fullTicks(ItemStack stack, LivingEntity user) {
        return switch (stack.getUseAnimation()) {
            case BOW -> BOW_TICKS;
            case CROSSBOW -> CrossbowItem.getChargeDuration(stack, user);
            case TRIDENT -> TridentItem.THROW_THRESHOLD_TIME;
            case BLOCK -> {
                BlocksAttacks blocks = stack.get(DataComponents.BLOCKS_ATTACKS);
                yield blocks == null ? 0 : blocks.blockDelayTicks();
            }
            default -> Math.max(stack.getUseDuration(user), 0);
        };
    }

    /** The share of {@code full} ticks that {@code ticks} make, 0..1; a use with no length is full. */
    static float fraction(float ticks, int full) {
        if (full <= 0) {
            return 1;
        }
        return Math.clamp(ticks / full, 0, 1);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        boolean now = player != null && player.isUsingItem() && !player.getUseItem().isEmpty();
        if (now) {
            ItemStack used = player.getUseItem();
            if (!using || !ItemStack.isSameItem(used, item)) {
                item = used.copy();
                completed = false;
            }
            fullTicks = fullTicks(used, player);
            lastTicks = player.getTicksUsingItem();
        } else if (using && fullTicks > 0 && lastTicks + 1 >= fullTicks) {
            // The use ran its course on this tick: food was eaten, a potion drunk.
            completed = true;
        }
        using = now;
    }

    @Override
    public void frame(long nowMillis) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (using && player != null && player.isUsingItem()) {
            float partial = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
            progress = fraction(player.getTicksUsingItem(partial), fullTicks);
            if (progress >= 1) {
                completed = true;
            }
        } else if (completed) {
            progress = 1;
        }
        if (completed && flashStart == 0) {
            flashStart = nowMillis;
        }
        if (!completed) {
            flashStart = 0;
        }
        double target = using ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, using ? SHOW : HIDE, Tween.OUT_QUART, nowMillis);
        }
        appear = shown.value(nowMillis);
        flash = flashStart == 0 ? 0 : flashAt(nowMillis - flashStart);
        if (!using && appear <= 0) {
            item = ItemStack.EMPTY;
            completed = false;
            progress = 0;
            flashStart = 0;
        }
    }

    /** The flash {@code elapsed} ms after completion: rising from just above 0 to 1, then none. */
    static float flashAt(long elapsed) {
        float t = (float) (elapsed / (FLASH * 1000));
        return t >= 1 ? 0 : Math.max(t, 0.0001f);
    }

    /** Drawn while a use runs and while the circle fades out after it; {@link #frame} keeps the fade. */
    @Override
    public boolean hasContent() {
        return using || appear > 0;
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public ItemStack item() {
        return item;
    }

    @Override
    public float progress() {
        return progress;
    }

    @Override
    public float flash() {
        return flash;
    }

    @Override
    public float scale() {
        return scale.get();
    }
}
