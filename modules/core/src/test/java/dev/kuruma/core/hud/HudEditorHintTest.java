package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HudEditorHintTest {

    private static final int TOP = 21;
    private static final int HEIGHT = 9;
    /** A 960 by 540 screen (GUI scale 2 on 1920 by 1080), the hint 280 wide and centred. */
    private static final int LEFT = 340;
    private static final int RIGHT = 620;
    private static final int BOTTOM = 540;

    private static int row(List<int[]> boxes) {
        return HudEditorHint.row(TOP, BOTTOM, HEIGHT, LEFT, RIGHT, boxes);
    }

    @Test
    void anEmptyScreenKeepsTheHintUnderTheSwitch() {
        assertEquals(TOP, row(List.of()));
    }

    @Test
    void theArmourPanelAtItsDefaultPlaceMovesTheHintBelowIt() {
        int[] armour = {570, 10, 100, 30};
        int y = row(List.of(armour));
        assertEquals(10 + 30 + HudEditorHint.MARGIN, y);
        assertTrue(y >= armour[1] + armour[3]);
    }

    @Test
    void elementsBesideTheHintLeaveItWhereItIs() {
        assertEquals(TOP, row(List.of(new int[] {0, 0, 200, 60}, new int[] {700, 10, 100, 30})));
    }

    @Test
    void anElementTouchingNeitherEdgeOfTheBandIsIgnored() {
        assertEquals(TOP, row(List.of(new int[] {400, 100, 50, 20})));
    }

    @Test
    void stackedElementsPushTheHintBelowTheLowestOfThem() {
        int y = row(List.of(new int[] {350, 8, 80, 20}, new int[] {450, 26, 80, 20}, new int[] {560, 12, 40, 40}));
        assertEquals(52 + HudEditorHint.MARGIN, y);
    }

    @Test
    void withNoFreeRowTheHintStaysUnderTheSwitch() {
        assertEquals(TOP, row(List.of(new int[] {0, 0, 960, 540})));
    }
}
