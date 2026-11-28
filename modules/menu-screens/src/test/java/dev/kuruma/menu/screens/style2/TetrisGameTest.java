package dev.kuruma.menu.screens.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TetrisGameTest {

    /** A random whose every draw is the same piece, so that a test knows what falls. */
    @SuppressWarnings("serial")
    private static final class Fixed extends Random {
        private final int piece;

        Fixed(int piece) {
            this.piece = piece;
        }

        @Override
        public int nextInt(int bound) {
            return piece;
        }
    }

    @Test
    void aFreshGameHasAPieceAtTheTopMiddleAndAnEmptyBoard() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        assertEquals(1, game.piece());
        assertEquals(4, game.pieceX());
        assertEquals(0, game.pieceY());
        assertEquals(1, game.level());
        assertEquals(0, game.score());
        for (int r = 0; r < TetrisGame.ROWS; r++) {
            for (int c = 0; c < TetrisGame.COLS; c++) {
                assertEquals(0, game.cell(r, c));
            }
        }
    }

    @Test
    void aPieceFallsOneRowEachSecondAtLevelOne() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        game.advance(0.5f);
        assertEquals(0, game.pieceY());
        game.advance(0.5f);
        assertEquals(1, game.pieceY());
    }

    @Test
    void theSquareStopsAtTheWallsAndTheFloor() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        for (int i = 0; i < 20; i++) {
            game.left();
        }
        assertEquals(0, game.pieceX());
        for (int i = 0; i < 20; i++) {
            game.right();
        }
        assertEquals(8, game.pieceX());
        assertEquals(18, game.landingRow());
    }

    @Test
    void aHardDropScoresTwoPointsARowAndSettlesThePiece() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        game.drop();
        assertEquals(36, game.score());
        assertEquals(2, game.cell(19, 4));
        assertEquals(2, game.cell(18, 5));
        assertEquals(0, game.pieceY());
    }

    @Test
    void aFullRowClearsAndScoresByTheLevel() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        // Five squares side by side fill the two bottom rows: ten columns of two rows.
        for (int i = 0; i < 5; i++) {
            while (game.pieceX() > i * 2) {
                game.left();
            }
            while (game.pieceX() < i * 2) {
                game.right();
            }
            game.drop();
        }
        assertEquals(2, game.lines());
        assertEquals(36 * 5 + 300, game.score());
        for (int r = 0; r < TetrisGame.ROWS; r++) {
            for (int c = 0; c < TetrisGame.COLS; c++) {
                assertEquals(0, game.cell(r, c));
            }
        }
    }

    @Test
    void aLevelComesEveryTenLinesAndTheDropGetsFaster() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        assertEquals(1.0f, game.interval());
        // Ten rows of five squares each clear ten lines.
        for (int row = 0; row < 5; row++) {
            for (int i = 0; i < 5; i++) {
                while (game.pieceX() > i * 2) {
                    game.left();
                }
                while (game.pieceX() < i * 2) {
                    game.right();
                }
                game.drop();
            }
        }
        assertEquals(10, game.lines());
        assertEquals(2, game.level());
        assertEquals(0.92f, game.interval(), 1e-6f);
    }

    @Test
    void theBoardFillingToTheTopEndsTheGame() {
        TetrisGame game = new TetrisGame(new Fixed(1));
        for (int i = 0; i < 12 && !game.over(); i++) {
            game.drop();
        }
        assertTrue(game.over());
        int before = game.score();
        game.drop();
        game.advance(5);
        assertEquals(before, game.score());
        game.restart();
        assertFalse(game.over());
        assertEquals(0, game.score());
    }

    @Test
    void aTurnIsRefusedWhereThePieceWouldLeaveTheBoard() {
        TetrisGame game = new TetrisGame(new Fixed(0));
        game.turn();
        assertEquals(1, game.rotation());
        for (int i = 0; i < 10; i++) {
            game.left();
        }
        int x = game.pieceX();
        game.turn();
        assertEquals(x, game.pieceX());
        assertTrue(game.rotation() >= 1);
    }

    @Test
    void everyPieceKeepsItsFourSquaresWhenTurned() {
        for (int piece = 0; piece < 7; piece++) {
            for (int turns = 0; turns < 4; turns++) {
                int squares = 0;
                for (int[] row : TetrisGame.shape(piece, turns)) {
                    for (int v : row) {
                        squares += v;
                    }
                }
                assertEquals(4, squares, piece + " turned " + turns);
            }
        }
    }
}
