package dev.kuruma.features.client.fakeplayer;

import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the FakePlayer feature.
 *
 * <p>Mirrors Soup's {@code FakePlayer} module: auto totem off, regeneration on, invisibility off
 * and no armor pieces selected.</p>
 */
final class FakePlayerSettings {
    private final Setting<Boolean> autoTotem;
    private final Setting<Boolean> regeneration;
    private final Setting<Boolean> invisibility;
    private final Setting<MultiSelect<FakeArmorPiece>> armor;
    private final List<Setting<?>> all;

    FakePlayerSettings() {
        this.autoTotem = Settings.bool("autototem", false);
        this.regeneration = Settings.bool("regen", true);
        this.invisibility = Settings.bool("invisibility", false);
        this.armor = Settings.multiSelect(
            "armor",
            FakeArmorPiece.class,
            List.of(FakeArmorPiece.values()),
            List.of()
        );
        this.all = List.of(autoTotem, regeneration, invisibility, armor);
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean autoTotem() {
        return autoTotem.value();
    }

    boolean regeneration() {
        return regeneration.value();
    }

    boolean invisibility() {
        return invisibility.value();
    }

    boolean armorPiece(FakeArmorPiece piece) {
        return armor.value().contains(piece);
    }
}
