/**
 * Trinket settings contract — F049.
 *
 * <h2>1:1 маппинг оригинала (modules/other/Trinket.java) — 28 настроек, 7 групп:</h2>
 * <pre>
 * Physics (5):
 *   gravity           FloatSetting  0.5  range(0.0, 2.0)
 *   weight            FloatSetting  1.0  range(0.0, 1.5)
 *   friction          FloatSetting  0.98 range(0.8, 1.0)
 *   bounce            FloatSetting  0.7  range(0.0, 1.0)
 *   groundFriction    FloatSetting  0.9  range(0.7, 1.0)
 *
 * Trail (6):
 *   enableTrail       BooleanSetting true
 *   trailColorMode    SelectSetting  "Sync" ["Sync","Custom"]
 *   trailColor        ColorSetting   white   visible: trailColorMode == "Custom"
 *   minSpeed          FloatSetting   0.5  range(0.1, 5.0)
 *   trailLength       FloatSetting   15   range(5, 30)
 *   trailSizeModifier FloatSetting   1.0  range(0.5, 2.0)
 *
 * Appearance (4):
 *   iconType          SelectSetting  "Atom"  ["Atom","Ball","Banana","Cat","Donut",
 *                                             "Flame","Flower","Gem","Ghost","MCTiers"]
 *   iconColorMode     SelectSetting  "Sync" ["Sync","Custom"]
 *   iconColor         ColorSetting   white   visible: iconColorMode == "Custom"
 *   iconSize          FloatSetting   16   range(8, 32)
 *
 * Sound (2):
 *   soundType         SelectSetting  "Default"
 *                     ["Default","8Bit","Glass","DrumBass","AimBooster","Plastic","Blip","Pop"]
 *   soundVolume       FloatSetting   1.0  range(0.0, 2.0)
 *
 * Particles (7):
 *   enableParticles   BooleanSetting  true
 *   particleMode      MultiSelectSetting (18 TargetHudParticleType) default={BLOOM,STARS}
 *   particleCount     FloatSetting    7    range(1, 20)
 *   particleSize      FloatSetting    6    range(4, 10)
 *   particleSpeed     FloatSetting    3.0  range(1, 10)
 *   particleMaxRadius FloatSetting    50   range(20, 100)
 *   particleLifetime  FloatSetting    2.0  range(0.5, 5.0)
 *
 * ParticleColor (4, visible: enableParticles):
 *   particleColorMode      SelectSetting  "Sync" ["Sync","Custom"]
 *   particleColorCount     SelectSetting  "Solo" ["Solo","Duo","Triple","Quartet"]
 *                          visible: particleColorMode == "Custom"
 *   particleColors         MultiColorSetting (4 colors) visible: particleColorMode == "Custom"
 *   particleColorAnimation SelectSetting  "Wave" ["Wave","Vertex"]
 *                          visible: particleColorMode == "Custom"
 *
 * Network (2, visible: enableParticles && NETWORK2D selected):
 *   linkDistance      FloatSetting    50   range(10, 150)
 *   maxLinks          FloatSetting    3    range(1, 10)
 * </pre>
 *
 * @author Kuruma (порт)
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import Holo.Project.api.feature.setting.MultiColorSetting;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public interface TrinketSettings {

    // фича включена/выключена
    boolean isEnabled();

    // ═══════════════════════════════════════════════════════════════════════
    // Physics
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * gravity — downward acceleration per frame.
     * 1:1 original: gravity FloatSetting range(0.0, 2.0) default=0.5.
     */
    float gravity();

    /**
     * weight — mass factor affecting physics response.
     * 1:1 original: weight FloatSetting range(0.0, 1.5) default=1.0.
     */
    float weight();

    /**
     * friction — velocity damping factor per frame (air resistance).
     * 1:1 original: friction FloatSetting range(0.8, 1.0) default=0.98.
     */
    float friction();

    /**
     * bounce — velocity restitution coefficient on collision.
     * 1:1 original: bounce FloatSetting range(0.0, 1.0) default=0.7.
     */
    float bounce();

    /**
     * groundFriction — additional horizontal damping on ground contact.
     * 1:1 original: groundFriction FloatSetting range(0.7, 1.0) default=0.9.
     */
    float groundFriction();

    // ═══════════════════════════════════════════════════════════════════════
    // Trail
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * enableTrail — master toggle for the bloom trail.
     * 1:1 original: enableTrail BooleanSetting default=true.
     */
    boolean enableTrail();

    /**
     * trailColorMode — "Sync" uses accent color; "Custom" uses trailColor.
     * 1:1 original: trailColorMode SelectSetting ["Sync","Custom"] default="Sync".
     */
    @NotNull String trailColorMode();

    /**
     * trailColor — custom trail ARGB color (visible: trailColorMode == "Custom").
     * 1:1 original: trailColor ColorSetting default=white(0xFFFFFFFF).
     */
    int trailColor();

    /**
     * minSpeed — minimum velocity magnitude to render the trail.
     * 1:1 original: minSpeed FloatSetting range(0.1, 5.0) default=0.5.
     */
    float minSpeed();

    /**
     * trailLength — number of frames to keep in the trail history.
     * 1:1 original: trailLength FloatSetting range(5, 30) default=15.
     */
    float trailLength();

    /**
     * trailSizeModifier — scale multiplier for trail quad size.
     * 1:1 original: trailSizeModifier FloatSetting range(0.5, 2.0) default=1.0.
     */
    float trailSizeModifier();

    // ═══════════════════════════════════════════════════════════════════════
    // Appearance
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * iconType — which icon texture to render.
     * 1:1 original: iconType SelectSetting ["Atom","Ball","Banana","Cat","Donut",
     *                                        "Flame","Flower","Gem","Ghost","MCTiers"]
     * default="Atom".
     */
    @NotNull String iconType();

    /**
     * iconColorMode — "Sync" uses accent color overlay; "Custom" uses iconColor.
     * 1:1 original: iconColorMode SelectSetting ["Sync","Custom"] default="Sync".
     */
    @NotNull String iconColorMode();

    /**
     * iconColor — custom icon tint ARGB color (visible: iconColorMode == "Custom").
     * 1:1 original: iconColor ColorSetting default=white(0xFFFFFFFF).
     */
    int iconColor();

    /**
     * iconSize — rendered icon size in pixels (square).
     * 1:1 original: iconSize FloatSetting range(8, 32) default=16.
     */
    float iconSize();

    // ═══════════════════════════════════════════════════════════════════════
    // Sound
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * soundType — which bounce sound to play.
     * 1:1 original: soundType SelectSetting
     * ["Default","8Bit","Glass","DrumBass","AimBooster","Plastic","Blip","Pop"]
     * default="Default".
     */
    @NotNull String soundType();

    /**
     * soundVolume — bounce sound volume multiplier.
     * 1:1 original: soundVolume FloatSetting range(0.0, 2.0) default=1.0.
     */
    float soundVolume();

    // ═══════════════════════════════════════════════════════════════════════
    // Particles
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * enableParticles — master toggle for bounce particles.
     * 1:1 original: enableParticles BooleanSetting default=true.
     */
    boolean enableParticles();

    /**
     * Active particle types (multi-select, up to 18 types).
     * 1:1 original: particleMode MultiSelectSetting default={BLOOM,STARS}.
     */
    @NotNull Set<TargetHudParticleType> particleMode();

    /**
     * particleCount — number of particles spawned per bounce.
     * 1:1 original: particleCount FloatSetting range(1, 20) default=7.
     */
    int particleCount();

    /**
     * particleSize — display size in pixels.
     * 1:1 original: particleSize FloatSetting range(4, 10) default=6.
     */
    float particleSize();

    /**
     * particleSpeed — initial speed multiplier for particle motion.
     * 1:1 original: particleSpeed FloatSetting range(1, 10) default=3.0.
     */
    float particleSpeed();

    /**
     * particleMaxRadius — max scatter radius from spawn point in pixels.
     * 1:1 original: particleMaxRadius FloatSetting range(20, 100) default=50.
     */
    float particleMaxRadius();

    /**
     * particleLifetime — particle lifetime in seconds.
     * 1:1 original: particleLifetime FloatSetting range(0.5, 5.0) default=2.0.
     */
    float particleLifetime();

    // ═══════════════════════════════════════════════════════════════════════
    // Particle Colors (visible: enableParticles)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * particleColorMode — "Sync" uses accent color; "Custom" uses particleColors.
     * 1:1 original: particleColorMode SelectSetting ["Sync","Custom"] default="Sync".
     */
    @NotNull String particleColorMode();

    /**
     * particleColorCount — how many custom colors to cycle through.
     * 1:1 original: particleColorCount SelectSetting ["Solo","Duo","Triple","Quartet"].
     * Visible: particleColorMode == "Custom".
     */
    @NotNull String particleColorCount();

    /**
     * particleColors — up to 4 custom ARGB particle colors.
     * 1:1 original: particleColors MultiColorSetting (Color1-4).
     * Visible: particleColorMode == "Custom".
     */
    @NotNull List<Integer> particleColors();

    /**
     * particleColorAnimation — "Wave" cycles colors over time; "Vertex" cycles by index.
     * 1:1 original: particleColorAnimation SelectSetting ["Wave","Vertex"] default="Wave".
     * Visible: particleColorMode == "Custom".
     */
    @NotNull String particleColorAnimation();

    // ═══════════════════════════════════════════════════════════════════════
    // Network (visible: enableParticles && NETWORK2D selected)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * linkDistance — max distance between two particles for a network line.
     * 1:1 original: linkDistance FloatSetting range(10, 150) default=50.
     */
    float linkDistance();

    /**
     * maxLinks — max connections per particle node.
     * 1:1 original: maxLinks FloatSetting range(1, 10) default=3.
     */
    int maxLinks();

    // ═══════════════════════════════════════════════════════════════════════
    // Helper
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Resolves the effective particle color array based on current colorMode/colorCount.
     *
     * <p>1:1 with original {@code getCustomColors()} → getParticleColors():</p>
     * <ul>
     *   <li>Sync → single-element array with current accent color.</li>
     *   <li>Custom + Solo → [color1]</li>
     *   <li>Custom + Duo → [color1, color2]</li>
     *   <li>Custom + Triple → [color1, color2, color3]</li>
     *   <li>Custom + Quartet → [color1, color2, color3, color4]</li>
     * </ul>
     *
     * @param accentColor current client accent ARGB color
     * @return array of resolved ARGB particle colors (length 1..4)
     */
    default int[] resolvedParticleColors(int accentColor) {
        if ("Sync".equals(particleColorMode())) {
            return new int[]{ accentColor };
        }
        List<Integer> colors = particleColors();
        int count = switch (particleColorCount()) {
            case "Duo"     -> 2;
            case "Triple"  -> 3;
            case "Quartet" -> 4;
            default        -> 1; // Solo
        };
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = i < colors.size() ? colors.get(i) : 0xFFFFFFFF;
        }
        return result;
    }

    /**
     * Resolves the effective icon/trail ARGB color based on colorMode.
     *
     * @param colorMode  "Sync" or "Custom"
     * @param customColor the stored custom ARGB value
     * @param accentColor current client accent ARGB color
     * @return resolved ARGB color
     */
    static int resolveColor(@NotNull String colorMode, int customColor, int accentColor) {
        return "Custom".equals(colorMode) ? customColor : accentColor;
    }
}
