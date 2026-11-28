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
 * too; a new value object is made only when something changed. The style 4 variant uses separate
 * distances and a common density factor. The style 6 variant (World Customizer's fog, ADR-0124)
 * recolours vanilla's fog, gives it a range of its own or removes it.
 */
public final class FogFeature extends Feature {

    enum Variant { STYLE1, STYLE4, STYLE6, STYLE8 }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final GroupSetting group = settings().when(() -> variant.value() == Variant.STYLE1).group("fog");
    private final FloatSetting distance = settings().in(group).floating("fogdistance", 100.0f, 20.0f, 200.0f);
    private final BooleanSetting customColor = settings().in(group).bool("customfogcolor", false);
    private final ColorSetting color = settings().in(group).when(customColor::get).color("fogcolor", 0xFFD97757);
    private final GroupSetting style4 = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final ColorSetting style4Color = settings().in(style4).color("style4color", 0xFFFFFFFF);
    private final IntSetting style4Start = settings().in(style4).integer("style4start", 0, 0, 200);
    private final IntSetting style4End = settings().in(style4).integer("style4end", 29, 5, 500);
    private final FloatSetting style4Density = settings().in(style4).floating("style4density", 2.4f, -1.0f, 10.0f, 2);

    private final GroupSetting style6 = settings().when(() -> variant.value() == Variant.STYLE6).group("style6");
    private final BooleanSetting style6Customize = settings().in(style6).bool("style6customize", true);
    private final BooleanSetting style6Remove = settings().in(style6).bool("style6remove", false);
    private final BooleanSetting style6CustomRange = settings().in(style6).when(() -> style6Customize.get() && !style6Remove.get())
        .bool("style6customrange", false);
    private final FloatSetting style6Range = settings().in(style6)
        .when(() -> style6Customize.get() && style6CustomRange.get() && !style6Remove.get())
        .steppedFloat("style6range", 0.3f, 0.1f, 1.0f, 0.01f);
    private final BooleanSetting style6ClientColor = settings().in(style6).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);

    private Overrides overrides;
    private final GroupSetting style8 = settings().when(() -> variant.value() == Variant.STYLE8).group("style8");
    private final FloatSetting style8Range = settings().in(style8).steppedFloat("style8range", 120.0f, 8.0f, 320.0f, 4.0f);
    private final ColorSetting style8Color = settings().in(style8).color("style8color", 0xFF33406B);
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
        if (variant.value() == Variant.STYLE8) {
            FogValue value = FogValue.style8(style8Range.get(), style8Color.get());
            if (!value.equals(applied)) {
                applied = value;
                overrides.set(OverrideSlots.FOG, applied);
            }
            return;
        }
        if (variant.value() == Variant.STYLE6) {
            FogValue value = style6Value();
            if (value == null) {
                if (applied != null || overrides.get(OverrideSlots.FOG) != null) {
                    overrides.clear(OverrideSlots.FOG);
                }
                applied = null;
            } else if (!value.equals(applied)) {
                applied = value;
                overrides.set(OverrideSlots.FOG, applied);
            }
            return;
        }
        boolean useStyle4 = variant.value() == Variant.STYLE4;
        float density = style4Density.get();
        float divisor = useStyle4 && density > 0.01f ? 1.0f / density : 1.0f;
        float end = useStyle4 ? style4End.get() / divisor : distance.get();
        float start = useStyle4 ? Math.min(end, style4Start.get() / divisor) : 2.0f;
        int rgb = useStyle4 ? style4Color.get() : customColor.get() ? color.get() : theme.accent();

        if (applied == null || applied.start() != start || applied.distance() != end
            || applied.color() != rgb || applied.style4() != useStyle4) {
            applied = useStyle4 ? new FogValue(start, end, rgb, true) : new FogValue(end, rgb);
            overrides.set(OverrideSlots.FOG, applied);
        }
    }

    /**
     * The sixth style's fog (ADR-0124): with "customise" the fog takes the client's or its own
     * colour, and with a range of its own ends at the share times 250 blocks; "remove" takes all
     * fog away, coloured or not. Neither: vanilla's fog, no override.
     */
    FogValue style6Value() {
        boolean recolour = style6Customize.get();
        int colour = recolour ? (style6ClientColor.get() ? theme.accent() : style6Color.get()) | 0xFF000000 : 0;
        if (style6Remove.get()) {
            return FogValue.style6(FogValue.Style6.CLEAR, Float.MAX_VALUE, colour);
        }
        if (!recolour) {
            return null;
        }
        if (style6CustomRange.get()) {
            return FogValue.style6(FogValue.Style6.RANGE, style6Range.get() * 250.0f, colour);
        }
        return FogValue.style6(FogValue.Style6.VANILLA, 0.0f, colour);
    }
}
