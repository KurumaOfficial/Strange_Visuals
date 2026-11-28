package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.core.hud.HudEditing.Move;
import org.junit.jupiter.api.Test;

class HudEditingTest {

    @Test
    void aMoveIsTakenBackAndPutAgainInOrder() {
        HudEditing editing = new HudEditing();
        editing.push(new Move("a", 0, 0, 10, 10));
        editing.push(new Move("b", 5, 5, 20, 20));
        assertEquals("b", editing.undo().id());
        assertEquals("a", editing.undo().id());
        assertNull(editing.undo());
        assertEquals("a", editing.redo().id());
        assertEquals("b", editing.redo().id());
        assertNull(editing.redo());
    }

    @Test
    void aNewMoveEndsWhatCouldBePutAgain() {
        HudEditing editing = new HudEditing();
        editing.push(new Move("a", 0, 0, 10, 10));
        editing.undo();
        assertTrue(editing.canRedo());
        editing.push(new Move("b", 1, 1, 2, 2));
        assertFalse(editing.canRedo());
    }

    @Test
    void aMoveThatWentNowhereIsNotKept() {
        HudEditing editing = new HudEditing();
        editing.push(new Move("a", 4, 4, 4, 4));
        assertFalse(editing.canUndo());
    }

    @Test
    void theHistoryKeepsTheLatestMovesOnly() {
        HudEditing editing = new HudEditing();
        for (int i = 0; i < HudEditing.LIMIT + 10; i++) {
            editing.push(new Move("m" + i, 0, 0, i + 1, 0));
        }
        int taken = 0;
        String last = null;
        for (var move = editing.undo(); move != null; move = editing.undo()) {
            taken++;
            last = move.id();
        }
        assertEquals(HudEditing.LIMIT, taken);
        assertEquals("m10", last);
    }

    @Test
    void thePositionSnapsToTheNearestGridLineInsideTheScreen() {
        assertEquals(0, HudEditing.snap(3, 100));
        assertEquals(8, HudEditing.snap(4, 100));
        assertEquals(16, HudEditing.snap(13, 100));
        assertEquals(0, HudEditing.snap(-20, 100));
        assertEquals(96, HudEditing.snap(99, 100));
        assertEquals(100, HudEditing.snap(130, 100), "the far edge, not a line outside it");
        assertEquals(0, HudEditing.snap(50, -5));
    }
}
