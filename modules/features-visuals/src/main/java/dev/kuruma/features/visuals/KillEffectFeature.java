package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.client.TotemPops;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.features.visuals.particles.Particle;
import dev.kuruma.features.visuals.particles.ParticleColors;
import dev.kuruma.features.visuals.particles.ParticleLook;
import dev.kuruma.features.visuals.particles.ParticleSystem;
import dev.kuruma.features.visuals.particles.Physics;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * The reference's KillEffect: when something the player hit in the last five seconds dies, a
 * burst of particles from its middle or a harmless lightning bolt, with an optional kill sound.
 * Death is read as the reference reads it from health, so a kill the server reports late (health
 * left at a sliver, then the entity gone) still counts. A friend's kill can show its own effect;
 * the client knows the attacker only when the game tells it (as in the reference). Or style 2
 * Visuals' Kill Effect ({@link Style2KillEffect}), on a kill seen to land and on totem pops.
 * Additional styles are the death bursts ({@link DeathBursts}), the sixth style's spirit
 * ({@link SpiritKillEffect}), the seventh style's rising souls ({@link SoulEffect}) and the fifth
 * style's lights in the accent ({@link Style5KillEffect}, ADR-0222) and the ninth style's ash burst
 * ({@link Style9Ash}, ADR-0313).
 */
public final class KillEffectFeature extends Feature implements WorldRender.Listener, Attacks.Listener {

    public enum EffectType { PARTICLES, THUNDER }

    public enum TargetType { MOBS, PLAYER, BOTH }

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    public enum KillSound {
        ABMISS("abmiss"), CRITOW("critow"), FINAL_BLINK("final_blink"), FINAL_POK("final_pok"), NEPTUNE("neptune"),
        RUST_HEADSHOT("rust_headshot"), WHII("whii");

        final String sound;

        KillSound(String file) {
            sound = "kill_sounds/" + file;
        }
    }

    private static final long ATTACK_TIMEOUT_MILLIS = 5000;
    /** Client-only lightning takes ids no server hands out, so it never stands in for a real entity. */
    private static int nextBoltId = Integer.MIN_VALUE / 2;

    /**
     * Style 1's effects, style 2, the Shatter style from style 8, the sixth style's spirit, or style
     * 8's Soul, Portal and Tornado, the seventh style's rising souls and the fifth style's lights.
     */
    public enum Variant {
        STYLE1(null), STYLE2(null), SHATTER(DeathBursts.Style.SHATTER), SPIRIT(null), SOUL(DeathBursts.Style.SOUL),
        PORTAL(DeathBursts.Style.PORTAL), TORNADO(DeathBursts.Style.TORNADO), SOULS(null), STYLE5(null), STYLE9(null);

        final DeathBursts.Style burst;

        Variant(DeathBursts.Style burst) {
            this.burst = burst;
        }
    }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final GroupSetting style2Group = settings().when(this::style2).group("style2");
    private final EnumSetting<Style2KillEffect.Mode> killMode = settings().in(style2Group)
        .enumValue("killmode", Style2KillEffect.Mode.class, Style2KillEffect.Mode.COMBO);
    private final EnumSetting<Style2KillEffect.Mode> totemMode = settings().in(style2Group)
        .enumValue("totemmode", Style2KillEffect.Mode.class, Style2KillEffect.Mode.PARTICLES);
    private final EnumSetting<Style2KillEffect.Lightning> lightningStyle = settings().in(style2Group)
        .when(() -> uses(Style2KillEffect.Mode.LIGHTNING, Style2KillEffect.Mode.COMBO))
        .enumValue("lightningstyle", Style2KillEffect.Lightning.class, Style2KillEffect.Lightning.CUSTOM);
    private final EnumSetting<Style2KillEffect.ParticleStyle> particleStyle = settings().in(style2Group).when(this::customParticles)
        .enumValue("particlestyle", Style2KillEffect.ParticleStyle.class, Style2KillEffect.ParticleStyle.CUSTOM);
    private final EnumSetting<Style2Particles.Type> particleType = settings().in(style2Group)
        .when(() -> customParticles() && particleStyle.value() == Style2KillEffect.ParticleStyle.CUSTOM)
        .enumValue("particletype", Style2Particles.Type.class, Style2Particles.Type.STAR);
    private final EnumSetting<Style2KillEffect.VanillaParticle> vanillaParticle = settings().in(style2Group)
        .when(() -> uses(Style2KillEffect.Mode.VANILLA))
        .enumValue("vanillaparticle", Style2KillEffect.VanillaParticle.class, Style2KillEffect.VanillaParticle.TOTEM);
    private final BooleanSetting shaderColors = settings().in(style2Group).when(this::coloured).bool("shadercolors", false);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group)
        .when(() -> shaderColors.get() && coloured()
            || customParticles() && particleStyle.value() == Style2KillEffect.ParticleStyle.THEME)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final ColorSetting style2Color = settings().in(style2Group).when(this::coloured).color("style2color", 0xFFFFD76E);
    private final IntSetting style2Amount = settings().in(style2Group)
        .when(() -> customParticles() || uses(Style2KillEffect.Mode.VANILLA)).integer("style2amount", 28, 8, 64);
    private final FloatSetting style2Size = settings().in(style2Group).when(this::customParticles)
        .floating("style2size", 0.55f, 0.15f, 1.2f);
    private final FloatSetting boltWidth = settings().in(style2Group)
        .when(() -> uses(Style2KillEffect.Mode.LIGHTNING, Style2KillEffect.Mode.COMBO)).floating("boltwidth", 2.0f, 1.0f, 4.0f);
    private final FloatSetting shockwaveRadius = settings().in(style2Group)
        .when(() -> uses(Style2KillEffect.Mode.SHOCKWAVE, Style2KillEffect.Mode.COMBO)).floating("shockwaveradius", 3.4f, 1.5f, 8.0f);
    private final FloatSetting shockwaveWidth = settings().in(style2Group)
        .when(() -> uses(Style2KillEffect.Mode.SHOCKWAVE, Style2KillEffect.Mode.COMBO)).floating("shockwavewidth", 0.28f, 0.08f, 0.7f);
    private final Style2KillEffect style2Effect = new Style2KillEffect();
    private final TotemPops.Listener popListener = this::popped;
    private TotemPops pops;

    private final GroupSetting shatterGroup = settings().when(this::shatter).group("shatter");
    private final ColorSetting shatterColor = settings().in(shatterGroup).color("shattercolor", 0xFFAFC6FF);
    private final FloatSetting shatterSize = settings().in(shatterGroup)
        .steppedFloat("shattersize", 1.0f, 0.5f, 3.0f, 0.05f);
    private final FloatSetting shatterDuration = settings().in(shatterGroup)
        .floating("shatterduration", 4.5f, 1.5f, 8.0f, 1);
    private final DeathBursts shatterEffect = new DeathBursts(() -> variant.value().burst, shatterColor, shatterSize,
        shatterDuration);
    private dev.kuruma.api.client.WorldProjection projection;
    private Overrides overrides;

    private final GroupSetting spiritGroup = settings().when(this::spirit).group("spirit");
    private final MultiSelectSetting<SpiritKillEffect.Target> spiritTargets = settings().in(spiritGroup).multiSelect(
        "spirittargets", SpiritKillEffect.Target.class, List.of(SpiritKillEffect.Target.values()),
        List.of(SpiritKillEffect.Target.PLAYERS));
    private final EnumSetting<Style6DeathVisuals.Mode> spiritKind = settings().in(spiritGroup)
        .enumValue("spiriteffect", Style6DeathVisuals.Mode.class, Style6DeathVisuals.Mode.SPIRIT);
    private final ColorSetting spiritColor = settings().in(spiritGroup)
        .when(() -> spiritKind.value() == Style6DeathVisuals.Mode.LIGHTNING
            || spiritKind.value() == Style6DeathVisuals.Mode.SHOCKWAVE).color("spiritcolor", 0xFF50A0FF);
    private final ColorSetting burnColor = settings().in(spiritGroup)
        .when(() -> spiritKind.value() == Style6DeathVisuals.Mode.BURN).color("burncolor", 0xFFFF7A1E);
    private final ColorSetting freezeColor = settings().in(spiritGroup)
        .when(() -> spiritKind.value() == Style6DeathVisuals.Mode.FREEZE).color("freezecolor", 0xFFA0DCFF);
    private final ColorSetting singularityColor = settings().in(spiritGroup)
        .when(() -> spiritKind.value() == Style6DeathVisuals.Mode.SINGULARITY).color("singularitycolor", 0xFFFFA64D);
    private final FloatSetting formDuration = settings().in(spiritGroup).when(() -> spiritKind.value().form())
        .steppedFloat("formduration", 4.0f, 1.5f, 10.0f, 0.1f);
    private final BooleanSetting spiritVolley = settings().in(spiritGroup).bool("spiritvolley", false);
    private final ColorSetting spiritVolleyColor = settings().in(spiritGroup).when(spiritVolley::get)
        .color("spiritvolleycolor", 0xFFFFAACC);
    private final EnumSetting<Style6DeathVisuals.VolleyLook> spiritVolleyLook = settings().in(spiritGroup).when(spiritVolley::get)
        .enumValue("spiritvolleylook", Style6DeathVisuals.VolleyLook.class, Style6DeathVisuals.VolleyLook.LINES);
    /** The sounds of the variant's effects: on or off, how loud, and for the two scenes, files or the game's own. */
    private final BooleanSetting spiritSounds = settings().in(spiritGroup).bool("spiritsounds", true);
    private final FloatSetting spiritVolume = settings().in(spiritGroup).when(spiritSounds::get)
        .steppedFloat("spiritvolume", 1.0f, 0.1f, 2.0f, 0.1f);
    private final EnumSetting<EffectSounds.Source> sceneSounds = settings().in(spiritGroup)
        .when(() -> spiritSounds.get() && spiritKind.value().scene())
        .enumValue("scenesounds", EffectSounds.Source.class, EffectSounds.Source.FILES);
    private final EffectSounds effectSounds = new EffectSounds();
    private final SpiritKillEffect spiritEffect = new SpiritKillEffect(spiritTargets, effectSounds);
    private final Style6DeathVisuals style6Death = new Style6DeathVisuals(effectSounds);
    private final KillFormEffect forms = new KillFormEffect(effectSounds);
    private final KillSceneEffect scenes = new KillSceneEffect(effectSounds);
    /** What the variant puts into the entity pass: the rising spirits and the drone's running target (ADR-0493). */
    private final dev.kuruma.api.client.WorldRender.EntityEffect spiritBodies = (pose, camera, collector) -> {
        spiritEffect.submit(pose, camera, collector);
        scenes.submitBodies(pose, camera, collector);
    };
    private final OverrideSlots.HiddenBodies hiddenBodies = scenes::hides;
    private final java.util.function.Consumer<LivingEntity> spiritDeath = this::startStyle6Death;

    private final GroupSetting soulsGroup = settings().when(this::souls).group("souls");
    private final BooleanSetting soulsOnDeath = settings().in(soulsGroup).bool("soulsondeath", true);
    private final BooleanSetting soulsOnTotem = settings().in(soulsGroup).bool("soulsontotem", true);
    private final SoulEffect soulEffect = new SoulEffect();
    private final GroupSetting style5Group = settings().when(this::style5).group("style5");
    private final EnumSetting<Style5KillEffect.Mode> style5Mode = settings().in(style5Group)
        .enumValue("style5mode", Style5KillEffect.Mode.class, Style5KillEffect.Mode.LIGHTNING);
    private final Style5KillEffect style5Effect = new Style5KillEffect();
    private final GroupSetting style9Group = settings().when(this::style9).group("style9");
    private final EnumSetting<Style9Ash.Mode> style9Mode = settings().in(style9Group)
        .enumValue("style9mode", Style9Ash.Mode.class, Style9Ash.Mode.ASH);
    private final IntSetting style9Amount = settings().in(style9Group).when(() -> style9Mode.value() != Style9Ash.Mode.LIGHTNING)
        .integer("style9amount", 40, Style9Ash.MIN_AMOUNT, Style9Ash.MAX_AMOUNT);
    private final FloatSetting style9Spread = settings().in(style9Group).when(() -> style9Mode.value() != Style9Ash.Mode.LIGHTNING)
        .steppedFloat("style9spread", 1.0f, 0.5f, 3.0f, 0.1f);
    private final GroupSetting effect = settings().when(this::style1).group("effect");
    private final EnumSetting<EffectType> effectType = settings().in(effect).enumValue("effecttype", EffectType.class, EffectType.PARTICLES);
    private final EnumSetting<EffectType> friendEffectType = settings().in(effect)
        .enumValue("friendeffecttype", EffectType.class, EffectType.THUNDER);
    private final BooleanSetting showForFriends = settings().in(effect).bool("showforfriends", true);
    private final EnumSetting<TargetType> targetType = settings().in(effect).enumValue("targettype", TargetType.class, TargetType.BOTH);
    private final GroupSetting colors = settings().when(() -> style1() && particles()).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting appearance = settings().when(() -> style1() && particles()).group("appearance");
    private final MultiSelectSetting<ParticleLook> looks = settings().in(appearance).multiSelect("mode", ParticleLook.class,
        List.of(ParticleLook.values()), List.of(ParticleLook.STARS, ParticleLook.HEARTS, ParticleLook.BLOOM));
    private final MultiSelectSetting<Physics> motions = settings().in(appearance).multiSelect("physics", Physics.class,
        List.of(Physics.FALL, Physics.FLY, Physics.EMERGE), List.of(Physics.EMERGE));
    private final FloatSetting scale = settings().in(appearance).floating("scale", 1.5f, 0.5f, 5);
    private final GroupSetting behavior = settings().when(() -> style1() && particles()).group("behavior");
    private final FloatSetting lifetime = settings().in(behavior).floating("lifetime", 3, 1, 10);
    private final FloatSetting speed = settings().in(behavior).floating("speed", 1, 0.1f, 3);
    private final IntSetting amount = settings().in(behavior).integer("amount", 30, 10, 70);
    private final FloatSetting linkDistance = settings().when(() -> style1() && particles() && looks.contains(ParticleLook.NETWORK))
        .floating("linkdistance", 1, 0.5f, 2);
    private final GroupSetting sound = settings().when(() -> style1() || style9()).group("sound");
    private final BooleanSetting enableSound = settings().in(sound).bool("enablesound", false);
    private final EnumSetting<KillSound> soundType = settings().in(sound).when(enableSound::get)
        .enumValue("soundtype", KillSound.class, KillSound.NEPTUNE);
    private final FloatSetting soundVolume = settings().in(sound).when(enableSound::get).floating("soundvolume", 1, 0.1f, 2);
    private final FloatSetting soundPitch = settings().in(sound).when(enableSound::get).floating("soundpitch", 1, 0.5f, 2);

    private final ParticleSystem style4 = new ParticleSystem();
    private final Map<Entity, Long> attacked = new IdentityHashMap<>();
    private final Map<Entity, Long> attackedByFriends = new IdentityHashMap<>();
    private final Map<Entity, Health> tracked = new IdentityHashMap<>();
    private WorldRender world;
    private Attacks attacks;
    private Sounds sounds;
    private ClientTheme theme;
    private dev.kuruma.api.client.Friends friends;

    public KillEffectFeature() {
        super("killeffect", FeatureCategory.OTHER);
        variant.addListener(ignored -> updateShatterModel());
    }

    private boolean style1() {
        return variant.value() == Variant.STYLE1;
    }

    private boolean style2() {
        return variant.value() == Variant.STYLE2;
    }

    /** Whether one of style 8's four death styles is chosen; they share colour, size and duration. */
    private boolean shatter() {
        return variant.value().burst != null;
    }

    private boolean spirit() {
        return variant.value() == Variant.SPIRIT;
    }

    private boolean souls() {
        return variant.value() == Variant.SOULS;
    }

    private boolean style9() {
        return variant.value() == Variant.STYLE9;
    }

    private boolean style5() {
        return variant.value() == Variant.STYLE5;
    }

    /** Whether the kill or the totem mode is one of {@code modes}. */
    private boolean uses(Style2KillEffect.Mode... modes) {
        for (Style2KillEffect.Mode mode : modes) {
            if (killMode.value() == mode || totemMode.value() == mode) {
                return true;
            }
        }
        return false;
    }

    private boolean customParticles() {
        return uses(Style2KillEffect.Mode.PARTICLES, Style2KillEffect.Mode.FLASH, Style2KillEffect.Mode.SHOCKWAVE,
            Style2KillEffect.Mode.COMBO);
    }

    private boolean coloured() {
        return uses(Style2KillEffect.Mode.LIGHTNING, Style2KillEffect.Mode.COMBO, Style2KillEffect.Mode.SHOCKWAVE)
            || customParticles();
    }

    private Style2KillEffect.Look look() {
        return new Style2KillEffect.Look(lightningStyle.value(), particleStyle.value(), particleType.value(),
            vanillaParticle.value(), shaderColors.get() ? shaderTheme.value() : null, shaderTheme.value(), style2Color.get(),
            style2Amount.get(), style2Size.get(), boltWidth.get(), shockwaveRadius.get(), shockwaveWidth.get());
    }

    /** Style 2's kill effect comes when the killing hit is seen to land. */
    @Override
    public void landed(Attacks.Hit hit) {
        if (style2() && hit.killed()) {
            style2Effect.play(killMode.value(), hit.target(), look());
        }
    }

    /** As the reference, not on the client's fake player's pops; souls rise from any other player's. */
    private boolean popped(Entity entity) {
        if (souls() && soulsOnTotem.get() && entity instanceof Player player) {
            soulEffect.popped(Minecraft.getInstance(), player);
        }
        if (style2() && !dev.kuruma.api.client.ClientEntities.fakePlayer(entity)) {
            style2Effect.play(totemMode.value(), entity, look());
        }
        return false;
    }

    private boolean particles() {
        return effectType.value() == EffectType.PARTICLES
            || showForFriends.get() && friendEffectType.value() == EffectType.PARTICLES;
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        sounds = services.require(Sounds.class);
        effectSounds.bind(sounds);
        friends = services.require(dev.kuruma.api.client.Friends.class);
        world = services.require(WorldRender.class);
        attacks = services.require(Attacks.class);
        pops = services.require(TotemPops.class);
        overrides = services.require(Overrides.class);
        projection = services.require(dev.kuruma.api.client.WorldProjection.class);
        scenes.bind(services.require(dev.kuruma.api.client.LatePasses.class), projection, overrides);
        updateShatterModel();
        world.addListener(this);
        attacks.addListener(this);
        pops.addListener(popListener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        if (attacks != null) {
            attacks.removeListener(this);
        }
        if (pops != null) {
            pops.removeListener(popListener);
        }
        world = null;
        attacks = null;
        pops = null;
        if (overrides != null) {
            overrides.clear(OverrideSlots.DEATH_EFFECT_MODEL);
            overrides.clear(OverrideSlots.MODEL_FADE);
            overrides.clear(OverrideSlots.HIDDEN_BODIES);
        }
        overrides = null;
        shatterEffect.clear();
        spiritEffect.clear();
        style6Death.clear();
        forms.clear();
        scenes.unbind();
        soulEffect.clear();
        style4.clear();
        style2Effect.clear();
        style5Effect.clear();
        attacked.clear();
        attackedByFriends.clear();
        tracked.clear();
    }

    private void updateShatterModel() {
        if (overrides == null) {
            return;
        }
        if (shatter() || spirit() || souls()) {
            style4.clear();
            style2Effect.clear();
            attacked.clear();
            attackedByFriends.clear();
            tracked.clear();
            overrides.set(OverrideSlots.DEATH_EFFECT_MODEL, shatter() ? shatterEffect : spirit() ? spiritBodies : soulEffect);
        } else {
            overrides.clear(OverrideSlots.DEATH_EFFECT_MODEL);
        }
        if (souls()) {
            overrides.set(OverrideSlots.MODEL_FADE, soulEffect);
        } else {
            overrides.clear(OverrideSlots.MODEL_FADE);
            soulEffect.clear();
        }
        if (!shatter()) {
            shatterEffect.clear();
        }
        if (spirit()) {
            overrides.set(OverrideSlots.HIDDEN_BODIES, hiddenBodies);
        } else {
            overrides.clear(OverrideSlots.HIDDEN_BODIES);
        }
        if (!spirit()) {
            spiritEffect.clear();
            style6Death.clear();
            forms.clear();
            scenes.clear();
            scenes.prepare(null);
        }
        if (!style5()) {
            style5Effect.clear();
        }
    }

    /** The scenes' ticks and the starts read one set of sound settings. */
    private void syncSounds() {
        effectSounds.configure(spiritSounds.get(), spiritVolume.get(), sceneSounds.value());
    }

    private void startStyle6Death(LivingEntity target) {
        Minecraft minecraft = Minecraft.getInstance();
        Style6DeathVisuals.Mode mode = spiritKind.value();
        syncSounds();
        switch (mode) {
            case BURN -> forms.start(minecraft.level, target, KillFormEffect.Kind.BURN, burnColor.get(), formDuration.get());
            case FREEZE -> forms.start(minecraft.level, target, KillFormEffect.Kind.FREEZE, freezeColor.get(),
                formDuration.get());
            case SINGULARITY -> forms.start(minecraft.level, target, KillFormEffect.Kind.SINGULARITY,
                singularityColor.get(), formDuration.get());
            case PRISON -> scenes.start(minecraft.level, target, KillSceneEffect.Kind.PRISON);
            case SHAHED -> scenes.start(minecraft.level, target, KillSceneEffect.Kind.SHAHED);
            default -> { }
        }
        if (mode != Style6DeathVisuals.Mode.SPIRIT && !mode.form() && !mode.scene() || spiritVolley.get()) {
            int sparks = spiritVolley.get() ? dev.kuruma.api.client.OverrideSlots.EffectLimits.of(overrides)
                .particles(Style6DeathVisuals.VOLLEY_SIZE) : 0;
            style6Death.start(minecraft.level, target, mode, sparks, spiritVolleyColor.get(), spiritVolleyLook.value());
        }
        if (mode == Style6DeathVisuals.Mode.SPIRIT) {
            spiritEffect.start(target);
        }
    }

    @Override
    public void beforeAttack(Entity target) {
        if (shatter() && target instanceof LivingEntity living) {
            shatterEffect.watch(Minecraft.getInstance(), living);
        } else if (souls() && soulsOnDeath.get() && target instanceof Player player) {
            soulEffect.hit(Minecraft.getInstance(), player);
        }
    }

    @Override
    public void afterAttack(Entity target) {
        if (style5()) {
            style5Effect.hit(target);
        } else if (spirit()) {
            spiritEffect.attacked(target);
        } else if (!shatter() && !souls() && target instanceof LivingEntity) {
            attacked.put(target, System.currentTimeMillis());
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (shatter()) {
            shatterEffect.tick(minecraft);
            return;
        }
        if (spirit()) {
            syncSounds();
            style6Death.tick(minecraft.level);
            forms.tick(minecraft.level);
            scenes.tick(minecraft.level);
            Style6DeathVisuals.Mode kind = spiritKind.value();
            scenes.prepare(kind == Style6DeathVisuals.Mode.SHAHED ? KillSceneEffect.Kind.SHAHED
                : kind == Style6DeathVisuals.Mode.PRISON ? KillSceneEffect.Kind.PRISON : null);
            spiritEffect.tick(minecraft, spiritDeath);
            return;
        }
        if (souls()) {
            soulEffect.tick(minecraft);
            return;
        }
        if (style5()) {
            style5Effect.tick(minecraft, style5Mode.value());
            return;
        }
        ClientLevel level = minecraft.level;
        if (minecraft.player == null || level == null) {
            style2Effect.clear();
            return;
        }
        style2Effect.tick();
        style4.tick();
        long now = System.currentTimeMillis();
        attacked.values().removeIf(time -> now - time > ATTACK_TIMEOUT_MILLIS);
        attackedByFriends.values().removeIf(time -> now - time > ATTACK_TIMEOUT_MILLIS);
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living) || entity == minecraft.player) {
                continue;
            }
            float health = living.getHealth();
            Health data = tracked.computeIfAbsent(entity, key -> new Health(health));
            if (health < data.previous && friends.isFriend(living.getLastHurtByMob())) {
                attackedByFriends.put(entity, now);
            }
            if (data.wasAlive && !living.isAlive()) {
                killedIfOurs(entity);
            } else if (data.previous > 0 && health <= 0) {
                killedIfOurs(entity);
            } else if (data.previous > 2.0f && health <= 2.0f
                && (attacked.containsKey(entity) || attackedByFriends.containsKey(entity))) {
                data.marked = true;
                data.markedAt = now;
            }
            data.previous = health;
            data.wasAlive = living.isAlive();
        }
        tracked.entrySet().removeIf(entry -> {
            Entity entity = entry.getKey();
            Health data = entry.getValue();
            if (data.marked && entity.isRemoved()) {
                killedIfOurs(entity);
                return true;
            }
            if (entity.isRemoved() || !entity.isAlive()) {
                if (data.previous <= 2.0f) {
                    killedIfOurs(entity);
                }
                return true;
            }
            if (data.marked && now - data.markedAt > 1000) {
                data.marked = false;
            }
            return false;
        });
    }

    /** Plays the effect when the player (or a friend) hit {@code entity} lately; each kill once. */
    private void killedIfOurs(Entity entity) {
        if (style2()) {
            return;
        }
        boolean ours = attacked.remove(entity) != null;
        boolean friend = attackedByFriends.remove(entity) != null && !ours;
        if (!ours && (!friend || !showForFriends.get())) {
            return;
        }
        boolean player = entity instanceof Player;
        if (targetType.value() == TargetType.PLAYER && !player || targetType.value() == TargetType.MOBS && player) {
            return;
        }
        Vec3 at = entity.position().add(0, entity.getBbHeight() / 2.0, 0);
        if (style9()) {
            if (style9Mode.value() != Style9Ash.Mode.LIGHTNING) {
                Style9Ash.burst(Minecraft.getInstance(), entity.position(), style9Amount.get(), style9Spread.get());
            }
            if (style9Mode.value() != Style9Ash.Mode.ASH) {
                thunder(at);
            }
        } else if ((friend ? friendEffectType.value() : effectType.value()) == EffectType.PARTICLES) {
            burst(at);
        } else {
            thunder(at);
        }
        if (enableSound.get()) {
            sounds.play(soundType.value().sound, soundVolume.get(), soundPitch.get());
        }
    }

    private void burst(Vec3 at) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        List<ParticleLook> chosen = looks.value().selected();
        List<Physics> moving = motions.value().selected();
        for (int i = 0; i < amount.get(); i++) {
            ParticleLook look = chosen.isEmpty() ? ParticleLook.STARS : chosen.get(random.nextInt(chosen.size()));
            Physics physics = look == ParticleLook.NETWORK ? Physics.FLY
                : moving.isEmpty() ? Physics.EMERGE : moving.get(random.nextInt(moving.size()));
            style4.add(new Particle(look, physics, at.x, at.y, at.z, lifetime.get(), scale.get()).burst(speed.get() * 0.05f));
        }
    }

    static void thunder(Vec3 at) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        LightningBolt bolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
        bolt.setId(nextBoltId++);
        bolt.setPos(at);
        bolt.setVisualOnly(true);
        level.addEntity(bolt);
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (shatter()) {
            shatterEffect.render(context, projection);
            return;
        }
        if (spirit()) {
            style6Death.render(context, Minecraft.getInstance().level, spiritColor.get());
            forms.render(context, Minecraft.getInstance().level);
            scenes.render(context, Minecraft.getInstance().level);
            return;
        }
        if (souls()) {
            return;
        }
        if (style5()) {
            if (!style5Effect.isEmpty()) {
                style5Effect.render(context, Minecraft.getInstance().gameRenderer.getMainCamera(), theme.accent());
            }
            return;
        }
        if (!style2Effect.isEmpty()) {
            style2Effect.render(context, look());
        }
        if (style4.isEmpty()) {
            return;
        }
        style4.linkDistance(linkDistance.get());
        style4.render(context, new ParticleColors(theme.accent(), palette(), colorAnimation.value() == ColorAnimation.VERTEX,
            System.currentTimeMillis()));
    }

    private static final class Health {
        float previous;
        boolean wasAlive = true;
        boolean marked;
        long markedAt;

        Health(float health) {
            previous = health;
        }
    }
}
