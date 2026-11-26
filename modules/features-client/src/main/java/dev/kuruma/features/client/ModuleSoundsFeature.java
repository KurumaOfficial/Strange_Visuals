package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.InterfaceSounds;
import dev.kuruma.api.client.OverrideSlots.ToggleSound;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.List;
import java.util.Set;

/** Module and interface cues, plus volumes for selected vanilla world sounds. */
public final class ModuleSoundsFeature extends Feature {

    public enum Variant { STANDARD, STYLE4 }

    /** The sound set. */
    public enum Profile { FUNCTION, CLASSIC, CLIENT }

    private static final List<InterfaceEvent> CUES = List.of(InterfaceEvent.values());

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final BooleanSetting toggles = settings().when(() -> !style4()).bool("toggles", true);
    private final EnumSetting<Profile> profile = settings().when(() -> !style4() && toggles.get())
        .enumValue("profile", Profile.class, Profile.FUNCTION);
    private final FloatSetting volume = settings().when(() -> !style4() && toggles.get())
        .floating("volume", 0.65f, 0.0f, 1.0f);
    private final BooleanSetting interfaceEnabled = settings().when(this::style4).bool("interfaceenabled", true);
    private final FloatSetting interfaceVolume = settings().when(this::interfaceEnabled)
        .floating("interfacevolume", 20, 0, 100, 0);
    private final MultiSelectSetting<InterfaceEvent> cues = settings().when(this::interfaceEnabled)
        .multiSelect("cues", InterfaceEvent.class, CUES, CUES);
    private final WorldSoundControls worldSounds = new WorldSoundControls(settings(), this::applyWorldSounds);
    private Overrides overrides;

    public ModuleSoundsFeature() {
        super("modulesounds", FeatureCategory.CLIENT);
        variant.addListener(ignored -> apply());
        toggles.addListener(ignored -> apply());
        profile.addListener(ignored -> apply());
        volume.addListener(ignored -> apply());
        interfaceEnabled.addListener(ignored -> apply());
        interfaceVolume.addListener(ignored -> apply());
        cues.addListener(ignored -> apply());
    }

    private boolean style4() {
        return variant.value() == Variant.STYLE4;
    }

    private boolean interfaceEnabled() {
        return style4() && interfaceEnabled.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        apply();
        applyWorldSounds();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.TOGGLE_SOUND);
            overrides.clear(OverrideSlots.INTERFACE_SOUNDS);
            overrides.clear(OverrideSlots.WORLD_SOUND_VOLUMES);
        }
        overrides = null;
    }

    private void applyWorldSounds() {
        if (overrides != null) {
            var volumes = worldSounds.snapshot();
            if (volumes == null) {
                overrides.clear(OverrideSlots.WORLD_SOUND_VOLUMES);
            } else {
                overrides.set(OverrideSlots.WORLD_SOUND_VOLUMES, volumes);
            }
        }
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        if (style4()) {
            overrides.clear(OverrideSlots.TOGGLE_SOUND);
            overrides.set(OverrideSlots.INTERFACE_SOUNDS,
                new InterfaceSounds(interfaceEnabled.get() ? Set.copyOf(cues.value().selected()) : Set.of(), interfaceVolume.get() / 100f));
            return;
        }
        overrides.clear(OverrideSlots.INTERFACE_SOUNDS);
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
