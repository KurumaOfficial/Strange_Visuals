package dev.kuruma.features.hud;

import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.client.Notifications.Notice;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.List;
import net.minecraft.network.chat.Component;

/** The reference's Notifications: the client's messages, such as features switching on and off. */
public final class NotificationsFeature extends Feature implements NotificationsView {

    private static final float FADE = Notifications.FADE_MILLIS;

    private final HudIconStyle icons;
    private Notifications source;
    private LocalizationService lang;
    private List<Notice> notices = List.of();

    public NotificationsFeature(HudIconStyle icons) {
        super("notifications", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        source = services.require(Notifications.class);
        lang = services.require(LocalizationService.class);
        services.require(Hud.class).show(HudElements.NOTIFICATIONS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.NOTIFICATIONS);
        notices = List.of();
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public void refresh(long nowMillis) {
        notices = source == null ? List.of() : source.visible(nowMillis);
    }

    @Override
    public int size() {
        return notices.size();
    }

    @Override
    public Component text(int index) {
        return notices.get(index).text();
    }

    @Override
    public Notice notice(int index) {
        return notices.get(index);
    }

    @Override
    public float appear(int index, long nowMillis) {
        Notice notice = notices.get(index);
        if (nowMillis <= notice.expiresAt()) {
            float t = Math.min(1, (nowMillis - notice.postedAt()) / FADE);
            return 1 - (t - 1) * (t - 1);
        }
        float t = Math.min(1, (nowMillis - notice.expiresAt()) / FADE);
        return 1 - (1 - (t - 1) * (t - 1));
    }

    @Override
    public Component example() {
        return Component.literal(lang == null ? "" : lang.get("hud.notifications.example"));
    }

    @Override
    public boolean hasContent() {
        return source != null && !source.visible(System.currentTimeMillis()).isEmpty();
    }
}
