package dev.kuruma.api.hud;

import dev.kuruma.api.anim.ParticleKind;
import java.util.List;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * The player under the crosshair, or the one last looked at for a moment after: name, face,
 * health, equipment and the item being used. While the chat is open it is the player themself, so
 * the element can be placed. Particles burst from it when the target is hurt.
 */
public interface TargetHudView extends HudView, Style6Blurred {

    enum Style { DEFAULT, ROUND }

    /** How the panel's appearance runs over its time; one curve for every style. */
    enum Easing {
        DECELERATE, LINEAR, EASE_IN_OUT;

        /** The curve at progress {@code t}, 0..1: quadratic slow end, straight, quadratic in and out. */
        public float apply(float t) {
            return switch (this) {
                case LINEAR -> t;
                case EASE_IN_OUT -> t < 0.5f ? 2 * t * t : 1 - (-2 * t + 2) * (-2 * t + 2) / 2;
                case DECELERATE -> 1 - (1 - t) * (1 - t);
            };
        }
    }

    /** 2D: where the player put the panel; 3D: over the target in the world. */
    enum DisplayMode { TWO_D, THREE_D }

    enum Anchor { HEAD, BODY, FEET }

    /** What the show and hide animation changes. */
    enum Motion { SCALE, FADE, BOTH }

    enum SpawnAt { FACE, HP_BAR }

    enum ParticleColors { SYNC, CUSTOM }

    enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    /** How custom colours are dealt out: by time, or one each in turn. */
    enum ColorCycle { WAVE, VERTEX }

    Style style();

    /** Whether the strip with the target's hand items and armour is drawn. */
    default boolean showEquipment() {
        return true;
    }

    /** Whether the circle with the item the target is eating, drinking or drawing is drawn. */
    default boolean showUseProgress() {
        return true;
    }

    float scale();

    /** Opacity of the panel tint, 0..1. */
    float backAlpha();

    Easing easing();

    Motion motion();

    int animationMillis();

    /** Whether a target is shown; the renderer animates the change. */
    boolean showing();

    /** Whether the panel stands over the target in the world (3D) rather than where the player put it. */
    default boolean worldAnchored() {
        return false;
    }

    /**
     * In 3D, where the panel's centre goes this frame, in GUI units: over the middle of the
     * target's box on screen, at its anchor, moved by the X offset; NaN when the target is not on
     * screen. {@code height} is the panel's drawn height, to keep a head or feet anchor clear of it.
     */
    default float worldCenterX() {
        return Float.NaN;
    }

    /** See {@link #worldCenterX()}. */
    default float worldCenterY(float height) {
        return Float.NaN;
    }

    String name();

    /** The target's skin, for its face. */
    Identifier skin();

    /** Health with absorption, at most the maximum. */
    float health();

    float maxHealth();

    /** Ticks left of the red hurt flash, 10 down to 0. */
    int hurtTime();

    /** Hand items, then armour from the feet up; empty slots left out. */
    List<ItemStack> equipment();

    /** The target's armour piece in slot {@code slot}, 0 head to 3 feet; empty when it wears none. */
    ItemStack armor(int slot);

    /** The target's item in hand {@code hand}, 0 main and 1 off; empty when it holds none. */
    ItemStack hand(int hand);

    /** The target's health without absorption, unclamped. */
    float baseHealth();

    /** The target's absorption hearts, as health. */
    float absorption();

    boolean usingItem();

    /** The item last used, kept while the indicator fades. */
    ItemStack usedItem();

    /** How far the use has gone, 0..1. */
    float useProgress();

    /** Counts the hits taken by targets; particles burst when it changes. */
    int hits();

    boolean particles();

    SpawnAt spawnAt();

    List<ParticleKind> particleKinds();

    int particleCount();

    float particleSize();

    float particleSpeed();

    float particleMaxRadius();

    float particleLifetime();

    ParticleColors particleColors();

    /** The custom colours in use, one to four; empty when synced to the theme. */
    int[] customColors();

    ColorCycle colorCycle();

    float linkDistance();

    int maxLinks();
}
