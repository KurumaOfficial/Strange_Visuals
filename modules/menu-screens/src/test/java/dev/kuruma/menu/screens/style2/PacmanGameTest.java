package dev.kuruma.menu.screens.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PacmanGameTest {

    /** A random that never takes the one-in-ten turn and always picks the first of the equal. */
    @SuppressWarnings("serial")
    private static final class Calm extends Random {
        @Override
        public float nextFloat() {
            return 0.99f;
        }

        @Override
        public int nextInt(int bound) {
            return 0;
        }
    }

    @Test
    void theMazeIsClosedAndEveryDotCanBeReached() {
        for (int r = 0; r < PacmanGame.ROWS; r++) {
            int edge = r == 8 ? 0 : PacmanGame.WALL;
            assertEquals(edge, PacmanGame.maze(r, 0), "left edge of row " + r);
            assertEquals(edge, PacmanGame.maze(r, PacmanGame.COLS - 1), "right edge of row " + r);
        }
        for (int c = 0; c < PacmanGame.COLS; c++) {
            assertEquals(PacmanGame.WALL, PacmanGame.maze(0, c));
            assertEquals(PacmanGame.WALL, PacmanGame.maze(PacmanGame.ROWS - 1, c));
        }
        boolean[][] seen = new boolean[PacmanGame.ROWS][PacmanGame.COLS];
        java.util.ArrayDeque<int[]> queue = new java.util.ArrayDeque<>();
        queue.add(new int[] {9, 10});
        seen[10][9] = true;
        while (!queue.isEmpty()) {
            int[] at = queue.poll();
            int[][] around = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] d : around) {
                int x = at[0] + d[0];
                int y = at[1] + d[1];
                if (x >= 0 && x < PacmanGame.COLS && y >= 0 && y < PacmanGame.ROWS && !seen[y][x]
                    && PacmanGame.maze(y, x) != PacmanGame.WALL) {
                    seen[y][x] = true;
                    queue.add(new int[] {x, y});
                }
            }
        }
        for (int r = 0; r < PacmanGame.ROWS; r++) {
            for (int c = 0; c < PacmanGame.COLS; c++) {
                int cell = PacmanGame.maze(r, c);
                if (cell == PacmanGame.DOT || cell == PacmanGame.POWER) {
                    assertTrue(seen[r][c], "dot at " + c + "," + r);
                }
            }
        }
    }

    @Test
    void eatingADotScoresTen() {
        PacmanGame game = new PacmanGame(new Calm());
        game.steer(PacmanGame.LEFT);
        game.step();
        assertEquals(8, game.pacX());
        assertEquals(10, game.pacY());
        assertEquals(10, game.score());
        assertEquals(0, game.dot(10, 8));
    }

    @Test
    void aPowerDotScoresFiftyAndFrightensEveryGhost() {
        PacmanGame game = new PacmanGame(new Calm());
        // The power dot is at column 1, row 3: left to column 4, up to row 4, left to column 1, up.
        int[][] walk = {{PacmanGame.LEFT, 5}, {PacmanGame.UP, 6}, {PacmanGame.LEFT, 3}, {PacmanGame.UP, 1}};
        for (int[] leg : walk) {
            game.steer(leg[0]);
            for (int i = 0; i < leg[1]; i++) {
                for (PacmanGame.Ghost ghost : game.ghosts()) {
                    ghost.x = 17;
                    ghost.y = 16;
                }
                game.step();
            }
        }
        assertEquals(1, game.pacX());
        assertEquals(3, game.pacY());
        assertEquals(0, game.dot(3, 1));
        assertTrue(game.score() >= 50);
        for (PacmanGame.Ghost ghost : game.ghosts()) {
            assertEquals(PacmanGame.FRIGHTENED, ghost.mode);
        }
    }

    @Test
    void theGameMovesOneStepEveryFifteenHundredthsOfASecond() {
        PacmanGame game = new PacmanGame(new Calm());
        game.steer(PacmanGame.LEFT);
        game.advance(0.10f);
        assertEquals(9, game.pacX());
        game.advance(0.06f);
        assertEquals(8, game.pacX());
    }

    @Test
    void aGhostThatReachesThePlayerCostsALifeAndThreeEndTheGame() {
        PacmanGame game = new PacmanGame(new Calm());
        for (PacmanGame.Ghost ghost : game.ghosts()) {
            ghost.mode = PacmanGame.CHASE;
            ghost.x = game.pacX() + 1;
            ghost.y = game.pacY();
            ghost.heading = PacmanGame.LEFT;
        }
        game.step();
        assertEquals(2, game.lives());
        assertEquals(9, game.pacX());
        assertEquals(10, game.pacY());
        assertFalse(game.over());
        for (int i = 0; i < 2; i++) {
            for (PacmanGame.Ghost ghost : game.ghosts()) {
                ghost.mode = PacmanGame.CHASE;
                ghost.x = game.pacX() + 1;
                ghost.y = game.pacY();
                ghost.heading = PacmanGame.LEFT;
            }
            game.step();
        }
        assertTrue(game.over());
        game.restart();
        assertEquals(3, game.lives());
        assertFalse(game.over());
    }

    @Test
    void aFrightenedGhostIsEatenForTwoHundred() {
        PacmanGame game = new PacmanGame(new Calm());
        PacmanGame.Ghost ghost = game.ghosts()[0];
        ghost.mode = PacmanGame.FRIGHTENED;
        ghost.fright = 100;
        ghost.x = game.pacX() + 1;
        ghost.y = game.pacY();
        ghost.heading = PacmanGame.LEFT;
        for (int i = 1; i < game.ghosts().length; i++) {
            game.ghosts()[i].x = 1;
            game.ghosts()[i].y = 1;
        }
        game.steer(PacmanGame.UP);
        int before = game.score();
        game.step();
        assertTrue(game.score() >= before + 200);
        assertEquals(PacmanGame.FLEE, ghost.mode);
        assertEquals(3, game.lives());
    }
}
