package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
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
import dev.kuruma.render.Style8HandFx;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

/**
 * The reference's HandsShader: a screen effect on the first-person hand (a colour sweep, a rainbow,
 * card-game paint, smoke, stripes, a glowing outline, liquid glass or falling snow), or two of them
 * blended. Glass can hide the hand itself, leaving a glass silhouette over the world. The effects
 * are {@link HandEffects}; this feature holds the settings and runs them in the hand pass.
 *
 * <p>Or style 2's Shader Hand (ADR-0025): its liquid glass - the scene behind the hand blurred,
 * saturated, tinted, with an edge glow and a slight refraction - or a shader theme painted into the
 * hand through {@link dev.kuruma.render.Cosmos}.
 */
public final class HandsShaderFeature extends Feature implements HandPass.Listener {

    /** The effect choices, in the reference's order. */
    public enum Shader { NONE, SOLID, CHROMA, BALATRO, SMOKE, STRIPES, GLOW, GLASS, SNOW }

    private final long start = System.nanoTime();

    public enum Variant { STYLE1, STYLE2, STYLE4, STYLE6, STYLE8 }

    /** Style 2's modes: its glass, or a shader theme. */
    /** Style 2's glass, its shader theme, or its theme per held item ("Custom Shader"). */
    public enum Style2Mode { GLASS, SHADER, CUSTOM }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final BooleanSupplier style4 = () -> variant.value() == Variant.STYLE4;
    private final BooleanSupplier style6 = () -> variant.value() == Variant.STYLE6;
    private final BooleanSupplier style8 = () -> variant.value() == Variant.STYLE8;
    private final GroupSetting mode = settings().when(style1).group("mode");
    private final EnumSetting<Shader> main = settings().in(mode).enumValue("mainshader", Shader.class, Shader.GLASS);
    private final BooleanSetting dual = settings().in(mode).bool("dualshadermode", true);
    private final GroupSetting dualMode = settings().when(() -> style1.getAsBoolean() && dual.get()).group("dualmode");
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

    // Style 2's Shader Hand, with its defaults.
    private final GroupSetting style2Group = settings().when(style2).group("style2");
    private final EnumSetting<Style2Mode> style2Mode = settings().in(style2Group)
        .enumValue("style2mode", Style2Mode.class, Style2Mode.GLASS);
    private final BooleanSupplier style2Glass = () -> style2Mode.value() == Style2Mode.GLASS;
    private final BooleanSupplier style2Shader = () -> style2Mode.value() != Style2Mode.GLASS;
    private final BooleanSupplier style2Custom = () -> style2Mode.value() == Style2Mode.CUSTOM;
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group).when(style2Shader)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final FloatSetting blurRadius = settings().in(style2Group).when(style2Glass).floating("blurradius", 2.5f, 0.5f, 10.0f);
    private final IntSetting blurIterations = settings().in(style2Group).when(style2Glass).integer("bluriterations", 3, 1, 8);
    private final FloatSetting saturation = settings().in(style2Group).when(style2Glass).floating("saturation", 1.0f, 0.0f, 2.0f);
    private final BooleanSetting tint = settings().in(style2Group).when(style2Glass).bool("tint", false);
    private final ColorSetting tintColor = settings().in(style2Group).when(() -> style2Glass.getAsBoolean() && tint.get())
        .color("tintcolor", 0xFF00FFD4);
    private final FloatSetting tintStrength = settings().in(style2Group).when(() -> style2Glass.getAsBoolean() && tint.get())
        .floating("tintstrength", 0.1f, 0.0f, 1.0f);
    private final BooleanSetting edgeGlow = settings().in(style2Group).when(style2Glass).bool("edgeglow", true);
    private final FloatSetting edgeGlowStrength = settings().in(style2Group)
        .when(() -> style2Glass.getAsBoolean() && edgeGlow.get()).floating("edgeglowstrength", 0.3f, 0.0f, 1.0f);
    private final BooleanSetting handGlow = settings().in(style2Group).when(style2Glass).bool("handglow", false);
    private final ColorSetting handGlowColor = settings().in(style2Group).when(() -> style2Glass.getAsBoolean() && handGlow.get())
        .color("handglowcolor", 0xFFAADCFF);
    private final FloatSetting handGlowStrength = settings().in(style2Group)
        .when(() -> style2Glass.getAsBoolean() && handGlow.get()).floating("handglowstrength", 0.45f, 0.0f, 1.2f);
    private final FloatSetting starDensity = settings().in(style2Group).when(style2Shader).floating("stardensity", 28, 5, 60);
    private final FloatSetting starSpeed = settings().in(style2Group).when(style2Shader).floating("starspeed", 0.3f, 0.0f, 2.0f);
    private final FloatSetting shaderIntensity = settings().in(style2Group).when(style2Shader)
        .floating("shaderintensity", 0.8f, 0.0f, 2.0f);
    private final ColorSetting shaderColor = settings().in(style2Group).when(style2Shader).color("shadercolor", 0xFF6F24B3);
    private final BooleanSetting shaderEdgeGlow = settings().in(style2Group).when(style2Shader).bool("shaderedgeglow", true);
    private final FloatSetting shaderEdgeStrength = settings().in(style2Group)
        .when(() -> style2Shader.getAsBoolean() && shaderEdgeGlow.get()).floating("shaderedgestrength", 0.5f, 0.0f, 1.0f);
    private final BooleanSupplier pulseTheme = () -> style2Shader.getAsBoolean() && shaderTheme.value().pulse();
    private final FloatSetting pulseAlpha = settings().in(style2Group).when(pulseTheme).floating("pulsealpha", 0.75f, 0.05f, 1.5f);
    private final BooleanSetting pulseOnly = settings().in(style2Group).when(pulseTheme).bool("pulseeffectonly", false);
    /** Style 2's default item profiles (its item-shaders.json as it first writes it). */
    private final dev.kuruma.api.setting.ItemThemesSetting itemThemes = settings().in(style2Group).when(style2Custom)
        .itemThemes("itemthemes", style2Profiles());

    private final GroupSetting style4Group = settings().when(style4).group("style4");
    private final EnumSetting<HandEffects.Style4Effect> style4Effect = settings().in(style4Group)
        .enumValue("style4effect", HandEffects.Style4Effect.class, HandEffects.Style4Effect.LIQUID_GLASS);
    private final BooleanSupplier style4Liquid = () -> style4Effect.value() == HandEffects.Style4Effect.LIQUID_GLASS;
    private final BooleanSupplier style4Plain = () -> style4Effect.value() == HandEffects.Style4Effect.GLASS;
    private final FloatSetting style4Distortion = settings().in(style4Group).when(style4Liquid)
        .floating("style4distortion", 0.08f, 0f, 0.3f, 3);
    private final IntSetting style4EdgeRadius = settings().in(style4Group).when(style4Liquid)
        .integer("style4edgeradius", 4, 1, 10);
    private final FloatSetting style4Brightness = settings().in(style4Group)
        .when(() -> style4Liquid.getAsBoolean() || style4Plain.getAsBoolean())
        .steppedFloat("style4brightness", 1.1f, 0.5f, 2f, 0.05f);
    private final BooleanSetting style4HideHand = settings().in(style4Group).when(style4Plain)
        .bool("style4hidehand", true);
    private final FloatSetting style4Blur = settings().in(style4Group).when(this::style4UsesWorld)
        .steppedFloat("style4blur", 70f, 0f, 150f, 5f);
    private final BooleanSetting style4Dual = settings().in(style4Group).when(style4Liquid).bool("style4dual", false);
    private final BooleanSupplier style4Blending = () -> style4Liquid.getAsBoolean() && style4Dual.get();
    private final EnumSetting<HandEffects.Style4Mix> style4Mix = settings().in(style4Group).when(style4Blending)
        .enumValue("style4mix", HandEffects.Style4Mix.class, HandEffects.Style4Mix.ADD);
    private final FloatSetting style4BlendAmount = settings().in(style4Group).when(style4Blending)
        .steppedFloat("style4blendamount", 1f, 0f, 1f, 0.05f);
    private final FloatSetting style4LiquidStrength = settings().in(style4Group).when(style4Blending)
        .steppedFloat("style4liquidstrength", 1f, 0f, 1f, 0.05f);
    private final FloatSetting style4SolidStrength = settings().in(style4Group).when(style4Blending)
        .steppedFloat("style4solidstrength", 1f, 0f, 1f, 0.05f);
    private final BooleanSupplier style4Solid = () -> style4Blending.getAsBoolean()
        || style4Effect.value() == HandEffects.Style4Effect.SOLID;
    private final ColorSetting style4Color1 = settings().in(style4Group).when(style4Solid).color("style4color1", 0xFFE66450);
    private final ColorSetting style4Color2 = settings().in(style4Group).when(style4Solid).color("style4color2", 0xFF5064E6);
    private final BooleanSetting style4Animate = settings().in(style4Group).when(style4Solid).bool("style4animate", true);
    private final FloatSetting style4Speed = settings().in(style4Group).when(() -> style4Solid.getAsBoolean() && style4Animate.get())
        .floating("style4speed", 0.5f, 0.1f, 2f, 1);
    private final FloatSetting style4Position = settings().in(style4Group).when(() -> style4Solid.getAsBoolean() && !style4Animate.get())
        .floating("style4position", 0f, 0f, 1f, 2);
    // The sixth style's pattern, outline and trail on the held item (ADR-0178), with its defaults.
    private final GroupSetting style6Group = settings().when(style6).group("style6");
    private final BooleanSetting style6Pattern = settings().in(style6Group).bool("style6pattern", false);
    private final BooleanSetting style6Outline = settings().in(style6Group).bool("style6outline", false);
    private final EnumSetting<dev.kuruma.render.HandSilhouettes.Pattern> style6PatternType = settings().in(style6Group)
        .when(style6Pattern::get).enumValue("style6patterntype", dev.kuruma.render.HandSilhouettes.Pattern.class,
            dev.kuruma.render.HandSilhouettes.Pattern.NEBULA);
    private final BooleanSetting style6Trail = settings().in(style6Group).bool("style6trail", false);
    private final FloatSetting style6TrailLength = settings().in(style6Group).when(style6Trail::get)
        .steppedFloat("style6traillength", 0.9f, 0.5f, 0.97f, 0.01f);
    private final FloatSetting style6TrailDensity = settings().in(style6Group).when(style6Trail::get)
        .steppedFloat("style6traildensity", 0.8f, 0.1f, 2.0f, 0.05f);
    private final FloatSetting style6Speed = settings().in(style6Group).when(style6Pattern::get)
        .steppedFloat("style6speed", 1.0f, 0.1f, 3.0f, 0.1f);
    private final FloatSetting style6Opacity = settings().in(style6Group).when(style6Pattern::get)
        .steppedFloat("style6opacity", 0.5f, 0.1f, 1.0f, 0.05f);
    private final BooleanSetting style6PatternOnly = settings().in(style6Group).when(style6Pattern::get)
        .bool("style6patternonly", false);
    private final BooleanSupplier style6Colored = () -> style6Pattern.get() || style6Outline.get() || style6Trail.get();
    private final BooleanSetting style6ClientColor = settings().in(style6Group).when(style6Colored)
        .bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group)
        .when(() -> style6Colored.getAsBoolean() && !style6ClientColor.get()).color("style6color", 0xFFFFFFFF);
    private final Style6HandLayers style6Layers = new Style6HandLayers(
        () -> style6.getAsBoolean() && !EffectLimits.of(this.overrides).skipHandShaders(), this::style6Rgb, new Style6HandLayers.Look() {
            @Override public boolean pattern() { return style6Pattern.get(); }
            @Override public boolean outline() { return style6Outline.get(); }
            @Override public boolean trail() { return style6Trail.get(); }
            @Override public dev.kuruma.render.HandSilhouettes.Pattern patternType() { return style6PatternType.value(); }
            @Override public float speed() { return style6Speed.get(); }
            @Override public float opacity() { return style6Opacity.get(); }
            @Override public boolean patternOnly() { return style6PatternOnly.get(); }
            @Override public float trailLength() { return style6TrailLength.get(); }
            @Override public float trailDensity() { return style6TrailDensity.get(); }
        });
    // The eighth style's outline and trail on the hand (ADR-0218), with its defaults, ranges and steps.
    private final GroupSetting style8Group = settings().when(style8).group("style8");
    private final EnumSetting<Style8HandFx.Outline> style8Outline = settings().in(style8Group)
        .enumValue("style8outline", Style8HandFx.Outline.class, Style8HandFx.Outline.ENERGY);
    private final EnumSetting<Style8HandFx.Trail> style8Trail = settings().in(style8Group)
        .enumValue("style8trail", Style8HandFx.Trail.class, Style8HandFx.Trail.SMOKE);
    private final ColorSetting style8Color = settings().in(style8Group).color("style8color", 0xFFAFC6FF);
    private final FloatSetting style8Strength = settings().in(style8Group)
        .steppedFloat("style8strength", 1.2f, 0.2f, 2.5f, 0.05f);
    private final FloatSetting style8TrailStrength = settings().in(style8Group)
        .steppedFloat("style8trailstrength", 1.2f, 0.2f, 3.0f, 0.05f);
    private dev.kuruma.api.client.ClientTheme theme;
    /** The eighth style's buffers are held (they are freed when the variant is left or the feature is off). */
    private boolean style8Held;
    private boolean style4Hand;
    private boolean style2Hand;
    /** This frame paints each hand on its own: their items have different themes. */
    private boolean splitThisFrame;

    private final HandEffects.Params first = new HandEffects.Params();
    private final HandEffects.Params second = new HandEffects.Params();
    private HandPass pass;
    private Overrides overrides;
    private boolean handHidden;

    public HandsShaderFeature() {
        super("handsshader", FeatureCategory.VISUALS);
    }

    /** Style 2's three default profiles, in its order. */
    private static dev.kuruma.api.setting.ItemThemes style2Profiles() {
        java.util.Map<String, dev.kuruma.api.setting.ItemTheme> profiles = new java.util.LinkedHashMap<>();
        profiles.put("minecraft:diamond_sword",
            new dev.kuruma.api.setting.ItemTheme(Style2ShaderTheme.COSMOS, 0x8473FF, 0.18f, null, null));
        profiles.put("minecraft:netherite_sword",
            new dev.kuruma.api.setting.ItemTheme(Style2ShaderTheme.AURORA, 0x7BF5D2, 0.22f, null, null));
        profiles.put("minecraft:totem_of_undying",
            new dev.kuruma.api.setting.ItemTheme(Style2ShaderTheme.PLASMA, 0xFFD27C, 0.30f, 0.85f, true));
        return dev.kuruma.api.setting.ItemThemes.of(profiles);
    }

    /** Whether an effect's settings matter: it is the main effect, or one of the two blended. */
    private BooleanSupplier uses(Shader shader) {
        return () -> style1.getAsBoolean()
            && (main.value() == shader || dual.get() && (shader1.value() == shader || shader2.value() == shader));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        pass = services.require(HandPass.class);
        overrides = services.require(Overrides.class);
        theme = services.require(dev.kuruma.api.client.ClientTheme.class);
        pass.add(this);
        overrides.set(dev.kuruma.api.client.OverrideSlots.HAND_ITEM_LAYERS, style6Layers);
    }

    /** The sixth style's colour: the client's accent or the chosen colour, RGB. */
    private int style6Rgb() {
        int argb = style6ClientColor.get() && theme != null ? theme.accent() : style6Color.get();
        return argb & 0xFFFFFF;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (pass != null) {
            pass.remove(this);
        }
        if (overrides != null) {
            overrides.clear(dev.kuruma.api.client.OverrideSlots.HAND_ITEM_LAYERS);
        }
        if (style8Held) {
            style8Held = false;
            Style8HandFx.release();
        }
    }

    /** Whether vanilla draws the first-person hand this frame at all. */
    private static boolean handDrawn() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.player != null && minecraft.options.getCameraType().isFirstPerson() && !minecraft.options.hideGui
            && minecraft.gameMode != null && minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR;
    }

    /** The eighth style's look as chosen. */
    private Style8HandFx.Look style8Look() {
        return new Style8HandFx.Look(style8Outline.value(), style8Trail.value(), style8Strength.get(),
            style8TrailStrength.get(), style8Color.get() & 0xFFFFFF);
    }

    @Override
    public void beforeHand() {
        if (style8.getAsBoolean()) {
            style8Held = true;
            Style8HandFx.beforeHand(handDrawn() && !EffectLimits.of(overrides).skipHandShaders() && style8Look().visible());
            return;
        }
        if (style8Held) {
            style8Held = false;
            Style8HandFx.release();
        }
        if (style6.getAsBoolean()) {
            style6Layers.beginFrame();
            return;
        }
        if (style4.getAsBoolean()) {
            var player = Minecraft.getInstance().player;
            style4Hand = handDrawn() && !EffectLimits.of(overrides).skipHandShaders()
                && !player.getMainHandItem().is(Items.FILLED_MAP) && !player.getOffhandItem().is(Items.FILLED_MAP);
            if (style4Hand && style4UsesWorld()) {
                HandEffects.keepSceneWithoutHand();
            }
            return;
        }
        style2Hand = style2.getAsBoolean() && handDrawn() && !EffectLimits.of(overrides).skipHandShaders();
        splitThisFrame = false;
        if (style2Hand) {
            dev.kuruma.render.Cosmos.beginHand();
            Minecraft minecraft = Minecraft.getInstance();
            splitThisFrame = style2Custom.getAsBoolean() && minecraft.player != null
                && !java.util.Objects.equals(profile(minecraft.player.getMainHandItem()), profile(minecraft.player.getOffhandItem()));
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
        if (style8.getAsBoolean()) {
            Style8HandFx.afterHand(style8Look());
            return;
        }
        if (style6.getAsBoolean()) {
            return;
        }
        if (style2.getAsBoolean()) {
            if (style2Hand) {
                style2Hand = false;
                if (splitThisFrame) {
                    // Each hand was painted as it was drawn; the begin for a next hand is not needed.
                    splitThisFrame = false;
                    dev.kuruma.render.Cosmos.cancel();
                } else {
                    style2AfterHand();
                }
            }
            return;
        }
        try {
            if (style4.getAsBoolean()) {
                if (style4Hand) {
                    style4Hand = false;
                    style4AfterHand();
                }
                return;
            }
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

    private boolean style4UsesWorld() {
        return style4Liquid.getAsBoolean() || style4Plain.getAsBoolean() && style4HideHand.get();
    }

    private void style4AfterHand() {
        HandEffects.Style4Effect effect = style4Effect.value();
        if (style4Solid.getAsBoolean()) {
            second.colors[0] = style4Color1.get();
            second.colors[1] = style4Color2.get();
            double phase = style4Animate.get() ? (System.nanoTime() - start) * 1.0e-9 * style4Speed.get()
                : style4Position.get() * Math.TAU;
            second.time = (float) (phase % Math.TAU);
        }
        if (effect == HandEffects.Style4Effect.SOLID) {
            HandEffects.applyStyle4(effect, second, false);
            return;
        }
        first.values[0] = style4Distortion.get();
        first.values[1] = style4Brightness.get();
        first.values[2] = style4Blur.get();
        first.values[3] = style4EdgeRadius.get();
        first.values[4] = style4Liquid.getAsBoolean() ? 0.01f : style4HideHand.get() ? 1f : 0f;
        first.values[5] = style4Liquid.getAsBoolean() ? 3f : 10f;
        first.values[6] = 10f;
        first.values[7] = 4f;
        first.time = effect == HandEffects.Style4Effect.BALATRO ? (System.nanoTime() - start) / 1_000_000_000.0f : 0.5f;
        if (style4Blending.getAsBoolean()) {
            HandEffects.applyStyle4Dual(first, second, style4Mix.value(), style4BlendAmount.get(),
                style4LiquidStrength.get(), style4SolidStrength.get());
        } else {
            HandEffects.applyStyle4(effect, first, style4UsesWorld());
        }
    }

    /** Style 2's glass or its shader theme in place of the hand, with the reference's numbers. */
    private void style2AfterHand() {
        if (style2Mode.value() == Style2Mode.GLASS) {
            dev.kuruma.render.Cosmos.endGlass(new dev.kuruma.render.Cosmos.Glass(blurRadius.get(), blurIterations.get(),
                saturation.get(), tint.get() ? tintColor.get() : 0, tint.get() ? tintStrength.get() : 0,
                edgeGlow.get() ? edgeGlowStrength.get() : 0, handGlow.get() ? handGlowColor.get() : 0xFFFFFFFF,
                handGlow.get() ? handGlowStrength.get() : 0));
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        dev.kuruma.render.Cosmos.endHand(shaderLook(minecraft.player == null ? null : profile(minecraft.player.getMainHandItem())));
    }

    @Override
    public boolean splitHands() {
        return style2Hand && splitThisFrame;
    }

    /** With split hands: paints the hand just drawn with its item's theme. */
    @Override
    public void handDrawn(boolean mainHand, net.minecraft.world.item.ItemStack item) {
        if (style2Hand && splitThisFrame) {
            dev.kuruma.render.Cosmos.endHandPart(shaderLook(profile(item)));
        }
    }

    /** The item's own theme in "Custom Shader", or {@code null}: the feature's theme then. */
    private dev.kuruma.api.setting.ItemTheme profile(net.minecraft.world.item.ItemStack item) {
        if (!style2Custom.getAsBoolean() || item == null || item.isEmpty()) {
            return null;
        }
        return itemThemes.value().get(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item.getItem()).toString());
    }

    /**
     * The shader look, as style 2 works it out: the item's theme and its tint, mix and pulse values
     * where it has them, the feature's otherwise; with an item profile the accent mixes at least as
     * far as the primary (never under 0.12), without one 0.18 (0.38 for pulse themes).
     */
    private dev.kuruma.render.Cosmos.Look shaderLook(dev.kuruma.api.setting.ItemTheme profile) {
        Style2ShaderTheme theme = profile != null ? profile.theme() : shaderTheme.value();
        boolean pulse = theme.pulse();
        int userTint = shaderColor.get() | 0xFF000000;
        int tintColor = profile != null && profile.tint() != null ? profile.tint() : userTint;
        float primaryMix = profile != null && profile.tintMix() != null ? profile.tintMix() : 0.22f;
        float accentMix = profile != null ? Math.max(0.12f, primaryMix) : pulse ? 0.38f : 0.18f;
        float pulseStrength = profile != null && profile.pulseAlpha() != null ? profile.pulseAlpha() : pulseAlpha.get();
        boolean effectOnly = profile != null && profile.pulseOnly() != null ? profile.pulseOnly() : pulseOnly.get();
        int base = pulse ? tintColor : Style2ShaderTheme.mixColors(theme.primary(), tintColor, primaryMix);
        int accent = Style2ShaderTheme.mixColors(theme.accent(), tintColor, accentMix);
        return new dev.kuruma.render.Cosmos.Look(theme.index(), base, accent,
            starDensity.get() * theme.density(), starSpeed.get() * theme.speed(), shaderIntensity.get() * theme.intensity(),
            shaderEdgeGlow.get() ? shaderEdgeStrength.get() * theme.edge() : 0, theme.pattern(), theme.sparkle(),
            theme.starMix(), pulse ? pulseStrength : 1.0f, pulse && effectOnly, 1.0f);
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
