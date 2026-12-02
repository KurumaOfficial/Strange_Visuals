package dev.kuruma.features.visuals;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.Consumer;
import net.minecraft.resources.Identifier;

/**
 * Enchantment glint in a colour of one's own: every glint draws with a white streak texture tinted
 * by the colour, its pattern spread one to five times wider (ADR-0092). Or the sixth style's glint
 * (ADR-0263): a shader draws it, static, gradient or pearl, in a silk, snake or
 * pixel pattern, in place of vanilla's glint or over it, optionally on all gear with durability.
 */
public final class GlintFeature extends Feature {

    /** The white streak texture the glint is drawn with. */
    static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("kuruma", "textures/glint/shine.png");
    /** The spreads 1 to 5, as fractions of the reference's 6.25. */
    private static final float[] SPREADS = {0.16f, 0.24f, 0.32f, 0.42f, 0.5f};

    /** Vanilla's glint tinted by a texture, or the sixth style's shader glint. */
    public enum Look { CLASSIC, STYLE6 }

    /** How the shader colours the glint: one colour, back and forth between two, or a drifting pearl sheen. */
    public enum ColorMode { STATIC, GRADIENT, PEARL }

    /** The shader's pattern: flowing ribbons, snakes along a Hilbert curve, falling pixels. */
    public enum Pattern { SILK, SNAKE, PIXELS }

    private final EnumSetting<Look> look = settings().enumValue("look", Look.class, Look.CLASSIC);
    private final ColorSetting color = settings().color("color", 0xFFFFFFFF);
    private final IntSetting spread = settings().when(() -> look.value() == Look.CLASSIC).integer("spread", 1, 1, 5);
    private final EnumSetting<ColorMode> colorMode = settings().when(() -> look.value() == Look.STYLE6)
        .enumValue("style6mode", ColorMode.class, ColorMode.STATIC);
    private final ColorSetting secondColor = settings()
        .when(() -> look.value() == Look.STYLE6 && colorMode.value() == ColorMode.GRADIENT)
        .color("style6secondcolor", 0xFF6AA8FF);
    private final EnumSetting<Pattern> pattern = settings().when(() -> look.value() == Look.STYLE6)
        .enumValue("style6pattern", Pattern.class, Pattern.SILK);
    private final FloatSetting speed = settings().when(() -> look.value() == Look.STYLE6)
        .steppedFloat("style6speed", 1.0f, 0.1f, 4.0f, 0.1f);
    private final FloatSetting patternScale = settings().when(() -> look.value() == Look.STYLE6)
        .steppedFloat("style6scale", 1.0f, 0.25f, 3.0f, 0.05f);
    private final FloatSetting brightness = settings().when(() -> look.value() == Look.STYLE6)
        .steppedFloat("style6brightness", 1.0f, 0.2f, 2.5f, 0.1f);
    private final BooleanSetting overVanilla = settings().when(() -> look.value() == Look.STYLE6)
        .bool("style6over", false);
    private final BooleanSetting allGear = settings().when(() -> look.value() == Look.STYLE6)
        .bool("style6allgear", false);
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public GlintFeature() {
        super("glint", FeatureCategory.VISUALS);
    }

    /** How much wider the glint pattern is at {@code spread} (1 to 5). */
    static float scale(int spread) {
        return 6.25f * SPREADS[spread - 1];
    }

    /** The look for {@code argb} and {@code spread}: the colour's alpha is not used. */
    static OverrideSlots.GlintLook look(int argb, int spread) {
        return new OverrideSlots.GlintLook(TEXTURE, (argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f,
            (argb & 0xFF) / 255.0f, scale(spread));
    }

    /** The shader's look for the settings: the mode and pattern by their order in the shader. */
    static OverrideSlots.GlintShaderLook shaderLook(int first, int second, ColorMode mode, Pattern pattern,
                                                    float speed, float scale, float brightness, boolean over,
                                                    boolean allGear) {
        return new OverrideSlots.GlintShaderLook(first, second, mode.ordinal(), pattern.ordinal(), speed, scale,
            brightness, over, allGear);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        for (var setting : new dev.kuruma.api.setting.Setting<?>[] {look, color, spread, colorMode, secondColor,
            pattern, speed, patternScale, brightness, overVanilla, allGear}) {
            setting.addListener(applyListener);
        }
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        for (var setting : new dev.kuruma.api.setting.Setting<?>[] {look, color, spread, colorMode, secondColor,
            pattern, speed, patternScale, brightness, overVanilla, allGear}) {
            setting.removeListener(applyListener);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.GLINT);
            overrides.clear(OverrideSlots.GLINT_SHADER);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        if (look.value() == Look.STYLE6) {
            overrides.clear(OverrideSlots.GLINT);
            overrides.set(OverrideSlots.GLINT_SHADER, shaderLook(color.get(), secondColor.get(), colorMode.value(),
                pattern.value(), speed.get(), patternScale.get(), brightness.get(), overVanilla.get(), allGear.get()));
        } else {
            overrides.clear(OverrideSlots.GLINT_SHADER);
            overrides.set(OverrideSlots.GLINT, look(color.get(), spread.get()));
        }
    }
}
