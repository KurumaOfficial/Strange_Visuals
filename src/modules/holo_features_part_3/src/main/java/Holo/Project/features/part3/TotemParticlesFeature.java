/**
 * TotemParticlesFeature — 3D-частицы при срабатывании тотема бессмертия (F042).
 *
 * <p>1:1 порт оригинального {@code TotemParticles extends Module implements IParticleModule}
 * (PARTICLES category). Реализует {@link WorldParticleModule} для передачи цветовых данных
 * в {@link WorldParticleBatchRenderer}.</p>
 *
 * <h2>Ключевые отличия от HitParticlesFeature:</h2>
 * <ul>
 *   <li>Триггер: {@link TotemPopEvent} (entity использовал тотем) вместо AttackEvent</li>
 *   <li>colorMode: "Vanilla" | "Sync" | "Custom" — "Vanilla" = random yellow-green тотем-цвета</li>
 *   <li>Нет группы Spawn (showSelf/onlyCrits/spawnLocation)</li>
 *   <li>Эмиттер entity-based: позиция обновляется вслед за сущностью</li>
 *   <li>Физика: сферический Gaussian (override через {@link AbstractWorldParticle#resetMotion})</li>
 *   <li>Spawn: {@code particleCount} частиц СРАЗУ + Emitter (perTick = max(1, count/duration) тиков)</li>
 *   <li>linkDistance: диапазон [0.5..2.0] (у HitParticles: [1..10])</li>
 * </ul>
 *
 * <h2>Настройки (14 шт., 3 группы + 1 standalone):</h2>
 *
 * <h3>Группа «Colors» (4):</h3>
 * <ul>
 *   <li>{@code color_mode}          — SelectSetting ["Sync","Vanilla","Custom"], default="Vanilla"</li>
 *   <li>{@code custom_colors_count} — visible: Custom</li>
 *   <li>{@code custom_colors}       — visible: Custom</li>
 *   <li>{@code color_animation}     — visible: Custom</li>
 * </ul>
 *
 * <h3>Группа «Appearance» (2):</h3>
 * <ul>
 *   <li>{@code mode}    — MultiSelectSetting 18 значений, default=BLOOM</li>
 *   <li>{@code physics} — MultiSelectSetting FALL/FLY, default=FLY</li>
 * </ul>
 *
 * <h3>Группа «Behavior» (5):</h3>
 * <ul>
 *   <li>{@code particle_count}    — FloatSetting, default=30.0, range[10..70]</li>
 *   <li>{@code emitter_duration}  — FloatSetting, default=30.0, range[10..60]</li>
 *   <li>{@code life_time}         — FloatSetting, default=3.0, range[1..10]</li>
 *   <li>{@code speed}             — FloatSetting, default=0.5, range[0.1..3.0]</li>
 *   <li>{@code scale}             — FloatSetting, default=1.5, range[0.5..3.0]</li>
 * </ul>
 *
 * <h3>Standalone:</h3>
 * <ul>
 *   <li>{@code link_distance} — FloatSetting, default=1.0, range[0.5..2.0],
 *       visible: mode содержит NETWORK</li>
 * </ul>
 *
 * <h2>Логика (1:1 с оригиналом):</h2>
 * <pre>
 *   // TotemPopEvent: spawn particleCount + add Emitter(entity, time, duration)
 *   // TickEvent:
 *   emitters.removeIf:
 *     if tick() → remove
 *     else: spawnParticle × perTick (max(1, count/duration))
 *   updateParticles() → removeIf expired
 *   spatialGrid.update() network positions
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.event.events.TickEvent;
import Holo.Project.api.event.events.TotemPopEvent;
import Holo.Project.api.event.events.WorldRenderEvent;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.particle.AbstractWorldParticle;
import Holo.Project.rendering.particle.SpatialGrid3D;
import Holo.Project.rendering.particle.WorldParticle;
import Holo.Project.rendering.particle.WorldParticleBatchRenderer;
import Holo.Project.rendering.particle.WorldParticleModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;

public final class TotemParticlesFeature implements Feature, WorldParticleModule {

    // ═══════════════════════════════════════════════════════════════════════════════
    // TEXTURE CONSTANTS (1:1 с HitParticlesFeature)
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final String[] GLYPH_TEXTURES = {
        "abs","arrow","arrow_line","circle","cross","inf","line","quad","star","triangle","zigzag"
    };

    private static final String[] GLYPH_ALT_TEXTURES = {
        "abs","arrow","arrow_line","blink_outline","circle","cross",
        "flower","inf","line","quad","holo","holo_2","triangle","zigzag"
    };

    // ═══════════════════════════════════════════════════════════════════════════════
    // STATE
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Все активные частицы. */
    private final CopyOnWriteArrayList<WorldParticle> particles      = new CopyOnWriteArrayList<>();

    /** Подмножество particles для Network-режима. */
    private final CopyOnWriteArrayList<WorldParticle> networkParticles = new CopyOnWriteArrayList<>();

    /** Активные эмиттеры (одна Emitter = одно срабатывание тотема). */
    private final List<Emitter> emitters                              = new ArrayList<>();

    /** Пространственная сетка для Network-связей (ленивая инициализация). */
    @Nullable
    private SpatialGrid3D<WorldParticle> spatialGrid = null;

    private final TotemParticlesSettings settings = new TotemParticlesSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ═══════════════════════════════════════════════════════════════════════════════

    @Nullable
    private ThemeColorService colorService;

    // ═══════════════════════════════════════════════════════════════════════════════
    // Feature API
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override @NotNull
    public String id() { return "totem_particles"; }

    @Override @NotNull
    public String displayName() { return "TotemParticles"; }

    @Override @NotNull
    public String description() { return "Show 3D particles when a totem of undying is used"; }

    @Override @NotNull
    public FeatureCategory category() { return FeatureCategory.OTHER; }

    @Override @NotNull
    public FeatureSettings settings() { return settings; }

    private boolean isEnabled() { return settings.enabled().isEnabled(); }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);

        ctx.eventBus().subscribe(TotemPopEvent.class, this::onTotemPop);
        ctx.eventBus().subscribe(TickEvent.class,     this::onTick);
        ctx.eventBus().subscribe(WorldRenderEvent.class, this::onWorldRender);
    }

    @Override public void onEnable(@NotNull FeatureContext ctx) {}

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        particles.clear();
        networkParticles.clear();
        emitters.clear();
        spatialGrid = null;
    }

    @Override public void onRender(@NotNull RenderContext ctx) {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // EVENT HANDLERS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code TotemParticles.onTotemPop(Entity entity)}.
     * Спавнит все частицы сразу + добавляет Emitter для продолжения спавна.
     */
    private void onTotemPop(TotemPopEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        Entity entity = event.getEntity();

        // Спавним начальный burst (particleCount штук сразу)
        int burst = settings.particleCount.value().intValue();
        for (int i = 0; i < burst; i++) {
            spawnParticle(entity);
        }

        // Добавляем Emitter для продолжения спавна
        emitters.add(new Emitter(
            entity,
            System.currentTimeMillis(),
            settings.emitterDuration.value().intValue()
        ));
    }

    /**
     * 1:1: {@code TotemParticles.onTick(TickEvent)}.
     */
    private void onTick(TickEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        long currentTime = System.currentTimeMillis();

        // ── Обрабатываем эмиттеры ────────────────────────────────────────────────
        // 1:1: emitters.removeIf(emitter -> { if tick() return true; else spawn perTick; })
        int perTick = Math.max(1, settings.particleCount.value().intValue()
                                   / settings.emitterDuration.value().intValue());
        Iterator<Emitter> it = emitters.iterator();
        while (it.hasNext()) {
            Emitter emitter = it.next();
            if (emitter.tick(currentTime)) {
                it.remove();
            } else {
                for (int i = 0; i < perTick; i++) {
                    spawnParticle(emitter.entity());
                }
            }
        }

        // ── Обновляем и удаляем истёкшие частицы ────────────────────────────────
        List<WorldParticle> expired = new ArrayList<>();
        for (WorldParticle p : particles) {
            if (p.update(currentTime, true)) {
                expired.add(p);
            }
        }
        for (WorldParticle p : expired) {
            particles.remove(p);
            if ("Network".equals(p.getParticleMode())) {
                if (spatialGrid != null) {
                    // SpatialGrid3D.remove() не нужен — rebuild ниже
                }
                networkParticles.remove(p);
            }
        }

        // ── Обновляем позиции Network-частиц в сетке ────────────────────────────
        if (spatialGrid != null && !networkParticles.isEmpty()) {
            rebuildSpatialGrid();
        }
    }

    /**
     * 1:1: {@code TotemParticles.onWorldRender(WorldRenderEvent)}.
     */
    private void onWorldRender(WorldRenderEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        long currentTime = System.currentTimeMillis();
        float tickDelta   = event.getTickDelta();
        MatrixStack stack = event.getStack();

        // Рендерим частицы
        for (WorldParticle p : particles) {
            p.render(stack, currentTime, tickDelta);
        }

        // Рендерим Network-связи
        if (isNetworkModeActive() && spatialGrid != null && !networkParticles.isEmpty()) {
            Camera cam = mc.getEntityRenderDispatcher().camera;
            WorldParticleBatchRenderer.renderNetworkLinks(
                stack.peek().getPositionMatrix(),
                (float) cam.getPos().x,
                (float) cam.getPos().y,
                (float) cam.getPos().z,
                networkParticles,
                spatialGrid,
                currentTime,
                settings.linkDistance.value(),
                this,
                tickDelta
            );
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SPAWN LOGIC (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Создаёт одну частицу у центра сущности с переопределённой сферической физикой.
     *
     * <p>1:1: {@code TotemParticles.spawnParticle(Entity entity)}.
     * Оригинал создавал анонимный подкласс {@code WorldParticle} с custom {@code initMotion}.
     * В RECODE используется {@link AbstractWorldParticle#resetMotion(float, float, float)}
     * для перезаписи мотивации после конструктора.</p>
     *
     * <h2>Custom initMotion (1:1):</h2>
     * <pre>
     *   double scale = 0.1 * speed;
     *   motionX = (float)(Gaussian * scale);
     *   motionY = (float)(Gaussian * scale);
     *   motionZ = (float)(Gaussian * scale);
     * </pre>
     */
    private void spawnParticle(@NotNull Entity entity) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        String mode    = getRandomMode();
        String physics = "Network".equals(mode) ? "Fly" : getRandomPhysics();

        float ex = (float) entity.getX();
        float ey = (float)(entity.getY() + entity.getHeight() / 2.0);
        float ez = (float) entity.getZ();

        int colorInt = getParticleColor();

        String glyphTexture = null;
        if ("Glyph".equals(mode)) {
            glyphTexture = GLYPH_TEXTURES[rng.nextInt(GLYPH_TEXTURES.length)];
        } else if ("Things".equals(mode)) {
            glyphTexture = GLYPH_ALT_TEXTURES[rng.nextInt(GLYPH_ALT_TEXTURES.length)];
        }

        Identifier texture = getTextureForMode(mode, glyphTexture);

        WorldParticle p = new WorldParticle(
            ex, ey, ez,
            new Color(colorInt),
            (float)(rng.nextDouble() * 180.0),
            (float)(rng.nextDouble() * 25.0 + 5.0),
            0f,
            mode, physics, glyphTexture,
            settings.lifeTime.value(),
            settings.scale.value(),
            settings.speed.value(),
            this,
            texture
        );

        // 1:1: override initMotion → pure spherical Gaussian burst
        // scale = 0.1 * speed; motionX/Y/Z = Gaussian * scale
        float speed = settings.speed.value();
        double motionScale = 0.1 * speed;
        p.resetMotion(
            (float)(rng.nextGaussian() * motionScale),
            (float)(rng.nextGaussian() * motionScale),
            (float)(rng.nextGaussian() * motionScale)
        );

        particles.add(p);

        if ("Network".equals(mode)) {
            if (spatialGrid == null) {
                spatialGrid = new SpatialGrid3D<>(settings.linkDistance.value());
            }
            networkParticles.add(p);
            spatialGrid.insert(p, ex, ey, ez);
        }
    }

    /** Перестраивает spatial grid из текущих позиций Network-частиц. */
    private void rebuildSpatialGrid() {
        if (networkParticles.isEmpty()) {
            spatialGrid = null;
            return;
        }
        SpatialGrid3D<WorldParticle> newGrid = new SpatialGrid3D<>(settings.linkDistance.value());
        for (WorldParticle p : networkParticles) {
            newGrid.insert(p, p.getX(), p.getY(), p.getZ());
        }
        spatialGrid = newGrid;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // COLOR HELPERS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code TotemParticles.getParticleColor()}.
     * <ul>
     *   <li>Sync — ThemeColorService clientColor</li>
     *   <li>Vanilla — random yellow-green (25% ярко-жёлтый, 75% зелёный)</li>
     *   <li>Custom — первый custom color</li>
     * </ul>
     */
    private int getParticleColor() {
        return switch (settings.colorMode.value()) {
            case "Sync"   -> getSyncColor();
            case "Vanilla" -> getVanillaTotemColor();
            default -> {
                int[] colors = getCustomColors();
                yield (colors != null && colors.length > 0) ? colors[0] : 0xFFFFFFFF;
            }
        };
    }

    /**
     * 1:1: random yellow-green цвет оригинального тотем-эффекта.
     *
     * <pre>
     *   25%: r=[0.6..0.8], g=[0.6..0.9], b=[0..0.2]  → ярко-жёлтый
     *   75%: r=[0.1..0.3], g=[0.4..0.7], b=[0..0.2]  → зелёный
     * </pre>
     */
    private static int getVanillaTotemColor() {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        float r, g, b;
        if (rng.nextDouble() < 0.25) {
            r = (float) rng.nextDouble(0.6, 0.8);
            g = (float) rng.nextDouble(0.6, 0.9);
            b = (float) rng.nextDouble(0.0, 0.2);
        } else {
            r = (float) rng.nextDouble(0.1, 0.3);
            g = (float) rng.nextDouble(0.4, 0.7);
            b = (float) rng.nextDouble(0.0, 0.2);
        }
        int rgb = ((int)(r * 255f) << 16) | ((int)(g * 255f) << 8) | (int)(b * 255f);
        return 0xFF000000 | rgb;
    }

    private String getRandomMode() {
        List<String> selected = new ArrayList<>();
        for (HitParticlesFeature.ParticleMode m : settings.mode.value()) {
            selected.add(m.label());
        }
        if (selected.isEmpty()) return HitParticlesFeature.ParticleMode.BLOOM.label();
        return selected.get(ThreadLocalRandom.current().nextInt(selected.size()));
    }

    private String getRandomPhysics() {
        Set<HitParticlesFeature.Physics> selected = settings.physics.value();
        if (selected.isEmpty()) return HitParticlesFeature.Physics.FLY.label();
        List<HitParticlesFeature.Physics> list = new ArrayList<>(selected);
        return list.get(ThreadLocalRandom.current().nextInt(list.size())).label();
    }

    private boolean isNetworkModeActive() {
        return settings.mode.isSelected(HitParticlesFeature.ParticleMode.NETWORK);
    }

    @Nullable
    private Identifier getTextureForMode(String mode, @Nullable String glyphTexture) {
        return switch (mode) {
            case "Stars"     -> id("particles/particles/star");
            case "Hearts"    -> id("particles/particles/heart");
            case "Bloom"     -> id("particles/firefly");
            case "Glyph"     -> glyphTexture != null ? id("particles/particles/glyph/" + glyphTexture) : null;
            case "Things"    -> glyphTexture != null ? id("particles/particles/glyph_alt/" + glyphTexture) : null;
            case "Blink"     -> id("particles/particles/blink");
            case "Coron"     -> id("particles/particles/coron");
            case "Dollar"    -> id("particles/particles/dollar");
            case "Flame"     -> id("particles/particles/flame");
            case "Geometric" -> id("particles/particles/geometric");
            case "Snowflake" -> id("particles/particles/snowflake");
            case "Logo"      -> id("particles/particles/holo_3");
            case "Virus"     -> id("particles/particles/virus");
            case "Holo Old"  -> id("gui/vanilla/holo_old");
            case "Sword"     -> id("gui/vanilla/sword");
            case "Network"   -> id("particles/particles/holo_3");
            default          -> null;
        };
    }

    private static Identifier id(String path) {
        return Identifier.of("holo_core", "textures/" + path + ".png");
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // WorldParticleModule IMPL
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public String getColorMode() { return settings.colorMode.value(); }

    @Override
    public String getColorAnimation() { return settings.colorAnimation.value(); }

    @Override
    @Nullable
    public int[] getCustomColors() {
        if (!"Custom".equals(settings.colorMode.value())) return null;
        MultiColorSetting mc = settings.customColors;
        return switch (settings.customColorsCount.value()) {
            case "Solo"    -> new int[]{ mc.getColor(0) };
            case "Duo"     -> new int[]{ mc.getColor(0), mc.getColor(1) };
            case "Triple"  -> new int[]{ mc.getColor(0), mc.getColor(1), mc.getColor(2) };
            case "Quartet" -> new int[]{ mc.getColor(0), mc.getColor(1), mc.getColor(2), mc.getColor(3) };
            default        -> null;
        };
    }

    @Override
    public int getSyncColor() {
        if (colorService != null) {
            return colorService.getClientColor(ThemeType.HUD, "theme1");
        }
        return 0xFFFFFFFF;
    }

    /** TotemParticles не использует Text-режим → heal/damage цвета не нужны. */
    @Override public int getHealColor()   { return 0xFF00FF00; }
    @Override public int getDamageColor() { return 0xFFFF0000; }

    // ═══════════════════════════════════════════════════════════════════════════════
    // EMITTER (1:1 с оригиналом — entity-based)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Эмиттер, привязанный к сущности.
     *
     * <p>1:1: {@code TotemParticles.Emitter(Entity entity, long startTime, int duration)}.</p>
     *
     * @param entity    сущность-источник (позиция обновляется динамически)
     * @param startTime время создания в мс
     * @param duration  продолжительность в тиках
     */
    private record Emitter(Entity entity, long startTime, int duration) {

        /**
         * @return true если эмиттер истёк
         */
        boolean tick(long currentTime) {
            return currentTime - startTime > (long) duration * 50L;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS (1:1 с оригиналом TotemParticles constructor)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки TotemParticles.
     *
     * <p>14 настроек в 3 группах + 1 standalone (linkDistance).
     * Структура 1:1 с оригиналом.</p>
     */
    public static final class TotemParticlesSettings extends AbstractFeatureSettings {

        // ─── Colors group ────────────────────────────────────────────────────────
        public final SelectSettingImpl<String>   colorMode;
        public final SelectSettingImpl<String>   customColorsCount;
        public final MultiColorSettingImpl       customColors;
        public final SelectSettingImpl<String>   colorAnimation;

        // ─── Appearance group ────────────────────────────────────────────────────
        public final MultiSelectSettingImpl<HitParticlesFeature.ParticleMode> mode;
        public final MultiSelectSettingImpl<HitParticlesFeature.Physics>      physics;

        // ─── Behavior group ──────────────────────────────────────────────────────
        public final FloatSettingImpl particleCount;
        public final FloatSettingImpl emitterDuration;
        public final FloatSettingImpl lifeTime;
        public final FloatSettingImpl speed;
        public final FloatSettingImpl scale;

        // ─── Standalone ──────────────────────────────────────────────────────────
        public final FloatSettingImpl linkDistance;

        public TotemParticlesSettings() {

            // ── 1. Colors ─────────────────────────────────────────────────────────
            colorMode = new SelectSettingImpl<>(
                "color_mode", "Color Mode", "Color source for particles",
                "Vanilla", List.of("Sync", "Vanilla", "Custom")
            );
            customColorsCount = new SelectSettingImpl<>(
                "custom_colors_count", "Colors Count", "Number of custom colors",
                "Solo", List.of("Solo", "Duo", "Triple", "Quartet")
            );
            customColors = new MultiColorSettingImpl(
                "custom_colors", "Custom Colors", "Gradient colors for particles",
                new int[]{ -1499549, -13273872, -6596170, -409301 },
                new String[]{ "Color 1", "Color 2", "Color 3", "Color 4" },
                true
            );
            colorAnimation = new SelectSettingImpl<>(
                "color_animation", "Color Animation", "Animation style for custom colors",
                "Wave", List.of("Wave", "Vertex")
            );
            customColorsCount.visibleWhen(() -> "Custom".equals(colorMode.value()));
            customColors.visibleWhen(()      -> "Custom".equals(colorMode.value()));
            colorAnimation.visibleWhen(()    -> "Custom".equals(colorMode.value()));

            register(new GroupSettingImpl(
                "colors_group", "Colors", null, false, true,
                List.of(colorMode, customColorsCount, customColors, colorAnimation)
            ));

            // ── 2. Appearance ─────────────────────────────────────────────────────
            mode = new MultiSelectSettingImpl<>(
                "mode", "Mode", "Active particle types",
                HitParticlesFeature.ParticleMode.class,
                EnumSet.of(HitParticlesFeature.ParticleMode.BLOOM)
            );
            physics = new MultiSelectSettingImpl<>(
                "physics", "Physics", "Physics modes for particles",
                HitParticlesFeature.Physics.class,
                EnumSet.of(HitParticlesFeature.Physics.FLY)
            );

            register(new GroupSettingImpl(
                "appearance_group", "Appearance", null, false, true,
                List.of(mode, physics)
            ));

            // ── 3. Behavior ───────────────────────────────────────────────────────
            particleCount = new FloatSettingImpl(
                "particle_count", "Particle Count", "Initial and per-emitter burst size",
                30.0F, 10.0F, 70.0F, 5.0F, "", 0
            );
            emitterDuration = new FloatSettingImpl(
                "emitter_duration", "Emitter Duration", "How long the emitter spawns particles (ticks)",
                30.0F, 10.0F, 60.0F, 5.0F, "t", 0
            );
            lifeTime = new FloatSettingImpl(
                "life_time", "Life Time", "Particle lifetime in seconds",
                3.0F, 1.0F, 10.0F, 0.5F, "s", 1
            );
            speed = new FloatSettingImpl(
                "speed", "Speed", "Particle burst speed",
                0.5F, 0.1F, 3.0F, 0.1F, "x", 1
            );
            scale = new FloatSettingImpl(
                "scale", "Scale", "Size of particles",
                1.5F, 0.5F, 3.0F, 0.25F, "x", 2
            );

            register(new GroupSettingImpl(
                "behavior_group", "Behavior", null, false, true,
                List.of(particleCount, emitterDuration, lifeTime, speed, scale)
            ));

            // ── 4. Standalone: linkDistance ───────────────────────────────────────
            linkDistance = register(new FloatSettingImpl(
                "link_distance", "Link Distance", "Max distance for Network particle links",
                1.0F, 0.5F, 2.0F, 0.1F, "b", 1
            ));
            linkDistance.visibleWhen(
                () -> mode.isSelected(HitParticlesFeature.ParticleMode.NETWORK)
            );
        }
    }
}
