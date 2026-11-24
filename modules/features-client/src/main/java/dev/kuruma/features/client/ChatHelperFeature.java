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
 * sent messages survives leaving a world or server. System adds an optional larger scrollback,
 * retention of received messages, copying on right click and a wider search for repeats. Linken
 * adds an optional local timestamp to new chat messages.
 */
public final class ChatHelperFeature extends Feature {

    private final BooleanSetting antiSpam = settings().bool("antispam", true);
    private final BooleanSetting keepHistory = settings().bool("keephistory", true);
    private final BooleanSetting groupRecent = settings().when(antiSpam::get).bool("grouprecent", false);
    private final BooleanSetting extendedHistory = settings().bool("extendedhistory", false);
    private final BooleanSetting keepMessages = settings().bool("keepmessages", false);
    private final BooleanSetting copyMessage = settings().bool("copymessage", true);
    private final BooleanSetting showTime = settings().bool("showtime", false);
    /** The sixth style's fix of commands typed in the Russian layout (ADR-0100). */
    private final BooleanSetting fixLayout = settings().bool("fixlayout", true);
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
        groupRecent.addListener(applyListener);
        extendedHistory.addListener(applyListener);
        keepMessages.addListener(applyListener);
        copyMessage.addListener(applyListener);
        showTime.addListener(applyListener);
        fixLayout.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        antiSpam.removeListener(applyListener);
        keepHistory.removeListener(applyListener);
        groupRecent.removeListener(applyListener);
        extendedHistory.removeListener(applyListener);
        keepMessages.removeListener(applyListener);
        copyMessage.removeListener(applyListener);
        showTime.removeListener(applyListener);
        fixLayout.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.CHAT);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.CHAT, new OverrideSlots.ChatValue(antiSpam.get(), keepHistory.get(),
                groupRecent.get(), extendedHistory.get(), keepMessages.get(), copyMessage.get(), showTime.get(),
                fixLayout.get()));
        }
    }
}
