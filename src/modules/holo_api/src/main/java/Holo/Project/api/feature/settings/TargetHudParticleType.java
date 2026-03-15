/**
 * Particle type enum for TargetHud — 18 types.
 *
 * <h2>1:1 маппинг оригинала (TargetHudParticle.ParticleType):</h2>
 * <pre>
 * STARS, HEARTS, BLOOM, GLYPH, THINGS, BLINK, CORON, DOLLAR,
 * FLAME, GEOMETRIC, SNOWFLAKE, LOGO, VIRUS, HOLO_OLD, SWORD,
 * CUBE, PYRAMID, NETWORK2D
 * </pre>
 *
 * <p>Порядок ordinal важен — он определяет порядок в GUI MultiSelect.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public enum TargetHudParticleType {

    STARS,
    HEARTS,
    BLOOM,
    GLYPH,
    THINGS,
    BLINK,
    CORON,
    DOLLAR,
    FLAME,
    GEOMETRIC,
    SNOWFLAKE,
    LOGO,
    VIRUS,
    HOLO_OLD,
    SWORD,
    CUBE,
    PYRAMID,
    NETWORK2D;

    /**
     * Human-readable display name for the GUI.
     * 1:1 with original MultiSelectSetting option names.
     */
    @Override
    public String toString() {
        return switch (this) {
            case STARS     -> "Stars";
            case HEARTS    -> "Hearts";
            case BLOOM     -> "Bloom";
            case GLYPH     -> "Glyph";
            case THINGS    -> "Things";
            case BLINK     -> "Blink";
            case CORON     -> "Coron";
            case DOLLAR    -> "Dollar";
            case FLAME     -> "Flame";
            case GEOMETRIC -> "Geometric";
            case SNOWFLAKE -> "Snowflake";
            case LOGO      -> "Logo";
            case VIRUS     -> "Virus";
            case HOLO_OLD  -> "Holo Old";
            case SWORD     -> "Sword";
            case CUBE      -> "Cube";
            case PYRAMID   -> "Pyramid";
            case NETWORK2D -> "Network2D";
        };
    }
}
