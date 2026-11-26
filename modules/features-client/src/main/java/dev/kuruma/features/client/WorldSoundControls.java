package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots.WorldSoundVolumes;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Settings;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Settings and vanilla event mapping shared by all interface sound profiles. */
final class WorldSoundControls {

    private final List<Control> controls;

    WorldSoundControls(Settings settings, Runnable changed) {
        var group = settings.in(settings.group("worldsounds"));
        controls = List.of(
            add(group, changed, "fireworks", 50, "entity.firework_rocket.launch", "entity.firework_rocket.blast",
                "entity.firework_rocket.blast_far", "entity.firework_rocket.large_blast",
                "entity.firework_rocket.large_blast_far", "entity.firework_rocket.shoot",
                "entity.firework_rocket.twinkle", "entity.firework_rocket.twinkle_far"),
            add(group, changed, "experiencebottle", 50, "entity.experience_bottle.throw"),
            add(group, changed, "bottlesplash", 50, "entity.splash_potion.break"),
            add(group, changed, "experiencepickup", 50, "entity.experience_orb.pickup"),
            add(group, changed, "tridentreturn", 50, "item.trident.return"),
            add(group, changed, "tridentimpact", 50, "item.trident.hit_ground"),
            add(group, changed, "rodretrieve", 50, "entity.fishing_bobber.retrieve"),
            add(group, changed, "goathorn", 0, "item.goat_horn.sound.0", "item.goat_horn.sound.1",
                "item.goat_horn.sound.2", "item.goat_horn.sound.3", "item.goat_horn.sound.4",
                "item.goat_horn.sound.5", "item.goat_horn.sound.6", "item.goat_horn.sound.7"),
            add(group, changed, "watersplash", 50, "entity.generic.splash", "entity.player.splash",
                "entity.player.splash.high_speed")
        );
    }

    WorldSoundVolumes snapshot() {
        Map<String, Float> volumes = new HashMap<>();
        for (Control control : controls) {
            if (control.enabled().get() && control.volume().get() != 100) {
                float multiplier = control.volume().get() / 100.0f;
                for (String event : control.events()) {
                    volumes.put(event, multiplier);
                }
            }
        }
        if (volumes.isEmpty()) {
            return null;
        }
        var snapshot = Map.copyOf(volumes);
        return path -> snapshot.getOrDefault(path, 1.0f);
    }

    private static Control add(Settings group, Runnable changed, String id, int volume, String... events) {
        BooleanSetting enabled = group.bool(id, false);
        IntSetting percent = group.when(enabled::get).integer(id + "volume", volume, 0, 100);
        enabled.addListener(ignored -> changed.run());
        percent.addListener(ignored -> changed.run());
        return new Control(enabled, percent, events);
    }

    private record Control(BooleanSetting enabled, IntSetting volume, String[] events) {
    }
}
