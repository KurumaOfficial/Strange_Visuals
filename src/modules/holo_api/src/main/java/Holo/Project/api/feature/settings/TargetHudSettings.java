/**
 * TargetHud settings contract — S018 per-feature service.
 *
 * <h2>1:1 маппинг оригинала (modules/hud/TargetHud.java):</h2>
 * <pre>
 * appearanceGroup:
 *   style          SelectSetting  ["Default","Round"]                 default="Default"
 *   displayMode    SelectSetting  ["2D","3D"]                         default="2D"
 * liveTime         ValueSetting   1.0  range(0, 5)
 * displayGroup:
 *   scale          ValueSetting   1.0  range(0.5, 2.0)
 *   backAlpha      ValueSetting   0.5  range(0.0, 1.0)
 *   animationType  SelectSetting  ["Decelerate","Linear","EaseInOut"] default="Decelerate"
 *   animationMode  SelectSetting  ["Scale","Fade","Both"]             default="Both"
 *   animationSpeed ValueSetting   200  range(50, 500)
 * positionGroup (visible: 3D):
 *   anchor         SelectSetting  ["HEAD","BODY","FEET"]              default="HEAD"
 *   xOffset        ValueSetting   0.0  range(-100, 100)
 * particles        BooleanSetting true
 * particlesGroup (visible: particles):
 *   particleSpawnLoc   SelectSetting  ["Face","HP Bar"]               default="Face"
 *   particleMode       MultiSelectSetting (18 TargetHudParticleType)  default={}
 *   particleCount      ValueSetting  7  range(1, 20)
 *   particleSize       ValueSetting  6  range(4, 10)
 *   particleSpeed      ValueSetting  3  range(1, 10)
 *   particleLifetime   ValueSetting  2  range(0.5, 5)
 * particleColorGroup (visible: particles):
 *   particleColorMode      SelectSetting ["Sync","Custom"]            default="Sync"
 *   particleColorCount     SelectSetting ["Solo","Duo","Triple","Quartet"] default="Solo" visible: Custom
 *   particleColors         MultiColorSetting (4 colors)               visible: Custom
 *   particleColorAnimation SelectSetting ["Wave","Vertex"]            default="Wave"  visible: Custom
 * networkGroup (visible: particles && Network2D selected):
 *   linkDistance       ValueSetting  50  range(10, 150)
 *   maxLinks           ValueSetting  3   range(1, 10)
 * </pre>
 *
 * <h2>Renderer data (draggables/TargetHud.java):</h2>
 * <pre>
 * cachedTarget()         — текущая отображаемая цель (может быть lastTarget с живым liveTime)
 * cachedAnimatedHealth() — сглаженное значение HP, mapped to [0..maxBarWidth]
 * cachedScaleAnimValue() — текущий output scaleAnimation [0..1]
 * cachedAlpha()          — текущий alpha для fade-анимации [0..1]
 * cachedParticles()      — снимок активных частиц для batch-рендеринга
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;

public interface TargetHudSettings {

    // ═══════════════════════════════════════════════════════════════════════
    // Appearance
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * style — "Default" | "Round". 1:1 original: style SelectSetting default="Default".
     */
    @NotNull String style();

    /**
     * displayMode — "2D" | "3D". 1:1 original: displayMode SelectSetting default="2D".
     */
    @NotNull String displayMode();

    /**
     * liveTime — seconds to keep showing last target after losing sight.
     * 1:1 original: liveTime ValueSetting range(0,5) default=1.0.
     */
    float liveTime();

    // ═══════════════════════════════════════════════════════════════════════
    // Display
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * scale — overall HUD scale multiplier.
     * 1:1 original: scale ValueSetting range(0.5, 2.0) default=1.0.
     */
    float scale();

    /**
     * backAlpha — background panel opacity.
     * 1:1 original: backAlpha ValueSetting range(0.0, 1.0) default=0.5.
     */
    float backAlpha();

    /**
     * animationType — easing function for the show/hide animation.
     * 1:1 original: animationType SelectSetting ["Decelerate","Linear","EaseInOut"].
     */
    @NotNull String animationType();

    /**
     * animationMode — which channels the animation affects.
     * 1:1 original: animationMode SelectSetting ["Scale","Fade","Both"].
     */
    @NotNull String animationMode();

    /**
     * animationSpeedMs — duration of show/hide animation in milliseconds.
     * 1:1 original: animationSpeed ValueSetting range(50, 500) default=200.
     */
    int animationSpeedMs();

    // ═══════════════════════════════════════════════════════════════════════
    // Position (3D mode only)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * anchor — where on the entity the HUD is anchored in 3D mode.
     * 1:1 original: anchor SelectSetting ["HEAD","BODY","FEET"] default="HEAD".
     */
    @NotNull String anchor();

    /**
     * xOffset — horizontal offset in 3D mode.
     * 1:1 original: xOffset ValueSetting range(-100, 100) default=0.0.
     */
    float xOffset();

    // ═══════════════════════════════════════════════════════════════════════
    // Particles
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * particles — master toggle for the particle system.
     * 1:1 original: particles BooleanSetting default=true.
     */
    boolean particles();

    /**
     * particleSpawnLoc — where particles originate.
     * 1:1 original: particleSpawnLoc SelectSetting ["Face","HP Bar"] default="Face".
     */
    @NotNull String particleSpawnLoc();

    /**
     * Active particle types (multi-select, up to 18 types).
     * 1:1 original: particleMode MultiSelectSetting (18 values).
     */
    @NotNull Set<TargetHudParticleType> particleMode();

    /**
     * particleCount — max particles spawned per hurt event.
     * 1:1 original: particleCount ValueSetting range(1, 20) default=7.
     */
    int particleCount();

    /**
     * particleSize — display size of each particle in pixels.
     * 1:1 original: particleSize ValueSetting range(4, 10) default=6.
     */
    float particleSize();

    /**
     * particleSpeed — initial speed multiplier for particle motion.
     * 1:1 original: particleSpeed ValueSetting range(1, 10) default=3.0.
     */
    float particleSpeed();

    /**
     * particleLifetime — particle lifetime in seconds.
     * 1:1 original: particleLifetime ValueSetting range(0.5, 5) default=2.0.
     */
    float particleLifetime();

    // ═══════════════════════════════════════════════════════════════════════
    // Particle Colors
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * particleColorMode — "Sync" uses the accent color; "Custom" uses user-defined colors.
     * 1:1 original: particleColorMode SelectSetting ["Sync","Custom"] default="Sync".
     */
    @NotNull String particleColorMode();

    /**
     * particleColorCount — number of custom colors to cycle through.
     * 1:1 original: particleColorCount SelectSetting ["Solo","Duo","Triple","Quartet"].
     * Visible: particleColorMode == "Custom".
     */
    @NotNull String particleColorCount();

    /**
     * Custom particle colors (up to 4 ARGB values).
     * 1:1 original: particleColors MultiColorSetting (Color1-4).
     * Default: [-1499549, -13273872, -6596170, -409301].
     */
    @NotNull List<Integer> particleColors();

    /**
     * particleColorAnimation — color cycling pattern.
     * 1:1 original: particleColorAnimation SelectSetting ["Wave","Vertex"] default="Wave".
     */
    @NotNull String particleColorAnimation();

    // ═══════════════════════════════════════════════════════════════════════
    // Network (visible: particles && NETWORK2D selected)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * linkDistance — maximum distance between two particles for a network link.
     * 1:1 original: linkDistance ValueSetting range(10, 150) default=50.
     */
    float linkDistance();

    /**
     * maxLinks — maximum connections per particle.
     * 1:1 original: maxLinks ValueSetting range(1, 10) default=3.
     */
    int maxLinks();

    // ═══════════════════════════════════════════════════════════════════════
    // Renderer data — updated by TargetHudFeature.onTick()
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Current display target.
     *
     * <p>1:1 with original {@code displayTarget}:
     * the actual crosshair target OR the last known target while liveTime is running.
     * Null when no target and liveTime expired.</p>
     */
    @Nullable LivingEntity cachedTarget();

    /**
     * Animated (lerped) health bar width in pixels.
     *
     * <p>1:1 with original {@code animatedHealth}: DecelerateAnimation 150ms lerp
     * of actual HP mapped to the bar pixel range [2..maxBarWidth].
     * Default style maxBarWidth=61; Round style maxBarWidth=68.</p>
     */
    float cachedAnimatedHealth();

    /**
     * Current output value of the show/hide scale animation [0.0..1.0].
     * Used by renderer for Scale animation mode.
     */
    float cachedScaleAnimValue();

    /**
     * Current alpha for the fade animation [0.0..1.0].
     * Used by renderer for Fade animation mode.
     */
    float cachedAlpha();

    /**
     * Snapshot of active particles for this render frame.
     *
     * <p>Updated each tick; renderer reads this immutable snapshot.
     * Empty when particles are disabled or no active particles exist.</p>
     */
    @NotNull List<TargetHudParticleState> cachedParticles();
}
