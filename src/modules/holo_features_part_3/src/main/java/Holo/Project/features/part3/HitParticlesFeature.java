/**
 * HitParticlesFeature — 3D-частицы при ударе (F041).
 *
 * <p>1:1 порт оригинального {@code HitParticles extends Module implements IParticleModule}
 * (PARTICLES category). Реализует {@link WorldParticleModule} для передачи цветовых данных
 * в {@link WorldParticleBatchRenderer} без нарушения модульных зависимостей.</p>
 *
 * <h2>Настройки (17 шт., 5 групп + 1 standalone):</h2>
 *
 * <h3>Группа «Colors» (4):</h3>
 * <ul>
 *   <li>{@code color_mode}          — SelectSetting ["Sync","Custom"], default="Sync"</li>
 *   <li>{@code custom_colors_count} — SelectSetting ["Solo","Duo","Triple","Quartet"],
 *       default="Solo", visible: color_mode=Custom</li>
 *   <li>{@code custom_colors}       — MultiColorSetting 4 цвета [-1499549,-13273872,-6596170,-409301],
 *       visible: color_mode=Custom</li>
 *   <li>{@code color_animation}     — SelectSetting ["Wave","Vertex"], default="Wave",
 *       visible: color_mode=Custom</li>
 * </ul>
 *
 * <h3>Группа «Text Colors» (2, visible: mode содержит "Text"):</h3>
 * <ul>
 *   <li>{@code heal_color}   — ColorSetting, default=-13641408</li>
 *   <li>{@code damage_color} — ColorSetting, default=-973005</li>
 * </ul>
 *
 * <h3>Группа «Appearance» (3):</h3>
 * <ul>
 *   <li>{@code mode}    — MultiSelectSetting 18 значений, selected=[STARS,HEARTS,BLOOM]</li>
 *   <li>{@code physics} — MultiSelectSetting ["Fall","Fly"], selected=[FLY]</li>
 *   <li>{@code scale}   — FloatSetting, default=3.0, range[1..10]</li>
 * </ul>
 *
 * <h3>Группа «Behavior» (2):</h3>
 * <ul>
 *   <li>{@code life_time} — FloatSetting, default=2.0, range[1..15]</li>
 *   <li>{@code speed}     — FloatSetting, default=2.0, range[1..20]</li>
 * </ul>
 *
 * <h3>Группа «Spawn» (5):</h3>
 * <ul>
 *   <li>{@code spawn_location}  — SelectSetting ["Center","Hit Loc"], default="Hit Loc"</li>
 *   <li>{@code show_self}       — BooleanSetting, default=true</li>
 *   <li>{@code only_crits}      — BooleanSetting, default=false</li>
 *   <li>{@code amount}          — FloatSetting, default=2.0, range[1..5]</li>
 *   <li>{@code spawn_frequency} — FloatSetting, default=1.0, range[1..10]</li>
 * </ul>
 *
 * <h3>Standalone (1):</h3>
 * <ul>
 *   <li>{@code link_distance} — FloatSetting, default=3.0, range[1..10],
 *       visible: mode содержит NETWORK</li>
 * </ul>
 *
 * <h2>Логика (1:1 с оригиналом):</h2>
 * <pre>
 *   // AttackEvent PRE:  wasLastAttackCrit = isCrit()
 *   // AttackEvent POST: add Emitter(point, startTime, spawnFrequency)
 *
 *   // TickEvent:
 *   updateParticles() → removeIf expired
 *   updateSpatialGrid() → update Network particle positions
 *   updateEmitters() → spawnParticlesFromEmitter() × amount
 *   if (mode contains Text): track health changes → spawn Text particles
 *
 *   // WorldRenderEvent:
 *   for (particle): particle.render(stack, currentTime, tickDelta)
 *   if (mode contains Network && spatialGrid != null): renderNetworkLinks()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.event.events.AttackEvent;
import Holo.Project.api.event.events.TickEvent;
import Holo.Project.api.event.events.WorldRenderEvent;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.ColorSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.particle.SpatialGrid3D;
import Holo.Project.rendering.particle.WorldParticle;
import Holo.Project.rendering.particle.WorldParticleBatchRenderer;
import Holo.Project.rendering.particle.WorldParticleModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;

public final class HitParticlesFeature implements Feature, WorldParticleModule {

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

    /** Все активные частицы. */
    private final CopyOnWriteArrayList<WorldParticle> particles     = new CopyOnWriteArrayList<>();

    /** Подмножество particles для Network-режима. */
    private final CopyOnWriteArrayList<WorldParticle> networkParticles = new CopyOnWriteArrayList<>();

    /** Активные эмиттеры (точки спавна). */
    private final CopyOnWriteArrayList<Emitter> emitters            = new CopyOnWriteArrayList<>();

    /** Пространственная сетка для Network-связей (ленивая инициализация). */
    @Nullable
    private SpatialGrid3D<WorldParticle> spatialGrid = null;

    /** Последнее состояние крита. */
    private boolean wasLastAttackCrit = false;

    /** Кэш здоровья сущностей (для Text-режима). */
    private final Map<Integer, Float> healthMap = new HashMap<>();

    private final HitParticlesSettings settings = new HitParticlesSettings();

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
    public String id() { return "hit_particles"; }

    @Override @NotNull
    public String displayName() { return "HitParticles"; }

    @Override @NotNull
    public String description() { return "Show 3D particles at the point of attack"; }

    @Override @NotNull
    public FeatureCategory category() { return FeatureCategory.OTHER; }

    @Override @NotNull
    public FeatureSettings settings() { return settings; }

    private boolean isEnabled() { return settings.enabled().isEnabled(); }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[HitParticlesFeature] ThemeColorService not found — Sync color will use white fallback");
        }

        ctx.eventBus().subscribe(AttackEvent.class, this::onAttack);
        ctx.eventBus().subscribe(TickEvent.class,   this::onTick);
        ctx.eventBus().subscribe(WorldRenderEvent.class, this::onWorldRender);
    }

    @Override public void onEnable(@NotNull FeatureContext ctx) {}

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // 1:1: deactivate() — очищаем все коллекции
        particles.clear();
        networkParticles.clear();
        emitters.clear();
        spatialGrid = null;
        healthMap.clear();
    }

    @Override public void onRender(@NotNull RenderContext ctx) {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // EVENT HANDLERS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: {@code HitParticles.onAttack(EventAttack)} */
    private void onAttack(AttackEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;

        if (event.isPre()) {
            // PRE: обновляем флаг крита
            if (mc.player.getAttackCooldownProgress(0.5F) > 0.9F) {
                wasLastAttackCrit = isCrit(mc.player);
            }
        } else {
            // POST: создаём эмиттер при ударе
            if (event.getTarget() == null) return;
            if (!settings.showSelf.isEnabled() && event.getTarget() == mc.player) return;
            if (settings.onlyCrits.isEnabled() && !wasLastAttackCrit) return;

            Vec3d point = "Hit Loc".equals(settings.spawnLocation.value())
                ? event.getHitPos()
                : getEntityCenter(event.getTarget());

            if (point != null) {
                emitters.add(new Emitter(
                    point, System.currentTimeMillis(),
                    settings.spawnFrequency.value().intValue()
                ));
            }
        }
    }

    /** 1:1: {@code HitParticles.onTick(TickEvent)} */
    private void onTick(TickEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        long currentTime = System.currentTimeMillis();

        // ── Обновляем и удаляем истёкшие частицы ────────────────────────────────
        List<WorldParticle> expired = new ArrayList<>();
        for (WorldParticle p : particles) {
            // visibility: всегда true — мировые частицы видны если мир загружен
            if (p.update(currentTime, true)) {
                expired.add(p);
            }
        }
        for (WorldParticle p : expired) {
            particles.remove(p);
            if ("Network".equals(p.getParticleMode())) {
                networkParticles.remove(p);
                // spatialGrid.remove() не нужен — мы пересоздаём через update()
            }
        }

        // ── Обновляем Network-сетку (позиции) ────────────────────────────────────
        if (spatialGrid != null && !networkParticles.isEmpty()) {
            // Простой rebuild: очищаем и вставляем заново (Grid обновляется по новым позициям)
            // 1:1: оригинал использует spatialGrid.update(particle, oldPos, newPos)
            // В RECODE SpatialGrid3D.update(id, newX, newY, newZ) — но у нас нет id
            // Вместо этого rebuild grid на каждом тике (приемлемо при малом числе частиц)
            rebuildSpatialGrid();
        }

        // ── Обновляем флаг крита ────────────────────────────────────────────────
        if (mc.player.getAttackCooldownProgress(0.5F) > 0.9F) {
            wasLastAttackCrit = isCrit(mc.player);
        }

        // ── Обрабатываем эмиттеры → спавним частицы ─────────────────────────────
        if (!emitters.isEmpty()) {
            for (Emitter emitter : emitters) {
                spawnParticlesFromEmitter(emitter);
            }
            emitters.removeIf(e -> e.tick(currentTime));
        }

        // ── Text mode: отслеживаем изменения здоровья ────────────────────────────
        // 1:1: if (mode.isSelected("Text")) — в RECODE: isTextModeActive()
        // NOTE: "Text" не входит в mode.options() → это dead code (как в оригинале)
        // Оставляем для совместимости, никогда не выполняется
        if (isTextModeActive()) {
            trackHealthChanges(mc, currentTime);
        }
    }

    /** 1:1: {@code HitParticles.onWorldRender(WorldRenderEvent)} */
    private void onWorldRender(WorldRenderEvent event) {
        if (!isEnabled()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) return;

        long currentTime = System.currentTimeMillis();
        float tickDelta  = event.getTickDelta();
        MatrixStack stack = event.getStack();

        // Рендерим все частицы
        for (WorldParticle p : particles) {
            p.render(stack, currentTime, tickDelta);
        }

        // Рендерим Network-связи
        if (isNetworkModeActive() && spatialGrid != null && !networkParticles.isEmpty()) {
            Camera cam = mc.getEntityRenderDispatcher().camera;
            WorldParticleBatchRenderer.renderNetworkLinks(
                stack.peek().getPositionMatrix(),
                (float) cam.getPos().x, (float) cam.getPos().y, (float) cam.getPos().z,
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
     * Спавнит {@code amount} частиц из эмиттера.
     * 1:1: {@code HitParticles.spawnParticlesFromEmitter(Emitter)}.
     */
    private void spawnParticlesFromEmitter(Emitter emitter) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        int count = settings.amount.value().intValue();

        for (int i = 0; i < count; i++) {
            String mode = getRandomMode();
            String physics = "Network".equals(mode) ? "Fly" : getRandomPhysics();

            int colorInt = "Sync".equals(settings.colorMode.value())
                ? getClientColor()
                : getCustomColorForSpawn();

            float ex = (float) emitter.position().x;
            float ey = (float) emitter.position().y;
            float ez = (float) emitter.position().z;

            // Glyph/Things: выбираем случайный глиф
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
                (float)(rng.nextDouble() * 360.0),
                (float)(rng.nextDouble() * 25.0 + 5.0),
                0f,  // health (0 для не-Text режима)
                mode, physics, glyphTexture,
                settings.lifeTime.value(),
                settings.scale.value(),
                settings.speed.value(),
                this,
                texture
            );

            particles.add(p);

            // Network: добавляем в сетку
            if ("Network".equals(mode)) {
                if (spatialGrid == null) {
                    spatialGrid = new SpatialGrid3D<>(settings.linkDistance.value());
                }
                networkParticles.add(p);
                spatialGrid.insert(p, ex, ey, ez);
            }
        }
    }

    /**
     * Отслеживает изменения здоровья сущностей → спавнит Text-частицы.
     * 1:1: {@code HitParticles.onTick()} text tracking block.
     * NOTE: Dead code (как в оригинале) — "Text" не является значением mode setting.
     */
    private void trackHealthChanges(MinecraftClient mc, long currentTime) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        for (Entity entity : mc.world.getEntities()) {
            if (entity == null || !entity.isAlive()) continue;
            if (mc.player.squaredDistanceTo(entity) > 256.0) continue;
            if (!(entity instanceof LivingEntity lent)) continue;

            int colorInt = "Sync".equals(settings.colorMode.value())
                ? getClientColor()
                : getCustomColorForSpawn();

            float health    = lent.getHealth() + lent.getAbsorptionAmount();
            float lastHealth = healthMap.getOrDefault(entity.getId(), health);
            healthMap.put(entity.getId(), health);

            if (lastHealth != health) {
                particles.add(new WorldParticle(
                    (float) lent.getX(),
                    (float)(lent.getY() + rng.nextDouble() * lent.getHeight()),
                    (float) lent.getZ(),
                    new Color(colorInt),
                    (float)(rng.nextDouble() * 180.0),
                    (float)(rng.nextDouble() * 25.0 + 5.0),
                    health - lastHealth,  // дельта: + = лечение, - = урон
                    "Text", getRandomPhysics(), null,
                    settings.lifeTime.value(),
                    settings.scale.value(),
                    settings.speed.value(),
                    this,
                    null  // Text не нужна текстура
                ));
            }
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
    // HELPERS (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: {@code HitParticles.getRandomMode()} — исключает "Text" из пула. */
    private String getRandomMode() {
        List<String> selected = new ArrayList<>();
        for (ParticleMode m : settings.mode.value()) {
            if (m != ParticleMode.TEXT) selected.add(m.label());
        }
        if (selected.isEmpty()) return ParticleMode.STARS.label();
        return selected.get(ThreadLocalRandom.current().nextInt(selected.size()));
    }

    /** 1:1: {@code HitParticles.getRandomPhysics()} */
    private String getRandomPhysics() {
        Set<Physics> selected = settings.physics.value();
        if (selected.isEmpty()) return Physics.FALL.label();
        List<Physics> list = new ArrayList<>(selected);
        return list.get(ThreadLocalRandom.current().nextInt(list.size())).label();
    }

    /** 1:1: {@code HitParticles.isCrit()} */
    private boolean isCrit(ClientPlayerEntity player) {
        return player.getAttackCooldownProgress(0.5F) > 0.9F
            && player.fallDistance > 0.0F
            && !player.isOnGround()
            && !player.isClimbing()
            && !player.isTouchingWater()
            && !player.hasStatusEffect(StatusEffects.BLINDNESS)
            && !player.hasVehicle()
            && !player.isSprinting();
    }

    /** 1:1: {@code HitParticles.getEntityCenter(Entity)} */
    @Nullable
    private Vec3d getEntityCenter(@Nullable Entity target) {
        return target == null ? null : target.getPos().add(0.0, target.getHeight() / 2.0, 0.0);
    }

    /** Возвращает текстуру для режима. */
    @Nullable
    private Identifier getTextureForMode(String mode, @Nullable String glyphTexture) {
        return switch (mode) {
            case "Stars"     -> id("particles/particles/star");
            case "Hearts"    -> id("particles/particles/heart");
            case "Bloom"     -> id("particles/firefly");        // 1:1: Bloom → firefly.png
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
            case "Network"   -> id("particles/particles/holo_3");  // Network: обычная текстура
            default          -> null; // Cube, Pyramid, Text
        };
    }

    /** Быстрый id() helper для holo_core namespace — автоматически добавляет textures/ и .png. */
    private static Identifier id(String path) {
        return Identifier.of("holo_core", "textures/" + path + ".png");
    }

    /** Получает первый custom color для спавна (Sync использует getClientColor). */
    private int getCustomColorForSpawn() {
        int[] colors = getCustomColors();
        return (colors != null && colors.length > 0) ? colors[0] : 0xFFFFFFFF;
    }

    /** Возвращает цвет клиента (ThemeColorService или white fallback). */
    private int getClientColor() {
        if (colorService != null) {
            return colorService.getClientColor(ThemeType.HUD, "theme1");
        }
        if (!colorServiceWarned) {
            colorServiceWarned = true;
            HoloLogger.warn("[HitParticlesFeature] ThemeColorService unavailable — using white");
        }
        return 0xFFFFFFFF;
    }

    /** True если Network режим активен (mode contains NETWORK). */
    private boolean isNetworkModeActive() {
        return settings.mode.isSelected(ParticleMode.NETWORK);
    }

    /** True если Text режим активен (mode contains TEXT). */
    private boolean isTextModeActive() {
        return settings.mode.isSelected(ParticleMode.TEXT);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // WorldParticleModule IMPL (1:1 с IParticleModule из оригинала)
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public String getColorMode() {
        return settings.colorMode.value();
    }

    @Override
    public String getColorAnimation() {
        return settings.colorAnimation.value();
    }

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
        return getClientColor();
    }

    @Override
    public int getHealColor() {
        return settings.healColor.value();
    }

    @Override
    public int getDamageColor() {
        return settings.damageColor.value();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ENUMS (1:1 с оригинальными строками mode-настройки)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Режимы частиц (18 значений + Text для внутреннего использования).
     * Метод {@link #label()} возвращает строку, используемую в ParticleRenderer dispatch.
     */
    public enum ParticleMode {
        STARS("Stars"),     HEARTS("Hearts"),    BLOOM("Bloom"),
        GLYPH("Glyph"),     THINGS("Things"),    BLINK("Blink"),
        CORON("Coron"),     DOLLAR("Dollar"),    FLAME("Flame"),
        GEOMETRIC("Geometric"), SNOWFLAKE("Snowflake"), LOGO("Logo"),
        VIRUS("Virus"),     HOLO_OLD("Holo Old"), SWORD("Sword"),
        NETWORK("Network"), CUBE("Cube"),         PYRAMID("Pyramid"),
        /** Text режим — внутренний (не экспонируется в mode setting). */
        TEXT("Text");

        private final String label;
        ParticleMode(String label) { this.label = label; }
        public String label() { return label; }
    }

    /** Физические режимы (2 значения). */
    public enum Physics {
        FALL("Fall"), FLY("Fly");

        private final String label;
        Physics(String label) { this.label = label; }
        public String label() { return label; }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // EMITTER (1:1 с оригинальным record Emitter)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Точка спавна частиц.
     * 1:1: {@code HitParticles.Emitter(Vec3d position, long startTime, int duration)}.
     */
    private record Emitter(Vec3d position, long startTime, int duration) {

        /**
         * Обновляет таймер.
         * @return true если эмиттер истёк (нужно удалить)
         */
        boolean tick(long currentTime) {
            long durationMs = duration * 50L; // 1 тик = 50ms
            return currentTime - startTime > durationMs;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS (1:1 с HitParticles constructor из оригинала)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки HitParticles.
     *
     * <p>17 настроек в 5 группах + 1 standalone (linkDistance).
     * Структура и порядок 1:1 с оригиналом.</p>
     */
    public static final class HitParticlesSettings extends AbstractFeatureSettings {

        // ─── Colors group ────────────────────────────────────────────────────────
        public final SelectSettingImpl<String>        colorMode;
        public final SelectSettingImpl<String>        customColorsCount;
        public final MultiColorSettingImpl            customColors;
        public final SelectSettingImpl<String>        colorAnimation;

        // ─── Text color group ────────────────────────────────────────────────────
        public final ColorSettingImpl                 healColor;
        public final ColorSettingImpl                 damageColor;

        // ─── Appearance group ────────────────────────────────────────────────────
        public final MultiSelectSettingImpl<ParticleMode> mode;
        public final MultiSelectSettingImpl<Physics>      physics;
        public final FloatSettingImpl                     scale;

        // ─── Behavior group ──────────────────────────────────────────────────────
        public final FloatSettingImpl lifeTime;
        public final FloatSettingImpl speed;

        // ─── Spawn group ─────────────────────────────────────────────────────────
        public final SelectSettingImpl<String> spawnLocation;
        public final BooleanSettingImpl        showSelf;
        public final BooleanSettingImpl        onlyCrits;
        public final FloatSettingImpl          amount;
        public final FloatSettingImpl          spawnFrequency;

        // ─── Standalone ──────────────────────────────────────────────────────────
        public final FloatSettingImpl          linkDistance;

        public HitParticlesSettings() {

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

            // ── 2. Группа Text Colors (всегда скрыта, как в оригинале) ───────────
            // NOTE: "Text" не является значением mode setting → visible: всегда false
            healColor = new ColorSettingImpl(
                "heal_color", "Heal Color", "Color for health restoration text",
                -13641408, true
            );
            damageColor = new ColorSettingImpl(
                "damage_color", "Damage Color", "Color for damage text",
                -973005, true
            );
            // visible: mode содержит TEXT — но TEXT не является value() → никогда не shown
            healColor.visibleWhen(  () -> false);
            damageColor.visibleWhen(() -> false);

            register(new GroupSettingImpl(
                "text_colors_group", "Text Colors", null, false, true,
                List.of(healColor, damageColor)
            ));

            // ── 3. Группа Appearance ─────────────────────────────────────────────
            mode = new MultiSelectSettingImpl<>(
                "mode", "Mode", "Active particle types",
                ParticleMode.class,
                EnumSet.of(ParticleMode.STARS, ParticleMode.HEARTS, ParticleMode.BLOOM)
            );
            physics = new MultiSelectSettingImpl<>(
                "physics", "Physics", "Physics modes for particles",
                Physics.class,
                EnumSet.of(Physics.FLY)
            );
            scale = new FloatSettingImpl(
                "scale", "Scale", "Size of particles",
                3.0F, 1.0F, 10.0F, 0.5F, "x", 1
            );

            register(new GroupSettingImpl(
                "appearance_group", "Appearance", null, false, true,
                List.of(mode, physics, scale)
            ));

            // ── 4. Группа Behavior ───────────────────────────────────────────────
            lifeTime = new FloatSettingImpl(
                "life_time", "Life Time", "Particle lifetime in seconds",
                2.0F, 1.0F, 15.0F, 0.5F, "s", 1
            );
            speed = new FloatSettingImpl(
                "speed", "Speed", "Initial particle speed",
                2.0F, 1.0F, 20.0F, 0.5F, "x", 1
            );

            register(new GroupSettingImpl(
                "behavior_group", "Behavior", null, false, true,
                List.of(lifeTime, speed)
            ));

            // ── 5. Группа Spawn ──────────────────────────────────────────────────
            spawnLocation = new SelectSettingImpl<>(
                "spawn_location", "Spawn Location", "Where to spawn particles",
                "Hit Loc", List.of("Center", "Hit Loc")
            );
            showSelf = new BooleanSettingImpl(
                "show_self", "Show Self", "Show particles when attacking yourself",
                true
            );
            onlyCrits = new BooleanSettingImpl(
                "only_crits", "Only Crits", "Only spawn particles on critical hits",
                false
            );
            amount = new FloatSettingImpl(
                "amount", "Amount", "Particles per tick",
                2.0F, 1.0F, 5.0F, 1.0F, "", 0
            );
            spawnFrequency = new FloatSettingImpl(
                "spawn_frequency", "Spawn Frequency", "Emitter lifetime in ticks",
                1.0F, 1.0F, 10.0F, 1.0F, "t", 0
            );

            register(new GroupSettingImpl(
                "spawn_group", "Spawn", null, false, true,
                List.of(spawnLocation, showSelf, onlyCrits, amount, spawnFrequency)
            ));

            // ── 6. Standalone: linkDistance ──────────────────────────────────────
            linkDistance = register(new FloatSettingImpl(
                "link_distance", "Link Distance", "Max distance for Network particle links",
                3.0F, 1.0F, 10.0F, 0.5F, "b", 1
            ));
            linkDistance.visibleWhen(() -> mode.isSelected(ParticleMode.NETWORK));
        }
    }
}
