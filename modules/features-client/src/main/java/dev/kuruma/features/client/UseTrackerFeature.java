package dev.kuruma.features.client;

import dev.kuruma.api.client.Consumptions;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

/** Shows a local chat message when the player finishes eating or drinking. */
public final class UseTrackerFeature extends Feature {

    private Consumptions.Listener listener;

    public UseTrackerFeature() {
        super("usetracker", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        var consumptions = services.require(Consumptions.class);
        var lang = services.require(LocalizationService.class);
        listener = (player, kind, name) -> player.displayClientMessage(message(lang, kind, name), false);
        consumptions.addListener(listener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (listener != null) {
            services.require(Consumptions.class).removeListener(listener);
            listener = null;
        }
    }

    static Component message(LocalizationService lang, Consumptions.Kind kind, Component itemName) {
        String key = switch (kind) {
            case FOOD -> "message.usetracker.ate";
            case DRINK -> "message.usetracker.drank";
        };
        return Component.translatableWithFallback(key, lang.get(key), itemName.copy().withStyle(ChatFormatting.GOLD));
    }
}
