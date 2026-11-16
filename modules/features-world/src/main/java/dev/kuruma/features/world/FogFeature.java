package dev.kuruma.features.world;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FogValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;

/**
 * Fog: atmospheric fog at a chosen distance, in the theme's accent or a colour of its own.
 *
 * <p>Settings and behaviour are the reference's {@code Fog} module: distance 20-200 blocks
 * (default 100); the colour is the accent unless {@code customfogcolor} is on. The value is kept in
 * the {@link OverrideSlots#FOG} slot and refreshed on the tick, so a theme change reaches the fog
 * too; a new value object is made only when something changed.
 */
public final class FogFeature extends Feature {

    private final GroupSetting group = settings().group("fog");
    private final FloatSetting distance = settings().in(group).floating("fogdistance", 100.0f, 20.0f, 200.0f);
    private final BooleanSetting customColor = settings().in(group).bool("customfogcolor", false);
    private final ColorSetting color = settings().in(group).when(customColor::get).color("fogcolor", 0xFFD97757);
    private Overrides overrides;
    private ClientTheme theme;
    private FogValue applied;

    public FogFeature() {
        super("fog", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        theme = services.require(ClientTheme.class);
        applied = null;
        refresh();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        refresh();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.FOG);
        }
        overrides = null;
        theme = null;
        applied = null;
    }

    private void refresh() {
        float wantedDistance = distance.get();
        int wantedColor = customColor.get() ? color.get() : theme.accent();
        if (applied == null || applied.distance() != wantedDistance || applied.color() != wantedColor) {
            applied = new FogValue(wantedDistance, wantedColor);
            overrides.set(OverrideSlots.FOG, applied);
        }
    }
}
