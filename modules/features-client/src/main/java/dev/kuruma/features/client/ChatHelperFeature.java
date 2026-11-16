package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.function.Consumer;

/**
 * Strange Visuals' Chat Helper: repeated messages stack into one with a count, and the history of
 * sent messages survives leaving a world or server.
 */
public final class ChatHelperFeature extends Feature {

    private final BooleanSetting antiSpam = settings().bool("antispam", true);
    private final BooleanSetting keepHistory = settings().bool("keephistory", true);
    private final Consumer<Boolean> applyListener = value -> apply();
    private Overrides overrides;

    public ChatHelperFeature() {
        super("chathelper", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        antiSpam.addListener(applyListener);
        keepHistory.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        antiSpam.removeListener(applyListener);
        keepHistory.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.CHAT);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.CHAT, new OverrideSlots.ChatValue(antiSpam.get(), keepHistory.get()));
        }
    }
}
