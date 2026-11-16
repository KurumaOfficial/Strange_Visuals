package dev.kuruma.features.world;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.GroupSetting;

/**
 * Light: block and sky light tinted with the theme's accent or a colour of its own.
 *
 * <p>Settings and behaviour are the reference's {@code Light} module. The colour lives in the
 * {@link OverrideSlots#LIGHT_COLOR} slot and is refreshed on the tick, so a theme change reaches the
 * light too.
 */
public final class LightFeature extends Feature {

    private final GroupSetting group = settings().group("light");
    private final BooleanSetting customColor = settings().in(group).bool("customlightcolor", false);
    private final ColorSetting color = settings().in(group).when(customColor::get).color("lightcolor", 0xFFD97757);
    private Overrides overrides;
    private ClientTheme theme;
    private int applied;
    private boolean set;

    public LightFeature() {
        super("light", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        theme = services.require(ClientTheme.class);
        set = false;
        refresh();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        refresh();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.LIGHT_COLOR);
        }
        overrides = null;
        theme = null;
        set = false;
    }

    private void refresh() {
        int wanted = (customColor.get() ? color.get() : theme.accent()) & 0x00FFFFFF;
        if (!set || wanted != applied) {
            applied = wanted;
            set = true;
            overrides.set(OverrideSlots.LIGHT_COLOR, wanted);
        }
    }
}
