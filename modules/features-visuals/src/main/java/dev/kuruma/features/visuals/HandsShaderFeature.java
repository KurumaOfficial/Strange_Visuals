package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import dev.kuruma.api.client.HandPass;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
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
import dev.kuruma.render.HandEffects;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.GameType;

/**
 * The reference's HandsShader: a screen effect on the first-person hand (a colour sweep, a rainbow,
 * card-game paint, smoke, stripes, a glowing outline, liquid glass or falling snow), or two of them
 * blended. Glass can hide the hand itself, leaving a glass silhouette over the world. The effects
 * are {@link HandEffects}; this feature holds the settings and runs them in the hand pass.
 *
 * <p>Or Strange Visuals' Shader Hand (ADR-0025): its liquid glass - the scene behind the hand blurred,
 * saturated, tinted, with an edge glow and a slight refraction - or a shader theme painted into the
 * hand through {@link dev.kuruma.render.Cosmos}.
 */
public final class HandsShaderFeature extends Feature implements HandPass.Listener {

    /** The effect choices, in the reference's order. */
    public enum Shader { NONE, SOLID, CHROMA, BALATRO, SMOKE, STRIPES, GLOW, GLASS, SNOW }

    private final long start = System.nanoTime();

    /** SOUP's hand effects, or Strange Visuals' Shader Hand. */
    public enum Variant { SOUP, STRANGE }

    /** Strange's modes: its glass, or a shader theme. */
    public enum StrangeMode { GLASS, SHADER }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final GroupSetting mode = settings().when(soup).group("mode");
    private final EnumSetting<Shader> main = settings().in(mode).enumValue("mainshader", Shader.class, Shader.GLASS);
    private final BooleanSetting dual = settings().in(mode).bool("dualshadermode", true);
    private final GroupSetting dualMode = settings().when(() -> soup.getAsBoolean() && dual.get()).group("dualmode");
    private final EnumSetting<Shader> shader1 = settings().in(dualMode).enumValue("shader1", Shader.class, Shader.GLOW);
    private final EnumSetting<Shader> shader2 = settings().in(dualMode).enumValue("shader2", Shader.class, Shader.SMOKE);
    private final EnumSetting<HandEffects.Mix> blendMode = settings().in(dualMode)
        .enumValue("blendmode", HandEffects.Mix.class, HandEffects.Mix.ADD);
    private final FloatSetting blendIntensity = settings().in(dualMode).floating("blendintensity", 1.0f, 0.0f, 1.0f);
    private final FloatSetting shader1Strength = settings().in(dualMode).floating("shader1strength", 1.0f, 0.0f, 1.0f);
    private final FloatSetting shader2Strength = settings().in(dualMode).floating("shader2strength", 1.0f, 0.0f, 1.0f);

    private final GroupSetting solid = settings().when(uses(Shader.SOLID)).group("solid");
    private final ColorSetting solidColor1 = settings().in(solid).color("solidcolor1", 0xFFE91E63);
    private final ColorSetting solidColor2 = settings().in(solid).color("solidcolor2", 0xFF9B59B6);
    private final FloatSetting gradientSpeed = settings().in(solid).floating("gradientspeed", 0.5f, 0.1f, 1.0f);

    private final GroupSetting chroma = settings().when(uses(Shader.CHROMA)).group("chroma");
    private final FloatSetting chromaSpeed = settings().in(chroma).floating("chromaspeed", 0.3f, 0.05f, 1.0f);
    private final FloatSetting chromaSaturation = settings().in(chroma).floating("chromasaturation", 0.5f, 0.1f, 1.0f);
    private final FloatSetting chromaBrightness = settings().in(chroma).floating("chromabrightness", 1.0f, 0.5f, 1.5f);

    private final GroupSetting balatro = settings().when(uses(Shader.BALATRO)).group("balatro");
    private final FloatSetting balatroSpeed = settings().in(balatro).floating("balatrospeed", 0.5f, 0.1f, 2.0f);
    private final ColorSetting balatroMain = settings().in(balatro).color("balatromaincolor", 0xFFDE443B);
    private final ColorSetting balatro2 = settings().in(balatro).color("balatrocolor2", 0xFF006BB4);
    private final ColorSetting balatro3 = settings().in(balatro).color("balatrocolor3", 0xFF162325);
    private final ColorSetting balatro4 = settings().in(balatro).color("balatrocolor4", 0xFF596600);

    private final GroupSetting smoke = settings().when(uses(Shader.SMOKE)).group("smoke");
    private final ColorSetting smokeColor = settings().in(smoke).color("smokecolor", 0xFF95A5A6);
    private final FloatSetting smokeIntensity = settings().in(smoke).floating("smokeintensity", 1.0f, 0.1f, 3.0f);
    private final FloatSetting smokeSpeed = settings().in(smoke).floating("smokespeed", 0.5f, 0.1f, 2.0f);

    private final GroupSetting stripes = settings().when(uses(Shader.STRIPES)).group("stripes");
    private final ColorSetting stripesColor1 = settings().in(stripes).color("stripescolor1", 0xFF778889);
    private final ColorSetting stripesColor2 = settings().in(stripes).color("stripescolor2", 0xFF5A6566);
    private final FloatSetting stripesWidth = settings().in(stripes).floating("stripeswidth", 0.3f, 0.05f, 0.5f);
    private final FloatSetting stripesSpeed = settings().in(stripes).floating("stripesspeed", 0.3f, 0.1f, 2.0f);

    private final GroupSetting snow = settings().when(uses(Shader.SNOW)).group("snow");
    private final ColorSetting snowColor = settings().in(snow).color("snowcolor", 0xFFFFFFFF);
    private final FloatSetting snowIntensity = settings().in(snow).floating("snowintensity", 1.0f, 0.1f, 3.0f);
    private final FloatSetting snowSpeed = settings().in(snow).floating("snowspeed", 1.0f, 0.1f, 2.0f);

    private final GroupSetting glow = settings().when(uses(Shader.GLOW)).group("glow");
    private final BooleanSetting fillGlow = settings().in(glow).bool("fillglow", true);
    private final FloatSetting glowRadius = settings().in(glow).floating("glowradius", 0.04f, 0.01f, 0.2f);
    private final FloatSetting glowPower = settings().in(glow).floating("glowpower", 0.75f, 0.1f, 2.0f);
    private final ColorSetting glowColor = settings().in(glow).color("glowcolor", 0xFF3498DB);
    private final FloatSetting glowDispersion = settings().in(glow).floating("glowdispersion", 5.0f, 1.0f, 10.0f);

    private final GroupSetting glass = settings().when(uses(Shader.GLASS)).group("glass");
    private final BooleanSetting hideHand = settings().in(glass).bool("glasshidehand", true);
    private final GroupSetting glassHand = settings().in(glass).when(() -> !hideHand.get()).group("glasshandeffect");
    private final FloatSetting glassBlurSize = settings().in(glassHand).floating("glassblursize", 50, 5, 200);
    private final FloatSetting glassQuality = settings().in(glassHand).floating("glassquality", 10.0f, 3.0f, 20.0f);
    private final FloatSetting glassDirection = settings().in(glassHand).floating("glassdirection", 10.0f, 4.0f, 16.0f);
    private final FloatSetting glassBrightness = settings().in(glassHand).floating("glassbrightness", 1.1f, 0.5f, 2.0f);
    private final GroupSetting glassBackground = settings().in(glass).when(() -> hideHand.get()).group("glassbackgroundeffect");
    private final IntSetting glassBackgroundBlur = settings().in(glassBackground).integer("glassbackgroundblur", 70, 10, 100);
    private final GroupSetting glassAdvanced = settings().in(glass).group("glassadvanced");
    private final FloatSetting glassRefraction = settings().in(glassAdvanced).floating("glassrefraction", 1.0f, 0.0f, 3.0f);
    private final BooleanSetting glassChromatic = settings().in(glassAdvanced).bool("glasschromatic", true);
    private final BooleanSetting glassDistortion = settings().in(glassAdvanced).bool("glassdistortion", false);

    // Strange Visuals' Shader Hand, with its defaults.
    private final GroupSetting strangeGroup = settings().when(strange).group("strange");
    private final EnumSetting<StrangeMode> strangeMode = settings().in(strangeGroup)
        .enumValue("strangemode", StrangeMode.class, StrangeMode.GLASS);
    private final BooleanSupplier strangeGlass = () -> strangeMode.value() == StrangeMode.GLASS;
    private final BooleanSupplier strangeShader = () -> strangeMode.value() == StrangeMode.SHADER;
    private final EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup).when(strangeShader)
        .enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final FloatSetting blurRadius = settings().in(strangeGroup).when(strangeGlass).floating("blurradius", 2.5f, 0.5f, 10.0f);
    private final IntSetting blurIterations = settings().in(strangeGroup).when(strangeGlass).integer("bluriterations", 3, 1, 8);
    private final FloatSetting saturation = settings().in(strangeGroup).when(strangeGlass).floating("saturation", 1.0f, 0.0f, 2.0f);
    private final BooleanSetting tint = settings().in(strangeGroup).when(strangeGlass).bool("tint", false);
    private final ColorSetting tintColor = settings().in(strangeGroup).when(() -> strangeGlass.getAsBoolean() && tint.get())
        .color("tintcolor", 0xFF00FFD4);
    private final FloatSetting tintStrength = settings().in(strangeGroup).when(() -> strangeGlass.getAsBoolean() && tint.get())
        .floating("tintstrength", 0.1f, 0.0f, 1.0f);
    private final BooleanSetting edgeGlow = settings().in(strangeGroup).when(strangeGlass).bool("edgeglow", true);
    private final FloatSetting edgeGlowStrength = settings().in(strangeGroup)
        .when(() -> strangeGlass.getAsBoolean() && edgeGlow.get()).floating("edgeglowstrength", 0.3f, 0.0f, 1.0f);
    private final BooleanSetting handGlow = settings().in(strangeGroup).when(strangeGlass).bool("handglow", false);
    private final ColorSetting handGlowColor = settings().in(strangeGroup).when(() -> strangeGlass.getAsBoolean() && handGlow.get())
        .color("handglowcolor", 0xFFAADCFF);
    private final FloatSetting handGlowStrength = settings().in(strangeGroup)
        .when(() -> strangeGlass.getAsBoolean() && handGlow.get()).floating("handglowstrength", 0.45f, 0.0f, 1.2f);
    private final FloatSetting starDensity = settings().in(strangeGroup).when(strangeShader).floating("stardensity", 28, 5, 60);
    private final FloatSetting starSpeed = settings().in(strangeGroup).when(strangeShader).floating("starspeed", 0.3f, 0.0f, 2.0f);
    private final FloatSetting shaderIntensity = settings().in(strangeGroup).when(strangeShader)
        .floating("shaderintensity", 0.8f, 0.0f, 2.0f);
    private final ColorSetting shaderColor = settings().in(strangeGroup).when(strangeShader).color("shadercolor", 0xFF6F24B3);
    private final BooleanSetting shaderEdgeGlow = settings().in(strangeGroup).when(strangeShader).bool("shaderedgeglow", true);
    private final FloatSetting shaderEdgeStrength = settings().in(strangeGroup)
        .when(() -> strangeShader.getAsBoolean() && shaderEdgeGlow.get()).floating("shaderedgestrength", 0.5f, 0.0f, 1.0f);
    private final BooleanSupplier pulseTheme = () -> strangeShader.getAsBoolean() && shaderTheme.value().pulse();
    private final FloatSetting pulseAlpha = settings().in(strangeGroup).when(pulseTheme).floating("pulsealpha", 0.75f, 0.05f, 1.5f);
    private final BooleanSetting pulseOnly = settings().in(strangeGroup).when(pulseTheme).bool("pulseeffectonly", false);
    private boolean strangeHand;

    private final HandEffects.Params first = new HandEffects.Params();
    private final HandEffects.Params second = new HandEffects.Params();
    private HandPass pass;
    private Overrides overrides;
    private boolean handHidden;

    public HandsShaderFeature() {
        super("handsshader", FeatureCategory.VISUALS);
    }

    /** Whether an effect's settings matter: it is the main effect, or one of the two blended. */
    private BooleanSupplier uses(Shader shader) {
        return () -> soup.getAsBoolean()
            && (main.value() == shader || dual.get() && (shader1.value() == shader || shader2.value() == shader));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        pass = services.require(HandPass.class);
        overrides = services.require(Overrides.class);
        pass.add(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (pass != null) {
            pass.remove(this);
        }
    }

    /** Whether vanilla draws the first-person hand this frame at all. */
    private static boolean handDrawn() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.player != null && minecraft.options.getCameraType().isFirstPerson() && !minecraft.options.hideGui
            && minecraft.gameMode != null && minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR;
    }

    @Override
    public void beforeHand() {
        strangeHand = strange.getAsBoolean() && handDrawn() && !EffectLimits.of(overrides).skipHandShaders();
        if (strangeHand) {
            dev.kuruma.render.Cosmos.begin();
            return;
        }
        // As the reference, glass chosen as the main effect with the hand hidden hides it in both modes.
        handHidden = main.value() == Shader.GLASS && hideHand.get() && handDrawn()
            && !EffectLimits.of(overrides).skipHandShaders();
        if (handHidden) {
            HandEffects.keepSceneWithoutHand();
        }
    }

    @Override
    public void afterHand() {
        if (strange.getAsBoolean()) {
            if (strangeHand) {
                strangeHand = false;
                strangeAfterHand();
            }
            return;
        }
        try {
            if (!handDrawn() || EffectLimits.of(overrides).skipHandShaders()) {
                return;
            }
            float time = (System.nanoTime() - start) / 1_000_000_000.0f;
            if (dual.get()) {
                HandEffects.Effect one = effect(shader1.value());
                HandEffects.Effect two = effect(shader2.value());
                fill(first, shader1.value(), time, false);
                fill(second, shader2.value(), time, false);
                HandEffects.applyTwo(one, first, two, second, blendMode.value(), blendIntensity.get(),
                    shader1Strength.get(), shader2Strength.get(), handHidden);
            } else if (main.value() != Shader.NONE) {
                fill(first, main.value(), time, true);
                HandEffects.apply(effect(main.value()), first, handHidden);
            }
        } finally {
            HandEffects.endFrame();
        }
    }

    /** Strange's glass or its shader theme in place of the hand, with the reference's numbers. */
    private void strangeAfterHand() {
        if (strangeMode.value() == StrangeMode.GLASS) {
            dev.kuruma.render.Cosmos.endGlass(new dev.kuruma.render.Cosmos.Glass(blurRadius.get(), blurIterations.get(),
                saturation.get(), tint.get() ? tintColor.get() : 0, tint.get() ? tintStrength.get() : 0,
                edgeGlow.get() ? edgeGlowStrength.get() : 0, handGlow.get() ? handGlowColor.get() : 0xFFFFFFFF,
                handGlow.get() ? handGlowStrength.get() : 0));
            return;
        }
        StrangeShaderTheme theme = shaderTheme.value();
        boolean pulse = theme.pulse();
        int userTint = shaderColor.get() | 0xFF000000;
        int base = pulse ? userTint : StrangeShaderTheme.mixColors(theme.primary(), userTint, 0.22f);
        int accent = StrangeShaderTheme.mixColors(theme.accent(), userTint, pulse ? 0.38f : 0.18f);
        dev.kuruma.render.Cosmos.endHand(new dev.kuruma.render.Cosmos.Look(theme.index(), base, accent,
            starDensity.get() * theme.density(), starSpeed.get() * theme.speed(), shaderIntensity.get() * theme.intensity(),
            shaderEdgeGlow.get() ? shaderEdgeStrength.get() * theme.edge() : 0, theme.pattern(), theme.sparkle(),
            theme.starMix(), pulse ? pulseAlpha.get() : 1.0f, pulse && pulseOnly.get(), 1.0f));
    }

    private static HandEffects.Effect effect(Shader shader) {
        return shader == Shader.NONE ? null : HandEffects.Effect.valueOf(shader.name());
    }

    /**
     * The effect's colours, numbers and time, as its shader reads them. {@code single}: drawn on
     * its own; the glass hide and background blur apply only then, as the reference set them.
     */
    private void fill(HandEffects.Params params, Shader shader, float time, boolean single) {
        java.util.Arrays.fill(params.colors, 0);
        java.util.Arrays.fill(params.values, 0);
        params.flags = 0;
        params.time = time;
        float[] v = params.values;
        int[] c = params.colors;
        switch (shader) {
            case SOLID -> {
                c[0] = solidColor1.get();
                c[1] = solidColor2.get();
                v[0] = Math.max((solidColor1.get() >>> 24) / 255f, (solidColor2.get() >>> 24) / 255f);
                params.time = time * gradientSpeed.get();
            }
            case CHROMA -> {
                v[0] = chromaSpeed.get();
                v[1] = chromaSaturation.get();
                v[2] = chromaBrightness.get();
            }
            case BALATRO -> {
                c[0] = balatroMain.get();
                c[1] = balatro2.get();
                c[2] = balatro3.get();
                c[3] = balatro4.get();
                params.time = time * balatroSpeed.get();
            }
            case SMOKE -> {
                c[0] = smokeColor.get();
                v[0] = smokeIntensity.get();
                params.time = time * smokeSpeed.get();
            }
            case STRIPES -> {
                c[0] = stripesColor1.get();
                c[1] = stripesColor2.get();
                v[0] = stripesWidth.get();
                v[1] = stripesSpeed.get();
            }
            case GLOW -> {
                c[0] = glowColor.get();
                v[0] = glowRadius.get();
                v[1] = glowPower.get();
                v[2] = glowDispersion.get();
                params.flags = fillGlow.get() ? 1 : 0;
            }
            case GLASS -> {
                v[0] = glassBlurSize.get();
                v[1] = glassQuality.get();
                v[2] = glassDirection.get();
                v[3] = glassRefraction.get();
                v[4] = glassBrightness.get();
                params.flags = (glassChromatic.get() ? 1 : 0) | (glassDistortion.get() ? 2 : 0);
                if (single) {
                    v[5] = glassBackgroundBlur.get();
                    params.flags |= hideHand.get() ? 4 : 0;
                }
            }
            case SNOW -> {
                c[0] = snowColor.get();
                v[0] = snowIntensity.get();
                v[1] = snowSpeed.get();
            }
            case NONE -> {
            }
        }
    }
}
