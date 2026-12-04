package dev.kuruma.api.anim.bedrock;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The timeline marks of a hand clip that change what the hands show (ADR-0441): the item a hand holds for the time of the
 * clip, a hand whose item is hidden, and the off hand's arm that is not drawn while the off hand is empty.
 *
 * <ul>
 *   <li>{@code left_switch_item_<id>} / {@code right_switch_item_<id>}: that hand holds item {@code id};</li>
 *   <li>{@code hide_left_switch_item_<any>} / {@code hide_right_switch_item_<any>}: that hand's item is not drawn;</li>
 *   <li>{@code show_left_switch_item} / {@code show_right_switch_item}: the hand's own item is drawn again, and
 *       {@code show_<side>_switch_item_<id>}: it holds {@code id} (a blank or {@code *} suffix names none);</li>
 *   <li>{@code hide_offhand_if_empty} / {@code show_offhand_if_empty}: the arm of an empty off hand is left out or drawn.</li>
 * </ul>
 *
 * <p>{@code left} and {@code right} are the sides of the screen. The marks are read once; the state at a time is found by
 * a scan of a handful of entries and allocates nothing. The marks of one entry apply in the order the entry's text gives,
 * except that the items it names are set before its hides and shows; the state at a time is the state after the last
 * entry at or before it.
 */
public final class ClipMarks {

    public static final int RIGHT = 0;
    public static final int LEFT = 1;

    /** No marks. */
    public static final ClipMarks NONE = new ClipMarks(new float[0], new String[2][0], new boolean[2][0], new boolean[0]);

    private static final String LEFT_ITEM = "left_switch_item_";
    private static final String RIGHT_ITEM = "right_switch_item_";
    private static final String HIDE_LEFT = "hide_left_switch_item_";
    private static final String HIDE_RIGHT = "hide_right_switch_item_";
    private static final String SHOW_LEFT = "show_left_switch_item";
    private static final String SHOW_RIGHT = "show_right_switch_item";
    private static final String HIDE_OFFHAND = "hide_offhand_if_empty";
    private static final String SHOW_OFFHAND = "show_offhand_if_empty";

    private final float[] times;
    /** Per side, per entry: the item id held, or {@code null}. */
    private final String[][] items;
    /** Per side, per entry: the hand's item is not drawn. */
    private final boolean[][] hidden;
    private final boolean[] offhandArmHidden;

    private ClipMarks(float[] times, String[][] items, boolean[][] hidden, boolean[] offhandArmHidden) {
        this.times = times;
        this.items = items;
        this.hidden = hidden;
        this.offhandArmHidden = offhandArmHidden;
    }

    /** Whether the clip has any of these marks. */
    public boolean any() {
        return times.length > 0;
    }

    /** The id of the item that hand {@code side} ({@link #RIGHT}, {@link #LEFT}) holds at clip time {@code time}, or {@code null}. */
    public String item(int side, float time) {
        int at = at(time);
        return at < 0 ? null : items[side][at];
    }

    /** Whether hand {@code side}'s item is not drawn at clip time {@code time}. */
    public boolean hidden(int side, float time) {
        int at = at(time);
        return at >= 0 && hidden[side][at];
    }

    /** Whether an empty off hand's arm is left out at clip time {@code time}. */
    public boolean offhandArmHidden(float time) {
        int at = at(time);
        return at >= 0 && offhandArmHidden[at];
    }

    private int at(float time) {
        for (int i = times.length - 1; i >= 0; i--) {
            if (times[i] <= time) {
                return i;
            }
        }
        return -1;
    }

    /** Reads the marks of an animation's {@code timeline}; a timeline without them gives {@link #NONE}. */
    static ClipMarks read(JsonElement timeline) {
        if (timeline == null || !timeline.isJsonObject()) {
            return NONE;
        }
        List<Map.Entry<Float, String>> entries = new ArrayList<>();
        for (var entry : timeline.getAsJsonObject().entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) {
                continue;
            }
            try {
                entries.add(Map.entry(Float.parseFloat(entry.getKey()), entry.getValue().getAsString()));
            } catch (NumberFormatException notTime) {
                // an entry that is not at a time is not a mark
            }
        }
        entries.sort(Map.Entry.comparingByKey());
        List<Float> kept = new ArrayList<>();
        List<String[]> itemRows = new ArrayList<>();
        List<boolean[]> hiddenRows = new ArrayList<>();
        List<Boolean> offhandRows = new ArrayList<>();
        String[] item = new String[2];
        boolean[] gone = new boolean[2];
        boolean offhand = false;
        for (var entry : entries) {
            String[] tokens = entry.getValue().toLowerCase(java.util.Locale.ROOT).split(";");
            boolean touched = false;
            for (String token : tokens) {
                String name = token.trim();
                if (name.startsWith(LEFT_ITEM)) {
                    item[LEFT] = id(name.substring(LEFT_ITEM.length()));
                    gone[LEFT] = false;
                    touched = true;
                } else if (name.startsWith(RIGHT_ITEM)) {
                    item[RIGHT] = id(name.substring(RIGHT_ITEM.length()));
                    gone[RIGHT] = false;
                    touched = true;
                }
            }
            boolean hide = false;
            boolean show = false;
            for (String token : tokens) {
                String name = token.trim();
                if (name.startsWith(HIDE_LEFT)) {
                    item[LEFT] = null;
                    gone[LEFT] = true;
                    touched = true;
                } else if (name.startsWith(HIDE_RIGHT)) {
                    item[RIGHT] = null;
                    gone[RIGHT] = true;
                    touched = true;
                } else if (name.startsWith(SHOW_LEFT)) {
                    item[LEFT] = id(name.substring(SHOW_LEFT.length()).replaceFirst("^_", ""));
                    gone[LEFT] = false;
                    touched = true;
                } else if (name.startsWith(SHOW_RIGHT)) {
                    item[RIGHT] = id(name.substring(SHOW_RIGHT.length()).replaceFirst("^_", ""));
                    gone[RIGHT] = false;
                    touched = true;
                } else if (name.equals(HIDE_OFFHAND)) {
                    hide = true;
                } else if (name.equals(SHOW_OFFHAND)) {
                    show = true;
                }
            }
            if (hide || show) {
                // At the same time a show wins over a hide: the arm is hidden only when the hide is the later mark.
                offhand = hide && !show;
                touched = true;
            }
            if (touched) {
                kept.add(entry.getKey());
                itemRows.add(item.clone());
                hiddenRows.add(gone.clone());
                offhandRows.add(offhand);
            }
        }
        if (kept.isEmpty()) {
            return NONE;
        }
        int n = kept.size();
        float[] times = new float[n];
        String[][] items = new String[2][n];
        boolean[][] hidden = new boolean[2][n];
        boolean[] offhands = new boolean[n];
        for (int i = 0; i < n; i++) {
            times[i] = kept.get(i);
            for (int side = 0; side < 2; side++) {
                items[side][i] = itemRows.get(i)[side];
                hidden[side][i] = hiddenRows.get(i)[side];
            }
            offhands[i] = offhandRows.get(i);
        }
        return new ClipMarks(times, items, hidden, offhands);
    }

    /** An item id from a mark's suffix; blank and {@code *} name no item. */
    private static String id(String suffix) {
        String trimmed = suffix.trim();
        return trimmed.isEmpty() || trimmed.equals("*") ? null : trimmed.intern();
    }
}
