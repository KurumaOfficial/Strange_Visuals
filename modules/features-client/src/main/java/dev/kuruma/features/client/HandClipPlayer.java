package dev.kuruma.features.client;

import dev.kuruma.api.anim.bedrock.ClipFile;
import dev.kuruma.api.anim.bedrock.KeyChannel;

/**
 * Chooses and plays the hand clips of the arms (ADR-0307): one action at a time - a swing, breaking a block or
 * using an item - that moves both arms, and the pose of both arms it gives each frame, blended from the
 * pose before when the action changes. The clips are written for the right arm as the main one; when the main
 * arm is the left one they are mirrored.
 *
 * <p>An action goes through the clips the way the reference's states do: breaking a block is a start clip, a
 * loop for as long as the button is held, an end clip; eating and drinking the same; a swing is one clip,
 * the next one of a combo when it comes while the player is still on the way.
 */
final class HandClipPlayer {

    /** The kind of tool in the hand that acts. */
    enum Kind { EMPTY, SWORD, AXE, PICKAXE, SHOVEL, HOE, OTHER }

    /** What using an item looks like. */
    enum Use { NONE, EAT, DRINK, BOW, SHIELD, CROSSBOW, OTHER }

    /**
     * What the player does this frame.
     *
     * @param swung the main hand began a swing since the last frame
     * @param mining the attack button is held on a block
     * @param use how the item in use is used
     * @param useLeft the item in use is in the left arm's hand
     * @param kind the tool in the hand that swings or breaks
     * @param critical a swing that would be a critical hit
     * @param mainLeft the main arm is the left one
     */
    record Input(boolean swung, boolean mining, Use use, boolean useLeft, Kind kind, boolean critical,
                 boolean mainLeft) {
        static final Input IDLE = new Input(false, false, Use.NONE, false, Kind.EMPTY, false, false);
    }

    private enum Phase { IDLE, ATTACK, MINE_START, MINE_LOOP, MINE_END, USE_START, USE_LOOP, USE_END }

    /** How long one pose blends into the next when the clip changes, seconds. */
    static final float BLEND = 0.12f;

    private final float[] shown = new float[HandClipRig.ARM_VALUES * 2];
    private final float[] before = new float[HandClipRig.ARM_VALUES * 2];
    private final float[] current = new float[HandClipRig.ARM_VALUES * 2];
    private HandClipSet set;
    private Phase phase = Phase.IDLE;
    private ClipFile.Clip clip;
    private boolean mirrored;
    private double started;
    private double blendStarted = -1;
    private int combo;
    private Use useKind = Use.NONE;
    private boolean useLeft;
    private Kind actionKind = Kind.EMPTY;

    /** Forgets what was playing: the arms are at rest. */
    void reset() {
        phase = Phase.IDLE;
        clip = null;
        blendStarted = -1;
        combo = 0;
        useKind = Use.NONE;
        java.util.Arrays.fill(shown, 0);
    }

    /** Takes one frame of input at {@code now} seconds and plays {@code clips}; {@code speed} scales every clip. */
    void update(double now, HandClipSet clips, float speed, boolean mirror, Input in) {
        if (clips != set) {
            set = clips;
            reset();
        }
        advance(now, speed);
        boolean usingNow = in.use() != Use.NONE && in.use() != Use.OTHER;
        if (usingNow) {
            if (phase != Phase.USE_START && phase != Phase.USE_LOOP || useKind != in.use()) {
                useKind = in.use();
                useLeft = in.useLeft();
                String[] use = useClips(in.use(), in.useLeft());
                boolean start = has(use[0]);
                begin(now, start ? Phase.USE_START : Phase.USE_LOOP, start ? use[0] : use[1],
                    mirror && in.useLeft() && !isSided(in.use()));
            }
        } else if (phase == Phase.USE_START || phase == Phase.USE_LOOP) {
            String[] use = useClips(useKind, useLeft);
            useKind = Use.NONE;
            if (has(use[2])) {
                begin(now, Phase.USE_END, use[2], mirrored);
            } else {
                begin(now, Phase.IDLE, null, false);
            }
        } else if (in.mining()) {
            if (phase != Phase.MINE_START && phase != Phase.MINE_LOOP) {
                actionKind = in.kind();
                String[] mining = miningClips(in.kind());
                boolean start = has(mining[0]);
                begin(now, start ? Phase.MINE_START : Phase.MINE_LOOP, start ? mining[0] : mining[1],
                    mirror && in.mainLeft());
            }
        } else if (phase == Phase.MINE_START || phase == Phase.MINE_LOOP) {
            begin(now, Phase.MINE_END, miningClips(actionKind)[2], mirrored);
        } else if (in.swung() && phase != Phase.USE_END && phase != Phase.MINE_END) {
            combo = phase == Phase.ATTACK ? combo + 1 : 0;
            begin(now, Phase.ATTACK, attackClip(in.kind(), combo, in.critical()), mirror && in.mainLeft());
        }
        pose(now, speed);
    }

    /** The arms' pose of the last {@link #update}: the right arm's values, then the left arm's. */
    float[] shown() {
        return shown;
    }

    /** The name of the clip that plays, or {@code null} at rest. */
    String playing() {
        return clip == null ? null : clip.name();
    }

    private static boolean isSided(Use use) {
        return use == Use.BOW || use == Use.CROSSBOW;
    }

    private boolean has(String name) {
        return name != null && set != null && set.clip(name) != null;
    }

    private void begin(double now, Phase next, String name, boolean mirror) {
        System.arraycopy(shown, 0, before, 0, shown.length);
        blendStarted = now;
        started = now;
        phase = next;
        ClipFile.Clip chosen = name == null || set == null ? null : set.clip(name);
        clip = chosen;
        mirrored = chosen != null && mirror;
        if (chosen == null && next != Phase.IDLE) {
            phase = Phase.IDLE;
        }
    }

    private void advance(double now, float speed) {
        if (clip == null || phase == Phase.IDLE) {
            return;
        }
        double length = clip.length() / (clip.speed() * speed);
        if (now - started < length || phase == Phase.MINE_LOOP || phase == Phase.USE_LOOP) {
            return;
        }
        switch (phase) {
            case MINE_START -> next(now, miningClips(actionKind)[1], Phase.MINE_LOOP);
            case USE_START -> next(now, useClips(useKind, useLeft)[1], Phase.USE_LOOP);
            default -> {
                System.arraycopy(shown, 0, before, 0, shown.length);
                blendStarted = now;
                phase = Phase.IDLE;
                clip = null;
            }
        }
    }

    private void next(double now, String name, Phase next) {
        ClipFile.Clip chosen = name == null || set == null ? null : set.clip(name);
        started = now;
        phase = chosen == null ? Phase.IDLE : next;
        clip = chosen;
    }

    private void pose(double now, float speed) {
        java.util.Arrays.fill(current, 0);
        if (clip != null) {
            double seconds = (now - started) * clip.speed() * speed;
            float time = clip.loop() && clip.length() > 0 ? (float) (seconds % clip.length())
                : (float) Math.min(seconds, clip.length());
            fill(current, clip, time, mirrored);
        }
        float blend = blendStarted < 0 ? 1 : (float) ((now - blendStarted) / BLEND);
        if (blend >= 1) {
            System.arraycopy(current, 0, shown, 0, shown.length);
            return;
        }
        float eased = blend * blend * (3 - 2 * Math.max(blend, 0));
        for (int i = 0; i < shown.length; i++) {
            shown[i] = before[i] + (current[i] - before[i]) * eased;
        }
    }

    /**
     * Writes both arms' pose of {@code clip} at {@code time} into {@code out} (right arm first). A clip that is
     * mirrored gives each arm the other's bones turned over: the rotations about y and z and the position along x
     * change sign.
     */
    static void fill(float[] out, ClipFile.Clip clip, float time, boolean mirror) {
        for (int arm = 0; arm < 2; arm++) {
            boolean right = arm == 0;
            boolean fromRight = right != mirror;
            int at = HandClipRig.offset(right);
            bone(out, at, clip.bones().get(fromRight ? "right_arm" : "left_arm"), time, mirror);
            bone(out, at + 6, clip.bones().get(fromRight ? "itemgrip_right" : "itemgrip_left"), time, mirror);
        }
    }

    private static void bone(float[] out, int at, ClipFile.Bone bone, float time, boolean mirror) {
        if (bone == null) {
            return;
        }
        sample(bone.rotation(), time, out, at);
        sample(bone.position(), time, out, at + 3);
        if (mirror) {
            out[at + 1] = -out[at + 1];
            out[at + 2] = -out[at + 2];
            out[at + 3] = -out[at + 3];
        }
    }

    private static void sample(KeyChannel channel, float time, float[] out, int at) {
        if (channel != null) {
            channel.sample(time, out, at);
        }
    }

    // ---- the clips each action plays, by the names the clip files give them ----

    static String[] miningClips(Kind kind) {
        return switch (kind) {
            case EMPTY -> new String[] {"new_punch_start", "new_punch_loop", "new_punch_end"};
            case SWORD -> new String[] {"new_mining_st_start", "new_mining_st_loop", "new_mining_st_end"};
            case AXE -> new String[] {"new_mining_sideways_start", "new_mining_sideways_loop", "new_mining_sideways_end"};
            case SHOVEL -> new String[] {"new_mining_digging_start", "new_mining_digging_loop", "new_mining_digging_end"};
            case PICKAXE, HOE, OTHER ->
                new String[] {"new_mining_forward_start", "new_mining_forward_loop", "new_mining_forward_end"};
        };
    }

    static String attackClip(Kind kind, int combo, boolean critical) {
        if (kind == Kind.EMPTY) {
            return "new_punch_attack";
        }
        if (critical) {
            return "attack_critical";
        }
        int count = switch (kind) {
            case SWORD, HOE -> 3;
            case AXE, PICKAXE, SHOVEL -> 2;
            default -> 1;
        };
        return "attack_" + (combo % count + 1);
    }

    /** Start, loop and end clip of using an item, each {@code null} when the use does not have it. */
    static String[] useClips(Use use, boolean left) {
        return switch (use) {
            case EAT -> new String[] {"eat_start", "eat_loop", "eat_end"};
            case DRINK -> new String[] {"drink_start", "drink_loop", "drink_end"};
            case BOW -> new String[] {null, left ? "use_bow_left" : "use_bow_right", null};
            case SHIELD -> new String[] {null, "use_shield", null};
            case CROSSBOW -> new String[] {null, left ? "use_crossbow_left" : "use_crossbow_right", null};
            case NONE, OTHER -> new String[] {null, null, null};
        };
    }
}
