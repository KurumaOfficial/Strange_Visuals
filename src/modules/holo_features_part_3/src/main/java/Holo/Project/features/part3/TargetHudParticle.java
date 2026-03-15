/**
 * Single TargetHud particle — physics state and rendering data.
 *
 * <h2>1:1 маппинг оригинала (draggables/particles/TargetHudParticle.java):</h2>
 * <pre>
 * Поля:   x, y, prevX, prevY, motionX, motionY, age, maxAge,
 *         rotation, prevRotation, rotationSpeed, baseSpeed, maxRadius,
 *         size, color, cachedAlpha, type, texture
 *
 * update(): age--, prevX/Y = x/y, prevRotation = rotation,
 *           dist = sqrt(Δx²+Δy²) от spawnX/spawnY,
 *           distanceRatio = dist / maxRadius,
 *           speedMultiplier = baseSpeed * (1 - distanceRatio²),
 *           x += motionX * speedMultiplier, y += motionY * speedMultiplier,
 *           motionX *= 0.9, motionY *= 0.9,
 *           if (dist &lt; maxRadius*0.8) motionY += 0.001  (soft gravity),
 *           rotation += rotationSpeed,
 *           cachedAlpha = age / maxAge
 * </pre>
 *
 * <h2>Текстуры (1:1 с оригиналом, namespace holo_core):</h2>
 * <pre>
 * STARS     → textures/gui/particles/star.png
 * HEARTS    → textures/gui/particles/heart.png
 * BLOOM     → textures/gui/particles/firefly.png
 * GLYPH     → textures/gui/particles/glyph/glyph_{1..6}.png (random)
 * THINGS    → textures/gui/particles/glyph_alt/glyph_alt_{1..4}.png (random)
 * BLINK     → textures/gui/particles/blink.png
 * CORON     → textures/gui/particles/coron.png
 * DOLLAR    → textures/gui/particles/dollar.png
 * FLAME     → textures/gui/particles/flame.png
 * GEOMETRIC → textures/gui/particles/geometric.png
 * SNOWFLAKE → textures/gui/particles/snowflake.png
 * LOGO      → textures/gui/particles/holo_3.png
 * VIRUS     → textures/gui/particles/virus.png
 * HOLO_OLD  → textures/gui/vanilla/holo_old.png
 * SWORD     → textures/gui/vanilla/sword.png
 * CUBE/PYRAMID/NETWORK2D → null (MVP: colored rect)
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.feature.settings.TargetHudParticleState;
import Holo.Project.api.feature.settings.TargetHudParticleType;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

final class TargetHudParticle {

    // ── Texture presets ───────────────────────────────────────────────────

    private static final String NS         = "holo_core";
    private static final String PARTS      = "textures/gui/particles/";
    private static final String VANILLA    = "textures/gui/vanilla/";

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

    // ── State (package-private for fast access by TargetHudFeature) ───────

    /** Current position (relative to HUD element origin). */
    float x, y;

    /** Previous tick position (for renderer interpolation). */
    float prevX, prevY;

    /** Spawn position — used to compute distance for speed falloff. */
    private final float spawnX, spawnY;

    /** Motion vector (pixels/tick, before speedMultiplier). */
    float motionX, motionY;

    /** Remaining lifetime in ticks (counts down from maxAge). */
    int age;

    /** Initial lifetime in ticks. */
    final int maxAge;

    /** Current rotation angle in radians. */
    float rotation;

    /** Previous rotation angle. */
    float prevRotation;

    /** Per-tick rotation increment. */
    private final float rotationSpeed;

    /** Base speed multiplier (from module setting). */
    private final float baseSpeed;

    /** Maximum travel radius before speed = 0. */
    private final float maxRadius;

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
     * Creates a new particle at the given spawn position.
     *
     * @param spawnX     X origin (relative to HUD element)
     * @param spawnY     Y origin
     * @param type       particle visual type
     * @param color      ARGB tint color
     * @param speedParam module particle speed setting
     * @param size       module particle size setting
     * @param lifetime   module particle lifetime setting (seconds)
     * @param rng        shared Random instance
     */
    TargetHudParticle(
            float spawnX, float spawnY,
            TargetHudParticleType type,
            int color,
            float speedParam,
            float size,
            float lifetime,
            Random rng) {
        this.spawnX   = spawnX;
        this.spawnY   = spawnY;
        this.x        = spawnX;
        this.y        = spawnY;
        this.prevX    = spawnX;
        this.prevY    = spawnY;
        this.type     = type;
        this.color    = color;
        this.size     = size;
        this.maxAge   = Math.max(1, (int)(lifetime * 20.0f));
        this.age      = this.maxAge;
        // Speed & radius — 1:1 with original: baseSpeed from module, maxRadius approx 50
        this.baseSpeed  = speedParam;
        this.maxRadius  = 50.0f;
        // Rotation
        this.rotationSpeed  = (rng.nextFloat() - 0.5f) * 0.3f;
        this.rotation       = rng.nextFloat() * 360.0f;
        this.prevRotation   = this.rotation;
        // Initial outward motion
        float angle      = rng.nextFloat() * (float)(Math.PI * 2.0);
        float initSpeed  = speedParam * 0.2f * (0.6f + rng.nextFloat() * 0.4f);
        this.motionX = (float) Math.cos(angle) * initSpeed;
        this.motionY = (float) Math.sin(angle) * initSpeed;
        // Cache
        this.cachedAlpha = 1.0f;
        this.texture     = resolveTexture(type, rng);
    }

    // ── Update (1:1 physics port) ─────────────────────────────────────────

    /**
     * Advances the particle by one tick.
     *
     * @return false when the particle has expired and should be removed
     */
    boolean update() {
        if (age <= 0) return false;

        // Save previous state for interpolation
        prevX        = x;
        prevY        = y;
        prevRotation = rotation;

        age--;

        // Distance from spawn → speed falloff (1:1 original)
        float dx   = x - spawnX;
        float dy   = y - spawnY;
        float dist = (float) Math.sqrt(dx * dx + dy * dy);

        float distanceRatio  = dist / maxRadius;                   // may exceed 1.0
        float speedMult      = baseSpeed * (1.0f - distanceRatio * distanceRatio);
        speedMult            = Math.max(speedMult, 0.0f);

        // Move
        x += motionX * speedMult;
        y += motionY * speedMult;

        // Friction (1:1 original: motionX *= 0.9)
        motionX *= 0.9f;
        motionY *= 0.9f;

        // Soft gravity (1:1 original: if dist < maxRadius*0.8 → motionY += 0.001)
        if (dist < maxRadius * 0.8f) {
            motionY += 0.001f;
        }

        rotation      += rotationSpeed;
        cachedAlpha    = (float) age / maxAge;

        return true;
    }

    /** Returns true when age has reached zero. */
    boolean isDead() {
        return age <= 0;
    }

    // ── Renderer snapshot ─────────────────────────────────────────────────

    /** Produces an immutable renderer snapshot. */
    TargetHudParticleState snapshot() {
        return new TargetHudParticleState(
                x, y, prevX, prevY,
                rotation, prevRotation,
                cachedAlpha,
                color,
                size,
                texture);
    }

    // ── Texture resolution ────────────────────────────────────────────────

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
            // MVP: CUBE/PYRAMID rendered as colored rect; NETWORK2D line-based (no texture)
            case CUBE, PYRAMID, NETWORK2D -> null;
        };
    }
}
