package dev.kuruma.menu.screens.style2;

import java.util.Random;

/**
 * The falling blocks game of style 2's games screen (ADR-0235), without any drawing: a 10 by 20
 * board, seven pieces, a preview of the next, soft and hard drops, line clears that score
 * 100, 300, 500 or 800 times the level, a level every ten lines and a drop interval that shrinks by
 * 0.08 s a level down to 0.05 s.
 */
final class TetrisGame {

    static final int COLS = 10;
    static final int ROWS = 20;

    /** I, O, T, S, Z, J, L: the squares of each piece's box, row after row (# is a square). */
    private static final String[] BOXES = {
        "....####........",
        "####",
        ".#.###...",
        ".####....",
        "##..##...",
        "#..###...",
        "..####..."
    };
    private static final int[] LINE_POINTS = {0, 100, 300, 500, 800};

    private final Random random;
    /** Settled squares by row * COLS + column: 0 empty, else the piece number plus one. */
    private byte[] board = new byte[ROWS * COLS];
    private int piece;
    private int rotation;
    private int pieceX;
    private int pieceY;
    private int next;
    private int score;
    private int level;
    private int lines;
    private boolean over;
    private float interval;
    private float clock;

    TetrisGame(Random random) {
        this.random = random;
        restart();
    }

    void restart() {
        java.util.Arrays.fill(board, (byte) 0);
        score = 0;
        level = 1;
        lines = 0;
        over = false;
        interval = 1.0f;
        clock = 0;
        next = random.nextInt(BOXES.length);
        spawn();
    }

    private void spawn() {
        piece = next;
        next = random.nextInt(BOXES.length);
        rotation = 0;
        pieceX = COLS / 2 - side(piece) / 2;
        pieceY = 0;
        over = !fits(piece, 0, pieceX, 0);
    }

    private static int side(int piece) {
        return (int) Math.sqrt(BOXES[piece].length());
    }

    /** The squares of {@code piece} turned {@code turns} quarter turns clockwise, as a box of rows. */
    static int[][] shape(int piece, int turns) {
        int n = side(piece);
        int[][] box = new int[n][n];
        for (int index = 0; index < n * n; index++) {
            if (BOXES[piece].charAt(index) != '#') {
                continue;
            }
            int row = index / n;
            int column = index % n;
            for (int quarter = turns & 3; quarter > 0; quarter--) {
                int turned = row;
                row = column;
                column = n - 1 - turned;
            }
            box[row][column] = 1;
        }
        return box;
    }

    private boolean fits(int piece, int turns, int x, int y) {
        int[][] box = shape(piece, turns);
        for (int index = 0; index < box.length * box.length; index++) {
            if (box[index / box.length][index % box.length] == 0) {
                continue;
            }
            int column = x + index % box.length;
            int row = y + index / box.length;
            boolean outside = column < 0 || column >= COLS || row >= ROWS;
            if (outside || row >= 0 && board[row * COLS + column] != 0) {
                return false;
            }
        }
        return true;
    }

    private void lock() {
        int[][] box = shape(piece, rotation);
        for (int row = 0; row < box.length; row++) {
            for (int column = 0; column < box.length; column++) {
                int x = pieceX + column;
                int y = pieceY + row;
                if (box[row][column] != 0 && x >= 0 && x < COLS && y >= 0 && y < ROWS) {
                    board[y * COLS + x] = (byte) (piece + 1);
                }
            }
        }
        sweep();
        spawn();
    }

    /** Removes the full rows by moving the others down over them, and scores them. */
    private void sweep() {
        int target = ROWS - 1;
        int cleared = 0;
        for (int row = ROWS - 1; row >= 0; row--) {
            int filled = 0;
            for (int column = 0; column < COLS; column++) {
                if (board[row * COLS + column] != 0) {
                    filled++;
                }
            }
            if (filled == COLS) {
                cleared++;
                continue;
            }
            if (target != row) {
                System.arraycopy(board, row * COLS, board, target * COLS, COLS);
            }
            target--;
        }
        java.util.Arrays.fill(board, 0, (target + 1) * COLS, (byte) 0);
        if (cleared == 0) {
            return;
        }
        score += LINE_POINTS[Math.min(cleared, 4)] * level;
        lines += cleared;
        level = 1 + lines / 10;
        interval = Math.max(0.05f, 1.0f - 0.08f * (level - 1));
    }

    /** Lets {@code seconds} pass: the piece falls one row each time the interval is up. */
    void advance(float seconds) {
        if (over) {
            return;
        }
        clock += seconds;
        if (clock >= interval) {
            clock = 0;
            step();
        }
    }

    private void step() {
        if (fits(piece, rotation, pieceX, pieceY + 1)) {
            pieceY++;
        } else {
            lock();
        }
    }

    void left() {
        if (!over && fits(piece, rotation, pieceX - 1, pieceY)) {
            pieceX--;
        }
    }

    void right() {
        if (!over && fits(piece, rotation, pieceX + 1, pieceY)) {
            pieceX++;
        }
    }

    /** One row down by hand; no points. */
    void down() {
        if (!over && fits(piece, rotation, pieceX, pieceY + 1)) {
            pieceY++;
        }
    }

    void turn() {
        int turned = (rotation + 1) & 3;
        if (!over && fits(piece, turned, pieceX, pieceY)) {
            rotation = turned;
        }
    }

    /** Drops the piece to the floor, two points a row, and settles it. */
    void drop() {
        if (over) {
            return;
        }
        while (fits(piece, rotation, pieceX, pieceY + 1)) {
            pieceY++;
            score += 2;
        }
        lock();
    }

    /** The row the piece would settle on. */
    int landingRow() {
        int y = pieceY;
        while (fits(piece, rotation, pieceX, y + 1)) {
            y++;
        }
        return y;
    }

    int cell(int row, int column) {
        return board[row * COLS + column];
    }

    int piece() {
        return piece;
    }

    int rotation() {
        return rotation;
    }

    int pieceX() {
        return pieceX;
    }

    int pieceY() {
        return pieceY;
    }

    int next() {
        return next;
    }

    int score() {
        return score;
    }

    int level() {
        return level;
    }

    int lines() {
        return lines;
    }

    boolean over() {
        return over;
    }

    float interval() {
        return interval;
    }
}
