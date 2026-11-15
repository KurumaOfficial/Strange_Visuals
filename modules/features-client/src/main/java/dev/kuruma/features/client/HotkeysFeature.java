package dev.kuruma.features.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

/**
 * Features that have a key, with the key next to the name.
 *
 * <p>The rows are rebuilt only when a bind or a feature state changes: the list is a snapshot, and a
 * frame that does not follow a change walks the prepared list without allocating.
 */
public final class HotkeysFeature extends Feature {

    private static final int PANEL_X = 300;
    private static final int PANEL_Y = 10;

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private final FeatureListener listener = new FeatureListener() {
        @Override
        public void onEnabledChanged(Feature feature, boolean enabled) {
            dirty = true;
        }

        @Override
        public void onBindChanged(Feature feature, int code) {
            dirty = true;
        }
    };
    private FeatureCatalog catalog;
    private LocalizationService localization;
    private boolean dirty = true;

    public HotkeysFeature() {
        super("hotkeys", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        localization = services.require(LocalizationService.class);
        catalog.addListener(listener);
        services.require(HudRenderer.class).add(element);
        dirty = true;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (catalog != null) {
            catalog.removeListener(listener);
        }
        services.require(HudRenderer.class).remove(element);
        rows.clear();
        dirty = true;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (dirty) {
            rebuild();
        }
    }

    private void rebuild() {
        dirty = false;
        rows.clear();
        for (Feature feature : catalog.all()) {
            int bind = catalog.bind(feature.id());
            if (bind == KeyBindSetting.UNBOUND || feature.alwaysEnabled()) {
                continue;
            }
            rows.add(localization.get(feature.nameKey()) + "  " + keyName(bind));
        }
    }

    /** Human readable key or mouse button. Package-private for the test. */
    static String keyName(int code) {
        if (code >= GLFW.GLFW_MOUSE_BUTTON_1 && code <= GLFW.GLFW_MOUSE_BUTTON_LAST) {
            return "Mouse " + (code - GLFW.GLFW_MOUSE_BUTTON_1 + 1);
        }
        return InputConstants.Type.KEYSYM.getOrCreate(code).getDisplayName().getString();
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "hotkeys";
        }

        @Override
        public void render(GuiGraphics graphics) {
            if (dirty) {
                rebuild();
            }
            LabelPanel.draw(graphics, rows, PANEL_X, PANEL_Y, background.get());
        }
    }
}
