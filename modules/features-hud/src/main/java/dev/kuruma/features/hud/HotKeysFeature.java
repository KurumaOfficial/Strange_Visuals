package dev.kuruma.features.hud;

import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.CategoryIconMode;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** The reference's HotKeys: features bound to a key, with the key's name. */
public final class HotKeysFeature extends Feature implements HotKeysView {

    public enum Mode { ACTIVE, ALL }

    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.ALL);
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final EnumSetting<CategoryIconMode> categoryIcons =
        settings().enumValue("categoryicons", CategoryIconMode.class, CategoryIconMode.STYLE);
    private final GroupSetting header = settings().group("header");
    private final BooleanSetting showHeader = settings().in(header).bool("showheader", true);
    private final BooleanSetting darkenHeader = settings().in(header).when(() -> showHeader.get()).bool("darkenheader", true);
    private final Style6ScaleSetting style6Scale = new Style6ScaleSetting(settings());
    private final HudIconStyle icons;
    private final List<Line> lines = new ArrayList<>();
    private final Map<String, Switch> switches = new HashMap<>();
    private FeatureCatalog catalog;
    private LocalizationService lang;

    private record Line(String name, String key, String id, FeatureCategory category) {
    }

    /** When a feature last switched, to grow its line in or out over 150 ms. */
    private static final class Switch {
        boolean on;
        long at;
    }

    public HotKeysFeature(HudIconStyle icons) {
        super("hotkeys", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        style6Blur.install(services);
        style6Scale.install(services);
    }

    @Override
    public float style6Scale() {
        return style6Scale.get();
    }

    @Override
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        lang = services.require(LocalizationService.class);
        services.require(Hud.class).show(HudElements.HOT_KEYS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.HOT_KEYS);
        lines.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        lines.clear();
        long now = System.currentTimeMillis();
        for (Feature feature : catalog.all()) {
            int code = catalog.bind(feature.id());
            if (!feature.bindable() || code == KeyBindSetting.UNBOUND) {
                continue;
            }
            boolean on = catalog.isEnabled(feature.id());
            Switch state = switches.computeIfAbsent(feature.id(), id -> {
                Switch fresh = new Switch();
                fresh.on = on;
                fresh.at = 0;
                return fresh;
            });
            if (state.on != on) {
                state.on = on;
                state.at = now;
            }
            if (mode.value() == Mode.ACTIVE && !on && now - state.at >= 150) {
                continue;
            }
            lines.add(new Line(lang.get(feature.nameKey()), keyName(code), feature.id(), feature.category()));
        }
    }

    static String keyName(int code) {
        InputConstants.Type type = code < 8 ? InputConstants.Type.MOUSE : InputConstants.Type.KEYSYM;
        return type.getOrCreate(code).getName().replace("key.keyboard.", "").replace("key.mouse.", "mouse ")
            .replace('.', ' ').toUpperCase(Locale.ROOT);
    }

    @Override
    public boolean showHeader() {
        return showHeader.get();
    }

    @Override
    public boolean darkenHeader() {
        return darkenHeader.get();
    }

    @Override
    public boolean activeOnly() {
        return mode.value() == Mode.ACTIVE;
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public CategoryIconMode categoryIcons() {
        return categoryIcons.value();
    }

    @Override
    public int size() {
        return lines.size();
    }

    @Override
    public String name(int index) {
        return lines.get(index).name();
    }

    @Override
    public String key(int index) {
        return lines.get(index).key();
    }

    @Override
    public FeatureCategory category(int index) {
        return lines.get(index).category();
    }

    @Override
    public boolean active(int index) {
        return switches.get(lines.get(index).id()).on;
    }

    @Override
    public float appear(int index, long nowMillis) {
        Switch state = switches.get(lines.get(index).id());
        float t = Math.min(1, (nowMillis - state.at) / 150f);
        float eased = 1 - (t - 1) * (t - 1);
        return state.on ? eased : 1 - eased;
    }
}
