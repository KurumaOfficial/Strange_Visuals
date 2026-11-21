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
import net.minecraft.world.item.Items;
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

    public enum Variant { SOUP, STRANGE, SYSTEM }

    /** Strange's modes: its glass, or a shader theme. */
    /** Strange's glass, its shader theme, or its theme per held item ("Custom Shader"). */
    public enum StrangeMode { GLASS, SHADER, CUSTOM }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final BooleanSupplier system = () -> variant.value() == Variant.SYSTEM;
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
    private final BooleanSupplier strangeShader = () -> strangeMode.value() != StrangeMode.GLASS;
    private final BooleanSupplier strangeCustom = () -> strangeMode.value() == StrangeMode.CUSTOM;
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
    /** Strange's default item profiles (its item-shaders.json as it first writes it). */
    private final dev.kuruma.api.setting.ItemThemesSetting itemThemes = settings().in(strangeGroup).when(strangeCustom)
        .itemThemes("itemthemes", strangeProfiles());

    private final GroupSetting systemGroup = settings().when(system).group("system");
    private final EnumSetting<HandEffects.SystemEffect> systemEffect = settings().in(systemGroup)
        .enumValue("systemeffect", HandEffects.SystemEffect.class, HandEffects.SystemEffect.LIQUID_GLASS);
    private final BooleanSupplier systemLiquid = () -> systemEffect.value() == HandEffects.SystemEffect.LIQUID_GLASS;
    private final BooleanSupplier systemPlain = () -> systemEffect.value() == HandEffects.SystemEffect.GLASS;
    private final FloatSetting systemDistortion = settings().in(systemGroup).when(systemLiquid)
        .floating("systemdistortion", 0.08f, 0f, 0.3f, 3);
    private final IntSetting systemEdgeRadius = settings().in(systemGroup).when(systemLiquid)
        .integer("systemedgeradius", 4, 1, 10);
    private final FloatSetting systemBrightness = settings().in(systemGroup)
        .when(() -> systemLiquid.getAsBoolean() || systemPlain.getAsBoolean())
        .steppedFloat("systembrightness", 1.1f, 0.5f, 2f, 0.05f);
    private final BooleanSetting systemHideHand = settings().in(systemGroup).when(systemPlain)
        .bool("systemhidehand", true);
    private final FloatSetting systemBlur = settings().in(systemGroup).when(this::systemUsesWorld)
        .steppedFloat("systemblur", 70f, 0f, 150f, 5f);
    private final BooleanSetting systemDual = settings().in(systemGroup).when(systemLiquid).bool("systemdual", false);
    private final BooleanSupplier systemBlending = () -> systemLiquid.getAsBoolean() && systemDual.get();
    private final EnumSetting<HandEffects.SystemMix> systemMix = settings().in(systemGroup).when(systemBlending)
        .enumValue("systemmix", HandEffects.SystemMix.class, HandEffects.SystemMix.ADD);
    private final FloatSetting systemBlendAmount = settings().in(systemGroup).when(systemBlending)
        .steppedFloat("systemblendamount", 1f, 0f, 1f, 0.05f);
    private final FloatSetting systemLiquidStrength = settings().in(systemGroup).when(systemBlending)
        .steppedFloat("systemliquidstrength", 1f, 0f, 1f, 0.05f);
    private final FloatSetting systemSolidStrength = settings().in(systemGroup).when(systemBlending)
        .steppedFloat("systemsolidstrength", 1f, 0f, 1f, 0.05f);
    private final BooleanSupplier systemSolid = () -> systemBlending.getAsBoolean()
        || systemEffect.value() == HandEffects.SystemEffect.SOLID;
    private final ColorSetting systemColor1 = settings().in(systemGroup).when(systemSolid).color("systemcolor1", 0xFFE66450);
    private final ColorSetting systemColor2 = settings().in(systemGroup).when(systemSolid).color("systemcolor2", 0xFF5064E6);
    private final BooleanSetting systemAnimate = settings().in(systemGroup).when(systemSolid).bool("systemanimate", true);
    private final FloatSetting systemSpeed = settings().in(systemGroup).when(() -> systemSolid.getAsBoolean() && systemAnimate.get())
        .floating("systemspeed", 0.5f, 0.1f, 2f, 1);
    private final FloatSetting systemPosition = settings().in(systemGroup).when(() -> systemSolid.getAsBoolean() && !systemAnimate.get())
        .floating("systemposition", 0f, 0f, 1f, 2);
    private boolean systemHand;
    private boolean strangeHand;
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

    /** Strange's three default profiles, in its order. */
    private static dev.kuruma.api.setting.ItemThemes strangeProfiles() {
        java.util.Map<String, dev.kuruma.api.setting.ItemTheme> profiles = new java.util.LinkedHashMap<>();
        profiles.put("minecraft:diamond_sword",
            new dev.kuruma.api.setting.ItemTheme(StrangeShaderTheme.COSMOS, 0x8473FF, 0.18f, null, null));
        profiles.put("minecraft:netherite_sword",
            new dev.kuruma.api.setting.ItemTheme(StrangeShaderTheme.AURORA, 0x7BF5D2, 0.22f, null, null));
        profiles.put("minecraft:totem_of_undying",
            new dev.kuruma.api.setting.ItemTheme(StrangeShaderTheme.PLASMA, 0xFFD27C, 0.30f, 0.85f, true));
        return dev.kuruma.api.setting.ItemThemes.of(profiles);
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
        if (system.getAsBoolean()) {
            var player = Minecraft.getInstance().player;
            systemHand = handDrawn() && !EffectLimits.of(overrides).skipHandShaders()
                && !player.getMainHandItem().is(Items.FILLED_MAP) && !player.getOffhandItem().is(Items.FILLED_MAP);
            if (systemHand && systemUsesWorld()) {
                HandEffects.keepSceneWithoutHand();
            }
            return;
        }
        strangeHand = strange.getAsBoolean() && handDrawn() && !EffectLimits.of(overrides).skipHandShaders();
        splitThisFrame = false;
        if (strangeHand) {
            dev.kuruma.render.Cosmos.beginHand();
            Minecraft minecraft = Minecraft.getInstance();
            splitThisFrame = strangeCustom.getAsBoolean() && minecraft.player != null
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
        if (strange.getAsBoolean()) {
            if (strangeHand) {
                strangeHand = false;
                if (splitThisFrame) {
                    // Each hand was painted as it was drawn; the begin for a next hand is not needed.
                    splitThisFrame = false;
                    dev.kuruma.render.Cosmos.cancel();
                } else {
                    strangeAfterHand();
                }
            }
            return;
        }
        try {
            if (system.getAsBoolean()) {
                if (systemHand) {
                    systemHand = false;
                    systemAfterHand();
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

    private boolean systemUsesWorld() {
        return systemLiquid.getAsBoolean() || systemPlain.getAsBoolean() && systemHideHand.get();
    }

    private void systemAfterHand() {
        HandEffects.SystemEffect effect = systemEffect.value();
        if (systemSolid.getAsBoolean()) {
            second.colors[0] = systemColor1.get();
            second.colors[1] = systemColor2.get();
            double phase = systemAnimate.get() ? (System.nanoTime() - start) * 1.0e-9 * systemSpeed.get()
                : systemPosition.get() * Math.TAU;
            second.time = (float) (phase % Math.TAU);
        }
        if (effect == HandEffects.SystemEffect.SOLID) {
            HandEffects.applySystem(effect, second, false);
            return;
        }
        first.values[0] = systemDistortion.get();
        first.values[1] = systemBrightness.get();
        first.values[2] = systemBlur.get();
        first.values[3] = systemEdgeRadius.get();
        first.values[4] = systemLiquid.getAsBoolean() ? 0.01f : systemHideHand.get() ? 1f : 0f;
        first.values[5] = systemLiquid.getAsBoolean() ? 3f : 10f;
        first.values[6] = 10f;
        first.values[7] = 4f;
        first.time = effect == HandEffects.SystemEffect.BALATRO ? (System.nanoTime() - start) / 1_000_000_000.0f : 0.5f;
        if (systemBlending.getAsBoolean()) {
            HandEffects.applySystemDual(first, second, systemMix.value(), systemBlendAmount.get(),
                systemLiquidStrength.get(), systemSolidStrength.get());
        } else {
            HandEffects.applySystem(effect, first, systemUsesWorld());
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
        Minecraft minecraft = Minecraft.getInstance();
        dev.kuruma.render.Cosmos.endHand(shaderLook(minecraft.player == null ? null : profile(minecraft.player.getMainHandItem())));
    }

    @Override
    public boolean splitHands() {
        return strangeHand && splitThisFrame;
    }

    /** With split hands: paints the hand just drawn with its item's theme. */
    @Override
    public void handDrawn(boolean mainHand, net.minecraft.world.item.ItemStack item) {
        if (strangeHand && splitThisFrame) {
            dev.kuruma.render.Cosmos.endHandPart(shaderLook(profile(item)));
        }
    }

    /** The item's own theme in "Custom Shader", or {@code null}: the feature's theme then. */
    private dev.kuruma.api.setting.ItemTheme profile(net.minecraft.world.item.ItemStack item) {
        if (!strangeCustom.getAsBoolean() || item == null || item.isEmpty()) {
            return null;
        }
        return itemThemes.value().get(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(item.getItem()).toString());
    }

    /**
     * The shader look, as Strange works it out: the item's theme and its tint, mix and pulse values
     * where it has them, the feature's otherwise; with an item profile the accent mixes at least as
     * far as the primary (never under 0.12), without one 0.18 (0.38 for pulse themes).
     */
    private dev.kuruma.render.Cosmos.Look shaderLook(dev.kuruma.api.setting.ItemTheme profile) {
        StrangeShaderTheme theme = profile != null ? profile.theme() : shaderTheme.value();
        boolean pulse = theme.pulse();
        int userTint = shaderColor.get() | 0xFF000000;
        int tintColor = profile != null && profile.tint() != null ? profile.tint() : userTint;
        float primaryMix = profile != null && profile.tintMix() != null ? profile.tintMix() : 0.22f;
        float accentMix = profile != null ? Math.max(0.12f, primaryMix) : pulse ? 0.38f : 0.18f;
        float pulseStrength = profile != null && profile.pulseAlpha() != null ? profile.pulseAlpha() : pulseAlpha.get();
        boolean effectOnly = profile != null && profile.pulseOnly() != null ? profile.pulseOnly() : pulseOnly.get();
        int base = pulse ? tintColor : StrangeShaderTheme.mixColors(theme.primary(), tintColor, primaryMix);
        int accent = StrangeShaderTheme.mixColors(theme.accent(), tintColor, accentMix);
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
