package dev.kuruma.features.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;

/**
 * One kind of particle an item in the hand gives off ({@code particle_emitters} of the hand clips' tuning table, ADR-0443): which
 * game particle, tinted how, from where, on which of the player's doings, how many at a time. The table's numbers for a particle's
 * size, life, drag and gravity belong to the reference's own particle engine; the game's particles have their own, so those are
 * not read and the particles fall as the game makes them fall.
 */
record HandEmitter(String type, int tint, Target target, int triggers, int count, float spreadX, float spreadY,
                   float spreadZ, float fallBlocks) {

    /** No emitters. */
    static final HandEmitter[] NONE = new HandEmitter[0];

    /** Where the particles start. */
    enum Target { ITEM_CENTER, ITEM_TOP, BLOCK_FACE }

    /** The player's doings that make an emitter give off particles (bit masks of {@link #triggers}). */
    static final int SPRINTING = 1;
    static final int MINING = 2;
    static final int ATTACKING = 4;
    static final int FALLING = 8;
    static final int USE_ITEM = 16;

    /** No tint: the game's own colour. */
    static final int UNTINTED = -1;

    static final int HELD_EVERY = 5;
    static final int FALL_EVERY = 3;

    /**
     * Whether this emitter gives off particles at tick {@code tick}.
     *
     * @param doing what the player is doing this tick (the trigger masks)
     * @param fallen how far the player has fallen, blocks
     */
    boolean fires(int doing, int tick, float fallen) {
        if (on(USE_ITEM) && (doing & USE_ITEM) != 0 || on(ATTACKING) && (doing & ATTACKING) != 0) {
            return true;
        }
        if (on(FALLING) && (doing & FALLING) != 0 && fallen > fallBlocks && tick % FALL_EVERY == 0) {
            return true;
        }
        return (on(SPRINTING) && (doing & SPRINTING) != 0 || on(MINING) && (doing & MINING) != 0)
            && tick % HELD_EVERY == 0;
    }

    boolean on(int trigger) {
        return (triggers & trigger) != 0;
    }

    /** The emitters of a {@code particle_emitters} list; anything that is not a list of emitters gives none. */
    static HandEmitter[] read(JsonElement list) {
        if (list == null || !list.isJsonArray()) {
            return NONE;
        }
        List<HandEmitter> found = new ArrayList<>();
        for (JsonElement one : list.getAsJsonArray()) {
            if (one.isJsonObject() && one.getAsJsonObject().has("type")) {
                found.add(emitter(one.getAsJsonObject()));
            }
        }
        return found.isEmpty() ? NONE : found.toArray(HandEmitter[]::new);
    }

    private static HandEmitter emitter(JsonObject body) {
        String target = body.has("target") ? body.get("target").getAsString() : "item_center";
        Target where = switch (target) {
            case "item_top" -> Target.ITEM_TOP;
            case "world_block_face" -> Target.BLOCK_FACE;
            default -> Target.ITEM_CENTER;
        };
        float[] spread = spread(body.has("spread") ? body.get("spread").getAsString() : "0:0:0");
        int mask = 0;
        float fall = 0.0f;
        JsonElement triggers = body.get("triggers");
        if (triggers != null && triggers.isJsonArray()) {
            for (JsonElement t : triggers.getAsJsonArray()) {
                mask |= trigger(t.getAsString());
            }
        } else if (triggers != null && triggers.isJsonObject()) {
            for (var t : triggers.getAsJsonObject().entrySet()) {
                mask |= trigger(t.getKey());
                if (t.getValue().isJsonObject() && t.getValue().getAsJsonObject().has("min_blocks")) {
                    fall = t.getValue().getAsJsonObject().get("min_blocks").getAsFloat();
                }
            }
        }
        return new HandEmitter(body.get("type").getAsString(), tint(body.get("tint")), where, mask,
            body.has("count") ? Math.max(1, body.get("count").getAsInt()) : 1, spread[0], spread[1], spread[2], fall);
    }

    private static int trigger(String name) {
        return switch (name) {
            case "sprinting" -> SPRINTING;
            case "mining" -> MINING;
            case "attacking" -> ATTACKING;
            case "falling" -> FALLING;
            case "useItem" -> USE_ITEM;
            default -> 0;
        };
    }

    /** {@code "x:y:z"} as three numbers; a part that is not a number is 0. */
    static float[] spread(String text) {
        String[] parts = text.split(":");
        float[] out = new float[3];
        for (int i = 0; i < 3 && i < parts.length; i++) {
            try {
                out[i] = Float.parseFloat(parts[i].trim());
            } catch (NumberFormatException notNumber) {
                out[i] = 0.0f;
            }
        }
        return out;
    }

    /**
     * A colour from {@code [r, g, b]}: whole numbers 0 to 255, or fractions 0 to 1 (any part with a fraction, all within 1,
     * tells the second); {@link #UNTINTED} when there is none.
     */
    static int tint(JsonElement tint) {
        if (tint == null || !tint.isJsonArray() || ((JsonArray) tint).size() < 3) {
            return UNTINTED;
        }
        float[] c = new float[3];
        boolean fractions = false;
        boolean within = true;
        for (int i = 0; i < 3; i++) {
            JsonElement part = tint.getAsJsonArray().get(i);
            if (!part.isJsonPrimitive() || !((JsonPrimitive) part).isNumber()) {
                return UNTINTED;
            }
            c[i] = part.getAsFloat();
            fractions |= c[i] != Math.rint(c[i]);
            within &= c[i] <= 1.0f;
        }
        float scale = fractions && within ? 255.0f : 1.0f;
        int r = Math.max(0, Math.min(255, Math.round(c[0] * scale)));
        int g = Math.max(0, Math.min(255, Math.round(c[1] * scale)));
        int b = Math.max(0, Math.min(255, Math.round(c[2] * scale)));
        return (r << 16) | (g << 8) | b;
    }
}
