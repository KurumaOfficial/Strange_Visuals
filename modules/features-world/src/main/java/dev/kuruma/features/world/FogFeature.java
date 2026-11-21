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
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;

/**
 * Fog: atmospheric fog at a chosen distance, in the theme's accent or a colour of its own.
 *
 * <p>Settings and behaviour are the reference's {@code Fog} module: distance 20-200 blocks
 * (default 100); the colour is the accent unless {@code customfogcolor} is on. The value is kept in
 * the {@link OverrideSlots#FOG} slot and refreshed on the tick, so a theme change reaches the fog
 * too; a new value object is made only when something changed. The System variant uses separate
 * distances and a common density factor.
 */
public final class FogFeature extends Feature {

    enum Variant { SOUP, SYSTEM }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final GroupSetting group = settings().when(() -> variant.value() == Variant.SOUP).group("fog");
    private final FloatSetting distance = settings().in(group).floating("fogdistance", 100.0f, 20.0f, 200.0f);
    private final BooleanSetting customColor = settings().in(group).bool("customfogcolor", false);
    private final ColorSetting color = settings().in(group).when(customColor::get).color("fogcolor", 0xFFD97757);
    private final GroupSetting system = settings().when(() -> variant.value() == Variant.SYSTEM).group("system");
    private final ColorSetting systemColor = settings().in(system).color("systemcolor", 0xFFFFFFFF);
    private final IntSetting systemStart = settings().in(system).integer("systemstart", 0, 0, 200);
    private final IntSetting systemEnd = settings().in(system).integer("systemend", 29, 5, 500);
    private final FloatSetting systemDensity = settings().in(system).floating("systemdensity", 2.4f, -1.0f, 10.0f, 2);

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
        boolean useSystem = variant.value() == Variant.SYSTEM;
        float density = systemDensity.get();
        float divisor = useSystem && density > 0.01f ? 1.0f / density : 1.0f;
        float end = useSystem ? systemEnd.get() / divisor : distance.get();
        float start = useSystem ? Math.min(end, systemStart.get() / divisor) : 2.0f;
        int rgb = useSystem ? systemColor.get() : customColor.get() ? color.get() : theme.accent();

        if (applied == null || applied.start() != start || applied.distance() != end
            || applied.color() != rgb || applied.system() != useSystem) {
            applied = useSystem ? new FogValue(start, end, rgb, true) : new FogValue(end, rgb);
            overrides.set(OverrideSlots.FOG, applied);
        }
    }
}
