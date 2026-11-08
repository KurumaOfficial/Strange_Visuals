package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Consumable feature.
 *
 * <p>Mirrors Soup's {@code Consumable}: golden apples, enchanted golden apples, totems and ender
 * pearls selected by default, {@code Line} layout, counts on, scale {@code 1.0} in
 * {@code [0.5, 2.0]} and background enabled.</p>
 */
final class ConsumableSettings {
    static final List<ConsumableItem> ITEMS = List.of(ConsumableItem.values());
    static final List<ConsumableItem> DEFAULT_ITEMS = List.of(
        ConsumableItem.GOLDEN_APPLE,
        ConsumableItem.ENCHANTED_GOLDEN_APPLE,
        ConsumableItem.TOTEM,
        ConsumableItem.ENDER_PEARL
    );

    private final Setting<MultiSelect<ConsumableItem>> itemTypes;
    private final Setting<ConsumableLayout> layout;
    private final Setting<Boolean> showCount;
    private final Setting<Float> scale;
    private final Setting<Boolean> showBackground;
    private final List<Setting<?>> all;

    ConsumableSettings() {
        this.itemTypes = Settings.multiSelect(
            "itemtypes",
            ConsumableItem.class,
            ITEMS,
            DEFAULT_ITEMS
        );
        this.layout = Settings.enumValue("layout", ConsumableLayout.class, ConsumableLayout.LINE);
        this.showCount = Settings.bool("showcount", true);
        this.scale = Settings.floating("scale", 1.0f, 0.5f, 2.0f);
        this.showBackground = Settings.bool("showbackground", true);
        this.all = List.of(itemTypes, layout, showCount, scale, showBackground);
    }

    List<Setting<?>> all() {
        return all;
    }

    MultiSelect<ConsumableItem> itemTypes() {
        return itemTypes.value();
    }

    ConsumableLayout layout() {
        return layout.value();
    }

    boolean showCount() {
        return showCount.value();
    }

    float scale() {
        return scale.value();
    }

    boolean showBackground() {
        return showBackground.value();
    }
}
