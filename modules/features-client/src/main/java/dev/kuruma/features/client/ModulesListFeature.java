package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The list of enabled features in the corner of the screen.
 *
 * <p>The names are resolved once and rebuilt only when a feature is switched on or off: drawing a
 * frame walks a pre-built array and allocates nothing. Translation comes from the localization
 * service, so an untranslated feature shows its key instead of an empty line.
 */
public final class ModulesListFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/moduleslist");
    private static final int ROW_HEIGHT = 11;
    private static final int PADDING = 4;

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private final FeatureListener listener = new FeatureListener() {
        @Override
        public void onEnabledChanged(Feature feature, boolean enabled) {
            dirty = true;
        }
    };
    private FeatureCatalog catalog;
    private LocalizationService localization;
    private boolean dirty = true;
    private boolean reported;

    public ModulesListFeature() {
        super("moduleslist", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        localization = services.require(LocalizationService.class);
        catalog.addListener(listener);
        dirty = true;
        services.require(HudRenderer.class).add(element);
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

    /** The rows of the current frame, for tests and diagnostics. Read-only. */
    List<String> rowsView() {
        return List.copyOf(rows);
    }

    private void rebuild() {
        dirty = false;
        rows.clear();
        for (Feature feature : catalog.all()) {
            if (feature == this || feature.alwaysEnabled() || !catalog.isEnabled(feature.id())) {
                continue;
            }
            rows.add(localization.get(feature.nameKey()));
        }
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "moduleslist";
        }

        @Override
        public void render(GuiGraphics graphics) {
            if (dirty) {
                rebuild();
            }
            if (rows.isEmpty()) {
                return;
            }
            int size = KurumaFonts.DEFAULT_SIZE;
            int width = 0;
            for (int index = 0; index < rows.size(); index++) {
                width = Math.max(width, Math.round(KurumaFonts.width(rows.get(index), size)));
            }
            int height = rows.size() * ROW_HEIGHT + PADDING;
            int x = 4;
            int y = 24;
            if (background.get()) {
                KurumaRender.roundedRect(graphics, x - PADDING, y - PADDING, width + PADDING * 2, height, 3, 0.5f, 0xB4000000);
            }
            for (int index = 0; index < rows.size(); index++) {
                KurumaRender.text(graphics, rows.get(index), x, y + index * ROW_HEIGHT, 0xFFFFFFFF, size);
            }
            if (!reported) {
                reported = true;
                LOGGER.info("Modules list drawn: {} rows", rows.size());
            }
        }
    }
}
