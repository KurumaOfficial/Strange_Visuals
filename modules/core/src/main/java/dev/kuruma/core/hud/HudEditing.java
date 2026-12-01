package dev.kuruma.core.hud;

import java.util.ArrayDeque;

/**
 * The layout editor's own rules apart from the drawing: the grid the elements snap to, and the history
 * of moves that Ctrl+Z takes back and Ctrl+Y puts again (ADR-0253). Positions are the stored ones, in
 * GUI units.
 */
final class HudEditing {

    /** The side of a grid cell, GUI units. */
    static final int GRID = 8;
    /** How many moves the history keeps. */
    static final int LIMIT = 64;

    /** An element moved from one place to another. */
    record Move(String id, int fromX, int fromY, int toX, int toY) {
    }

    private final ArrayDeque<Move> undone = new ArrayDeque<>();
    private final ArrayDeque<Move> redone = new ArrayDeque<>();

    /** Remembers a move; one that went nowhere is not a move. A new move ends what could be put again. */
    void push(Move move) {
        if (move.fromX == move.toX && move.fromY == move.toY) {
            return;
        }
        undone.addFirst(move);
        if (undone.size() > LIMIT) {
            undone.removeLast();
        }
        redone.clear();
    }

    /** The move to take back, or {@code null}; it can then be put again. */
    Move undo() {
        Move move = undone.pollFirst();
        if (move != null) {
            redone.addFirst(move);
        }
        return move;
    }

    /** The move to put again, or {@code null}; it can then be taken back. */
    Move redo() {
        Move move = redone.pollFirst();
        if (move != null) {
            undone.addFirst(move);
        }
        return move;
    }

    boolean canUndo() {
        return !undone.isEmpty();
    }

    boolean canRedo() {
        return !redone.isEmpty();
    }

    /** The nearest grid line to {@code value}, kept in 0..{@code max}. */
    static int snap(int value, int max) {
        return Math.clamp(Math.round(value / (float) GRID) * GRID, 0, Math.max(0, max));
    }
}
