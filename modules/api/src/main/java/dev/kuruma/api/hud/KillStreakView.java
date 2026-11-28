package dev.kuruma.api.hud;

/**
 * The kill streak card (ADR-0187): from the second kill in a row a card at the top centre names
 * the tier - double, triple, mega, monster kill and rampage - and counts the kills; each tier adds
 * effects. Times are {@link System#currentTimeMillis()} values the feature records on the tick.
 */
public interface KillStreakView extends HudView {

    /** The highest tier; kills past it stay at it. */
    int TOP_TIER = 4;
    /** How long the card shows after a kill. */
    long DISPLAY_MILLIS = 3_000;
    /** How long it fades out after that. */
    long FADE_MILLIS = 350;

    /** Kills in the streak; the card shows from 2. */
    int kills();

    /** The tier of the streak, 0 (two kills) to {@link #TOP_TIER}. */
    int tier();

    /** The tier before the last change, for the dots' transition; the same as {@link #tier()} on a repeat. */
    int previousTier();

    /** When the last kill counted. */
    long lastKill();

    /** When the card last appeared: a new tier, or the streak going on after the card had gone. */
    long appeared();

    /** The tier's title, localised. */
    CharSequence title();

    /** The small line above the title, localised. */
    CharSequence overline();

    /** Whether the bar under the card shows the time left on screen. */
    boolean timerBar();

    /** Whether the card takes the theme's accent rather than its own green. */
    boolean themeAccent();

    @Override
    default boolean hasContent() {
        return kills() >= 2 && System.currentTimeMillis() - lastKill() <= DISPLAY_MILLIS + FADE_MILLIS;
    }
}
