package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.core.feature.FeatureManager;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Profiles switch the features' settings, follow the active one and survive a restart. */
class ConfigProfilesTest {

    private enum Mode { DEFAULT, STYLE4, STYLE5 }
    private enum KillVariant { STYLE1, STYLE2, SHATTER }
    private enum Weather { SERVER, CLEAR, RAIN }
    private enum BlockPalette { AURORA, PLASMA }

    @TempDir
    Path directory;

    private final AtomicLong clock = new AtomicLong(10_000);

    private static final class Probe extends Feature {
        private final FloatSetting level = settings().floating("level", 1.0f, 0.0f, 2.0f);

        private Probe() {
            super("probe", FeatureCategory.WORLD);
        }
    }

    private static final class ProfileFeature extends Feature {
        ProfileFeature(String id) {
            super(id, FeatureCategory.WORLD);
        }

        Settings controls() {
            return settings();
        }
    }

    private record Session(FeatureManager features, ConfigService config, ConfigProfilesImpl profiles, Probe probe) {
        void flush(AtomicLong clock) {
            clock.addAndGet(10_000);
            config.tick();
        }
    }

    private Session start(Feature... extraFeatures) {
        return start(Runnable::run, extraFeatures);
    }

    private Session start(Executor io, Feature... extraFeatures) {
        FeatureManager features = new FeatureManager(new DefaultServiceRegistry());
        Probe probe = new Probe();
        features.register(probe);
        for (Feature feature : extraFeatures) {
            features.register(feature);
        }
        ConfigService config = new ConfigService(
            directory.resolve("client.json"), features, Map.<String, StyleSelection<?>>of(), io, clock::get);
        ConfigProfilesImpl profiles = new ConfigProfilesImpl(config, features, io);
        config.addSection(profiles);
        config.load();
        profiles.start();
        features.freeze();
        config.start();
        return new Session(features, config, profiles, probe);
    }

    @Test
    void restoredDefaultIsReadBeforeTheFirstAutosave() throws IOException {
        writeProfile("default", ConfigService.SCHEMA_VERSION, """
            {"probe":{"enabled":true,"settings":{"level":1.75}}}
            """);
        Session session = start();
        assertEquals(1.75f, session.probe.level.get());
        assertTrue(session.features.isEnabled("probe"));
        session.flush(clock);
        assertEquals(1.75f, start().probe.level.get());
    }

    @Test
    void newestActiveDocumentWinsAfterInterruptedSaveOrManualRestore() throws IOException {
        Session first = start();
        first.probe.level.set(0.5f);
        first.flush(clock);
        Path profile = directory.resolve("profiles/default.json");
        writeProfile("default", ConfigService.SCHEMA_VERSION, """
            {"probe":{"settings":{"level":1.5}}}
            """);
        Files.setLastModifiedTime(profile, java.nio.file.attribute.FileTime.fromMillis(1));
        assertEquals(0.5f, start().probe.level.get());
        Files.setLastModifiedTime(directory.resolve("client.json"), java.nio.file.attribute.FileTime.fromMillis(0));
        assertEquals(1.5f, start().probe.level.get());
    }

    @Test
    void aNewerOrCorruptFileIsNeverAnAutosaveDestination() throws IOException {
        writeProfile("default", ConfigService.SCHEMA_VERSION + 1, "{}");
        Path future = directory.resolve("profiles/default.json");
        String original = Files.readString(future);
        Path broken = Files.writeString(directory.resolve("profiles/broken.json"), "{");
        Session session = start();
        assertEquals("recovered", session.profiles.active());
        assertFalse(session.profiles.create("Broken"));
        assertFalse(session.profiles.rename("recovered", "default"));
        session.flush(clock);
        assertEquals(original, Files.readString(future));
        assertEquals("{", Files.readString(broken));
    }

    @Test
    void failedWriteDoesNotAdvanceTheProfileAndRetriesWithoutAnotherEdit() throws IOException {
        Session session = start();
        Path profile = directory.resolve("profiles/default.json");
        String previous = Files.readString(profile);
        Path blocked = Files.createDirectory(directory.resolve("client.json"));
        session.probe.level.set(1.75f);
        session.flush(clock);
        assertEquals(previous, Files.readString(profile));
        Files.delete(blocked);
        session.flush(clock);
        assertTrue(Files.isRegularFile(blocked));
        assertEquals(1.75f, start().probe.level.get());
    }

    @Test
    void wrappedExternalConfigBecomesAnIndependentProfileAndImportsOnlyOnce() throws IOException {
        Path folder = Files.createDirectories(directory.resolve("imports"));
        String original = """
            {"name":"PvP","version":42,"data":{"version":1,"modules":{
              "Hitbox Customizer":{"enabled":true,"key":72,"settings":{
                "Цвет клиента":{"type":"boolean","value":false},
                "Кастомный цвет":{"type":"color","hue":0,"saturation":1,"brightness":1},
                "Длина углов":{"type":"number","value":0.75}}},
              "Unrelated":{"enabled":true}},"keybindCommands":{"72":"/example"}}}
            """;
        Path file = Files.writeString(folder.resolve("pvp.json"), original);
        ProfileFeature boxes = new ProfileFeature("hitboxes");
        var client = boxes.controls().bool("style6clientcolor", true);
        var color = boxes.controls().color("style6color", 0xFFFFFFFF);
        var corner = boxes.controls().floating("style6cornerlength", 0.5f, 0.1f, 1.0f);
        Session session = start(boxes);
        assertEquals(List.of("default", "P-PvP"), session.profiles.names());
        assertFalse(session.features.isEnabled("hitboxes"));
        assertTrue(session.profiles.load("p-pvp"));
        assertTrue(session.features.isEnabled("hitboxes"));
        assertEquals(72, session.features.bind("hitboxes"));
        assertFalse(client.get());
        assertEquals(0xFFFF0000, color.get());
        assertEquals(0.75f, corner.get());
        assertTrue(session.profiles.load("default"));
        assertEquals(0xFFFFFFFF, color.get());
        assertTrue(session.profiles.delete("P-PvP"));
        assertEquals(List.of("default"), start(boxes).profiles.names());
        assertEquals(original, Files.readString(file));
    }

    private enum Trail { SOLID, ECHO, RIBBONS }

    @Test
    void exportedModesUseTheirSourceOrderAndBrokenSiblingsAreIgnored() throws IOException {
        Path folder = Files.createDirectories(directory.resolve("imports"));
        Files.writeString(folder.resolve("bad.json"), "{");
        Files.writeString(folder.resolve("invalid.json"), """
            {"version":"bad","modules":{"Trails":{"enabled":true}}}
            """);
        Files.writeString(folder.resolve("trail.json"), """
            {"version":2,"modules":{"Trails":{"key":0,"settings":{"Тип следа":{"type":"mode","value":1}}}}}
            """);
        ProfileFeature trails = new ProfileFeature("trails");
        var style = trails.controls().enumValue("style6trailtype", Trail.class, Trail.SOLID);
        Session session = start(trails);
        assertEquals(List.of("default", "P-trail"), session.profiles.names());
        assertTrue(session.profiles.load("P-trail"));
        assertEquals(Trail.RIBBONS, style.value());
        assertEquals(KeyBindSetting.UNBOUND, session.features.bind("trails"));
    }

    @Test
    void firstStartHasTheDefaultProfile() {
        Session session = start();
        assertEquals(List.of("default"), session.profiles.names());
        assertEquals("default", session.profiles.active());
        assertTrue(Files.exists(directory.resolve("profiles/default.json")));
    }

    @Test
    void loadingSwitchesSettingsAndKeepsTheActiveOne() {
        Session session = start();
        session.probe.level.set(0.5f);
        assertTrue(session.profiles.create("PvP"));
        session.probe.level.set(1.5f);
        session.flush(clock);

        assertTrue(session.profiles.load("default"));
        assertEquals(0.5f, session.probe.level.get());
        assertEquals("default", session.profiles.active());

        assertTrue(session.profiles.load("pvp"));
        assertEquals(1.5f, session.probe.level.get());
        assertEquals("PvP", session.profiles.active());
    }

    @Test
    void loadingTheActiveProfileKeepsUnsavedSettings() {
        Session session = start();
        session.probe.level.set(1.5f);
        session.profiles.addListener(() -> {
            throw new AssertionError("The active profile did not change");
        });

        assertTrue(session.profiles.load("DEFAULT"));
        assertEquals(1.5f, session.probe.level.get());
        assertEquals("default", session.profiles.active());
    }

    @Test
    void quickSwitchesUseNewestSettingsBeforeTheFilesAreWritten() {
        var io = new ArrayDeque<Runnable>();
        Session session = start(io::addLast);
        io.removeFirst().run();

        session.probe.level.set(0.5f);
        assertTrue(session.profiles.create("PvP"));
        assertFalse(Files.exists(directory.resolve("profiles/pvp.json")));
        session.probe.level.set(1.5f);

        assertTrue(session.profiles.load("default"));
        assertEquals(0.5f, session.probe.level.get());
        assertTrue(session.profiles.load("pvp"));
        assertEquals(1.5f, session.probe.level.get());

        session.flush(clock);
        while (!io.isEmpty()) {
            io.removeFirst().run();
        }
        Session restarted = start();
        assertEquals("PvP", restarted.profiles.active());
        assertEquals(1.5f, restarted.probe.level.get());
    }

    @Test
    void renamingAnInactiveQueuedProfileKeepsItsLatestSettings() {
        var io = new ArrayDeque<Runnable>();
        Session session = start(io::addLast);
        assertTrue(session.profiles.create("PvP"));
        session.probe.level.set(1.5f);
        assertTrue(session.profiles.load("default"));
        assertTrue(session.profiles.rename("PvP", "Travel"));
        assertFalse(Files.exists(directory.resolve("profiles/travel.json")));

        assertTrue(session.profiles.load("travel"));
        assertEquals(1.5f, session.probe.level.get());
        assertEquals(List.of("default", "Travel"), session.profiles.names());

        while (!io.isEmpty()) {
            io.removeFirst().run();
        }
        assertFalse(Files.exists(directory.resolve("profiles/pvp.json")));
        assertTrue(Files.exists(directory.resolve("profiles/travel.json")));
    }

    @Test
    void failedRenameWriteLeavesTheOriginalFileIntact() throws IOException {
        Session session = start();
        assertTrue(session.profiles.create("PvP"));
        Path original = directory.resolve("profiles/pvp.json");
        String saved = Files.readString(original);
        Path blocked = Files.createDirectory(directory.resolve("profiles/travel.json"));
        Files.writeString(blocked.resolve("keep.txt"), "Existing data");

        assertTrue(session.profiles.rename("PvP", "Travel"));
        assertEquals(saved, Files.readString(original));
        assertEquals("Existing data", Files.readString(blocked.resolve("keep.txt")));
    }

    @Test
    void deletingTheActiveProfileRequiresAReadableFallback() throws IOException {
        Session session = start();
        assertTrue(session.profiles.create("PvP"));
        session.probe.level.set(1.5f);
        Files.writeString(directory.resolve("profiles/default.json"), "{}");

        assertFalse(session.profiles.delete("PvP"));
        assertEquals("PvP", session.profiles.active());
        assertEquals(List.of("default", "PvP"), session.profiles.names());
        assertEquals(1.5f, session.probe.level.get());
        assertTrue(Files.exists(directory.resolve("profiles/pvp.json")));
    }

    @Test
    void aLegacyProfileRestoresDefaultsForSettingsAndFeaturesAddedInVersionFour() throws IOException {
        writeProfile("Old", 3, """
            {
              "zoom": {"enabled":true,"settings":{"fov":35}},
              "handtweaks":{"enabled":true,"settings":{"style4viewmodel":true}},
              "killeffect":{"enabled":true,"settings":{"variant":"STYLE2"}}
            }
            """);
        var zoom = new ProfileFeature("zoom");
        var zoomMode = zoom.controls().enumValue("mode", Mode.class, Mode.STYLE4);
        var fov = zoom.controls().integer("fov", 30, 7, 70);
        var wheelStep = zoom.controls().integer("wheelstep", 5, 1, 20);
        var strength = zoom.controls().steppedFloat("style5strength", 0.80f, 0.05f, 1f, 0.01f);
        var hands = new ProfileFeature("handtweaks");
        var handMode = hands.controls().enumValue("viewmodelmode", Mode.class, Mode.DEFAULT);
        var style4 = hands.controls().bool("style4viewmodel", false);
        var scale = hands.controls().steppedFloat("style5mainscalex", 1f, 0f, 3f, 0.05f);
        var aspect = new ProfileFeature("aspectratio");
        var ratio = aspect.controls().steppedFloat("style5ratio", 1.75f, 0.1f, 5f, 0.05f);
        var sky = new ProfileFeature("skycolor");
        var skyColor = sky.controls().color("style5color", 0xB4783CC8);
        var theme = new ProfileFeature("theme");
        var guiDesign = theme.controls().enumValue("guidesign", DesignPreset.class, DesignPreset.NATIVE);
        var hudDesign = theme.controls().enumValue("huddesign", DesignPreset.class, DesignPreset.NATIVE);
        var smooth = new ProfileFeature("smoothinterface");
        var inventory = smooth.controls().bool("smoothinventory", false);
        var killEffect = new ProfileFeature("killeffect");
        var killVariant = killEffect.controls().enumValue("variant", KillVariant.class, KillVariant.STYLE1);
        var shatterColor = killEffect.controls().color("shattercolor", 0xFFAFC6FF);
        var shatterSize = killEffect.controls().steppedFloat("shattersize", 1f, 0.5f, 3f, 0.05f);
        var shatterDuration = killEffect.controls().floating("shatterduration", 4.5f, 1.5f, 8f, 1);
        var hitColor = new ProfileFeature("hitcolor");
        var opacity = hitColor.controls().integer("opacity", 140, 0, 1000);
        var armor = new ProfileFeature("lowarmornotify");
        var threshold = armor.controls().integer("threshold", 50, 1, 70);

        Session session = start(zoom, hands, aspect, sky, theme, smooth, killEffect, hitColor, armor);
        assertTrue(session.profiles.create("Style5"));
        zoomMode.set(Mode.STYLE5);
        fov.set(55);
        wheelStep.set(9);
        strength.set(0.45f);
        handMode.set(Mode.STYLE5);
        scale.set(1.5f);
        ratio.set(2.5f);
        skyColor.set(0x77432100);
        guiDesign.set(DesignPreset.STYLE2);
        hudDesign.set(DesignPreset.STYLE4);
        inventory.set(true);
        killVariant.set(KillVariant.SHATTER);
        shatterColor.set(0xFF123456);
        shatterSize.set(2.25f);
        shatterDuration.set(7f);
        opacity.set(500);
        threshold.set(65);
        session.features.setEnabled("hitcolor", true);
        session.features.setEnabled("lowarmornotify", true);
        session.features.setBind("lowarmornotify", 67);

        assertTrue(session.profiles.load("Old"));
        assertEquals(Mode.STYLE4, zoomMode.value());
        assertEquals(35, fov.get());
        assertEquals(9, wheelStep.get());
        assertEquals(0.80f, strength.get());
        assertEquals(Mode.DEFAULT, handMode.value());
        assertTrue(style4.get());
        assertEquals(1f, scale.get());
        assertEquals(1.75f, ratio.get());
        assertEquals(0xB4783CC8, skyColor.get());
        assertEquals(DesignPreset.NATIVE, guiDesign.value());
        assertEquals(DesignPreset.NATIVE, hudDesign.value());
        assertFalse(inventory.get());
        assertEquals(KillVariant.STYLE2, killVariant.value());
        assertEquals(0xFFAFC6FF, shatterColor.get());
        assertEquals(1.0f, shatterSize.get());
        assertEquals(4.5f, shatterDuration.get());
        assertFalse(session.features.isEnabled("hitcolor"));
        assertEquals(140, opacity.get());
        assertFalse(session.features.isEnabled("lowarmornotify"));
        assertEquals(KeyBindSetting.UNBOUND, session.features.bind("lowarmornotify"));
        assertEquals(50, threshold.get());
        session.flush(clock);

        assertTrue(session.profiles.load("Style5"));
        assertEquals(Mode.STYLE5, zoomMode.value());
        assertEquals(55, fov.get());
        assertEquals(0.45f, strength.get());
        assertEquals(Mode.STYLE5, handMode.value());
        assertFalse(style4.get());
        assertEquals(1.5f, scale.get());
        assertEquals(2.5f, ratio.get());
        assertEquals(0x77432100, skyColor.get());
        assertEquals(DesignPreset.STYLE2, guiDesign.value());
        assertEquals(DesignPreset.STYLE4, hudDesign.value());
        assertTrue(inventory.get());
        assertEquals(KillVariant.SHATTER, killVariant.value());
        assertEquals(0xFF123456, shatterColor.get());
        assertEquals(2.25f, shatterSize.get());
        assertEquals(7f, shatterDuration.get());
        assertTrue(session.features.isEnabled("hitcolor"));
        assertEquals(500, opacity.get());
        assertTrue(session.features.isEnabled("lowarmornotify"));
        assertEquals(67, session.features.bind("lowarmornotify"));
        assertEquals(65, threshold.get());

        assertTrue(session.profiles.load("Old"));
        assertEquals(Mode.STYLE4, zoomMode.value());
        assertEquals(Mode.DEFAULT, handMode.value());
        assertFalse(session.features.isEnabled("hitcolor"));
        assertFalse(session.features.isEnabled("lowarmornotify"));
    }

    @Test
    void explicitLegacyValuesAndTheOverlayOfACurrentPartialProfileSurvive() throws IOException {
        writeProfile("Earlier", 3, """
            {"zoom":{"settings":{"mode":"STYLE5","style5strength":0.45}}}
            """);
        writeProfile("Partial", ConfigService.SCHEMA_VERSION, """
            {"zoom":{"settings":{"fov":45}}}
            """);
        var zoom = new ProfileFeature("zoom");
        var mode = zoom.controls().enumValue("mode", Mode.class, Mode.STYLE4);
        var fov = zoom.controls().integer("fov", 30, 7, 70);
        var strength = zoom.controls().steppedFloat("style5strength", 0.80f, 0.05f, 1f, 0.01f);
        var hitColor = new ProfileFeature("hitcolor");
        Session session = start(zoom, hitColor);

        assertTrue(session.profiles.load("Earlier"));
        assertEquals(Mode.STYLE5, mode.value());
        assertEquals(0.45f, strength.get());
        session.features.setEnabled("hitcolor", true);

        assertTrue(session.profiles.load("Partial"));
        assertEquals(45, fov.get());
        assertEquals(Mode.STYLE5, mode.value());
        assertEquals(0.45f, strength.get());
        assertTrue(session.features.isEnabled("hitcolor"));
    }

    @Test
    void aVersionFourProfileDefaultsMissingWeatherAndKeepsItsOtherSettings() throws IOException {
        writeProfile("Old", 4, """
            {"time":{"settings":{"time":9.0}},"zoom":{"settings":{"mode":"STYLE5"}}}
            """);
        writeProfile("Explicit", 4, """
            {"time":{"settings":{"weather":"CLEAR"}}}
            """);
        var time = new ProfileFeature("time");
        var weather = time.controls().enumValue("weather", Weather.class, Weather.SERVER);
        var hours = time.controls().floating("time", 12f, 0f, 24f);
        var zoom = new ProfileFeature("zoom");
        var mode = zoom.controls().enumValue("mode", Mode.class, Mode.STYLE4);
        Session session = start(time, zoom);
        weather.set(Weather.RAIN);

        assertTrue(session.profiles.load("Old"));
        assertEquals(Weather.SERVER, weather.value());
        assertEquals(9f, hours.get());
        assertEquals(Mode.STYLE5, mode.value());

        assertTrue(session.profiles.load("Explicit"));
        assertEquals(Weather.CLEAR, weather.value());
        assertEquals(9f, hours.get());
        assertEquals(Mode.STYLE5, mode.value());
    }

    @Test
    void aVersionFiveProfileDefaultsNewEffectsWhileKeepingItsColourFilters() throws IOException {
        writeProfile("Old", 5, """
            {"screenfilters":{"settings":{"saturation":0.6}}}
            """);
        writeProfile("Explicit", 5, """
            {"screenfilters":{"settings":{"motionblur":true,"motionblurintensity":85}},
             "nofire":{"settings":{"hidetotemanimation":true}}}
            """);
        var filters = new ProfileFeature("screenfilters");
        var saturation = filters.controls().floating("saturation", 1f, 0f, 2.2f);
        var motion = filters.controls().bool("motionblur", false);
        var intensity = filters.controls().steppedFloat("motionblurintensity", 50f, 5f, 90f, 5f);
        var noRender = new ProfileFeature("nofire");
        var hideTotem = noRender.controls().bool("hidetotemanimation", false);
        Session session = start(filters, noRender);
        motion.set(true);
        intensity.set(65f);
        hideTotem.set(true);

        assertTrue(session.profiles.load("Old"));
        assertFalse(motion.get());
        assertEquals(50f, intensity.get());
        assertFalse(hideTotem.get());
        assertEquals(0.6f, saturation.get());

        assertTrue(session.profiles.load("Explicit"));
        assertTrue(motion.get());
        assertEquals(85f, intensity.get());
        assertTrue(hideTotem.get());
        assertEquals(0.6f, saturation.get());
    }

    @Test
    void aVersionFiveProfileDefaultsNewVisualFeaturesAndKeepsExplicitValues() throws IOException {
        writeProfile("Old", 5, """
            {"blockhighlight":{"settings":{"variant":"STYLE4"}}}
            """);
        writeProfile("Explicit", 5, """
            {"damagenumbers":{"enabled":true,"bind":67,"settings":{"duration":1200,"criticalcolor":false}},
             "potiontracker":{"enabled":true,"bind":68,"settings":{"gained":false,"ended":false}},
             "blockhighlight":{"settings":{"style5palette":"PLASMA","style5fill":false,
                "style5fillalpha":125,"style5outlinealpha":200}}}
            """);
        var numbers = new ProfileFeature("damagenumbers");
        var duration = numbers.controls().steppedFloat("duration", 850f, 300f, 1800f, 50f);
        var criticalColor = numbers.controls().bool("criticalcolor", true);
        var potions = new ProfileFeature("potiontracker");
        var gained = potions.controls().bool("gained", true);
        var ended = potions.controls().bool("ended", true);
        var block = new ProfileFeature("blockhighlight");
        var variant = block.controls().enumValue("variant", Mode.class, Mode.DEFAULT);
        var palette = block.controls().enumValue("style5palette", BlockPalette.class, BlockPalette.AURORA);
        var fill = block.controls().bool("style5fill", true);
        var fillAlpha = block.controls().integer("style5fillalpha", 70, 0, 255);
        var outlineAlpha = block.controls().integer("style5outlinealpha", 255, 0, 255);
        Session session = start(numbers, potions, block);

        assertTrue(session.profiles.load("Explicit"));
        assertTrue(session.features.isEnabled("damagenumbers"));
        assertEquals(67, session.features.bind("damagenumbers"));
        assertEquals(1200f, duration.get());
        assertFalse(criticalColor.get());
        assertTrue(session.features.isEnabled("potiontracker"));
        assertEquals(68, session.features.bind("potiontracker"));
        assertFalse(gained.get());
        assertFalse(ended.get());
        assertEquals(BlockPalette.PLASMA, palette.value());
        assertFalse(fill.get());
        assertEquals(125, fillAlpha.get());
        assertEquals(200, outlineAlpha.get());

        assertTrue(session.profiles.load("Old"));
        assertFalse(session.features.isEnabled("damagenumbers"));
        assertEquals(KeyBindSetting.UNBOUND, session.features.bind("damagenumbers"));
        assertEquals(850f, duration.get());
        assertTrue(criticalColor.get());
        assertFalse(session.features.isEnabled("potiontracker"));
        assertEquals(KeyBindSetting.UNBOUND, session.features.bind("potiontracker"));
        assertTrue(gained.get());
        assertTrue(ended.get());
        assertEquals(Mode.STYLE4, variant.value());
        assertEquals(BlockPalette.AURORA, palette.value());
        assertTrue(fill.get());
        assertEquals(70, fillAlpha.get());
        assertEquals(255, outlineAlpha.get());
    }

    @Test
    void aVersionSixProfileRestoresDefaultsForStyle5FogChatAndHands() throws IOException {
        writeProfile("Old", 6, """
            {"chathelper":{"settings":{"history":400}}}
            """);
        writeProfile("Explicit", 6, """
            {"fogblur":{"enabled":true,"bind":70,"settings":{"strength":12,"rainbow":true}},
             "usetracker":{"enabled":true,"bind":85},"chathelper":{"settings":{"showtime":true}},
             "handtweaks":{"settings":{"punchylanding":true}}}
            """);
        var fog = new ProfileFeature("fogblur");
        var strength = fog.controls().steppedFloat("strength", 6, 1, 20, 1);
        var rainbow = fog.controls().bool("rainbow", false);
        var chat = new ProfileFeature("chathelper");
        var time = chat.controls().bool("showtime", false);
        var history = chat.controls().integer("history", 100, 100, 5000);
        var hands = new ProfileFeature("handtweaks");
        var landing = hands.controls().bool("punchylanding", false);
        Session session = start(fog, new ProfileFeature("usetracker"), chat, hands);

        assertTrue(session.profiles.load("Explicit"));
        assertTrue(session.features.isEnabled("fogblur"));
        assertEquals(70, session.features.bind("fogblur"));
        assertEquals(12f, strength.get());
        assertTrue(rainbow.get());
        assertTrue(session.features.isEnabled("usetracker"));
        assertEquals(85, session.features.bind("usetracker"));
        assertTrue(time.get());
        assertTrue(landing.get());

        assertTrue(session.profiles.load("Old"));
        assertFalse(session.features.isEnabled("fogblur"));
        assertEquals(KeyBindSetting.UNBOUND, session.features.bind("fogblur"));
        assertEquals(6f, strength.get());
        assertFalse(rainbow.get());
        assertFalse(session.features.isEnabled("usetracker"));
        assertEquals(KeyBindSetting.UNBOUND, session.features.bind("usetracker"));
        assertFalse(time.get());
        assertFalse(landing.get());
        assertEquals(400, history.get());
    }

    @Test
    void aVersionSevenProfileRestoresBlockNameAndShulkerDefaults() throws IOException {
        writeProfile("Old", 7, """
            {"blockhighlight":{"settings":{"variant":"STYLE4"}}}
            """);
        writeProfile("Explicit", 7, """
            {"blockhighlight":{"settings":{"style5shader":true,"style5shaderspeed":2.5}},
             "nametags":{"settings":{"showself":true}},
             "shulkerpreview":{"settings":{"previewmode":"HOLD","previewkey":72}}}
            """);
        var block = new ProfileFeature("blockhighlight");
        var variant = block.controls().enumValue("variant", Mode.class, Mode.DEFAULT);
        var shader = block.controls().bool("style5shader", false);
        var speed = block.controls().steppedFloat("style5shaderspeed", 1, 0.1f, 5, 0.1f);
        var names = new ProfileFeature("nametags");
        var self = names.controls().bool("showself", false);
        var shulker = new ProfileFeature("shulkerpreview");
        var previewMode = shulker.controls().enumValue("previewmode", PreviewMode.class, PreviewMode.ALWAYS);
        var previewKey = shulker.controls().keyBind("previewkey", KeyBindSetting.UNBOUND);
        Session session = start(block, names, shulker);

        assertTrue(session.profiles.load("Explicit"));
        assertTrue(shader.get());
        assertEquals(2.5f, speed.get());
        assertTrue(self.get());
        assertEquals(PreviewMode.HOLD, previewMode.value());
        assertEquals(72, previewKey.get());

        assertTrue(session.profiles.load("Old"));
        assertEquals(Mode.STYLE4, variant.value());
        assertFalse(shader.get());
        assertEquals(1f, speed.get());
        assertFalse(self.get());
        assertEquals(PreviewMode.ALWAYS, previewMode.value());
        assertEquals(KeyBindSetting.UNBOUND, previewKey.get());
    }

    private enum PreviewMode { ALWAYS, HOLD }

    @Test
    void aProfileThatNamesADesignOfAStyleTheBuildDoesNotOfferGetsTheSurfacesOwnDesign() throws IOException {
        writeProfile("Other", 10, """
            {"designs":{"settings":{"guidesign":"STYLE4","huddesign":"STYLE6"}}}
            """);
        var designs = new ProfileFeature("designs");
        var gui = designs.controls().enumValue("guidesign", DesignPreset.class, DesignPreset.NATIVE)
            .styleVariants(dev.kuruma.api.setting.StyleVariants.GUI, DesignPreset::styleId);
        var hud = designs.controls().enumValue("huddesign", DesignPreset.class, DesignPreset.NATIVE)
            .styleVariants(dev.kuruma.api.setting.StyleVariants.HUD, DesignPreset::styleId);
        gui.limitStyles(style -> style.equals("style6"));
        hud.limitStyles(style -> style.equals("style6"));
        Session session = start(designs);

        assertTrue(session.profiles.load("Other"));
        assertEquals(DesignPreset.NATIVE, gui.value());
        assertEquals(DesignPreset.STYLE6, hud.value());
    }

    private void writeProfile(String name, int schema, String features) throws IOException {
        Path profiles = Files.createDirectories(directory.resolve("profiles"));
        Files.writeString(profiles.resolve(name.toLowerCase(Locale.ROOT) + ".json"),
            """
            {"name":"%s","schemaVersion":%d,"features":%s}
            """.formatted(name, schema, features));
    }

    @Test
    void namesAreCheckedAndUniqueWhateverTheCase() {
        Session session = start();
        assertFalse(session.profiles.create("DEFAULT"));
        assertFalse(session.profiles.create("two words"));
        assertFalse(session.profiles.create(""));
        assertFalse(session.profiles.create("a".repeat(17)));
        assertTrue(session.profiles.create("Кит_1"));
    }

    @Test
    void theLastProfileStaysAndDeletingTheActiveLoadsAnother() {
        Session session = start();
        assertFalse(session.profiles.delete("default"));
        session.probe.level.set(0.25f);
        session.profiles.create("b");
        session.probe.level.set(1.75f);
        session.flush(clock);
        assertTrue(session.profiles.delete("b"));
        assertEquals("default", session.profiles.active());
        assertEquals(0.25f, session.probe.level.get());
        assertFalse(Files.exists(directory.resolve("profiles/b.json")));
    }

    @Test
    void renameMovesTheFileAndKeepsTheActiveName() {
        Session session = start();
        assertTrue(session.profiles.rename("default", "Main"));
        assertEquals("Main", session.profiles.active());
        assertTrue(Files.exists(directory.resolve("profiles/main.json")));
        assertFalse(Files.exists(directory.resolve("profiles/default.json")));
        session.flush(clock);

        Session again = start();
        assertEquals(List.of("Main"), again.profiles.names());
        assertEquals("Main", again.profiles.active());
    }
}
