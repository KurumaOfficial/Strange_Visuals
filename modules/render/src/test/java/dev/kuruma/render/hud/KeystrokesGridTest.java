package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.hud.KeystrokesView.Key;
import org.junit.jupiter.api.Test;

class KeystrokesGridTest {

    private static KeystrokesView view(boolean mouse, boolean space) {
        return new KeystrokesView() {
            @Override
            public void frame(long nowMillis) {
            }

            @Override
            public float pressed(Key key) {
                return 0;
            }

            @Override
            public String label(Key key) {
                return "";
            }

            @Override
            public boolean mouseButtons() {
                return mouse;
            }

            @Override
            public boolean showCps() {
                return mouse;
            }

            @Override
            public boolean space() {
                return space;
            }

            @Override
            public int cps(Key key) {
                return 0;
            }

            @Override
            public float scale() {
                return 1;
            }
        };
    }

    @Test
    void keysSitOnThreeCellsAndTheMouseButtonsHalveTheirRow() {
        var grid = new KeystrokesGrid(20, 2, 10);
        var all = view(true, true);
        assertEquals(64, grid.width());
        assertEquals(22, grid.x(Key.FORWARD));
        assertEquals(0, grid.y(all, Key.FORWARD));
        assertEquals(44, grid.x(Key.RIGHT));
        assertEquals(22, grid.y(all, Key.RIGHT));
        assertEquals(31, grid.width(Key.ATTACK));
        assertEquals(33, grid.x(Key.USE));
        assertEquals(grid.width(), grid.x(Key.USE) + grid.width(Key.USE));
        assertEquals(66, grid.y(all, Key.JUMP));
        assertEquals(76, grid.height(all));
    }

    @Test
    void hiddenRowsTakeNoRoom() {
        var grid = new KeystrokesGrid(20, 2, 10);
        assertEquals(54, grid.height(view(false, true)));
        assertEquals(44, grid.y(view(false, true), Key.JUMP));
        assertEquals(64, grid.height(view(true, false)));
        assertEquals(42, grid.height(view(false, false)));
    }

    @Test
    void theClicksTextIsBuiltOncePerCount() {
        assertEquals("7 CPS", KeystrokesGrid.cpsText(7));
        assertSame(KeystrokesGrid.cpsText(7), KeystrokesGrid.cpsText(7));
        assertEquals("0 CPS", KeystrokesGrid.cpsText(-3));
        assertEquals("120 CPS", KeystrokesGrid.cpsText(120));
    }
}
