package dev.kuruma.features.visuals.bedrock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

/** The shipped models: all of them read, with their files, names and placements. */
final class ModelCatalogTest {

    /** The models of the Halloween set, all of which are in the catalog. */
    private static final List<String> HALLOWEEN = List.of(
        "hat_pumpkin_warlock", "hat_spider", "hat_undertaker",
        "wings_mouth", "wings_pink_nightmare", "wings_bat", "wings_spider_eggs", "wings_eye",
        "pet_death", "pet_scarecrow", "pet_spider_balloon", "pet_undertaker_ghost", "pet_crow", "pet_reaper",
        "pet_frankenstein", "pet_ghost", "pet_witch", "pet_clown",
        "back_spider_legs", "back_coffin", "back_candy_pumpkin");

    private static JsonObject lang(String code) throws IOException {
        try (InputStream in = ModelCatalogTest.class.getResourceAsStream(
            "/assets/kuruma/lang/kuruma_features_visuals/" + code + ".json")) {
            assertNotNull(in, code);
            return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }

    @Test
    void everyModelReadsWithItsTextureAndNames() throws IOException {
        List<ModelCatalog.Entry> entries = ModelCatalog.read();
        assertEquals(109, entries.size());
        Map<ModelCatalog.Slot, Integer> perSlot = new EnumMap<>(ModelCatalog.Slot.class);
        Set<String> ids = new HashSet<>();
        JsonObject ru = lang("ru_ru");
        JsonObject en = lang("en_us");
        int quads = 0;
        for (var entry : entries) {
            assertTrue(ids.add(entry.id()), "unique " + entry.id());
            assertTrue(entry.id().startsWith(entry.slot().name().toLowerCase(java.util.Locale.ROOT) + "_"), entry.id());
            perSlot.merge(entry.slot(), 1, Integer::sum);
            assertTrue(ru.has("cosmetics.model." + entry.id()) && en.has("cosmetics.model." + entry.id()), entry.id());
            try (InputStream png = ModelCatalog.class.getResourceAsStream(ModelCatalog.TEXTURES + entry.id() + ".png")) {
                assertNotNull(png, entry.id() + " texture");
            }
            WornModel model = ModelCatalog.load(entry, ModelCatalog.texture(entry));
            assertTrue(model.pose() != null);
            var geometry = BedrockGeometry.read(json(ModelCatalog.MODELS + entry.id() + ".geo.json"));
            int count = 0;
            for (var bone : geometry.bones()) {
                count += bone.quads().length / BedrockGeometry.QUAD;
            }
            assertTrue(count > 0, entry.id() + " draws something");
            quads += count;
            if (entry.animated()) {
                var animations = BedrockAnimations.read(json(ModelCatalog.MODELS + entry.id() + ".animation.json"), geometry,
                    entry.id());
                assertFalse(animations.clips().isEmpty(), entry.id());
                assertNotNull(animations.clip(WearerMotion.IDLE), entry.id());
            }
        }
        assertEquals(Map.of(ModelCatalog.Slot.HAT, 38, ModelCatalog.Slot.WINGS, 22, ModelCatalog.Slot.PET, 24,
            ModelCatalog.Slot.BACK, 21, ModelCatalog.Slot.SHIELD, 4), perSlot);
        assertTrue(ids.containsAll(HALLOWEEN));
        assertTrue(quads > 10_000, "quads " + quads);
    }

    @Test
    void placementsKeepTheReferenceRules() throws IOException {
        var byId = new java.util.HashMap<String, ModelCatalog.Entry>();
        for (var entry : ModelCatalog.read()) {
            byId.put(entry.id(), entry);
        }
        var spiderHat = byId.get("hat_spider");
        assertEquals(ModelCatalog.Attach.HEAD, spiderHat.attach());
        assertEquals(0.0f, spiderHat.y(), "a menu hat sits 0.5 higher: -0.5 + 0.5");
        assertNull(spiderHat.frames());
        var witch = byId.get("pet_witch");
        assertEquals(ModelCatalog.Attach.BODY, witch.attach());
        assertEquals(0.888f, witch.x());
        assertEquals(0.8f, witch.scale());
        var eye = byId.get("wings_eye");
        assertEquals(new ModelCatalog.Frames(20, 64, 1280, 3), eye.frames());
        assertEquals(-0.3f, ModelCatalog.Attach.BODY.lift());
        // Frame 3 of 10 (64 of 640 rows each) at 5 ticks a frame: 15 ticks in.
        assertEquals(0.3f, new ModelCatalog.Frames(10, 64, 640, 5).offset(750L), 1.0e-6f);
        assertEquals(0.0f, new ModelCatalog.Frames(10, 64, 640, 5).offset(2500L), 1.0e-6f);
    }

    @Test
    void theSecondSetKeepsTheAnchorLiftsOfItsSource() throws IOException {
        var byId = new java.util.HashMap<String, ModelCatalog.Entry>();
        for (var entry : ModelCatalog.read()) {
            byId.put(entry.id(), entry);
        }
        var crown = byId.get("hat_crown");
        assertEquals(ModelCatalog.Attach.HEAD, crown.attach());
        assertEquals(0.47f, crown.y(), 1.0e-6f, "the head anchor adds 0.5 to the source's -0.03");
        var belt = byId.get("back_tactical_belt");
        assertEquals(ModelCatalog.Attach.BODY, belt.attach());
        assertEquals(-0.42f, belt.y(), 1.0e-6f, "the body lift is the shared one, not baked in");
        var shield = byId.get("shield_knight");
        assertEquals(ModelCatalog.Slot.SHIELD, shield.slot());
        assertEquals(ModelCatalog.Attach.LEFT_ARM, shield.attach());
        assertEquals(-0.25f, shield.x(), 1.0e-6f, "-0.15 and the arm's 0.10 clearance");
        assertEquals(-30.0f, shield.roll());
        assertEquals(-0.25f, ModelCatalog.Attach.LEFT_ARM.lift());
    }

    @Test
    void theFourModelsOfTheSecondSetThatWereLeftOutAreWorn() throws IOException {
        var byId = new java.util.HashMap<String, ModelCatalog.Entry>();
        for (var entry : ModelCatalog.read()) {
            byId.put(entry.id(), entry);
        }
        var halo = byId.get("hat_halo_white");
        assertEquals(ModelCatalog.Slot.HAT, halo.slot());
        assertEquals(0.5f, halo.y(), 1.0e-6f, "the head anchor adds 0.5 to the source's 0");
        assertEquals(1.2f, halo.scale(), 1.0e-6f);
        var horns = byId.get("hat_cow_horns");
        assertEquals(-31.0f, horns.pitch());
        assertEquals(0.51f, horns.y(), 1.0e-6f);
        for (String id : new String[] {"wings_mecha", "wings_dragon_spiked"}) {
            var wings = byId.get(id);
            assertEquals(ModelCatalog.Slot.WINGS, wings.slot(), id);
            assertEquals(ModelCatalog.Attach.BODY, wings.attach(), id);
            assertTrue(wings.animated(), id);
            var geometry = BedrockGeometry.read(json(ModelCatalog.MODELS + id + ".geo.json"));
            var animations = BedrockAnimations.read(json(ModelCatalog.MODELS + id + ".animation.json"), geometry, id);
            assertEquals(2, animations.clips().size(), id);
            assertNotNull(animations.clip(WearerMotion.MOVING), id);
            assertTrue(animations.clip(WearerMotion.IDLE) != animations.clip(WearerMotion.MOVING), id + " idles differently from walking");
        }
        assertEquals(0.08f, byId.get("wings_dragon_spiked").y(), 1.0e-6f);
        assertEquals(0.5f, byId.get("wings_mecha").scale(), 1.0e-6f);
    }

    private static JsonObject json(String resource) throws IOException {
        try (InputStream in = ModelCatalogTest.class.getResourceAsStream(resource)) {
            assertNotNull(in, resource);
            return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }
}
