/**
 * AmbientParticlesFeature — окружающие 3D-частицы вокруг игрока (F039).
 *
 * <p>1:1 порт оригинального {@code AmbientParticles extends Module implements IParticleModule}
 * (PARTICLES category). В отличие от {@link HitParticlesFeature} использует
 * <b>pool-based</b> систему спавна (поддерживает N частиц постоянно),
 * а не Emitter-based.</p>
 *
 * <h2>Настройки (15 шт., 7 групп):</h2>
 *
 * <h3>Группа «Colors» (4):</h3>
 * <ul>
 *   <li>{@code color_mode}          — SelectSetting ["Sync","Custom"], default="Sync"</li>
 *   <li>{@code custom_colors_count} — SelectSetting ["Solo","Duo","Triple","Quartet"],
 *       visible: Custom</li>
 *   <li>{@code custom_colors}       — MultiColorSetting 4 цвета, visible: Custom</li>
 *   <li>{@code color_animation}     — SelectSetting ["Wave","Vertex"], default="Wave",
 *       visible: Custom</li>
 * </ul>
 *
 * <h3>Группа «Appearance» (2):</h3>
 * <ul>
 *   <li>{@code mode}    — MultiSelectSetting 19 значений (включая Firefly!), default=Stars</li>
 *   <li>{@code physics} — MultiSelectSetting ["Fall","Fly","Emerge"], default=Fly</li>
 * </ul>
 *
 * <h3>Группа «Regular» (2, visible: любой не-Firefly/Cube/Pyramid режим выбран):</h3>
 * <ul>
 *   <li>{@code regular_count} — FloatSetting, default=100, range[20..500]</li>
 *   <li>{@code regular_scale} — FloatSetting, default=2.5, range[0.1..15]</li>
 * </ul>
 *
 * <h3>Группа «Firefly» (3, visible: mode содержит Firefly):</h3>
 * <ul>
 *   <li>{@code firefly_count}        — FloatSetting, default=30, range[10..100]</li>
 *   <li>{@code firefly_scale}        — FloatSetting, default=1.0, range[0.3..3.0]</li>
 *   <li>{@code firefly_trail_length} — FloatSetting, default=20, range[5..60]</li>
 * </ul>
 *
 * <h3>Группа «Geometrics» (2, visible: mode содержит Cube или Pyramid):</h3>
 * <ul>
 *   <li>{@code geometrics_count} — FloatSetting, default=50, range[10..200]</li>
 *   <li>{@code geometrics_scale} — FloatSetting, default=2.0, range[0.5..15]</li>
 * </ul>
 *
 * <h3>Группа «Network» (2, visible: mode содержит Network):</h3>
 * <ul>
 *   <li>{@code link_distance}         — FloatSetting, default=5.0, range[2..8]</li>
 *   <li>{@code max_links_per_particle} — FloatSetting, default=5.0, range[1..10]</li>
 * </ul>
 *
 * <h3>Группа «Spawn» (2):</h3>
 * <ul>
 *   <li>{@code spawn_radius} — FloatSetting, default=25.0, range[10..40]</li>
 *   <li>{@code spawn_height} — FloatSetting, default=4.0, range[2..20]</li>
 * </ul>
 *
 * <h2>Логика (pool-based, 1:1 с оригиналом):</h2>
 * <pre>
 *   onTick:
 *     1. removeIf expired regular/geometric particles
 *     2. fireflyParticles.removeIf(ff → ff.tick(visibilityChecker))
 *     3. rebuildSpatialGrid() если есть Network-частицы
 *     4. Пополняем пулы до target count (spawnParticle/spawnGeometric/spawnFirefly)
 *
 *   onWorldRender:
 *     1. Firefly render (если mode содержит Firefly)
 *     2. Regular particles render
 *     3. Geometric particles render
 *     4. renderNetworkLinksWithLimit (если mode содержит Network)
 * </pre>
 *
 * @author Kuruma (порт из оригинала)
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.event.events.TickEvent;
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
import Holo.Project.rendering.particle.FireFlyParticle;
import Holo.Project.rendering.particle.SpatialGrid3D;
import Holo.Project.rendering.particle.WorldParticle;
import Holo.Project.rendering.particle.WorldParticleBatchRenderer;
import Holo.Project.rendering.particle.WorldParticleModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;

public final class AmbientParticlesFeature implements Feature, WorldParticleModule {

    // ═══════════════════════════════════════════════════════════════════════════════
    // TEXTURE CONSTANTS (1:1 с ParticleData из оригинала)
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final String[] GLYPH_TEXTURES = {
        "abs","arrow","arrow_line","circle","cross","inf","line","quad","star","triangle","zigzag"
    };

    private static final String[] GLYPH_ALT_TEXTURES = {
        "abs","arrow","arrow_line","blink_outline","circle","cross",
        "flower","inf","line","quad","holo","holo_2","triangle","zigzag"
    };

    // ═══════════════════════════════════════════════════════════════════════════════
    // STATE (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Регулярные частицы (Stars, Hearts, Bloom, Network и др.). */
    private final CopyOnWriteArrayList<WorldParticle> particles         = new CopyOnWriteArrayList<>();

    /** Подмножество particles для Network-режима. */
    private final CopyOnWriteArrayList<WorldParticle> networkParticles  = new CopyOnWriteArrayList<>();

    /** Геометрические частицы (Cube, Pyramid). */
    private final CopyOnWriteArrayList<WorldParticle> geometricsParticles = new CopyOnWriteArrayList<>();

    /** Частицы-светлячки (trail-система). */
    private final CopyOnWriteArrayList<FireFlyParticle> fireflyParticles = new CopyOnWriteArrayList<>();

    /** Пространственная сетка для Network-связей (ленивая инициализация). */
    @Nullable
    private SpatialGrid3D<WorldParticle> spatialGrid = null;

    private final AmbientParticlesSettings settings = new AmbientParticlesSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ═══════════════════════════════════════════════════════════════════════════════

    @Nullable
    private ThemeColorService colorService;
    private boolean colorServiceWarned = false;

    // ═══════════════════════════════════════════════════════════════════════════════
    // Feature API
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override @NotNull
    public String id() { return "ambient_particles"; }

    @Override @NotNull
    public String displayName() { return "AmbientParticles"; }

    @Override @NotNull
    public String description() { return "Show ambient 3D particles floating around the player"; }

    @Override @NotNull
    public FeatureCategory category() { return FeatureCategory.OTHER; }

    @Override @NotNull
    public FeatureSettings settings() { return settings; }

    private boolean isEnabled() { return settings.enabled().isEnabled(); }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[AmbientParticlesFeature] ThemeColorService not found — Sync color will use white fallback");
        }

        ctx.eventBus().subscribe(TickEvent.class,        this::onTick);
        ctx.eventBus().subscribe(WorldRenderEvent.class, this::onWorldRender);
    }

    @Override public void onEnable(@NotNull FeatureContext ctx) {}

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // 1:1: deactivate() — очищаем все коллекции
        particles.clear();
        networkParticles.clear();
        geometricsParticles.clear();
        fireflyParticles.clear();
        spatialGrid = null;
    }

    @Override public void onRender(@NotNull RenderContext ctx) {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // EVENT HANDLERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: {@code AmbientParticles.onTick(TickEvent)} */
    private void onTick(TickEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        long currentTime = System.currentTimeMillis();
        ClientPlayerEntity player = mc.player;

        // ── 1. Удаляем истёкшие регулярные частицы ───────────────────────────────
        List<WorldParticle> expiredRegular = new ArrayList<>();
        for (WorldParticle p : particles) {
            if (p.update(currentTime, true)) {
                expiredRegular.add(p);
            }
        }
        if (!expiredRegular.isEmpty()) {
            particles.removeAll(expiredRegular);
            for (WorldParticle dead : expiredRegular) {
                networkParticles.remove(dead);
            }
        }

        // ── 2. Удаляем истёкшие геометрические частицы ───────────────────────────
        List<WorldParticle> expiredGeo = new ArrayList<>();
        for (WorldParticle p : geometricsParticles) {
            if (p.update(currentTime, true)) {
                expiredGeo.add(p);
            }
        }
        if (!expiredGeo.isEmpty()) {
            geometricsParticles.removeAll(expiredGeo);
        }

        // ── 3. Обновляем Firefly (tick + remove dead) ─────────────────────────────
        fireflyParticles.removeIf(ff -> ff.tick(this::isFireflyVisible));

        // ── 4. Перестраиваем spatial grid для Network ─────────────────────────────
        if (!networkParticles.isEmpty()) {
            rebuildSpatialGrid();
        } else {
            spatialGrid = null;
        }

        // ── 5. Pool maintenance: Regular ─────────────────────────────────────────
        if (hasRegularParticlesSelected()) {
            int target = settings.regularCount.value().intValue();
            while (particles.size() < target) {
                spawnParticle(player);
            }
        } else {
            particles.clear();
            networkParticles.clear();
            spatialGrid = null;
        }

        // ── 6. Pool maintenance: Geometrics ──────────────────────────────────────
        if (isGeometricModeActive()) {
            int target = settings.geometricsCount.value().intValue();
            while (geometricsParticles.size() < target) {
                spawnGeometric(player);
            }
        } else {
            geometricsParticles.clear();
        }

        // ── 7. Pool maintenance: Firefly ──────────────────────────────────────────
        if (isFireflyModeActive()) {
            int target = settings.fireflyCount.value().intValue();
            while (fireflyParticles.size() < target) {
                spawnFirefly(player);
            }
        }
    }

    /** 1:1: {@code AmbientParticles.onWorldRender(WorldRenderEvent)} */
    private void onWorldRender(WorldRenderEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        long currentTime = System.currentTimeMillis();
        float tickDelta  = event.getTickDelta();
        MatrixStack stack = event.getStack();

        // ── 1. Firefly render (trail-based) ──────────────────────────────────────
        if (isFireflyModeActive()) {
            for (FireFlyParticle ff : fireflyParticles) {
                if (ff.isVisible()) ff.render(stack, tickDelta);
            }
        }

        // ── 2. Regular particles ──────────────────────────────────────────────────
        for (WorldParticle p : particles) {
            if (p.isVisible()) p.render(stack, currentTime, tickDelta);
        }

        // ── 3. Geometric particles ────────────────────────────────────────────────
        for (WorldParticle p : geometricsParticles) {
            if (p.isVisible()) p.render(stack, currentTime, tickDelta);
        }

        // ── 4. Network links (с LOD maxLinksPerParticle) ──────────────────────────
        if (isNetworkModeActive() && spatialGrid != null && !networkParticles.isEmpty()) {
            Camera cam = mc.getEntityRenderDispatcher().camera;
            WorldParticleBatchRenderer.renderNetworkLinksWithLimit(
                stack.peek().getPositionMatrix(),
                (float) cam.getPos().x, (float) cam.getPos().y, (float) cam.getPos().z,
                networkParticles,
                spatialGrid,
                currentTime,
                settings.linkDistance.value(),
                this,
                tickDelta,
                settings.maxLinksPerParticle.value().intValue()
            );
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SPAWN LOGIC (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Спавнит одну регулярную частицу вокруг игрока.
     * 1:1: {@code AmbientParticles.spawnParticle()}.
     */
    private void spawnParticle(ClientPlayerEntity player) {
        ThreadLocalRandom r = ThreadLocalRandom.current();

        String mode    = getRandomMode();        // исключает Firefly, Cube, Pyramid
        String physics = "Network".equals(mode) ? "Fly" : getRandomPhysics();

        float radius = settings.spawnRadius.value();
        float height = settings.spawnHeight.value();

        float x = (float) player.getX() + (float)(r.nextDouble() * radius * 2 - radius);
        float z = (float) player.getZ() + (float)(r.nextDouble() * radius * 2 - radius);
        float y;

        // 1:1: Emerge спавнит под землёй (частица вылетает вверх)
        if ("Emerge".equals(physics)) {
            y = (float) player.getY() - 1.0F - (float)(r.nextDouble() * 2.0);
        } else {
            y = (float) player.getY() + 2.0F + (float)(r.nextDouble() * (height - 2.0));
        }

        int colorInt = getSpawnColor();

        String glyphTexture = null;
        if ("Glyph".equals(mode)) {
            glyphTexture = GLYPH_TEXTURES[r.nextInt(GLYPH_TEXTURES.length)];
        } else if ("Things".equals(mode)) {
            glyphTexture = GLYPH_ALT_TEXTURES[r.nextInt(GLYPH_ALT_TEXTURES.length)];
        }

        Identifier texture = getTextureForMode(mode, glyphTexture);

        WorldParticle p = new WorldParticle(
            x, y, z,
            new Color(colorInt, true),
            (float)(r.nextDouble() * 360.0),            // rotation
            (float)(r.nextDouble() * 5.0 + 5.0),        // rotSpeed [5..10]
            0f,                                          // health (не Text-режим)
            mode, physics, glyphTexture,
            0.0F,                                        // lifeTime=0 → age=random[100..201]
            settings.regularScale.value(),
            0.0F,                                        // speed=0 → статичные частицы (Fly)
            this,
            texture
        );

        particles.add(p);

        // Network: регистрируем в spatial grid
        if ("Network".equals(mode)) {
            if (spatialGrid == null) {
                spatialGrid = new SpatialGrid3D<>(settings.linkDistance.value());
            }
            networkParticles.add(p);
            spatialGrid.insert(p, x, y, z);
        }
    }

    /**
     * Спавнит одну геометрическую частицу (Cube/Pyramid).
     * 1:1: {@code AmbientParticles.spawnGeometric()}.
     */
    private void spawnGeometric(ClientPlayerEntity player) {
        ThreadLocalRandom r = ThreadLocalRandom.current();

        String mode    = getRandomGeometricMode(); // только Cube или Pyramid
        String physics = getRandomPhysics();       // включает Emerge

        float radius = settings.spawnRadius.value();
        float height = settings.spawnHeight.value();

        float x = (float) player.getX() + (float)(r.nextDouble() * radius * 2 - radius);
        float z = (float) player.getZ() + (float)(r.nextDouble() * radius * 2 - radius);
        float y;

        if ("Emerge".equals(physics)) {
            y = (float) player.getY() - 1.0F - (float)(r.nextDouble() * 2.0);
        } else {
            y = (float) player.getY() + 2.0F + (float)(r.nextDouble() * (height - 2.0));
        }

        int colorInt = getSpawnColor();

        WorldParticle p = new WorldParticle(
            x, y, z,
            new Color(colorInt, true),
            (float)(r.nextDouble() * 360.0),
            (float)(r.nextDouble() * 5.0 + 5.0),
            0f,
            mode, physics, null,
            0.0F,
            settings.geometricsScale.value(),
            0.0F,
            this,
            null  // Cube/Pyramid не используют текстуру
        );

        geometricsParticles.add(p);
    }

    /**
     * Спавнит одного светлячка.
     * 1:1: {@code AmbientParticles.spawnFirefly()}.
     */
    private void spawnFirefly(ClientPlayerEntity player) {
        ThreadLocalRandom r = ThreadLocalRandom.current();

        float radius = settings.spawnRadius.value();
        float height = settings.spawnHeight.value();

        float x = (float) player.getX() + (float)(r.nextDouble() * radius * 2 - radius);
        float z = (float) player.getZ() + (float)(r.nextDouble() * radius * 2 - radius);
        // 1:1: Firefly НЕ использует Emerge — всегда выше земли
        float y = (float) player.getY() + 2.0F + (float)(r.nextDouble() * (height - 2.0));

        // 1:1: Sync → clientColor, Custom → первый custom цвет
        int colorInt = "Sync".equals(settings.colorMode.value())
            ? getClientColor()
            : getCustomColorFirst();

        fireflyParticles.add(new FireFlyParticle(
            x, y, z,
            colorInt,
            settings.fireflyScale.value(),
            settings.fireflyTrailLength.value().intValue()
        ));
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает случайный режим из выбранных, исключая Firefly, Cube, Pyramid.
     * 1:1: {@code AmbientParticles.getRandomMode()}.
     */
    private String getRandomMode() {
        List<String> pool = new ArrayList<>();
        for (ParticleMode m : settings.mode.value()) {
            if (m != ParticleMode.FIREFLY && m != ParticleMode.CUBE && m != ParticleMode.PYRAMID) {
                pool.add(m.label());
            }
        }
        if (pool.isEmpty()) return ParticleMode.STARS.label();
        return pool.get(ThreadLocalRandom.current().nextInt(pool.size()));
    }

    /**
     * Возвращает случайный геометрический режим (только Cube/Pyramid).
     * 1:1: {@code AmbientParticles.getRandomGeometricMode()}.
     */
    private String getRandomGeometricMode() {
        List<String> pool = new ArrayList<>();
        if (settings.mode.isSelected(ParticleMode.CUBE))    pool.add("Cube");
        if (settings.mode.isSelected(ParticleMode.PYRAMID)) pool.add("Pyramid");
        if (pool.isEmpty()) return "Cube";
        return pool.get(ThreadLocalRandom.current().nextInt(pool.size()));
    }

    /**
     * Возвращает случайный физический режим.
     * 1:1: {@code AmbientParticles.getRandomPhysics()} — включает Emerge.
     */
    private String getRandomPhysics() {
        Set<Physics> selected = settings.physics.value();
        if (selected.isEmpty()) return Physics.FLY.label();
        List<Physics> list = new ArrayList<>(selected);
        return list.get(ThreadLocalRandom.current().nextInt(list.size())).label();
    }

    /**
     * True если выбраны регулярные режимы (не-Firefly, не-Cube, не-Pyramid).
     * 1:1: {@code AmbientParticles.hasRegularParticles()}.
     */
    private boolean hasRegularParticlesSelected() {
        for (ParticleMode m : settings.mode.value()) {
            if (m != ParticleMode.FIREFLY && m != ParticleMode.CUBE && m != ParticleMode.PYRAMID) {
                return true;
            }
        }
        return false;
    }

    /** True если mode содержит Firefly. */
    private boolean isFireflyModeActive() {
        return settings.mode.isSelected(ParticleMode.FIREFLY);
    }

    /** True если mode содержит Cube или Pyramid. */
    private boolean isGeometricModeActive() {
        return settings.mode.isSelected(ParticleMode.CUBE)
            || settings.mode.isSelected(ParticleMode.PYRAMID);
    }

    /** True если mode содержит Network. */
    private boolean isNetworkModeActive() {
        return settings.mode.isSelected(ParticleMode.NETWORK);
    }

    /**
     * Предикат видимости для FireFlyParticle (ускоряет смерть невидимых частиц).
     * Видимой считается частица в радиусе 2× spawnRadius от игрока.
     */
    private boolean isFireflyVisible(FireFlyParticle ff) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return false;
        float r = settings.spawnRadius.value() * 2.0F;
        double dx = ff.getX() - mc.player.getX();
        double dy = ff.getY() - mc.player.getY();
        double dz = ff.getZ() - mc.player.getZ();
        return (dx*dx + dy*dy + dz*dz) < (r * r);
    }

    /**
     * Цвет для спавна (Sync → clientColor, Custom → первый custom цвет).
     * 1:1: логика из {@code AmbientParticles.spawnParticle()}.
     */
    private int getSpawnColor() {
        return "Sync".equals(settings.colorMode.value())
            ? getClientColor()
            : getCustomColorFirst();
    }

    /** Первый custom цвет (или белый если не задан). */
    private int getCustomColorFirst() {
        int[] colors = getCustomColors();
        return (colors != null && colors.length > 0) ? colors[0] : 0xFFFFFFFF;
    }

    /** Текущий цвет темы (ThemeColorService или white fallback). */
    private int getClientColor() {
        if (colorService != null) {
            return colorService.getClientColor(ThemeType.HUD, "theme1");
        }
        if (!colorServiceWarned) {
            colorServiceWarned = true;
            HoloLogger.warn("[AmbientParticlesFeature] ThemeColorService unavailable — using white");
        }
        return 0xFFFFFFFF;
    }

    /** Перестраивает spatial grid из текущих позиций Network-частиц (1:1 паттерн HitParticles). */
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

    /**
     * Возвращает текстуру для режима.
     * 1:1: {@code HitParticles.getTextureForMode()} — те же маппинги.
     */
    @Nullable
    private Identifier getTextureForMode(String mode, @Nullable String glyphTexture) {
        return switch (mode) {
            case "Stars"     -> id("particles/particles/star");
            case "Hearts"    -> id("particles/particles/heart");
            case "Bloom"     -> id("particles/firefly");
            case "Glyph"     -> glyphTexture != null
                                ? id("particles/particles/glyph/" + glyphTexture) : null;
            case "Things"    -> glyphTexture != null
                                ? id("particles/particles/glyph_alt/" + glyphTexture) : null;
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
            default          -> null; // Cube, Pyramid (геометрия без текстуры)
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
    public int getSyncColor() { return getClientColor(); }

    @Override
    public int getHealColor()   { return 0; } // не используется в AmbientParticles

    @Override
    public int getDamageColor() { return 0; } // не используется в AmbientParticles

    // ═══════════════════════════════════════════════════════════════════════════════
    // ENUMS (1:1 с оригинальными строками mode/physics настроек)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Режимы частиц (19 значений, включая Firefly — в отличие от HitParticles).
     * Firefly обрабатывается отдельным списком {@code fireflyParticles}.
     */
    public enum ParticleMode {
        STARS("Stars"),         HEARTS("Hearts"),    BLOOM("Bloom"),
        GLYPH("Glyph"),         THINGS("Things"),    BLINK("Blink"),
        CORON("Coron"),         DOLLAR("Dollar"),    FLAME("Flame"),
        GEOMETRIC("Geometric"), SNOWFLAKE("Snowflake"), LOGO("Logo"),
        VIRUS("Virus"),         HOLO_OLD("Holo Old"), SWORD("Sword"),
        FIREFLY("Firefly"),     NETWORK("Network"),
        CUBE("Cube"),           PYRAMID("Pyramid");

        private final String label;
        ParticleMode(String label) { this.label = label; }
        public String label() { return label; }
    }

    /**
     * Физические режимы (3 значения — в отличие от HitParticles, включает Emerge).
     * Emerge: частицы появляются под землёй и выбрасываются вверх.
     */
    public enum Physics {
        FALL("Fall"), FLY("Fly"), EMERGE("Emerge");

        private final String label;
        Physics(String label) { this.label = label; }
        public String label() { return label; }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS (1:1 с AmbientParticles constructor из оригинала)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки AmbientParticles.
     *
     * <p>15 настроек в 7 группах. Структура 1:1 с оригиналом.</p>
     */
    public static final class AmbientParticlesSettings extends AbstractFeatureSettings {

        // ─── Colors group ────────────────────────────────────────────────────────
        public final SelectSettingImpl<String>            colorMode;
        public final SelectSettingImpl<String>            customColorsCount;
        public final MultiColorSettingImpl                customColors;
        public final SelectSettingImpl<String>            colorAnimation;

        // ─── Appearance group ────────────────────────────────────────────────────
        public final MultiSelectSettingImpl<ParticleMode> mode;
        public final MultiSelectSettingImpl<Physics>      physics;

        // ─── Regular group ────────────────────────────────────────────────────────
        public final FloatSettingImpl regularCount;
        public final FloatSettingImpl regularScale;

        // ─── Firefly group ────────────────────────────────────────────────────────
        public final FloatSettingImpl fireflyCount;
        public final FloatSettingImpl fireflyScale;
        public final FloatSettingImpl fireflyTrailLength;

        // ─── Geometrics group ─────────────────────────────────────────────────────
        public final FloatSettingImpl geometricsCount;
        public final FloatSettingImpl geometricsScale;

        // ─── Network group ────────────────────────────────────────────────────────
        public final FloatSettingImpl linkDistance;
        public final FloatSettingImpl maxLinksPerParticle;

        // ─── Spawn group ──────────────────────────────────────────────────────────
        public final FloatSettingImpl spawnRadius;
        public final FloatSettingImpl spawnHeight;

        public AmbientParticlesSettings() {

            // ── 1. Группа Colors ─────────────────────────────────────────────────
            colorMode = new SelectSettingImpl<>(
                "color_mode", "Color Mode", "Color source for particles",
                "Sync", List.of("Sync", "Custom")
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

            // ── 2. Группа Appearance ─────────────────────────────────────────────
            mode = new MultiSelectSettingImpl<>(
                "mode", "Mode", "Active particle types",
                ParticleMode.class,
                EnumSet.of(ParticleMode.STARS)  // default: только Stars
            );
            physics = new MultiSelectSettingImpl<>(
                "physics", "Physics", "Physics modes for particles (Emerge=burst upward)",
                Physics.class,
                EnumSet.of(Physics.FLY)         // default: только Fly
            );

            register(new GroupSettingImpl(
                "appearance_group", "Appearance", null, false, true,
                List.of(mode, physics)
            ));

            // ── 3. Группа Regular ────────────────────────────────────────────────
            regularCount = new FloatSettingImpl(
                "regular_count", "Regular Count", "Number of regular ambient particles",
                100.0F, 20.0F, 500.0F, 1.0F, "", 0
            );
            regularScale = new FloatSettingImpl(
                "regular_scale", "Regular Scale", "Size of regular particles",
                2.5F, 0.1F, 15.0F, 0.1F, "x", 1
            );
            // visible: хотя бы один не-Firefly/Cube/Pyramid режим выбран
            regularCount.visibleWhen(this::hasRegularInMode);
            regularScale.visibleWhen(this::hasRegularInMode);

            register(new GroupSettingImpl(
                "regular_group", "Regular", null, false, true,
                List.of(regularCount, regularScale)
            ));

            // ── 4. Группа Firefly ────────────────────────────────────────────────
            fireflyCount = new FloatSettingImpl(
                "firefly_count", "Firefly Count", "Number of firefly particles",
                30.0F, 10.0F, 100.0F, 1.0F, "", 0
            );
            fireflyScale = new FloatSettingImpl(
                "firefly_scale", "Firefly Scale", "Size of firefly bloom quads",
                1.0F, 0.3F, 3.0F, 0.1F, "x", 1
            );
            fireflyTrailLength = new FloatSettingImpl(
                "firefly_trail_length", "Trail Length", "Number of trail segments per firefly",
                20.0F, 5.0F, 60.0F, 1.0F, "", 0
            );
            // visible: mode содержит Firefly
            fireflyCount.visibleWhen(()       -> mode.isSelected(ParticleMode.FIREFLY));
            fireflyScale.visibleWhen(()       -> mode.isSelected(ParticleMode.FIREFLY));
            fireflyTrailLength.visibleWhen(() -> mode.isSelected(ParticleMode.FIREFLY));

            register(new GroupSettingImpl(
                "firefly_group", "Firefly", null, false, true,
                List.of(fireflyCount, fireflyScale, fireflyTrailLength)
            ));

            // ── 5. Группа Geometrics ─────────────────────────────────────────────
            geometricsCount = new FloatSettingImpl(
                "geometrics_count", "Geometrics Count", "Number of cube/pyramid particles",
                50.0F, 10.0F, 200.0F, 1.0F, "", 0
            );
            geometricsScale = new FloatSettingImpl(
                "geometrics_scale", "Geometrics Scale", "Size of cube/pyramid particles",
                2.0F, 0.5F, 15.0F, 0.5F, "x", 1
            );
            // visible: mode содержит Cube или Pyramid
            geometricsCount.visibleWhen(() -> mode.isSelected(ParticleMode.CUBE) || mode.isSelected(ParticleMode.PYRAMID));
            geometricsScale.visibleWhen(() -> mode.isSelected(ParticleMode.CUBE) || mode.isSelected(ParticleMode.PYRAMID));

            register(new GroupSettingImpl(
                "geometrics_group", "Geometrics", null, false, true,
                List.of(geometricsCount, geometricsScale)
            ));

            // ── 6. Группа Network ────────────────────────────────────────────────
            linkDistance = new FloatSettingImpl(
                "link_distance", "Link Distance", "Max distance for Network particle links",
                5.0F, 2.0F, 8.0F, 0.5F, "b", 1
            );
            maxLinksPerParticle = new FloatSettingImpl(
                "max_links_per_particle", "Max Links", "Max connections per Network particle (LOD)",
                5.0F, 1.0F, 10.0F, 1.0F, "", 0
            );
            linkDistance.visibleWhen(()         -> mode.isSelected(ParticleMode.NETWORK));
            maxLinksPerParticle.visibleWhen(()  -> mode.isSelected(ParticleMode.NETWORK));

            register(new GroupSettingImpl(
                "network_group", "Network", null, false, true,
                List.of(linkDistance, maxLinksPerParticle)
            ));

            // ── 7. Группа Spawn ──────────────────────────────────────────────────
            spawnRadius = new FloatSettingImpl(
                "spawn_radius", "Spawn Radius", "Radius around player where particles spawn",
                25.0F, 10.0F, 40.0F, 1.0F, "b", 0
            );
            spawnHeight = new FloatSettingImpl(
                "spawn_height", "Spawn Height", "Height range above player for particle spawn",
                4.0F, 2.0F, 20.0F, 0.5F, "b", 1
            );

            register(new GroupSettingImpl(
                "spawn_group", "Spawn", null, false, true,
                List.of(spawnRadius, spawnHeight)
            ));
        }

        /**
         * True если хотя бы один не-Firefly/Cube/Pyramid режим выбран.
         * Используется для visibleWhen regular-группы.
         */
        private boolean hasRegularInMode() {
            for (ParticleMode m : mode.value()) {
                if (m != ParticleMode.FIREFLY && m != ParticleMode.CUBE && m != ParticleMode.PYRAMID) {
                    return true;
                }
            }
            return false;
        }
    }
}
