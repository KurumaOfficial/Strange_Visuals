package dev.kuruma.features.client.handsshader;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the HandsShader feature.
 *
 * <p>Mirrors Soup's {@code HandsShader} module: eight effects, optional dual-effect blending,
 * per-effect colour/animation parameters and the glass hide-hand/background-blur path.</p>
 */
final class HandShaderSettings {
    private final Setting<Boolean> dualShaderMode;
    private final Setting<HandShaderMode> mainShader;
    private final Setting<HandShaderMode> shader1;
    private final Setting<HandShaderMode> shader2;
    private final Setting<HandShaderBlendMode> blendMode;
    private final Setting<Float> blendIntensity;
    private final Setting<Float> shader1Strength;
    private final Setting<Float> shader2Strength;
    private final Setting<Integer> solidColor1;
    private final Setting<Integer> solidColor2;
    private final Setting<Float> gradientSpeed;
    private final Setting<Float> chromaSpeed;
    private final Setting<Float> chromaSaturation;
    private final Setting<Float> chromaBrightness;
    private final Setting<Float> balatroSpeed;
    private final Setting<Integer> balatroMainColor;
    private final Setting<Integer> balatroColor2;
    private final Setting<Integer> balatroColor3;
    private final Setting<Integer> balatroColor4;
    private final Setting<Integer> smokeColor;
    private final Setting<Float> smokeIntensity;
    private final Setting<Float> smokeSpeed;
    private final Setting<Integer> stripesColor1;
    private final Setting<Integer> stripesColor2;
    private final Setting<Float> stripesWidth;
    private final Setting<Float> stripesSpeed;
    private final Setting<Integer> snowColor;
    private final Setting<Float> snowIntensity;
    private final Setting<Float> snowSpeed;
    private final Setting<Boolean> fillGlow;
    private final Setting<Float> glowRadius;
    private final Setting<Float> glowPower;
    private final Setting<Integer> glowColor;
    private final Setting<Float> glowDispersion;
    private final Setting<Float> glassBlurSize;
    private final Setting<Float> glassQuality;
    private final Setting<Float> glassDirection;
    private final Setting<Float> glassRefraction;
    private final Setting<Float> glassBrightness;
    private final Setting<Boolean> glassChromatic;
    private final Setting<Boolean> glassDistortion;
    private final Setting<Boolean> glassHideHand;
    private final Setting<Float> glassBackgroundBlur;
    private final List<Setting<?>> all;

    HandShaderSettings() {
        this.dualShaderMode = Settings.bool("dualshadermode", true);
        this.mainShader = Settings.enumValue(
            "mainshader",
            HandShaderMode.class,
            HandShaderMode.GLASS
        );
        this.shader1 = Settings.enumValue("shader1", HandShaderMode.class, HandShaderMode.GLOW)
            .visibleWhen(dualShaderMode::value);
        this.shader2 = Settings.enumValue("shader2", HandShaderMode.class, HandShaderMode.SMOKE)
            .visibleWhen(dualShaderMode::value);
        this.blendMode = Settings.enumValue(
            "blendmode",
            HandShaderBlendMode.class,
            HandShaderBlendMode.ADD
        ).visibleWhen(dualShaderMode::value);
        this.blendIntensity = Settings.floating("blendintensity", 1.0f, 0.0f, 1.0f)
            .visibleWhen(dualShaderMode::value);
        this.shader1Strength = Settings.floating("shader1strength", 1.0f, 0.0f, 1.0f)
            .visibleWhen(dualShaderMode::value);
        this.shader2Strength = Settings.floating("shader2strength", 1.0f, 0.0f, 1.0f)
            .visibleWhen(dualShaderMode::value);

        this.solidColor1 = Settings.color("solidcolor1", 0xFFE91E63).visibleWhen(this::usesSolid);
        this.solidColor2 = Settings.color("solidcolor2", 0xFF9B59B6).visibleWhen(this::usesSolid);
        this.gradientSpeed = Settings.floating("gradientspeed", 0.5f, 0.1f, 1.0f)
            .visibleWhen(this::usesSolid);

        this.chromaSpeed = Settings.floating("chromaspeed", 0.3f, 0.05f, 1.0f)
            .visibleWhen(this::usesChroma);
        this.chromaSaturation = Settings.floating("chromasaturation", 0.5f, 0.1f, 1.0f)
            .visibleWhen(this::usesChroma);
        this.chromaBrightness = Settings.floating("chromabrightness", 1.0f, 0.5f, 1.5f)
            .visibleWhen(this::usesChroma);

        this.balatroSpeed = Settings.floating("balatrospeed", 0.5f, 0.1f, 2.0f)
            .visibleWhen(this::usesBalatro);
        this.balatroMainColor = Settings.color("balatromaincolor", 0xFFDE443B)
            .visibleWhen(this::usesBalatro);
        this.balatroColor2 = Settings.color("balatrocolor2", 0xFF006BB4)
            .visibleWhen(this::usesBalatro);
        this.balatroColor3 = Settings.color("balatrocolor3", 0xFF162325)
            .visibleWhen(this::usesBalatro);
        this.balatroColor4 = Settings.color("balatrocolor4", 0xFF596600)
            .visibleWhen(this::usesBalatro);

        this.smokeColor = Settings.color("smokecolor", 0xFF95A5A6)
            .visibleWhen(this::usesSmoke);
        this.smokeIntensity = Settings.floating("smokeintensity", 1.0f, 0.1f, 3.0f)
            .visibleWhen(this::usesSmoke);
        this.smokeSpeed = Settings.floating("smokespeed", 0.5f, 0.1f, 2.0f)
            .visibleWhen(this::usesSmoke);

        this.stripesColor1 = Settings.color("stripescolor1", 0xFF778889)
            .visibleWhen(this::usesStripes);
        this.stripesColor2 = Settings.color("stripescolor2", 0xFF5A6566)
            .visibleWhen(this::usesStripes);
        this.stripesWidth = Settings.floating("stripeswidth", 0.3f, 0.05f, 0.5f)
            .visibleWhen(this::usesStripes);
        this.stripesSpeed = Settings.floating("stripesspeed", 0.3f, 0.1f, 2.0f)
            .visibleWhen(this::usesStripes);

        this.snowColor = Settings.color("snowcolor", 0xFFFFFFFF).visibleWhen(this::usesSnow);
        this.snowIntensity = Settings.floating("snowintensity", 1.0f, 0.1f, 3.0f)
            .visibleWhen(this::usesSnow);
        this.snowSpeed = Settings.floating("snowspeed", 1.0f, 0.1f, 2.0f)
            .visibleWhen(this::usesSnow);

        this.fillGlow = Settings.bool("fillglow", true).visibleWhen(this::usesGlow);
        this.glowRadius = Settings.floating("glowradius", 0.04f, 0.01f, 0.2f)
            .visibleWhen(this::usesGlow);
        this.glowPower = Settings.floating("glowpower", 0.75f, 0.1f, 2.0f)
            .visibleWhen(this::usesGlow);
        this.glowColor = Settings.color("glowcolor", 0xFF3498DB).visibleWhen(this::usesGlow);
        this.glowDispersion = Settings.floating("glowdispersion", 5.0f, 1.0f, 10.0f)
            .visibleWhen(this::usesGlow);

        this.glassHideHand = Settings.bool("glasshidehand", true)
            .visibleWhen(this::usesGlass);
        this.glassBlurSize = Settings.floating("glassblursize", 50.0f, 5.0f, 200.0f)
            .visibleWhen(() -> usesGlass() && !glassHideHand.value());
        this.glassQuality = Settings.floating("glassquality", 10.0f, 3.0f, 20.0f)
            .visibleWhen(() -> usesGlass() && !glassHideHand.value());
        this.glassDirection = Settings.floating("glassdirection", 10.0f, 4.0f, 16.0f)
            .visibleWhen(() -> usesGlass() && !glassHideHand.value());
        this.glassRefraction = Settings.floating("glassrefraction", 1.0f, 0.0f, 3.0f)
            .visibleWhen(this::usesGlass);
        this.glassBrightness = Settings.floating("glassbrightness", 1.1f, 0.5f, 2.0f)
            .visibleWhen(() -> usesGlass() && !glassHideHand.value());
        this.glassChromatic = Settings.bool("glasschromatic", true)
            .visibleWhen(this::usesGlass);
        this.glassDistortion = Settings.bool("glassdistortion", false)
            .visibleWhen(this::usesGlass);
        this.glassBackgroundBlur = Settings.floating(
            "glassbackgroundblur",
            70.0f,
            10.0f,
            100.0f
        ).visibleWhen(() -> usesGlass() && glassHideHand.value());

        this.all = List.of(
            dualShaderMode,
            mainShader,
            shader1,
            shader2,
            blendMode,
            blendIntensity,
            shader1Strength,
            shader2Strength,
            solidColor1,
            solidColor2,
            gradientSpeed,
            chromaSpeed,
            chromaSaturation,
            chromaBrightness,
            balatroSpeed,
            balatroMainColor,
            balatroColor2,
            balatroColor3,
            balatroColor4,
            smokeColor,
            smokeIntensity,
            smokeSpeed,
            stripesColor1,
            stripesColor2,
            stripesWidth,
            stripesSpeed,
            snowColor,
            snowIntensity,
            snowSpeed,
            fillGlow,
            glowRadius,
            glowPower,
            glowColor,
            glowDispersion,
            glassHideHand,
            glassBlurSize,
            glassQuality,
            glassDirection,
            glassRefraction,
            glassBrightness,
            glassChromatic,
            glassDistortion,
            glassBackgroundBlur
        );
    }

    private boolean uses(HandShaderMode mode) {
        return mainShader.value() == mode
            || (dualShaderMode.value()
                && (shader1.value() == mode || shader2.value() == mode));
    }

    private boolean usesSolid() {
        return uses(HandShaderMode.SOLID);
    }

    private boolean usesChroma() {
        return uses(HandShaderMode.CHROMA);
    }

    private boolean usesBalatro() {
        return uses(HandShaderMode.BALATRO);
    }

    private boolean usesSmoke() {
        return uses(HandShaderMode.SMOKE);
    }

    private boolean usesStripes() {
        return uses(HandShaderMode.STRIPES);
    }

    private boolean usesSnow() {
        return uses(HandShaderMode.SNOW);
    }

    private boolean usesGlow() {
        return uses(HandShaderMode.GLOW);
    }

    private boolean usesGlass() {
        return uses(HandShaderMode.GLASS);
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean dualShaderMode() {
        return dualShaderMode.value();
    }

    HandShaderMode mainShader() {
        return mainShader.value();
    }

    HandShaderMode shader1() {
        return shader1.value();
    }

    HandShaderMode shader2() {
        return shader2.value();
    }

    HandShaderBlendMode blendMode() {
        return blendMode.value();
    }

    float blendIntensity() {
        return blendIntensity.value();
    }

    float shader1Strength() {
        return shader1Strength.value();
    }

    float shader2Strength() {
        return shader2Strength.value();
    }

    int solidColor1() {
        return solidColor1.value();
    }

    int solidColor2() {
        return solidColor2.value();
    }

    float gradientSpeed() {
        return gradientSpeed.value();
    }

    float chromaSpeed() {
        return chromaSpeed.value();
    }

    float chromaSaturation() {
        return chromaSaturation.value();
    }

    float chromaBrightness() {
        return chromaBrightness.value();
    }

    float balatroSpeed() {
        return balatroSpeed.value();
    }

    int balatroMainColor() {
        return balatroMainColor.value();
    }

    int balatroColor2() {
        return balatroColor2.value();
    }

    int balatroColor3() {
        return balatroColor3.value();
    }

    int balatroColor4() {
        return balatroColor4.value();
    }

    int smokeColor() {
        return smokeColor.value();
    }

    float smokeIntensity() {
        return smokeIntensity.value();
    }

    float smokeSpeed() {
        return smokeSpeed.value();
    }

    int stripesColor1() {
        return stripesColor1.value();
    }

    int stripesColor2() {
        return stripesColor2.value();
    }

    float stripesWidth() {
        return stripesWidth.value();
    }

    float stripesSpeed() {
        return stripesSpeed.value();
    }

    int snowColor() {
        return snowColor.value();
    }

    float snowIntensity() {
        return snowIntensity.value();
    }

    float snowSpeed() {
        return snowSpeed.value();
    }

    boolean fillGlow() {
        return fillGlow.value();
    }

    float glowRadius() {
        return glowRadius.value();
    }

    float glowPower() {
        return glowPower.value();
    }

    int glowColor() {
        return glowColor.value();
    }

    float glowDispersion() {
        return glowDispersion.value();
    }

    float glassBlurSize() {
        return glassBlurSize.value();
    }

    float glassQuality() {
        return glassQuality.value();
    }

    float glassDirection() {
        return glassDirection.value();
    }

    float glassRefraction() {
        return glassRefraction.value();
    }

    float glassBrightness() {
        return glassBrightness.value();
    }

    boolean glassChromatic() {
        return glassChromatic.value();
    }

    boolean glassDistortion() {
        return glassDistortion.value();
    }

    boolean glassHideHand() {
        return glassHideHand.value();
    }

    float glassBackgroundBlur() {
        return glassBackgroundBlur.value();
    }
}
