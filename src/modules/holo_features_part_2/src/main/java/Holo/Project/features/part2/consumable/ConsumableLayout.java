/**
 * Layout modes for the Consumable HUD element.
 *
 * <p>Mirrors the original {@code Consumable.getLayout()} SelectSetting values 1:1.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2.consumable;

public enum ConsumableLayout {

    LINE("Line"),
    COLUMN("Column"),
    TABLE("Table");

    private final String displayName;

    ConsumableLayout(String displayName) {
        this.displayName = displayName;
    }

    /** Returns the display name matching the original Select option 1:1. */
    @Override
    public String toString() {
        return displayName;
    }
}
