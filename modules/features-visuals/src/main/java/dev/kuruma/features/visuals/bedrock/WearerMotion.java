package dev.kuruma.features.visuals.bedrock;

import java.util.Locale;

/**
 * What the wearer is doing, which picks the animation a cosmetic plays. Animation files name their
 * animations freely ({@code idle}, {@code animation.pet.walk}, {@code elytra.sneak}...); {@link #stateOf}
 * reduces a name to the state it is played in.
 */
public enum WearerMotion {
    IDLE("idle", null),
    MOVING("moving", null),
    ELYTRA("elytra", null),
    AFK("afk", null),
    SNEAK("sneak", null),
    SWIMMING("swimming", "water"),
    FLYING("flying", null);

    private final String key;
    private final String fallback;

    WearerMotion(String key, String fallback) {
        this.key = key;
        this.fallback = fallback;
    }

    /** The state key of animations played in this motion. */
    public String key() {
        return key;
    }

    /** The state tried when no animation has {@link #key()}, or {@code null}. */
    public String fallback() {
        return fallback;
    }

    /**
     * The state an animation is played in, by the first rule its lower-cased name matches: deep
     * water, water surface, swimming, flying, gliding ({@code .fly}, {@code fly}, {@code elytra}),
     * sneaking, water, standing still (afk), walking ({@code walk}, {@code moving}, {@code run}),
     * menu preview ({@code gui}, {@code preview}), idle ({@code idle}, {@code main}); any other name
     * is its own state, after its last dot.
     */
    public static String stateOf(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        if (lower.contains("water_deep")) {
            return "water_deep";
        }
        if (lower.contains("water_surface")) {
            return "water_surface";
        }
        if (lower.contains("swimming")) {
            return "swimming";
        }
        if (lower.contains("flying")) {
            return "flying";
        }
        if (lower.endsWith(".fly") || lower.equals("fly") || lower.contains("elytra")) {
            return "elytra";
        }
        if (lower.contains("sneak")) {
            return "sneak";
        }
        if (lower.contains("water")) {
            return "water";
        }
        if (lower.contains("afk")) {
            return "afk";
        }
        if (lower.contains("walk") || lower.contains("moving") || lower.contains("run")) {
            return "moving";
        }
        if (lower.contains("gui") || lower.contains("preview")) {
            return "gui";
        }
        if (lower.contains("idle") || lower.contains("main")) {
            return "idle";
        }
        return lower.substring(lower.lastIndexOf('.') + 1);
    }
}
