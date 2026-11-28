package dev.kuruma.render.hud;

import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.hud.KeystrokesView.Key;

/**
 * Where the keys of Keystrokes go, for every layout: three square cells {@code cell} across and
 * {@code gap} apart make a row; W in the middle of the first row, A, S and D under it, the mouse
 * buttons each half of the next row, the space bar across the last, {@code spaceHeight} high. Rows
 * that are hidden take no room.
 */
public record KeystrokesGrid(float cell, float gap, float spaceHeight) {

    private static final String[] CPS = new String[64];

    /** "{@code clicks} CPS", built once per count. Render thread only. */
    public static String cpsText(int clicks) {
        int count = Math.max(clicks, 0);
        if (count >= CPS.length) {
            return count + " CPS";
        }
        String text = CPS[count];
        if (text == null) {
            text = count + " CPS";
            CPS[count] = text;
        }
        return text;
    }

    /** Width of a row. */
    public float width() {
        return 3 * cell + 2 * gap;
    }

    /** Height of the rows shown. */
    public float height(KeystrokesView view) {
        int rows = view.rows();
        float height = rows * cell + (rows - 1) * gap;
        return view.space() ? height - cell + spaceHeight : height;
    }

    /** Left of {@code key}. */
    public float x(Key key) {
        if (key.mouse()) {
            return key == Key.ATTACK ? 0 : (width() + gap) / 2;
        }
        return key == Key.JUMP ? 0 : key.column * (cell + gap);
    }

    /** Top of {@code key} among the rows shown. */
    public float y(KeystrokesView view, Key key) {
        int row = key == Key.JUMP && !view.mouseButtons() ? key.row - 1 : key.row;
        return row * (cell + gap);
    }

    public float width(Key key) {
        if (key.mouse()) {
            return (width() - gap) / 2;
        }
        return key == Key.JUMP ? width() : cell;
    }

    public float height(Key key) {
        return key == Key.JUMP ? spaceHeight : cell;
    }
}
