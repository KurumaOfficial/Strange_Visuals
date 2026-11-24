package dev.kuruma.core.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.ArrayList;
import java.util.List;

/** Upgrades config documents written by older schema versions. */
final class ConfigMigration {

    private ConfigMigration() {
    }

    /** Brings {@code root} from {@code fromVersion} to {@link ConfigService#SCHEMA_VERSION} in place. */
    static void upgrade(JsonObject root, int fromVersion) {
        if (fromVersion < 2) {
            nestSettings(root);
        }
        if (fromVersion < 3) {
            styleArrangement(root);
        }
        if (fromVersion < 10) {
            LegacyIds.get().upgrade(root);
        }
        root.addProperty(ConfigService.KEY_SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
    }

    /** Legacy profiles overlay live settings, so supply defaults for newly introduced keys. */
    static void upgradeProfile(JsonObject root, int fromVersion) {
        upgrade(root, fromVersion);
        if (root.get(ConfigService.KEY_FEATURES) instanceof JsonObject features) {
            if (fromVersion < 4) {
                addVersion4ProfileDefaults(features);
            }
            if (fromVersion < 5) {
                JsonObject time = settingsFor(features, "time");
                if (time != null) {
                    time.asMap().putIfAbsent("weather", new JsonPrimitive("SERVER"));
                }
            }
            if (fromVersion < 6) {
                addVersion6ProfileDefaults(features);
            }
            if (fromVersion < 7) {
                addVersion7ProfileDefaults(features);
            }
            if (fromVersion < 8) {
                addVersion8ProfileDefaults(features);
            }
            if (fromVersion < 9) {
                addVersion9ProfileDefaults(features);
            }
        }
    }

    private static void addVersion9ProfileDefaults(JsonObject features) {
        JsonObject theme = settingsFor(features, "theme");
        if (theme != null) {
            theme.asMap().putIfAbsent("style3menuclose", new JsonPrimitive("ZOOM_OUT"));
        }
        JsonObject hitColor = settingsFor(features, "hitcolor");
        if (hitColor != null) {
            hitColor.asMap().putIfAbsent("colorarmor", new JsonPrimitive(false));
        }
        JsonObject hands = settingsFor(features, "handtweaks");
        if (hands != null) {
            for (String hand : List.of("punchymain", "punchyoff")) {
                for (String component : List.of("x", "y", "z", "pitch", "yaw", "roll")) {
                    hands.asMap().putIfAbsent(hand + component, new JsonPrimitive(0));
                }
                hands.asMap().putIfAbsent(hand + "size", new JsonPrimitive(1));
            }
        }
    }

    private static void addVersion8ProfileDefaults(JsonObject features) {
        JsonObject block = settingsFor(features, "blockhighlight");
        if (block != null) {
            block.asMap().putIfAbsent("style5shader", new JsonPrimitive(false));
            block.asMap().putIfAbsent("style5shaderspeed", new JsonPrimitive(1));
        }
        JsonObject names = settingsFor(features, "nametags");
        if (names != null) {
            names.asMap().putIfAbsent("showself", new JsonPrimitive(false));
        }
        JsonObject shulker = settingsFor(features, "shulkerpreview");
        if (shulker != null) {
            shulker.asMap().putIfAbsent("previewmode", new JsonPrimitive("ALWAYS"));
            shulker.asMap().putIfAbsent("previewkey", new JsonPrimitive(KeyBindSetting.UNBOUND));
        }
    }

    private static void addVersion7ProfileDefaults(JsonObject features) {
        JsonObject fog = newFeatureSettingsFor(features, "fogblur");
        if (fog != null) {
            fog.asMap().putIfAbsent("strength", new JsonPrimitive(6));
            fog.asMap().putIfAbsent("distance", new JsonPrimitive(50));
            fog.asMap().putIfAbsent("linearsampling", new JsonPrimitive(true));
            fog.asMap().putIfAbsent("color", new JsonPrimitive(0x4178AAFF));
            fog.asMap().putIfAbsent("rainbow", new JsonPrimitive(false));
            fog.asMap().putIfAbsent("rainbowopacity", new JsonPrimitive(30));
            fog.asMap().putIfAbsent("rainbowsaturation", new JsonPrimitive(70));
            fog.asMap().putIfAbsent("rainbowbrightness", new JsonPrimitive(100));
        }
        newFeatureSettingsFor(features, "usetracker");
        JsonObject chat = settingsFor(features, "chathelper");
        if (chat != null) {
            chat.asMap().putIfAbsent("showtime", new JsonPrimitive(false));
        }
        JsonObject hands = settingsFor(features, "handtweaks");
        if (hands != null) {
            hands.asMap().putIfAbsent("punchylanding", new JsonPrimitive(false));
        }
    }

    private static void addVersion6ProfileDefaults(JsonObject features) {
        JsonObject filters = settingsFor(features, "screenfilters");
        if (filters != null) {
            filters.asMap().putIfAbsent("motionblur", new JsonPrimitive(false));
            filters.asMap().putIfAbsent("motionblurintensity", new JsonPrimitive(50f));
        }
        JsonObject noRender = settingsFor(features, "nofire");
        if (noRender != null) {
            noRender.asMap().putIfAbsent("hidetotemanimation", new JsonPrimitive(false));
        }
        JsonObject numbers = newFeatureSettingsFor(features, "damagenumbers");
        if (numbers != null) {
            numbers.asMap().putIfAbsent("size", new JsonPrimitive(0.032f));
            numbers.asMap().putIfAbsent("duration", new JsonPrimitive(850f));
            numbers.asMap().putIfAbsent("rise", new JsonPrimitive(0.42f));
            numbers.asMap().putIfAbsent("themecolor", new JsonPrimitive(false));
            numbers.asMap().putIfAbsent("color", new JsonPrimitive(0xFFFFFFFF));
            numbers.asMap().putIfAbsent("criticalcolor", new JsonPrimitive(true));
        }
        JsonObject potions = newFeatureSettingsFor(features, "potiontracker");
        if (potions != null) {
            potions.asMap().putIfAbsent("gained", new JsonPrimitive(true));
            potions.asMap().putIfAbsent("ended", new JsonPrimitive(true));
        }
        JsonObject blockHighlight = settingsFor(features, "blockhighlight");
        if (blockHighlight != null) {
            blockHighlight.asMap().putIfAbsent("style5palette", new JsonPrimitive("AURORA"));
            blockHighlight.asMap().putIfAbsent("style5fill", new JsonPrimitive(true));
            blockHighlight.asMap().putIfAbsent("style5fillalpha", new JsonPrimitive(70));
            blockHighlight.asMap().putIfAbsent("style5outlinealpha", new JsonPrimitive(255));
        }
    }

    private static void addVersion4ProfileDefaults(JsonObject features) {
        JsonObject zoom = settingsFor(features, "zoom");
        if (zoom != null) {
            zoom.asMap().putIfAbsent("mode", new JsonPrimitive("STYLE4"));
            zoom.asMap().putIfAbsent("style5strength", new JsonPrimitive(0.80f));
            zoom.asMap().putIfAbsent("style5smoothness", new JsonPrimitive(0.89f));
        }
        JsonObject hands = settingsFor(features, "handtweaks");
        if (hands != null) {
            hands.asMap().putIfAbsent("viewmodelmode", new JsonPrimitive("DEFAULT"));
            hands.asMap().putIfAbsent("style5power", new JsonPrimitive(5f));
            for (String hand : List.of("style5main", "style5off")) {
                for (String axis : List.of("x", "y", "z")) {
                    hands.asMap().putIfAbsent(hand + axis, new JsonPrimitive(0f));
                    hands.asMap().putIfAbsent(hand + "scale" + axis, new JsonPrimitive(1f));
                }
            }
        }
        JsonObject aspect = settingsFor(features, "aspectratio");
        if (aspect != null) {
            aspect.asMap().putIfAbsent("style5ratio", new JsonPrimitive(1.75f));
        }
        JsonObject sky = settingsFor(features, "skycolor");
        if (sky != null) {
            sky.asMap().putIfAbsent("style5color", new JsonPrimitive(0xB4783CC8));
        }
        JsonObject theme = settingsFor(features, "theme");
        if (theme != null) {
            theme.asMap().putIfAbsent("guidesign", new JsonPrimitive("NATIVE"));
            theme.asMap().putIfAbsent("huddesign", new JsonPrimitive("NATIVE"));
        }
        JsonObject smoothInterface = settingsFor(features, "smoothinterface");
        if (smoothInterface != null) {
            smoothInterface.asMap().putIfAbsent("smoothinventory", new JsonPrimitive(false));
        }
        JsonObject killEffect = settingsFor(features, "killeffect");
        if (killEffect != null) {
            killEffect.asMap().putIfAbsent("shattercolor", new JsonPrimitive(0xFFAFC6FF));
            killEffect.asMap().putIfAbsent("shattersize", new JsonPrimitive(1.0f));
            killEffect.asMap().putIfAbsent("shatterduration", new JsonPrimitive(4.5f));
        }
        JsonObject hitColor = newFeatureSettingsFor(features, "hitcolor");
        if (hitColor != null) {
            hitColor.asMap().putIfAbsent("color", new JsonPrimitive(0xFF5FDA8B));
            hitColor.asMap().putIfAbsent("opacity", new JsonPrimitive(140));
        }
        JsonObject armor = newFeatureSettingsFor(features, "lowarmornotify");
        if (armor != null) {
            armor.asMap().putIfAbsent("threshold", new JsonPrimitive(50));
            armor.asMap().putIfAbsent("interval", new JsonPrimitive(15));
            armor.asMap().putIfAbsent("showonce", new JsonPrimitive(false));
            for (String slot : List.of("helmet", "chestplate", "leggings", "boots", "shield")) {
                armor.asMap().putIfAbsent(slot, new JsonPrimitive(true));
            }
        }
    }

    private static JsonObject settingsFor(JsonObject features, String id) {
        JsonObject section = objectIfAbsent(features, id);
        return section == null ? null : objectIfAbsent(section, ConfigService.KEY_SETTINGS);
    }

    private static JsonObject newFeatureSettingsFor(JsonObject features, String id) {
        JsonObject section = objectIfAbsent(features, id);
        if (section == null) {
            return null;
        }
        section.asMap().putIfAbsent(ConfigService.KEY_ENABLED, new JsonPrimitive(false));
        section.asMap().putIfAbsent(ConfigService.KEY_BIND, new JsonPrimitive(KeyBindSetting.UNBOUND));
        return objectIfAbsent(section, ConfigService.KEY_SETTINGS);
    }

    /** Returns the existing object or creates it for a missing key. */
    private static JsonObject objectIfAbsent(JsonObject parent, String key) {
        if (parent.has(key)) {
            return parent.get(key) instanceof JsonObject object ? object : null;
        }
        JsonObject object = new JsonObject();
        parent.add(key, object);
        return object;
    }

    /**
     * Version 3 adds the potions arrangement "each style's own" and makes it the default. Until then
     * the default was columns, which only style 2 read; a stored "COLUMNS" therefore becomes
     * "STYLE" - columns there still, and style 1 keeps its list instead of taking columns it never showed.
     */
    private static void styleArrangement(JsonObject root) {
        if (root.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections
            && sections.get("potions") instanceof JsonObject potions
            && potions.get(ConfigService.KEY_SETTINGS) instanceof JsonObject settings
            && settings.get("arrangement") instanceof com.google.gson.JsonPrimitive value
            && value.isString() && value.getAsString().equals("COLUMNS")) {
            settings.addProperty("arrangement", "STYLE");
        }
    }

    /**
     * Version 1 kept setting values next to {@code enabled} and {@code bind} in the feature section.
     * Version 2 moves them under {@code settings}, so a setting id can never collide with a state key.
     */
    private static void nestSettings(JsonObject root) {
        if (!(root.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections)) {
            return;
        }
        for (String featureId : List.copyOf(sections.keySet())) {
            if (!(sections.get(featureId) instanceof JsonObject section)) {
                continue;
            }
            List<String> settingIds = new ArrayList<>();
            for (String key : section.keySet()) {
                if (!key.equals(ConfigService.KEY_ENABLED) && !key.equals(ConfigService.KEY_BIND)) {
                    settingIds.add(key);
                }
            }
            JsonObject settings = new JsonObject();
            for (String settingId : settingIds) {
                JsonElement value = section.remove(settingId);
                settings.add(settingId, value);
            }
            section.add(ConfigService.KEY_SETTINGS, settings);
        }
    }
}
