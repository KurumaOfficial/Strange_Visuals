package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.localization.Translatable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/**
 * Consumable item types in Soup order.
 *
 * <p>Enum names are the persisted multi-select identifiers; the GUI label comes from the
 * translation key. Vanilla items are resolved lazily through {@link #item()} so the enum never
 * touches the item registry during early class loading.</p>
 */
enum ConsumableItem implements Translatable {
    SNOWBALL("snowball"),
    EGG("egg"),
    WIND_CHARGE("wind_charge"),
    GOLDEN_APPLE("golden_apple"),
    ENCHANTED_GOLDEN_APPLE("enchanted_golden_apple"),
    ARROW("arrow"),
    SPECTRAL_ARROW("spectral_arrow"),
    TIPPED_ARROW("tipped_arrow"),
    TOTEM("totem"),
    CHORUS_FRUIT("chorus_fruit"),
    ENDER_PEARL("ender_pearl"),
    FIREWORK_ROCKET("firework_rocket"),
    EXPERIENCE_BOTTLE("experience_bottle");

    private final String translationKey;

    ConsumableItem(String id) {
        this.translationKey = "setting.consumable.item." + id + ".name";
    }

    Item item() {
        return switch (this) {
            case SNOWBALL -> Items.SNOWBALL;
            case EGG -> Items.EGG;
            case WIND_CHARGE -> Items.WIND_CHARGE;
            case GOLDEN_APPLE -> Items.GOLDEN_APPLE;
            case ENCHANTED_GOLDEN_APPLE -> Items.ENCHANTED_GOLDEN_APPLE;
            case ARROW -> Items.ARROW;
            case SPECTRAL_ARROW -> Items.SPECTRAL_ARROW;
            case TIPPED_ARROW -> Items.TIPPED_ARROW;
            case TOTEM -> Items.TOTEM_OF_UNDYING;
            case CHORUS_FRUIT -> Items.CHORUS_FRUIT;
            case ENDER_PEARL -> Items.ENDER_PEARL;
            case FIREWORK_ROCKET -> Items.FIREWORK_ROCKET;
            case EXPERIENCE_BOTTLE -> Items.EXPERIENCE_BOTTLE;
        };
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
