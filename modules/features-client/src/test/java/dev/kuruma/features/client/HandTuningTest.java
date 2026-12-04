package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.vertex.PoseStack;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

/**
 * The tuning tables of the two clip sets (ADR-0386): the shipped files are the reference's bytes; every number of every
 * kind's entry comes out of the parser as the file has it; the item an entry is found for follows the chain; the pose
 * laid on the stack is the matrix worked out from the table's numbers.
 */
class HandTuningTest {

    private static final float EPS = 1.0e-5f;
    private static final Path DIR = Path.of("src", "main", "resources", "assets", "kuruma", "handclips");

    private static JsonObject raw(String resource) throws IOException {
        try (var in = HandTuningTest.class.getResourceAsStream(resource)) {
            return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }

    private static float field(JsonObject pose, String key, float fallback) {
        return pose.has(key) ? pose.get(key).getAsFloat() : fallback;
    }

    private static void same(JsonObject expected, HandTuning.Pose actual, String where) {
        assertNotNull(actual, where);
        assertEquals(field(expected, "scale", 1), actual.scale(), EPS, where + " scale");
        assertEquals(field(expected, "offX", 0), actual.offX(), EPS, where + " offX");
        assertEquals(field(expected, "offY", 0), actual.offY(), EPS, where + " offY");
        assertEquals(field(expected, "offZ", 0), actual.offZ(), EPS, where + " offZ");
        assertEquals(field(expected, "rotX", 0), actual.rotX(), EPS, where + " rotX");
        assertEquals(field(expected, "rotY", 0), actual.rotY(), EPS, where + " rotY");
        assertEquals(field(expected, "rotZ", 0), actual.rotZ(), EPS, where + " rotZ");
        assertEquals(field(expected, "pivotX", 0), actual.pivotX(), EPS, where + " pivotX");
        assertEquals(field(expected, "pivotY", 0), actual.pivotY(), EPS, where + " pivotY");
        assertEquals(field(expected, "pivotZ", 0), actual.pivotZ(), EPS, where + " pivotZ");
    }

    @Test
    void theTablesAreTheReferencesBytes() throws Exception {
        assertEquals("1a5b5fb39d05a389689735514d342c58e8356274a3565751d18f6f4dd1d1bc2a", sha256(DIR.resolve("set1.tuning.json")));
        assertEquals("49825b180facd579d125b82319d30c146588761010435aff674bfd9f7ac6870d", sha256(DIR.resolve("set2.tuning.json")));
    }

    private static String sha256(Path file) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file)));
    }

    @Test
    void everyKindsPosesComeOutAsTheFileHasThem() throws Exception {
        for (HandClipSet.Choice choice : HandClipSet.Choice.values()) {
            String resource = "/assets/kuruma/handclips/" + choice.name().toLowerCase() + ".tuning.json";
            JsonObject table = raw(resource);
            HandTuning tuning = choice.tuning();
            int checked = 0;
            for (var kind : table.getAsJsonObject("item").entrySet()) {
                JsonObject body = kind.getValue().getAsJsonObject();
                // An id the table has no entry, group or pattern for: only the kind decides.
                HandTuning.Profile found = tuning.resolve("none:nothing", kind.getKey());
                for (String key : new String[] {"transforms", "armTransforms"}) {
                    boolean arm = key.equals("armTransforms");
                    if (!body.has(key)) {
                        assertNull(arm ? found.arm(true) : found.item(true), choice + " " + kind.getKey() + " " + key);
                        continue;
                    }
                    for (String side : new String[] {"right", "left"}) {
                        if (!body.getAsJsonObject(key).has(side)) {
                            continue;
                        }
                        HandTuning.Pose pose = arm ? found.arm(side.equals("right")) : found.item(side.equals("right"));
                        same(body.getAsJsonObject(key).getAsJsonObject(side), pose, choice + " " + kind.getKey() + " " + key + " " + side);
                        checked++;
                    }
                }
            }
            assertTrue(checked >= 25, choice + " checked " + checked);
        }
    }

    @Test
    void theLanternHangsFromTheHandAndNothingElseSwings() {
        for (HandClipSet.Choice choice : HandClipSet.Choice.values()) {
            HandTuning tuning = choice.tuning();
            HandTuning.Profile lantern = tuning.resolve("minecraft:lantern", "LANTERN");
            assertNotNull(lantern.swing, choice.name());
            assertEquals(55.0f, lantern.swing.limit(), EPS);
            assertEquals(0.1f, lantern.swing.force(), EPS);
            assertEquals(1.0f, lantern.swing.speed(), EPS);
            assertEquals(0.25f, lantern.swing.cameraSens(), EPS);
            assertEquals(25.0f, lantern.swing.gravity(), EPS);
            assertNull(tuning.resolve("minecraft:diamond_sword", "SWORD").swing, choice.name());
            assertNull(tuning.emptyHand().swing, choice.name());
        }
    }

    @Test
    void theEmptyHandsArmPoseIsTheTablesAndTheLeftIsTheRightOneTurnedOver() {
        HandTuning tuning = HandClipSet.Choice.SET1.tuning();
        HandTuning.Pose right = tuning.emptyHand().arm(true);
        assertEquals(-0.02f, right.offX(), EPS);
        assertEquals(0.18f, right.offY(), EPS);
        assertEquals(-0.2f, right.offZ(), EPS);
        assertEquals(-76f, right.rotY(), EPS);
        assertEquals(36f, right.rotZ(), EPS);
        HandTuning.Pose left = tuning.emptyHand().arm(false);
        assertEquals(0.02f, left.offX(), EPS);
        assertEquals(76f, left.rotY(), EPS);
        assertEquals(-36f, left.rotZ(), EPS);
        assertEquals(-right.offX(), left.offX(), EPS);
        assertEquals(right.offY(), left.offY(), EPS);
        assertEquals(-right.rotZ(), left.rotZ(), EPS);
        assertEquals(-right.pivotX(), left.pivotX(), EPS);
    }

    @Test
    void theItemsOwnEntryBeatsItsGroupAndItsGroupBeatsItsKind() {
        HandTuning tuning = HandClipSet.Choice.SET1.tuning();
        // A diamond has an entry of its own, which names the arm pose as no change; the table gives only the right side.
        HandTuning.Profile diamond = tuning.resolve("minecraft:diamond", "INGREDIENT");
        assertEquals(-0.26459146f, diamond.item(true).offY(), EPS);
        assertEquals(-0.26459146f, diamond.item(false).offY(), EPS);
        assertEquals(0.11284047f, diamond.item(false).pivotX(), EPS);
        assertEquals(0.0f, diamond.arm(true).rotY(), EPS);
        // A piston is listed in a group, whose size beats the full block's the kind would give.
        HandTuning.Profile piston = tuning.resolve("minecraft:piston", "FULL_BLOCK");
        assertEquals(0.5700004f, piston.item(true).scale(), EPS);
        assertEquals(0.95758754f, tuning.resolve("minecraft:stone", "FULL_BLOCK").item(true).scale(), EPS);
        // A stick is a trident to the table, which has no entry for tridents: the kind is named and no pose.
        HandTuning.Profile stick = tuning.resolve("minecraft:stick", null);
        assertEquals("TRIDENT", stick.kind);
        assertNull(stick.item(true));
        // An item the table does not know changes nothing.
        assertSame(HandTuning.NO_PROFILE, tuning.resolve("minecraft:apple", null));
    }

    @Test
    void aSwordIsFoundByItsNameWhenTheGameDoesNotTagItAsOne() {
        HandTuning tuning = HandClipSet.Choice.SET1.tuning();
        HandTuning.Profile modded = tuning.resolve("some:fire_sword", null);
        assertEquals(12.256821f, modded.item(true).rotX(), EPS);
        assertEquals(2.8015594f, modded.item(true).rotY(), EPS);
        assertEquals(-2.8015594f, modded.item(false).rotY(), EPS);
    }

    @Test
    void theMapHasAPoseOfItsOwn() {
        HandTuning.Pose map = HandClipSet.Choice.SET1.tuning().resolve("minecraft:filled_map", "INGREDIENT").item(true);
        assertEquals(1.2299998f, map.scale(), EPS);
        assertEquals(-0.26000002f, map.offX(), EPS);
        assertEquals(-34f, map.rotX(), EPS);
        assertEquals(-23f, map.rotY(), EPS);
        assertEquals(-12f, map.rotZ(), EPS);
    }

    @Test
    void anItemPoseIsLaidAsTheSizeThePointTheTurnAboutTheItemsCentreAndTheMove() {
        HandTuning.Pose pose = new HandTuning.Pose(1.5f, 0.1f, 0.2f, 0.3f, 10f, 20f, 30f, 0.01f, 0.02f, 0.03f);
        for (boolean right : new boolean[] {true, false}) {
            PoseStack stack = new PoseStack();
            HandTuning.layItem(stack, pose, right);
            float side = right ? -1 : 1;
            Matrix4f expected = new Matrix4f()
                .scale(1.5f)
                .translate(0.01f, 0.02f, 0.03f)
                .translate(side * 0.04f, -0.14f, 0.11f)
                .rotateX((float) Math.toRadians(10)).rotateY((float) Math.toRadians(20)).rotateZ((float) Math.toRadians(30))
                .translate(-side * 0.04f, 0.14f, -0.11f)
                .translate(0.1f + side * 0.04f, 0.2f - 0.03f, 0.3f - 0.02f);
            Matrix4f actual = stack.last().pose();
            for (int column = 0; column < 4; column++) {
                for (int row = 0; row < 4; row++) {
                    assertEquals(expected.get(column, row), actual.get(column, row), 1.0e-5f, right + " " + column + row);
                }
            }
        }
    }

    @Test
    void anItemWithNoPoseGetsOnlyTheRigsBase() {
        PoseStack none = new PoseStack();
        HandTuning.layItem(none, null, true);
        assertTrue(none.last().pose().equals(new Matrix4f().translate(-0.04f, -0.03f, -0.02f), 1.0e-6f));
        PoseStack left = new PoseStack();
        HandTuning.layItem(left, HandTuning.ZERO, false);
        assertTrue(left.last().pose().equals(new Matrix4f().translate(0.04f, -0.03f, -0.02f), 1.0e-6f));
    }

    @Test
    void theArmPoseGivesWayInProportionToTheFactor() {
        HandTuning.Pose pose = HandClipSet.Choice.SET1.tuning().emptyHand().arm(true);
        float[] out = new float[HandTuning.ARM_OUT];
        HandTuning.armValues(pose, 1f, out);
        assertEquals(-0.02f, out[0], EPS);
        assertEquals(0.18f, out[1], EPS);
        assertEquals(-0.2f, out[2], EPS);
        assertEquals(-76f, out[4], EPS);
        assertEquals(36f, out[5], EPS);
        assertEquals(1f, out[6], EPS);
        HandTuning.armValues(pose, 0.25f, out);
        assertEquals(0.045f, out[1], EPS);
        assertEquals(-19f, out[4], EPS);
        HandTuning.armValues(pose, 0f, out);
        for (int i = 0; i < 6; i++) {
            assertEquals(0f, out[i], 0f);
        }
        assertEquals(1f, out[6], 0f);
        HandTuning.armValues(null, 1f, out);
        assertEquals(1f, out[6], 0f);
    }
}
