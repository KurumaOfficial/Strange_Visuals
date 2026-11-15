package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.List;
import dev.kuruma.api.client.Notifications;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The notification queue in the corner.
 *
 * <p>The element only draws: it asks the service for the prepared visible list, which is rebuilt when
 * the queue changes, never per frame.
 */
public final class NotificationsFeature extends Feature {

    private static final int TOP = 24;

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final HudElement element = new Element();
    private Notifications notifications;

    public NotificationsFeature() {
        super("notifications", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        notifications = services.require(Notifications.class);
        services.require(HudRenderer.class).add(element);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(HudRenderer.class).remove(element);
    }

    /** Draws the queue; the list itself belongs to the service. */
    private final class Element implements HudElement {

        @Override
        public String id() {
            return "notifications";
        }

        @Override
        public void render(GuiGraphics graphics) {
            List<String> rows = notifications.visible();
            LabelPanel.draw(graphics, rows, 4, TOP, background.get());
        }
    }
}
