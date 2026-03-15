/**
 * TrinketParticle — 2D screen-space particle for Trinket bounce effects.
 *
 * <h2>1:1 маппинг оригинала (TargetHudParticle.java) — адаптирован для Trinket:</h2>
 * <pre>
 * Физика: идентична TargetHudParticle (dist falloff, soft gravity, rotation).
 * Отличия: maxRadius берётся из настроек Trinket, не фиксированный 50.
 * Рендер: inline в TrinketFeature (нет snapshot/state pattern).
 * Текстуры: те же пути textures/gui/particles/* из namespace holo_core.
 * </pre>
 *
 * @author Kuruma (порт)
 * @since 4.0.0
 */
package Holo.Project.features.part4;

import Holo.Project.api.feature.settings.TargetHudParticleType;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

/**
 * Single 2D bounce particle — physics state and render data.
 * Package-private: used exclusively by {@link TrinketFeature}.
 */
final class TrinketParticle {

    // ── Texture presets (1:1 с TargetHudParticle) ────────────────────────

    private static final String NS      = "holo_core";
    private static final String PARTS   = "textures/gui/particles/";
    private static final String VANILLA = "textures/gui/vanilla/";

    private static final Identifier[] GLYPH_TEX = {
        Identifier.of(NS, PARTS + "glyph/glyph_1.png"),
        Identifier.of(NS, PARTS + "glyph/glyph_2.png"),
        Identifier.of(NS, PARTS + "glyph/glyph_3.png"),
        Identifier.of(NS, PARTS + "glyph/glyph_4.png"),
        Identifier.of(NS, PARTS + "glyph/glyph_5.png"),
        Identifier.of(NS, PARTS + "glyph/glyph_6.png"),
    };

    private static final Identifier[] THINGS_TEX = {
        Identifier.of(NS, PARTS + "glyph_alt/glyph_alt_1.png"),
        Identifier.of(NS, PARTS + "glyph_alt/glyph_alt_2.png"),
        Identifier.of(NS, PARTS + "glyph_alt/glyph_alt_3.png"),
        Identifier.of(NS, PARTS + "glyph_alt/glyph_alt_4.png"),
    };

    // ── State (package-private for fast access by TrinketFeature) ─────────

    /** Current position (absolute screen pixels). */
    float x, y;

    /** Previous tick position (for renderer interpolation). */
    float prevX, prevY;

    /** Motion vector (pixels/tick, before speedMultiplier). */
    float motionX, motionY;

    /** Remaining lifetime in ticks (counts down from maxAge). */
    int age;

    /** Initial lifetime in ticks. */
    final int maxAge;

    /** Current rotation angle in degrees. */
    float rotation;

    /** Previous rotation angle. */
    float prevRotation;

    /** Per-tick rotation increment. */
    private final float rotationSpeed;

    /** Base speed multiplier (from module setting). */
    private final float baseSpeed;

    /** Maximum travel radius before speed → 0. */
    private final float maxRadius;

    /** Spawn position — used to compute dist for speed falloff. */
    private final float spawnX, spawnY;

    /** Display size in pixels. */
    final float size;

    /** ARGB tint color. */
    int color;

    /** Cached alpha [0..1] = age / maxAge. */
    float cachedAlpha;

    /** Particle type identifier. */
    final TargetHudParticleType type;

    /** Resolved texture (null for CUBE/PYRAMID/NETWORK2D). */
    @Nullable final Identifier texture;

    // ── Constructor ───────────────────────────────────────────────────────

    /**
     * Creates a new particle at the given screen spawn position.
     *
     * @param spawnX     absolute screen X origin
     * @param spawnY     absolute screen Y origin
     * @param type       particle visual type
     * @param color      ARGB tint color
     * @param speedParam module particleSpeed setting
     * @param size       module particleSize setting (pixels)
     * @param lifetime   module particleLifetime setting (seconds)
     * @param maxRadius  module particleMaxRadius setting (pixels)
     * @param rng        shared Random instance
     */
    TrinketParticle(
            float spawnX, float spawnY,
            TargetHudParticleType type,
            int color,
            float speedParam,
            float size,
            float lifetime,
            float maxRadius,
            Random rng) {
        this.spawnX    = spawnX;
        this.spawnY    = spawnY;
        this.x         = spawnX;
        this.y         = spawnY;
        this.prevX     = spawnX;
        this.prevY     = spawnY;
        this.type      = type;
        this.color     = color;
        this.size      = size;
        this.maxRadius = maxRadius;
        this.maxAge    = Math.max(1, (int)(lifetime * 20.0f));
        this.age       = this.maxAge;
        this.baseSpeed = speedParam;

        // Rotation (1:1 original)
        this.rotationSpeed = (rng.nextFloat() - 0.5f) * 0.3f;
        this.rotation      = rng.nextFloat() * 360.0f;
        this.prevRotation  = this.rotation;

        // Initial outward motion
        float angle     = rng.nextFloat() * (float)(Math.PI * 2.0);
        float initSpeed = speedParam * 0.2f * (0.6f + rng.nextFloat() * 0.4f);
        this.motionX = (float) Math.cos(angle) * initSpeed;
        this.motionY = (float) Math.sin(angle) * initSpeed;

        this.cachedAlpha = 1.0f;
        this.texture     = resolveTexture(type, rng);
    }

    // ── Update (1:1 physics с TargetHudParticle) ─────────────────────────

    /**
     * Advances the particle by one tick.
     *
     * @return {@code false} when the particle has expired (age ≤ 0)
     */
    boolean update() {
        if (age <= 0) return false;

        prevX        = x;
        prevY        = y;
        prevRotation = rotation;

        age--;

        // Distance-based speed falloff (1:1 original)
        float dx             = x - spawnX;
        float dy             = y - spawnY;
        float dist           = (float) Math.sqrt(dx * dx + dy * dy);
        float distanceRatio  = dist / maxRadius;
        float speedMult      = Math.max(0.0f, baseSpeed * (1.0f - distanceRatio * distanceRatio));

        x += motionX * speedMult;
        y += motionY * speedMult;

        // Friction (1:1 original: *= 0.9)
        motionX *= 0.9f;
        motionY *= 0.9f;

        // Soft gravity (1:1 original)
        if (dist < maxRadius * 0.8f) {
            motionY += 0.001f;
        }

        rotation     += rotationSpeed;
        cachedAlpha   = (float) age / maxAge;

        return true;
    }

    /** @return {@code true} if particle lifetime has expired */
    boolean isDead() {
        return age <= 0;
    }

    // ── Texture resolution (1:1 с TargetHudParticle) ─────────────────────

    @Nullable
    private static Identifier resolveTexture(TargetHudParticleType type, Random rng) {
        return switch (type) {
            case STARS     -> Identifier.of(NS, PARTS + "star.png");
            case HEARTS    -> Identifier.of(NS, PARTS + "heart.png");
            case BLOOM     -> Identifier.of(NS, PARTS + "firefly.png");
            case GLYPH     -> GLYPH_TEX[rng.nextInt(GLYPH_TEX.length)];
            case THINGS    -> THINGS_TEX[rng.nextInt(THINGS_TEX.length)];
            case BLINK     -> Identifier.of(NS, PARTS + "blink.png");
            case CORON     -> Identifier.of(NS, PARTS + "coron.png");
            case DOLLAR    -> Identifier.of(NS, PARTS + "dollar.png");
            case FLAME     -> Identifier.of(NS, PARTS + "flame.png");
            case GEOMETRIC -> Identifier.of(NS, PARTS + "geometric.png");
            case SNOWFLAKE -> Identifier.of(NS, PARTS + "snowflake.png");
            case LOGO      -> Identifier.of(NS, PARTS + "holo_3.png");
            case VIRUS     -> Identifier.of(NS, PARTS + "virus.png");
            case HOLO_OLD  -> Identifier.of(NS, VANILLA + "holo_old.png");
            case SWORD     -> Identifier.of(NS, VANILLA + "sword.png");
            // MVP: CUBE/PYRAMID → colored rect; NETWORK2D → lines (no texture)
            case CUBE, PYRAMID, NETWORK2D -> null;
        };
    }
}
