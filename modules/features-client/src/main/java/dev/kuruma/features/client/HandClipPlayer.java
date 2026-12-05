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
    enum Kind { EMPTY, SWORD, AXE, PICKAXE, SHOVEL, HOE, SPEAR, TRIDENT, MACE, SHEARS, FLINT, THROWN, ROD, OTHER }

    /** What using an item looks like. */
    enum Use { NONE, EAT, DRINK, BOW, SHIELD, CROSSBOW, HORN, TRIDENT, SPEAR, OTHER }

    /** How the player moves, which the arms follow when nothing else is playing. */
    enum Move {
        NONE, STAND, WALK, WALK_BACK, WALK_LEFT, WALK_RIGHT, SPRINT, SPRINT_LEFT, SPRINT_RIGHT, FALL, CLIMB,
        SWIM, SWIM_SURFACE, CRAWL, ROW, RIDE, RIDE_STILL
    }

    /** A single event that plays a clip once. */
    enum Moment { NONE, JUMP, LAND, MOUNT, CAST, REEL }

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
     * @param move how the player moves
     * @param moment an event of this frame that plays a clip once
     * @param usedTicks how many ticks the item in use has been used
     * @param inspecting the player asked to look at the item
     * @param sword which of the sword's two own looks the player asked for ({@link #SWORD_NONE},
     *     {@link #SWORD_REWORK}, {@link #SWORD_OLD}); only a sword has them
     */
    record Input(boolean swung, boolean mining, Use use, boolean useLeft, Kind kind, boolean critical,
                 boolean mainLeft, Move move, Moment moment, int usedTicks, boolean inspecting, int sword) {
        static final Input IDLE = new Input(false, false, Use.NONE, false, Kind.EMPTY, false, false);

        Input(boolean swung, boolean mining, Use use, boolean useLeft, Kind kind, boolean critical,
              boolean mainLeft) {
            this(swung, mining, use, useLeft, kind, critical, mainLeft, Move.NONE, Moment.NONE, 0, false, 0);
        }

        Input(boolean swung, boolean mining, Use use, boolean useLeft, Kind kind, boolean critical,
              boolean mainLeft, Move move, Moment moment, int usedTicks, boolean inspecting) {
            this(swung, mining, use, useLeft, kind, critical, mainLeft, move, moment, usedTicks, inspecting, 0);
        }
    }

    /** The sword's own looks: none, the reworked one (G in the reference), the classic one (J). */
    static final int SWORD_NONE = 0;
    static final int SWORD_REWORK = 1;
    static final int SWORD_OLD = 2;

    /** Where a clip's cues go: the name of the cue that is due. */
    @FunctionalInterface
    interface Cues {
        void cue(String name);
    }

    /** How long the arm's tuning takes to leave when a clip starts and to come back when it is over, seconds. */
    static final float TUNING_OUT = 0.18f;
    static final float TUNING_IN = 0.48f;

    private enum Phase {
        IDLE, ATTACK, MINE_START, MINE_LOOP, MINE_END, USE_START, USE_LOOP, USE_END, MOMENT, INSPECT, BASE
    }

    /** Ticks of use after which releasing a trident throws it, and a bow shoots. */
    static final int TRIDENT_CHARGE = 10;
    static final int BOW_CHARGE = 3;

    /** The clip drives both arms. */
    private static final int BOTH = -1;

    /** The shield's use clip: it moves both arms but leaves the other hand's item where it is. */
    private static final String SHIELD_USE = "use_shield";
    /** The trident's throw clips ({@code use_trident_throw}, with loyalty, with riptide): the item has left the hand. */
    private static final String TRIDENT_THROW = "use_trident_throw";

    /** How long one pose blends into the next when the clip changes, seconds. */
    static final float BLEND = 0.12f;

    private final float[] shown = new float[HandClipRig.ARM_VALUES * 2];
    private final float[] before = new float[HandClipRig.ARM_VALUES * 2];
    private final float[] current = new float[HandClipRig.ARM_VALUES * 2];
    private HandClipSet set;
    private Phase phase = Phase.IDLE;
    private ClipFile.Clip clip;
    private boolean mirrored;
    private int arm = BOTH;
    private boolean actingLeft;
    private double started;
    private double blendStarted = -1;
    private int combo;
    private Use useKind = Use.NONE;
    private int useStage;
    private int usedTicks;
    private boolean useLeft;
    private Kind actionKind = Kind.EMPTY;
    private Cues cues;
    /** Where the clip was at the last frame, in clip seconds, to find the cues that came since. */
    private float cueFrom = -1;
    private float clipTime;
    /** How far each arm's tuning is gone (0 whole, 1 gone), moved by time; right arm first. */
    private final float[] tuningAway = new float[2];
    private double lastNow = Double.NaN;

    /** Where the cues of the clips go ({@code null}: nowhere, and the cues are not looked for). */
    void setCues(Cues cues) {
        this.cues = cues;
    }

    /** Forgets what was playing: the arms are at rest. */
    void reset() {
        phase = Phase.IDLE;
        clip = null;
        blendStarted = -1;
        combo = 0;
        useKind = Use.NONE;
        useStage = 0;
        usedTicks = 0;
        cueFrom = -1;
        clipTime = 0;
        tuningAway[0] = 0;
        tuningAway[1] = 0;
        lastNow = Double.NaN;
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
            int stage = stageOf(in.use(), in.usedTicks());
            if (phase != Phase.USE_START && phase != Phase.USE_LOOP || useKind != in.use() || stage != useStage) {
                useKind = in.use();
                useStage = stage;
                useLeft = in.useLeft();
                String[] use = useClips(in.use(), in.useLeft(), stage);
                boolean start = has(use[0]);
                begin(now, start ? Phase.USE_START : Phase.USE_LOOP, start ? use[0] : use[1],
                    mirror && in.useLeft() && !isSided(in.use()), in.useLeft());
            }
            usedTicks = in.usedTicks();
        } else if (phase == Phase.USE_START || phase == Phase.USE_LOOP) {
            String[] use = useClips(useKind, useLeft, useStage);
            String release = releaseClip(useKind, useLeft, usedTicks);
            boolean useLeftBefore = useLeft;
            useKind = Use.NONE;
            useStage = 0;
            if (has(use[2])) {
                begin(now, Phase.USE_END, use[2], mirrored, actingLeft);
            } else if (has(release)) {
                begin(now, Phase.MOMENT, release, false, useLeftBefore);
            } else {
                begin(now, Phase.IDLE, null, false, false);
            }
        } else if (in.mining()) {
            if (phase != Phase.MINE_START && phase != Phase.MINE_LOOP) {
                actionKind = in.kind();
                String[] mining = miningClips(in.kind());
                boolean start = has(mining[0]);
                begin(now, start ? Phase.MINE_START : Phase.MINE_LOOP, start ? mining[0] : mining[1],
                    mirror && in.mainLeft(), in.mainLeft());
            }
        } else if (phase == Phase.MINE_START || phase == Phase.MINE_LOOP) {
            begin(now, Phase.MINE_END, miningClips(actionKind)[2], mirrored, actingLeft);
        } else if (in.swung() && !rod(in.moment()) && phase != Phase.USE_END && phase != Phase.MINE_END) {
            combo = phase == Phase.ATTACK ? combo + 1 : 0;
            String name = attackClip(in.kind(), combo, in.critical(), in.mainLeft());
            begin(now, Phase.ATTACK, name, mirror && in.mainLeft() && !isSidedAttack(in.kind()), in.mainLeft());
        } else if (in.moment() != Moment.NONE && has(momentClip(in.moment()))
            && (phase == Phase.IDLE || phase == Phase.BASE || phase == Phase.MOMENT || phase == Phase.INSPECT
                || phase == Phase.ATTACK && rod(in.moment()))) {
            begin(now, Phase.MOMENT, momentClip(in.moment()), false, in.mainLeft());
        } else if ((in.inspecting() || in.sword() != SWORD_NONE)
            && (phase == Phase.IDLE || phase == Phase.BASE || phase == Phase.INSPECT)) {
            if (phase != Phase.INSPECT) {
                begin(now, Phase.INSPECT, inspectClip(in.kind(), in.mainLeft(), set, in.sword()), false,
                    in.mainLeft());
            }
        } else if (phase == Phase.INSPECT) {
            begin(now, Phase.IDLE, null, false, false);
        }
        if (phase == Phase.IDLE || phase == Phase.BASE) {
            String want = baseClip(in.move(), mirror && in.mainLeft());
            String current = phase == Phase.BASE && clip != null ? clip.name() : null;
            if (!has(want)) {
                want = null;
            }
            if (!java.util.Objects.equals(want, current)) {
                begin(now, want == null ? Phase.IDLE : Phase.BASE, want, mirror && in.mainLeft(), in.mainLeft());
            }
        }
        pose(now, speed);
        moveTuning(now);
    }

    /**
     * How much of its tuning an arm shows (0 none, 1 whole): a clip that plays takes the tuning off the arm it moves (both
     * arms for a {@code dual_handed} clip) in {@link #TUNING_OUT} seconds, unless it carries {@code keep_arm_tuning} at that
     * moment, and it comes back over {@link #TUNING_IN} seconds (ADR-0386).
     */
    float tuningShown(int arm) {
        float away = tuningAway[arm];
        return 1.0f - away * away * (3.0f - 2.0f * away);
    }

    /** Whether the item of arm {@code arm} (0 right, 1 left) is not drawn: the playing clip hides the other hand's. */
    boolean itemHidden(int arm) {
        return clip != null && clip.hidesItem(clipTime) && arm == (actingLeft ? 0 : 1);
    }

    /**
     * The id of the item the playing clip puts in arm {@code arm}'s hand (0 right, 1 left; the sides of the screen), or
     * {@code null} when it names none ({@link dev.kuruma.api.anim.bedrock.ClipMarks}, ADR-0441). A mirrored clip puts it in the other hand.
     */
    String markedItem(int arm) {
        return clip == null ? null : clip.marks().item(mirrored ? 1 - arm : arm, clipTime);
    }

    /** Whether the playing clip leaves out the item of arm {@code arm}'s hand ({@code hide_<side>_switch_item}). */
    boolean markedHidden(int arm) {
        return clip != null && clip.marks().hidden(mirrored ? 1 - arm : arm, clipTime);
    }

    /** Whether the playing clip leaves out the arm of an empty off hand ({@code hide_offhand_if_empty}). */
    boolean offhandArmHidden() {
        return clip != null && clip.marks().offhandArmHidden(clipTime);
    }

    /** Whether the playing clip moves both arms, so that the off hand is drawn although the game would leave it out. */
    boolean bothArmsShown() {
        return clip != null && clip.dualHanded();
    }

    /**
     * Whether arm {@code arm}'s own item is out of sight because the clip needs that hand (ADR-0472): while an item is
     * used with a {@code dual_handed} clip, the other hand's item goes (both hands are on the bow, the crossbow, the
     * spear), except for the shield's clip, which leaves the other hand free; while the trident's throw plays, the
     * throwing hand is empty. An item a mark puts in the hand still shows; this only hides the hand's real one.
     */
    boolean baseItemHidden(int arm) {
        if (clip == null) {
            return false;
        }
        int acting = actingLeft ? 1 : 0;
        if (phase == Phase.USE_START || phase == Phase.USE_LOOP) {
            return clip.dualHanded() && arm != acting && !SHIELD_USE.equals(clip.name());
        }
        return phase == Phase.MOMENT && arm == acting && clip.name().startsWith(TRIDENT_THROW);
    }

    private void moveTuning(double now) {
        double dt = Double.isNaN(lastNow) ? 0 : Math.min(0.25, Math.max(0, now - lastNow));
        lastNow = now;
        for (int a = 0; a < 2; a++) {
            boolean takesIt = clip != null && !clip.keepsArmTuning(clipTime)
                && (clip.dualHanded() || arm == BOTH || arm == a);
            float target = takesIt ? 1.0f : 0.0f;
            float step = (float) (dt / (takesIt ? TUNING_OUT : TUNING_IN));
            float away = tuningAway[a];
            tuningAway[a] = target > away ? Math.min(target, away + step) : Math.max(target, away - step);
        }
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

    /** Casting and reeling the rod come with a swing of the hand, which they replace. */
    private static boolean rod(Moment moment) {
        return moment == Moment.CAST || moment == Moment.REEL;
    }

    /** Clips written once for each arm: they are named by the side and never mirrored. */
    private static boolean isSidedAttack(Kind kind) {
        return kind == Kind.SHEARS || kind == Kind.FLINT;
    }

    /** The spear's charge pose: it changes as the use goes on. */
    static int stageOf(Use use, int ticks) {
        if (use != Use.SPEAR) {
            return 0;
        }
        return ticks < 10 ? 0 : ticks < 25 ? 1 : 2;
    }

    private boolean has(String name) {
        return name != null && set != null && set.clip(name) != null;
    }

    private void begin(double now, Phase next, String name, boolean mirror, boolean left) {
        actingLeft = left;
        System.arraycopy(shown, 0, before, 0, shown.length);
        blendStarted = now;
        started = now;
        phase = next;
        ClipFile.Clip chosen = name == null || set == null ? null : set.clip(name);
        clip = chosen;
        mirrored = chosen != null && mirror;
        arm = armOf(chosen);
        cueFrom = -1.0e-4f;
        clipTime = 0;
        if (chosen == null && next != Phase.IDLE) {
            phase = Phase.IDLE;
        }
    }

    private void advance(double now, float speed) {
        if (clip == null || phase == Phase.IDLE) {
            return;
        }
        double length = clip.length() / (clip.speed() * speed);
        if (now - started < length || phase == Phase.MINE_LOOP || phase == Phase.USE_LOOP || phase == Phase.BASE) {
            return;
        }
        if (cues != null && clip.hasSounds()) {
            fireCues(clip, cueFrom, clip.length());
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

    private int armOf(ClipFile.Clip chosen) {
        return chosen == null || chosen.dualHanded() ? BOTH : actingLeft || chosen.name().endsWith("_left") ? 1 : 0;
    }

    private void next(double now, String name, Phase next) {
        ClipFile.Clip chosen = name == null || set == null ? null : set.clip(name);
        arm = armOf(chosen);
        started = now;
        phase = chosen == null ? Phase.IDLE : next;
        clip = chosen;
        cueFrom = -1.0e-4f;
        clipTime = 0;
    }

    private void pose(double now, float speed) {
        java.util.Arrays.fill(current, 0);
        if (clip != null) {
            double seconds = (now - started) * clip.speed() * speed;
            float time = clip.loop() && clip.length() > 0 ? (float) (seconds % clip.length())
                : (float) Math.min(seconds, clip.length());
            fill(current, clip, time, mirrored, arm);
            clipTime = time;
            if (cues != null && clip.hasSounds()) {
                fireCues(clip, cueFrom, time);
            }
            cueFrom = time;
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

    /** Sends the cues in ({@code from}, {@code to}] to {@link #cues}; a loop that came round gives the end and then the start. */
    private void fireCues(ClipFile.Clip played, float from, float to) {
        float[] times = played.soundTimes();
        String[] names = played.soundNames();
        boolean wrapped = to < from;
        for (int i = 0; i < times.length; i++) {
            float at = times[i];
            boolean due = wrapped ? at > from || at <= to : at > from && at <= to;
            if (due) {
                cues.cue(names[i]);
            }
        }
    }

    /**
     * Writes both arms' pose of {@code clip} at {@code time} into {@code out} (right arm first). A clip that is
     * mirrored gives each arm the other's bones turned over: the rotations about y and z and the position along x
     * change sign.
     */
    static void fill(float[] out, ClipFile.Clip clip, float time, boolean mirror) {
        fill(out, clip, time, mirror, BOTH);
    }

    /** As {@link #fill(float[], ClipFile.Clip, float, boolean)}, for one arm only (0 right, 1 left) or both ({@code -1}). */
    static void fill(float[] out, ClipFile.Clip clip, float time, boolean mirror, int only) {
        for (int arm = 0; arm < 2; arm++) {
            if (only != BOTH && only != arm) {
                continue;
            }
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
            case PICKAXE, HOE, SPEAR, TRIDENT, MACE, SHEARS, FLINT, THROWN, ROD, OTHER ->
                new String[] {"new_mining_forward_start", "new_mining_forward_loop", "new_mining_forward_end"};
        };
    }

    static String attackClip(Kind kind, int combo, boolean critical, boolean left) {
        switch (kind) {
            case EMPTY:
                return "new_punch_attack";
            case SPEAR:
                return "attack_spear_v2";
            case TRIDENT:
                return "attack_3";
            case MACE:
                return "attack_mace";
            case SHEARS:
                return left ? "shears_left" : "shears_right";
            case FLINT:
                return left ? "set_fire_left" : "set_fire_right";
            case THROWN:
                return "throw_item";
            default:
                break;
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

    /**
     * Whether using an item plays a clip. The shield's does not (ADR-0480): the game draws the shield hand and raises
     * the shield itself, and the other hand goes on with its own clip; the set's {@code use_shield} turned both arms a
     * quarter round, which showed the shield edge-on.
     */
    static boolean playsClip(Use use) {
        return use != Use.SHIELD;
    }

    /** Start, loop and end clip of using an item, each {@code null} when the use does not have it. */
    static String[] useClips(Use use, boolean left) {
        return useClips(use, left, 0);
    }

    /** As {@link #useClips(Use, boolean)}, with the stage of a charge that has stages (the spear's). */
    static String[] useClips(Use use, boolean left, int stage) {
        return switch (use) {
            case HORN -> new String[] {null, "use_horn", null};
            case TRIDENT -> new String[] {null, "use_trident", null};
            case SPEAR -> new String[] {null, "use_spear_pose_" + (stage + 1), null};
            case EAT -> new String[] {"eat_start", "eat_loop", "eat_end"};
            case DRINK -> new String[] {"drink_start", "drink_loop", "drink_end"};
            case BOW -> new String[] {null, left ? "use_bow_left" : "use_bow_right", null};
            case SHIELD -> new String[] {null, "use_shield", null};
            case CROSSBOW -> new String[] {null, left ? "use_crossbow_left" : "use_crossbow_right", null};
            case NONE, OTHER -> new String[] {null, null, null};
        };
    }

    /** The clip that plays once when a charged use is let go, or {@code null}. */
    static String releaseClip(Use use, boolean left, int ticks) {
        if (use == Use.TRIDENT && ticks >= TRIDENT_CHARGE) {
            return "use_trident_throw";
        }
        if (use == Use.BOW && ticks >= BOW_CHARGE) {
            return left ? "use_bow_shoot_left" : "use_bow_shoot_right";
        }
        return null;
    }

    /** The clip a single event plays. */
    static String momentClip(Moment moment) {
        return switch (moment) {
            case JUMP -> "handanim_moves_jump";
            case LAND -> "handanim_moves_land";
            case MOUNT -> "newhorse_riding_mount";
            case CAST -> "throw_fishing_rod";
            case REEL -> "pull_fishing_rod";
            case NONE -> null;
        };
    }

    /** The clip that loops while the player moves in a way, written for the right arm; {@code swap} turns left to right. */
    static String baseClip(Move move, boolean swap) {
        return switch (move) {
            case NONE -> null;
            case STAND -> "disable_handanim_moves_idle";
            case WALK -> "disable_handanim_moves_walk";
            case WALK_BACK -> "disable_handanim_moves_walk_backward";
            case WALK_LEFT -> swap ? "disable_handanim_moves_walk_right" : "disable_handanim_moves_walk_left";
            case WALK_RIGHT -> swap ? "disable_handanim_moves_walk_left" : "disable_handanim_moves_walk_right";
            case SPRINT -> "handanim_moves_sprint";
            case SPRINT_LEFT -> swap ? "handanim_moves_sprint_right" : "handanim_moves_sprint_left";
            case SPRINT_RIGHT -> swap ? "handanim_moves_sprint_left" : "handanim_moves_sprint_right";
            case FALL -> "disable_handanim_moves_fall";
            case CLIMB -> "climb";
            case SWIM -> "swiming";
            case SWIM_SURFACE -> "swiming_above";
            case CRAWL -> "crawl";
            case ROW -> "rowing";
            case RIDE -> "newhorse_riding_loop";
            case RIDE_STILL -> "newhorse_riding_idle";
        };
    }

    /** The clip of looking at the item in the hand; the sided ones are named by the main arm. */
    static String inspectClip(Kind kind, boolean mainLeft, HandClipSet set) {
        return inspectClip(kind, mainLeft, set, SWORD_NONE);
    }

    /**
     * As {@link #inspectClip(Kind, boolean, HandClipSet)}: a sword has two looks of its own ({@code sword}), the reworked
     * one named by the main arm and the classic one with no side; with none asked for it looks like any other item.
     */
    static String inspectClip(Kind kind, boolean mainLeft, HandClipSet set, int sword) {
        String side = mainLeft ? "left" : "right";
        if (kind == Kind.SWORD && sword == SWORD_OLD && set != null && set.clip("sword_inspect_old") != null) {
            return "sword_inspect_old";
        }
        String name = switch (kind) {
            case SWORD -> sword == SWORD_REWORK ? "sword_inspect_rework_" + side : "new_inspect_" + side;
            case PICKAXE -> "new_inspect_pickaxe_" + side;
            case SPEAR, TRIDENT -> "new_inspect_spear";
            default -> "new_inspect_" + side;
        };
        return set != null && set.clip(name) != null ? name : "new_inspect_" + side;
    }
}
