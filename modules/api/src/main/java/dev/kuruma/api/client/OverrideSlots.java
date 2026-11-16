package dev.kuruma.api.client;

/** Every vanilla value a feature can take over. */
public final class OverrideSlots {

    /** Atmospheric fog: distance and colour. */
    public static final OverrideSlot<FogValue> FOG = new OverrideSlot<>("fog", FogValue.class);
    /** Time of day in ticks, pinned regardless of the server. */
    public static final OverrideSlot<Long> DAY_TIME = new OverrideSlot<>("day_time", Long.class);
    /** Aspect ratio of the world projection. */
    public static final OverrideSlot<Float> ASPECT_RATIO = new OverrideSlot<>("aspect_ratio", Float.class);
    /** Colour of block and sky light, RGB. */
    public static final OverrideSlot<Integer> LIGHT_COLOR = new OverrideSlot<>("light_color", Integer.class);
    /** Lowest gamma the light texture uses. */
    public static final OverrideSlot<Float> MIN_GAMMA = new OverrideSlot<>("min_gamma", Float.class);
    /** The fire overlay of a burning player. */
    public static final OverrideSlot<FireValue> FIRE_OVERLAY = new OverrideSlot<>("fire_overlay", FireValue.class);

    /** Scale of the item that pops up over the screen when a totem is used. */
    public static final OverrideSlot<Float> TOTEM_SIZE = new OverrideSlot<>("totem_size", Float.class);
    /** Volume multiplier of the totem's sound. */
    public static final OverrideSlot<Float> TOTEM_VOLUME = new OverrideSlot<>("totem_volume", Float.class);

    /** Volume multipliers of the player's attack sounds. */
    public static final OverrideSlot<AttackVolumes> ATTACK_VOLUMES = new OverrideSlot<>("attack_volumes", AttackVolumes.class);

    /** {@code true} when a feature draws the outline of the looked-at block instead of vanilla. */
    public static final OverrideSlot<Boolean> BLOCK_OUTLINE_HIDDEN =
        new OverrideSlot<>("block_outline_hidden", Boolean.class);

    /** {@code true} when a feature draws the hitbox view (F3+B) instead of vanilla. */
    public static final OverrideSlot<Boolean> HITBOXES_REPLACED = new OverrideSlot<>("hitboxes_replaced", Boolean.class);

    /** Names shown as something else in every text: the player's and, optionally, others. */
    /** How the first-person hands are held and swung (HandTweaks). */
    public static final OverrideSlot<HandTransform> HAND_TRANSFORM = new OverrideSlot<>("hand_transform", HandTransform.class);

    /** How end crystals are drawn (EndCrystal). */
    public static final OverrideSlot<CrystalLook> CRYSTAL_LOOK = new OverrideSlot<>("crystal_look", CrystalLook.class);

    /** Background drawn behind friends in the player list (TabList); ARGB. */
    public static final OverrideSlot<Integer> TAB_FRIEND_BACKGROUND = new OverrideSlot<>("tab_friend_background", Integer.class);

    public static final OverrideSlot<NameProtectValue> NAME_PROTECT =
        new OverrideSlot<>("name_protect", NameProtectValue.class);

    private OverrideSlots() {
    }

    /**
     * Fog as the fog hook applies it.
     *
     * @param distance where the fog becomes opaque, in blocks
     * @param color ARGB
     */
    public record FogValue(float distance, int color) {
    }

    /**
     * The fire overlay as the overlay hook draws it.
     *
     * @param hidden whether the overlay is not drawn at all
     * @param offsetY vertical shift of the flames, in screen units of the overlay (negative lowers them)
     * @param alpha opacity of the flames
     */
    public record FireValue(boolean hidden, float offsetY, float alpha) {
    }

    /**
     * Names to hide and what to show instead.
     *
     * @param names the names, matched as whole words, case ignored
     * @param replacement the text shown in their place
     */
    public record NameProtectValue(java.util.List<String> names, String replacement) {

        public NameProtectValue {
            names = java.util.List.copyOf(names);
            java.util.Objects.requireNonNull(replacement, "replacement");
        }
    }

    /** Volume multipliers of the sweep, critical and knockback attack sounds. */
    public record AttackVolumes(float sweep, float critical, float knockback) {
    }
}
