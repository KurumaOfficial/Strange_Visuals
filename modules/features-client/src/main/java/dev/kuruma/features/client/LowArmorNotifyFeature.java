package dev.kuruma.features.client;

import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.style.StyleService;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Shows a local warning when the player's armor or shield is running low on durability.
 *
 * <p>The sixth style's Armor Notifier (ADR-0100) checks the four armor pieces every tick: a piece
 * warns once when its durability falls to the threshold and again only after it has been above it,
 * at most one warning every two seconds, each shown for three.
 */
public final class LowArmorNotifyFeature extends Feature {

    /** The standard checks, or the sixth style's. */
    public enum Variant { STANDARD, STYLE6 }

    /** Least time between two of the sixth style's warnings. */
    static final long STYLE6_GAP_MILLIS = 2000L;
    private static final long STYLE6_DISPLAY_MILLIS = 3000L;

    private static final int CHECK_TICKS = 20;
    private static final long DISPLAY_MILLIS = 3500;
    private static final String NOTIFICATIONS = "notifications";

    private final dev.kuruma.api.setting.EnumSetting<Variant> variant =
        settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final java.util.function.BooleanSupplier standard = () -> variant.value() == Variant.STANDARD;
    private final IntSetting threshold = settings().when(standard).integer("threshold", 50, 1, 70);
    private final IntSetting interval = settings().when(standard).integer("interval", 15, 1, 120);
    private final BooleanSetting showOnce = settings().when(standard).bool("showonce", false);
    private final IntSetting style6Threshold = settings().when(() -> variant.value() == Variant.STYLE6)
        .integer("style6threshold", 20, 1, 50);
    private final boolean[] style6Warned = new boolean[4];
    private long style6Last;
    private final List<Watch> watches = Arrays.stream(Slot.values())
        .map(slot -> new Watch(slot, settings().bool(slot.id, true), new LowArmorAlert())).toList();
    private LocalPlayer trackedPlayer;
    private int ticks;

    public LowArmorNotifyFeature() {
        super("lowarmornotify", FeatureCategory.OTHER);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        reset(null);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.level == null ? null : minecraft.player;
        if (player != trackedPlayer) {
            reset(player);
        }
        if (player != null && variant.value() == Variant.STYLE6) {
            style6(minecraft, services, player);
            return;
        }
        if (player == null || ++ticks < CHECK_TICKS) {
            return;
        }
        ticks = 0;
        long now = System.nanoTime();
        long cooldown = TimeUnit.SECONDS.toNanos(interval.get());
        for (Watch watch : watches) {
            if (!watch.enabled.get()) {
                continue;
            }
            ItemStack stack = watch.slot.find(player);
            if (!stack.isDamageableItem()) {
                continue;
            }
            int remaining = watch.alert.observe(stack.getItem().getDescriptionId(), stack.getHoverName().getString(),
                stack.getMaxDamage(), stack.getDamageValue(), threshold.get(), showOnce.get(), cooldown, now);
            if (remaining >= 0) {
                warn(minecraft, services, watch.slot, remaining, DISPLAY_MILLIS);
            }
        }
    }

    private void reset(LocalPlayer player) {
        trackedPlayer = player;
        ticks = 0;
        watches.forEach(watch -> watch.alert.reset());
        java.util.Arrays.fill(style6Warned, false);
    }

    /** Durability left, in percent, unrounded. */
    static float percentLeft(int maximum, int damage) {
        return (1.0f - (float) damage / maximum) * 100.0f;
    }

    /**
     * Whether piece {@code index} at {@code percent} warns now, updating its flag in {@code warned}:
     * cleared above the threshold, set by a warning; {@code last} is the time of the last warning.
     */
    static boolean style6Warn(boolean[] warned, int index, float percent, int threshold, long now, long last) {
        if (percent > threshold) {
            warned[index] = false;
            return false;
        }
        if (warned[index] || now - last <= STYLE6_GAP_MILLIS) {
            return false;
        }
        warned[index] = true;
        return true;
    }

    private void style6(Minecraft minecraft, ServiceRegistry services, LocalPlayer player) {
        long now = System.currentTimeMillis();
        for (int i = 0; i < 4; i++) {
            Watch watch = watches.get(i);
            ItemStack stack = player.getItemBySlot(watch.slot.equipment);
            if (stack.isEmpty() || stack.getMaxDamage() == 0) {
                style6Warned[i] = false;
                continue;
            }
            float percent = percentLeft(stack.getMaxDamage(), stack.getDamageValue());
            if (watch.enabled.get() && style6Warn(style6Warned, i, percent, style6Threshold.get(), now, style6Last)) {
                style6Last = now;
                warn(minecraft, services, watch.slot, Math.round(percent), STYLE6_DISPLAY_MILLIS);
            }
        }
    }

    private void warn(Minecraft minecraft, ServiceRegistry services, Slot slot, int remaining, long millis) {
        LocalizationService lang = services.require(LocalizationService.class);
        String equipmentName = lang.get("message.lowarmornotify." + slot.id);
        Component message = Component.literal(String.format(Locale.ROOT, lang.get("message.lowarmornotify.low"),
            equipmentName, remaining));
        FeatureCatalog catalog = services.require(FeatureCatalog.class);
        if (!services.require(StyleService.class).activeHudTheme().isEmpty()
            && catalog.find(NOTIFICATIONS).isPresent() && catalog.isEnabled(NOTIFICATIONS)) {
            var presentation = new Notifications.Presentation(Notifications.Kind.WARNING, "armor." + slot.id,
                Component.literal(lang.get(nameKey())), message);
            services.require(Notifications.class).push(message, millis, presentation);
        } else {
            SystemToast.addOrUpdate(minecraft.getToastManager(), slot.toastId,
                Component.literal(lang.get(nameKey())), message);
        }
    }

    private enum Slot {
        HELMET("helmet", EquipmentSlot.HEAD),
        CHESTPLATE("chestplate", EquipmentSlot.CHEST),
        LEGGINGS("leggings", EquipmentSlot.LEGS),
        BOOTS("boots", EquipmentSlot.FEET),
        SHIELD("shield", EquipmentSlot.MAINHAND);

        private final String id;
        private final EquipmentSlot equipment;
        private final SystemToast.SystemToastId toastId = new SystemToast.SystemToastId(DISPLAY_MILLIS);

        Slot(String id, EquipmentSlot equipment) {
            this.id = id;
            this.equipment = equipment;
        }

        ItemStack find(LocalPlayer player) {
            ItemStack stack = player.getItemBySlot(equipment);
            if (this == SHIELD) {
                if (stack.is(Items.SHIELD)) {
                    return stack;
                }
                ItemStack offHand = player.getOffhandItem();
                return offHand.is(Items.SHIELD) ? offHand : ItemStack.EMPTY;
            }
            return this == CHESTPLATE && stack.is(Items.ELYTRA) ? ItemStack.EMPTY : stack;
        }
    }

    private record Watch(Slot slot, BooleanSetting enabled, LowArmorAlert alert) {
    }
}
