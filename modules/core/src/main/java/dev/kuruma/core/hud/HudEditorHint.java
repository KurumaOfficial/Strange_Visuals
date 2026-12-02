package dev.kuruma.core.hud;

import java.util.List;

/**
 * Where the layout editor's hint line goes: the first row from the top, under the layout switch, that no element
 * covers (ADR-0337). The hint is one line the width of the screen's middle; an element placed at the top, such as the
 * armour panel, used to lie under its words.
 */
final class HudEditorHint {

    /** Free space kept between the hint and an element, in pixels. */
    static final int MARGIN = 2;

    private HudEditorHint() {
    }

    /**
     * The top of the hint line: the smallest {@code y} from {@code top} such that the band {@code left..right} by
     * {@code y..y + height} (with {@link #MARGIN} round it) crosses none of {@code boxes}, each {x, y, width, height};
     * the end must stay above {@code bottom}. {@code top} when no row is free, so the hint is drawn where it always was.
     */
    static int row(int top, int bottom, int height, int left, int right, List<int[]> boxes) {
        int y = top;
        while (y + height <= bottom) {
            int blocker = blockerEnd(y, height, left, right, boxes);
            if (blocker < 0) {
                return y;
            }
            y = blocker;
        }
        return top;
    }

    /** The bottom edge, with the margin, of the lowest element the band at {@code y} crosses; -1 when it crosses none. */
    private static int blockerEnd(int y, int height, int left, int right, List<int[]> boxes) {
        int end = -1;
        for (int[] box : boxes) {
            boolean across = box[0] < right + MARGIN && box[0] + box[2] > left - MARGIN;
            boolean level = box[1] < y + height + MARGIN && box[1] + box[3] > y - MARGIN;
            if (across && level) {
                end = Math.max(end, box[1] + box[3] + MARGIN);
            }
        }
        return end;
    }
}
