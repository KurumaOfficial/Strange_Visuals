package dev.kuruma.features.client;

import dev.kuruma.api.client.ItemPickups;
import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.style.StyleService;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/**
 * Reports the local player's confirmed item pickups in chat or the existing notification HUD, and
 * with {@code shulkers} also items that land straight inside carried shulker boxes (ADR-0215).
 */
public final class ItemPickupFeature extends Feature {
    public enum Output { CHAT, HUD, BOTH }

    private static final long NOTICE_MILLIS = 2400;

    private final EnumSetting<Output> output = settings().enumValue("output", Output.class, Output.CHAT);
    private final BooleanSetting shulkers = settings().bool("shulkers", true);
    private final ShulkerPickups boxes = new ShulkerPickups();
    private ItemPickups.Listener listener;
    private ShulkerPickups.Report boxReport;

    public ItemPickupFeature() {
        super("itempickup", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        var lang = services.require(LocalizationService.class);
        var catalog = services.require(FeatureCatalog.class);
        var styles = services.require(StyleService.class);
        var notices = services.require(Notifications.class);
        Report report = (player, stack, count) -> {
            Output where = output.value();
            boolean hud = where != Output.CHAT && !styles.activeHudTheme().isEmpty()
                && catalog.find("notifications").isPresent() && catalog.isEnabled("notifications");
            Component message = message(lang.get("message.itempickup.collected"), stack.getHoverName(), count);
            if (hud) {
                notices.push(message, NOTICE_MILLIS);
            }
            if (!hud || where == Output.BOTH) {
                player.displayClientMessage(message, false);
            }
        };
        boxes.reset();
        listener = (player, stack, count) -> {
            boxes.confirmed(stack, count, System.currentTimeMillis());
            report.send(player, stack, count);
        };
        boxReport = (stack, count) -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null) {
                report.send(player, stack, count);
            }
        };
        services.require(ItemPickups.class).addListener(listener);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (!shulkers.get()) {
            boxes.reset();
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        boxes.scan(player, player == null ? null : player.getInventory(), System.currentTimeMillis(), boxReport);
    }

    @FunctionalInterface
    private interface Report {
        void send(LocalPlayer player, ItemStack stack, int count);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (listener != null) {
            services.require(ItemPickups.class).removeListener(listener);
            listener = null;
        }
        boxReport = null;
        boxes.reset();
    }

    static Component message(String prefix, Component name, int count) {
        var message = Component.literal(prefix + " ").withStyle(ChatFormatting.GRAY).append(name.copy());
        return count == 1 ? message : message.append(Component.literal(" ×" + count).withStyle(ChatFormatting.GRAY));
    }
}
