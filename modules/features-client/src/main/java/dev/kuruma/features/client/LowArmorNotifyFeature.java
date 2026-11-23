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

/** Shows a local warning when the player's armor or shield is running low on durability. */
public final class LowArmorNotifyFeature extends Feature {

    private static final int CHECK_TICKS = 20;
    private static final long DISPLAY_MILLIS = 3500;
    private static final String NOTIFICATIONS = "notifications";

    private final IntSetting threshold = settings().integer("threshold", 50, 1, 70);
    private final IntSetting interval = settings().integer("interval", 15, 1, 120);
    private final BooleanSetting showOnce = settings().bool("showonce", false);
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
                warn(minecraft, services, watch.slot, remaining);
            }
        }
    }

    private void reset(LocalPlayer player) {
        trackedPlayer = player;
        ticks = 0;
        watches.forEach(watch -> watch.alert.reset());
    }

    private void warn(Minecraft minecraft, ServiceRegistry services, Slot slot, int remaining) {
        LocalizationService lang = services.require(LocalizationService.class);
        String equipmentName = lang.get("message.lowarmornotify." + slot.id);
        Component message = Component.literal(String.format(Locale.ROOT, lang.get("message.lowarmornotify.low"),
            equipmentName, remaining));
        FeatureCatalog catalog = services.require(FeatureCatalog.class);
        if (!services.require(StyleService.class).activeHudTheme().isEmpty()
            && catalog.find(NOTIFICATIONS).isPresent() && catalog.isEnabled(NOTIFICATIONS)) {
            services.require(Notifications.class).push(message, DISPLAY_MILLIS);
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
