package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.CategoryIconMode;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.ModulesListView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The reference's ModulesList. Features that cannot be switched off are left out; HUD and World
 * features are not listed one by one but as one line for each group while any of them is on.
 */
public final class ModulesListFeature extends Feature implements ModulesListView {

    private static final long FADE_MILLIS = 100;
    private static final FeatureCategory[] GROUPED = {FeatureCategory.HUD, FeatureCategory.WORLD};

    private final EnumSetting<SortMode> sortMode = settings().enumValue("sortmode", SortMode.class, SortMode.LENGTH);
    private final EnumSetting<CategoryIconMode> categoryIcons =
        settings().enumValue("categoryicons", CategoryIconMode.class, CategoryIconMode.STYLE);
    private final GroupSetting appearance = settings().group("appearance");
    private final BooleanSetting background = settings().in(appearance).bool("showbackground", true);
    private final BooleanSetting lowercase = settings().in(appearance).bool("lowercase", false);
    private final GroupSetting colors = settings().group("colors");
    private final BooleanSetting gradientText = settings().in(colors).bool("gradienttext", true);
    private final BooleanSetting sideLine = settings().in(colors).bool("sideline", true);
    private final BooleanSetting gradientSideLine =
        settings().in(colors).when(() -> sideLine.get()).bool("gradientsideline", true);
    private final Map<String, Switch> switches = new HashMap<>();
    private final List<Line> lines = new ArrayList<>();
    private final List<String> candidates = new ArrayList<>();
    private FeatureCatalog catalog;
    private LocalizationService lang;
    private String placeholder = "";

    private record Line(String key, String name, int settings, FeatureCategory category) {
    }

    /** When a line last switched on or off. */
    /**
     * One feature's or group's row: whether it is on and since when, and its shown name and line, kept between ticks
     * and rebuilt only when the translated name, the lower-case setting or the number of settings changes (P-09).
     */
    private static final class Switch {
        boolean on;
        long at = Long.MIN_VALUE / 2;
        String source;
        boolean lowered;
        String shown;
        Line line;
    }

    /** The keys of the grouped rows, made once instead of on every tick. */
    private static final String[] GROUP_KEYS = new String[GROUPED.length];

    static {
        for (int i = 0; i < GROUPED.length; i++) {
            GROUP_KEYS[i] = "#" + GROUPED[i].name();
        }
    }

    public ModulesListFeature() {
        super("moduleslist", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        lang = services.require(LocalizationService.class);
        services.require(Hud.class).show(HudElements.MODULES_LIST, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.MODULES_LIST);
        lines.clear();
        switches.clear();
    }

    private String display(String name) {
        return lowercase.get() ? name.toLowerCase(Locale.ROOT) : name;
    }

    private static boolean grouped(FeatureCategory category) {
        return category == FeatureCategory.HUD || category == FeatureCategory.WORLD;
    }

    /** Adds the row's shown name to the candidates and its line when it is on or fading; no allocation once cached. */
    private void track(String key, String source, int settings, FeatureCategory category, boolean on, long now) {
        Switch state = switches.get(key);
        if (state == null) {
            state = new Switch();
            switches.put(key, state);
        }
        boolean lower = lowercase.get();
        if (state.line == null || !source.equals(state.source) || state.lowered != lower || state.line.settings() != settings) {
            state.source = source;
            state.lowered = lower;
            state.shown = display(source);
            state.line = new Line(key, state.shown, settings, category);
        }
        candidates.add(state.shown);
        if (state.on != on) {
            state.on = on;
            state.at = now;
        }
        if (on || now - state.at < FADE_MILLIS) {
            lines.add(state.line);
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        long now = System.currentTimeMillis();
        lines.clear();
        candidates.clear();
        int enabled = 0;
        int enabledHud = 0;
        for (Feature feature : catalog.all()) {
            if (feature.alwaysEnabled()) {
                continue;
            }
            boolean on = catalog.isEnabled(feature.id());
            if (on) {
                enabled++;
                if (feature.category() == FeatureCategory.HUD) {
                    enabledHud++;
                }
            }
            if (grouped(feature.category())) {
                continue;
            }
            track(feature.id(), lang.get(feature.nameKey()), feature.settingList().size(), feature.category(), on, now);
        }
        for (int group = 0; group < GROUPED.length; group++) {
            FeatureCategory category = GROUPED[group];
            boolean any = false;
            for (Feature feature : catalog.all()) {
                any |= feature.category() == category && !feature.alwaysEnabled() && catalog.isEnabled(feature.id());
            }
            track(GROUP_KEYS[group], lang.get(category.nameKey()), 0, category, any, now);
        }
        placeholder = lang.get(enabled == 0 ? "hud.moduleslist.none"
            : enabled == enabledHud ? "hud.moduleslist.onlyhud" : "hud.moduleslist.title");
    }

    @Override
    public SortMode sortMode() {
        return sortMode.value();
    }

    @Override
    public boolean showBackground() {
        return background.get();
    }

    @Override
    public boolean gradientText() {
        return gradientText.get();
    }

    @Override
    public boolean sideLine() {
        return sideLine.get();
    }

    @Override
    public boolean gradientSideLine() {
        return gradientSideLine.get();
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
    public String key(int index) {
        return lines.get(index).key();
    }

    @Override
    public String name(int index) {
        return lines.get(index).name();
    }

    @Override
    public FeatureCategory category(int index) {
        return lines.get(index).category();
    }

    @Override
    public int settingCount(int index) {
        return lines.get(index).settings();
    }

    @Override
    public float appear(int index, long nowMillis) {
        Switch state = switches.get(lines.get(index).key());
        float t = Math.min(1, Math.max(0, (nowMillis - state.at) / (float) FADE_MILLIS));
        return state.on ? t : 1 - t;
    }

    @Override
    public List<String> candidates() {
        return candidates;
    }

    @Override
    public String placeholder() {
        return placeholder;
    }
}
