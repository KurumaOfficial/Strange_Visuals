package dev.kuruma.features.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.vertex.PoseStack;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.core.BlockPos;
import org.joml.Quaternionf;

/**
 * The pose corrections of a clip set's tuning table (ADR-0386): for each item, how its model is turned, sized and
 * moved in the hand ({@code transforms}), and for the empty hand and a few items how the arm itself is turned
 * ({@code armTransforms}). The table is the reference's data (its {@code tuning_template.json}); how a table entry is
 * laid on the rig is this class's own work, written down in ADR-0386.
 *
 * <p>An item's entry is found by the first of: the item's own entry, the group that lists it, the entry whose
 * {@code pattern_matching} text its id contains, the entry of its kind. An item that two groups list is in the group the
 * table names first. The pose of a side the table leaves out is the other side's turned over.
 */
final class HandTuning {

    /**
     * One pose entry: the size, the move (blocks), the turn (degrees) and the point the item is shifted by.
     * Values are exactly the table's.
     */
    record Pose(float scale, float offX, float offY, float offZ, float rotX, float rotY, float rotZ,
                float pivotX, float pivotY, float pivotZ) {

        /** The same pose for the other hand: x of the move and point, and the turns about y and z, change sign. */
        Pose mirrored() {
            return new Pose(scale, -offX, offY, offZ, rotX, -rotY, -rotZ, -pivotX, pivotY, pivotZ);
        }
    }

    /** What the table holds for one item: its item pose and arm pose for each side, the kind it names. */
    static final class Profile {
        final Pose[] item = new Pose[2];
        final Pose[] arm = new Pose[2];
        /** The kind the entry names for the item ({@code "TRIDENT"} for a stick), or {@code null}. */
        String kind;
        /** How the item swings from the hand ({@code physics} of the entry), or {@code null} when it hangs still (ADR-0443). */
        HandPendulum.Spec swing;
        /** The particles the item gives off ({@code particle_emitters} of the entry); empty when it gives none (ADR-0443). */
        HandEmitter[] emitters = HandEmitter.NONE;

        Pose item(boolean right) {
            return item[right ? 0 : 1];
        }

        Pose arm(boolean right) {
            return arm[right ? 0 : 1];
        }

        boolean empty() {
            return item[0] == null && arm[0] == null;
        }
    }

    /** The pose of an item the table has no pose for: no size change, no turn, no move (the rig's base still applies). */
    static final Pose ZERO = new Pose(1, 0, 0, 0, 0, 0, 0, 0, 0, 0);

    /** The profile of an item the table does not know: nothing changes. */
    static final Profile NO_PROFILE = new Profile();

    /** Where an item's centre lies in the hand's item frame, which the turn is about (a point of the rig, not of the table). */
    private static final float PIVOT_X = 0.04f;
    private static final float PIVOT_Y = -0.14f;
    private static final float PIVOT_Z = 0.11f;
    /** How far the item sits from the hand's item frame with no correction: x (towards the body for the right hand), y, z. */
    private static final float BASE_X = 0.04f;
    private static final float BASE_Y = -0.03f;
    private static final float BASE_Z = -0.02f;

    private final Map<String, Profile> specific = new HashMap<>();
    private final Map<String, Profile> kinds = new HashMap<>();
    private final Map<String, String> groupOf = new HashMap<>();
    private final Map<String, String> patterns = new HashMap<>();
    private final Profile emptyHand;
    private final Map<String, Profile> resolved = new HashMap<>();
    private final Map<Item, Profile> byItem = new IdentityHashMap<>();
    /** The turn of the pose being laid, rewritten by every call (render thread only, ADR-0351). */
    private static final Quaternionf TURN = new Quaternionf();

    private HandTuning(JsonObject table) {
        JsonObject item = object(table, "item");
        if (item != null) {
            for (var entry : item.entrySet()) {
                if (entry.getValue().isJsonObject()) {
                    JsonObject body = entry.getValue().getAsJsonObject();
                    kinds.put(entry.getKey(), profile(body));
                    if (body.has("pattern_matching") && body.get("pattern_matching").isJsonPrimitive()) {
                        patterns.put(body.get("pattern_matching").getAsString().toLowerCase(java.util.Locale.ROOT),
                            entry.getKey());
                    }
                }
            }
        }
        JsonObject own = object(table, "itemSpecific");
        if (own != null) {
            for (var entry : own.entrySet()) {
                if (entry.getValue().isJsonObject()) {
                    specific.put(entry.getKey(), profile(entry.getValue().getAsJsonObject()));
                }
            }
        }
        JsonElement groups = table.get("customGroups");
        if (groups != null && groups.isJsonArray()) {
            for (JsonElement group : groups.getAsJsonArray()) {
                JsonObject body = group.getAsJsonObject();
                JsonArray items = body.has("items") ? body.getAsJsonArray("items") : new JsonArray();
                for (JsonElement id : items) {
                    // An item two groups list belongs to the one the table names first (pistons are in a group of their own and in the
                    // long group of redstone parts that follows it).
                    groupOf.putIfAbsent(id.getAsString(), body.get("name").getAsString());
                }
            }
        }
        JsonObject empty = object(table, "emptyHand");
        emptyHand = empty == null ? NO_PROFILE : profile(empty);
    }

    /** Reads a table from the classpath. */
    static HandTuning read(String resource) {
        try (InputStream in = HandTuning.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Missing hand tuning " + resource);
            }
            return parse(JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject());
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read hand tuning " + resource, e);
        }
    }

    static HandTuning parse(JsonObject table) {
        return new HandTuning(table);
    }

    private static JsonObject object(JsonObject from, String key) {
        return from.has(key) && from.get(key).isJsonObject() ? from.getAsJsonObject(key) : null;
    }

    private static Profile profile(JsonObject body) {
        Profile profile = new Profile();
        read(body, "transforms", profile.item);
        read(body, "armTransforms", profile.arm);
        if (body.has("kind") && body.get("kind").isJsonPrimitive()) {
            profile.kind = body.get("kind").getAsString();
        }
        profile.swing = swing(body);
        profile.emitters = HandEmitter.read(body.get("particle_emitters"));
        return profile;
    }

    /** The swing the entry's {@code physics} list names ({@code FULL_PENDULUM}); the other kinds of physics are not read. */
    private static HandPendulum.Spec swing(JsonObject body) {
        if (!body.has("physics") || !body.get("physics").isJsonArray()) {
            return null;
        }
        for (var one : body.getAsJsonArray("physics")) {
            if (one.isJsonObject() && one.getAsJsonObject().has("name")
                && "FULL_PENDULUM".equals(one.getAsJsonObject().get("name").getAsString())) {
                JsonObject n = one.getAsJsonObject();
                return new HandPendulum.Spec(number(n, "limitDeg", 55.0f), number(n, "force", 0.1f),
                    number(n, "speed", 1.0f), number(n, "cameraSens", 0.25f), number(n, "gravity", 25.0f));
            }
        }
        return null;
    }

    private static void read(JsonObject body, String key, Pose[] into) {
        JsonObject sides = object(body, key);
        if (sides == null) {
            return;
        }
        Pose right = sides.has("right") ? pose(sides.getAsJsonObject("right")) : null;
        Pose left = sides.has("left") ? pose(sides.getAsJsonObject("left")) : null;
        into[0] = right != null ? right : left == null ? null : left.mirrored();
        into[1] = left != null ? left : right == null ? null : right.mirrored();
    }

    private static Pose pose(JsonObject body) {
        return new Pose(number(body, "scale", 1), number(body, "offX", 0), number(body, "offY", 0),
            number(body, "offZ", 0), number(body, "rotX", 0), number(body, "rotY", 0), number(body, "rotZ", 0),
            number(body, "pivotX", 0), number(body, "pivotY", 0), number(body, "pivotZ", 0));
    }

    private static float number(JsonObject body, String key, float fallback) {
        return body.has(key) && body.get(key).isJsonPrimitive() ? body.get(key).getAsFloat() : fallback;
    }

    /** The empty hand's profile: the arm pose of a hand that holds nothing. */
    Profile emptyHand() {
        return emptyHand;
    }

    /**
     * What the table holds for the item {@code id} of kind {@code kind} ({@code null}: no kind known). The item pose
     * and the arm pose each come from the first entry of the chain that has one.
     */
    Profile resolve(String id, String kind) {
        return resolved.computeIfAbsent(id + '|' + kind, ignored -> build(id, kind));
    }

    private Profile build(String id, String kind) {
        Profile own = specific.get(id);
        String group = groupOf.get(id);
        Profile grouped = group == null ? null : kinds.get(group);
        String path = id.substring(id.indexOf(':') + 1).toLowerCase(java.util.Locale.ROOT);
        Profile matched = null;
        for (var pattern : patterns.entrySet()) {
            if (path.contains(pattern.getKey())) {
                matched = kinds.get(pattern.getValue());
                break;
            }
        }
        String named = own != null && own.kind != null ? own.kind : kind;
        Profile byKind = named == null ? null : kinds.get(named);
        Profile built = new Profile();
        built.kind = own == null ? null : own.kind;
        for (Profile profile : new Profile[] {own, grouped, matched, byKind}) {
            if (profile == null) {
                continue;
            }
            if (built.swing == null) {
                built.swing = profile.swing;
            }
            if (built.emitters.length == 0) {
                built.emitters = profile.emitters;
            }
        }
        for (int side = 0; side < 2; side++) {
            built.item[side] = first(side, false, own, grouped, matched, byKind);
            built.arm[side] = first(side, true, own, grouped, matched, byKind);
        }
        return built.empty() && built.kind == null && built.swing == null && built.emitters.length == 0 ? NO_PROFILE : built;
    }

    private static Pose first(int side, boolean arm, Profile... chain) {
        for (Profile profile : chain) {
            if (profile != null) {
                Pose pose = arm ? profile.arm[side] : profile.item[side];
                if (pose != null) {
                    return pose;
                }
            }
        }
        return null;
    }

    /** The profile of the held item: found once for each item and kept (render thread only). */
    Profile of(ItemStack stack) {
        if (stack.isEmpty()) {
            return emptyHand;
        }
        Profile found = byItem.get(stack.getItem());
        if (found == null) {
            // Only a first sight of the item makes the lookup closure; a frame's lookup is one map read (ADR-0323).
            found = resolve(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(), kindName(stack));
            byItem.put(stack.getItem(), found);
        }
        return found;
    }

    /**
     * The name of an item's kind in the table, or {@code null} for a kind the table has no entry for. The tags and classes
     * are the game's; the names are the table's.
     */
    static String kindName(ItemStack stack) {
        Item item = stack.getItem();
        if (stack.is(ItemTags.SWORDS)) {
            return "SWORD";
        } else if (stack.is(ItemTags.AXES)) {
            return "AXE";
        } else if (stack.is(ItemTags.PICKAXES)) {
            return "PICKAXE";
        } else if (stack.is(ItemTags.SHOVELS)) {
            return "SHOVEL";
        } else if (stack.is(ItemTags.HOES)) {
            return "HOE";
        } else if (stack.is(ItemTags.SPEARS)) {
            return "SPEAR";
        } else if (item == Items.BOW) {
            return "BOW";
        } else if (item == Items.CROSSBOW) {
            return "CROSSBOW";
        } else if (item == Items.SHIELD) {
            return "SHIELD";
        } else if (item == Items.FISHING_ROD) {
            return "FISHING_ROD";
        } else if (item == Items.MACE) {
            return "MACE";
        } else if (item == Items.FLINT_AND_STEEL) {
            return "FLINT";
        } else if (item == Items.ARROW) {
            return "ARROW";
        } else if (item instanceof BoatItem) {
            return "BOAT";
        } else if (item instanceof MinecartItem) {
            return "MINECART";
        } else if (item == Items.LANTERN || item == Items.SOUL_LANTERN
            || BuiltInRegistries.ITEM.getKey(item).getPath().contains("copper_lantern")) {
            return "LANTERN";
        } else if (item instanceof BlockItem block) {
            if (block.getBlock() instanceof AbstractChestBlock<?>) {
                return "CHEST";
            }
            if (block.getBlock().defaultBlockState().isCollisionShapeFullBlock(EmptyBlockGetter.INSTANCE, BlockPos.ZERO)) {
                return "FULL_BLOCK";
            }
        }
        return null;
    }

    // ---- laying a pose on the rig ----

    /**
     * Lays an item's pose on the item frame ({@link HandClipRig#placeItem} has made it): the size, the point shift, a turn
     * about the item's centre in the order x, y, z, then the move with the rig's own base. {@code null} is no entry: only
     * the base. Render thread only.
     */
    static void layItem(PoseStack pose, Pose item, boolean right) {
        float side = right ? -1.0f : 1.0f;
        if (item == null) {
            item = ZERO;
        }
        if (item.scale != 1.0f) {
            pose.scale(item.scale, item.scale, item.scale);
        }
        pose.translate(item.pivotX, item.pivotY, item.pivotZ);
        if (item.rotX != 0.0f || item.rotY != 0.0f || item.rotZ != 0.0f) {
            float cx = side * PIVOT_X;
            pose.translate(cx, PIVOT_Y, PIVOT_Z);
            pose.mulPose(TURN.rotationXYZ((float) Math.toRadians(item.rotX), (float) Math.toRadians(item.rotY),
                (float) Math.toRadians(item.rotZ)));
            pose.translate(-cx, -PIVOT_Y, -PIVOT_Z);
        }
        pose.translate(item.offX + side * BASE_X, item.offY + BASE_Y, item.offZ + BASE_Z);
    }

    /**
     * Moves the arm's frame by an arm pose, scaled by {@code factor} (0 none, 1 whole): the move is in the model's frame
     * (x to the player's left, y down), the turn and size are about the shoulder in the arm's own frame, written to
     * {@code out} for {@link HandClipRig#placeArm}: move x, y, z, turn x, y, z (degrees), size.
     */
    static void armValues(Pose arm, float factor, float[] out) {
        if (arm == null || factor <= 0.0f) {
            java.util.Arrays.fill(out, 0, ARM_OUT, 0);
            out[ARM_OUT - 1] = 1.0f;
            return;
        }
        out[0] = arm.offX * factor;
        out[1] = arm.offY * factor;
        out[2] = arm.offZ * factor;
        out[3] = arm.rotX * factor;
        out[4] = arm.rotY * factor;
        out[5] = arm.rotZ * factor;
        out[6] = 1.0f + (arm.scale - 1.0f) * factor;
    }

    /** How many numbers {@link #armValues} writes. */
    static final int ARM_OUT = 7;
}
