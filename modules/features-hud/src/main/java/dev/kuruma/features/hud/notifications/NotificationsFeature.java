package dev.kuruma.features.hud.notifications;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.NotificationService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.icons.IconStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.sounds.SoundSource;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Notifications feature.
 *
 * <p>Disabled by default. While enabled it registers the centered notification stack, publishes
 * module enable/disable rows from the feature catalog listener, plays the two Soup module sounds,
 * and shows Soup's sample notification while the chat screen is open.</p>
 */
public final class NotificationsFeature implements Feature, NotificationService {
    /** Stable feature identifier. */
    public static final String ID = "notifications";

    private static final int MAX_NOTIFICATIONS = 12;
    private static final long MODULE_NOTIFICATION_MS = 2000L;
    private static final int ENABLED_COLOR = 0xFF55FF55;
    private static final int DISABLED_COLOR = 0xFFFF5555;

    private final FeatureCatalog catalog;
    private final HudRenderService hud;
    private final LocalizationService localization;
    private final NotificationSoundPlayer soundPlayer;
    private final List<NotificationItem> notifications = new ArrayList<>();
    private final NotificationsHudElement element;
    private boolean active;
    private boolean sampleVisible;

    /**
     * Creates the Notifications feature.
     *
     * @param catalog      live feature catalog
     * @param hud          HUD registration service
     * @param positions    persisted HUD position service
     * @param theme        active theme service
     * @param localization localization service
     * @param iconStyle    shared icon style
     */
    public NotificationsFeature(
        FeatureCatalog catalog,
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this(
            catalog,
            hud,
            positions,
            theme,
            localization,
            iconStyle,
            NotificationsFeature::playLocalSound
        );
    }

    NotificationsFeature(
        FeatureCatalog catalog,
        HudRenderService hud,
        HudPositionService positions,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle,
        NotificationSoundPlayer soundPlayer
    ) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.hud = Objects.requireNonNull(hud, "hud");
        this.localization = Objects.requireNonNull(localization, "localization");
        this.soundPlayer = Objects.requireNonNull(soundPlayer, "soundPlayer");
        NotificationsRenderer renderer = new NotificationsRenderer(
            theme,
            Objects.requireNonNull(iconStyle, "iconStyle")
        );
        this.element = new NotificationsHudElement(
            Objects.requireNonNull(positions, "positions"),
            renderer,
            notifications
        );
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    public List<Setting<?>> settings() {
        return List.of();
    }

    @Override
    public void onRegister() {
        NotificationSoundRegistry.register();
    }

    @Override
    public void onEnable() {
        active = true;
        element.reloadPosition();
        hud.register(element);
    }

    @Override
    public void onDisable() {
        active = false;
        hud.unregister(element.id());
        notifications.clear();
        sampleVisible = false;
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        long now = System.currentTimeMillis();
        Minecraft minecraft = Minecraft.getInstance();
        boolean chatOpen = minecraft.screen instanceof ChatScreen;
        if (chatOpen) {
            if (!sampleVisible) {
                notifications.removeIf(NotificationItem::sample);
                add(new NotificationItem(
                    localization.get("notification.sample"),
                    "",
                    "",
                    ENABLED_COLOR,
                    Long.MAX_VALUE,
                    true
                ));
                sampleVisible = true;
            }
        } else if (sampleVisible) {
            for (int index = 0; index < notifications.size(); index++) {
                NotificationItem item = notifications.get(index);
                if (item.sample()) {
                    item.beginRemove(now);
                }
            }
            sampleVisible = false;
        }
        for (int index = 0; index < notifications.size(); index++) {
            NotificationItem item = notifications.get(index);
            if (!item.sample() && !item.removing() && now > item.removeTime()) {
                item.beginRemove(now);
            }
        }
        for (int index = notifications.size() - 1; index >= 0; index--) {
            if (notifications.get(index).finished(now)) {
                notifications.remove(index);
            }
        }
    }

    @Override
    public void onFeatureToggled(String featureId, boolean enabled) {
        if (!active) {
            return;
        }
        Feature feature = null;
        List<Feature> features = catalog.features();
        for (int index = 0; index < features.size(); index++) {
            Feature candidate = features.get(index);
            if (candidate.id().equals(featureId)) {
                feature = candidate;
                break;
            }
        }
        String name = feature == null
            ? featureId
            : localization.get(feature.nameKey());
        String key = enabled
            ? "notification.module.enabled"
            : "notification.module.disabled";
        String message = localization.get(key, name);
        int split = name.isEmpty() ? -1 : message.indexOf(name);
        String prefix = split >= 0 ? message.substring(0, split) : message;
        String suffix = split >= 0
            ? message.substring(split + name.length())
            : "";
        add(new NotificationItem(
            prefix,
            split >= 0 ? name : "",
            suffix,
            enabled ? ENABLED_COLOR : DISABLED_COLOR,
            MODULE_NOTIFICATION_MS,
            false
        ));
        soundPlayer.play(enabled ? NotificationSound.ENABLE : NotificationSound.DISABLE);
    }

    List<NotificationItem> notifications() {
        return notifications;
    }

    int y() {
        return element.y();
    }

    private void add(NotificationItem item) {
        notifications.add(item);
        notifications.sort(Comparator.comparingLong(NotificationItem::removeTime).reversed());
        while (notifications.size() > MAX_NOTIFICATIONS) {
            notifications.remove(notifications.size() - 1);
        }
    }

    private static void playLocalSound(NotificationSound sound) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null || minecraft.player == null) {
            return;
        }
        minecraft.level.playLocalSound(
            minecraft.player.getX(),
            minecraft.player.getY(),
            minecraft.player.getZ(),
            sound.soundEvent(),
            SoundSource.MASTER,
            1.0f,
            1.0f,
            false
        );
    }

    @FunctionalInterface
    interface NotificationSoundPlayer {
        void play(NotificationSound sound);
    }
}
