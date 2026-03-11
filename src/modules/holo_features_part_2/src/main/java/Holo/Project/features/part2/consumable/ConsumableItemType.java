/**
 * Enumeration of all trackable consumable item types.
 *
 * <p>Order matches the original {@code ITEM_MAP} (LinkedHashMap insertion order):
 * Snowball → Egg → Wind Charge → Golden Apple → Enchanted Golden Apple →
 * Arrow → Spectral Arrow → Tipped Arrow → Totem → Chorus Fruit →
 * Ender Pearl → Firework Rocket → Experience Bottle.</p>
 *
 * <p>Used as the type parameter for {@code MultiSelectSettingImpl<ConsumableItemType>}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2.consumable;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public enum ConsumableItemType {

    SNOWBALL                ("Snowball",                Items.SNOWBALL),
    EGG                     ("Egg",                     Items.EGG),
    WIND_CHARGE             ("Wind Charge",              Items.WIND_CHARGE),
    GOLDEN_APPLE            ("Golden Apple",             Items.GOLDEN_APPLE),
    ENCHANTED_GOLDEN_APPLE  ("Enchanted Golden Apple",   Items.ENCHANTED_GOLDEN_APPLE),
    ARROW                   ("Arrow",                    Items.ARROW),
    SPECTRAL_ARROW          ("Spectral Arrow",           Items.SPECTRAL_ARROW),
    TIPPED_ARROW            ("Tipped Arrow",             Items.TIPPED_ARROW),
    TOTEM                   ("Totem",                    Items.TOTEM_OF_UNDYING),
    CHORUS_FRUIT            ("Chorus Fruit",             Items.CHORUS_FRUIT),
    ENDER_PEARL             ("Ender Pearl",              Items.ENDER_PEARL),
    FIREWORK_ROCKET         ("Firework Rocket",          Items.FIREWORK_ROCKET),
    EXPERIENCE_BOTTLE       ("Experience Bottle",        Items.EXPERIENCE_BOTTLE);

    // ──────────────────────────────────────────────────────────────────────

    private final String displayName;
    private final Item   item;

    ConsumableItemType(String displayName, Item item) {
        this.displayName = displayName;
        this.item        = item;
    }

    /** Minecraft item for inventory counting. */
    public Item getItem() { return item; }

    /**
     * Display name matching original ITEM_MAP key 1:1.
     * Used by {@code MultiSelectSettingImpl} for GUI display and serialisation.
     */
    @Override
    public String toString() { return displayName; }
}
