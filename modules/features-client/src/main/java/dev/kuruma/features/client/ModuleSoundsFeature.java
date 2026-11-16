package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.ToggleSound;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;

/**
 * Strange Visuals' Module Sounds: which sound plays when a feature is turned on or off, and how
 * loud - Strange's "Function" or "Classic" sounds, played as Strange plays them (straight to the
 * system's audio), or the client's own; or none. Off, the client's own play at full volume.
 */
public final class ModuleSoundsFeature extends Feature {

    /** The sound set. */
    public enum Profile { FUNCTION, CLASSIC, CLIENT }

    private final BooleanSetting toggles = settings().bool("toggles", true);
    private final EnumSetting<Profile> profile = settings().when(toggles::get).enumValue("profile", Profile.class, Profile.FUNCTION);
    private final FloatSetting volume = settings().when(toggles::get).floating("volume", 0.65f, 0.0f, 1.0f);
    private Overrides overrides;

    public ModuleSoundsFeature() {
        super("modulesounds", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        apply();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.TOGGLE_SOUND);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        ToggleSound sound;
        if (!toggles.get()) {
            sound = new ToggleSound(null, null, false, 0);
        } else {
            sound = switch (profile.value()) {
                case CLASSIC -> new ToggleSound("on", "off", true, volume.get());
                case CLIENT -> new ToggleSound("module_enable", "module_disable", false, volume.get());
                case FUNCTION -> new ToggleSound("function_on", "function_off", true, volume.get());
            };
        }
        overrides.set(OverrideSlots.TOGGLE_SOUND, sound);
    }
}
