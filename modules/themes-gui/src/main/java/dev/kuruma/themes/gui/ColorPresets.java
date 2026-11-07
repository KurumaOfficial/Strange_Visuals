package dev.kuruma.themes.gui;

/**
 * Default color-picker swatches.
 *
 * <p>The values are the default Soup color set and are part of the visual contract; they are not
 * user configuration. The array is shared and must never be mutated.</p>
 */
final class ColorPresets {
    /** Default Soup swatches, ordered left-to-right and top-to-bottom. */
    static final int[] DEFAULT = {
        0xFF95A5A6, 0xFFE91E63, 0xFFE74C3C, 0xFFE67E22, 0xFFF1C40F, 0xFF2ECC71,
        0xFF1ABC9C, 0xFF3574F0, 0xFF3498DB, 0xFF9B59B6, 0xFFA582ED,
        0xFF778889, 0xFFBA1850, 0xFFBA3D30, 0xFFBA651B, 0xFFC19D0C, 0xFF25A35A,
        0xFF15967D, 0xFF2B5EC0, 0xFF2A7AB0, 0xFF7D4791, 0xFF8568BE,
        0xFF5A6566, 0xFF8C123C, 0xFF8C2E24, 0xFF8C4C14, 0xFF91760A, 0xFF1C7A44,
        0xFF10715E, 0xFF204790, 0xFF1F5C85, 0xFF5E366D, 0xFF64508F
    };

    private ColorPresets() {
    }
}
