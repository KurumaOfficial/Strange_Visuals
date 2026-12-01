package dev.kuruma.menu.screens.style2;

import java.util.Random;

/**
 * The maze game of style 2's games screen (ADR-0235), without any drawing: a 19 by 18 maze, dots
 * worth 10 and power dots worth 50 that frighten the four ghosts, a step every 0.15 s for the player and the
 * ghosts alike, three lives, 200 for a frightened ghost and 1000 for clearing the maze.
 *
 * <p>The ghosts follow the reference's rules: all four start in flee mode (they run from the player)
 * and chase only after a fright has run out; at a junction, or one time in ten, a ghost takes the
 * direction that takes it nearest to (or, fleeing, farthest from) the player, never turning round.
 */
final class PacmanGame {

    static final int COLS = 19;
    static final int ROWS = 18;
    static final int WALL = 1;
    static final int DOT = 2;
    static final int POWER = 3;
    static final int RIGHT = 0;
    static final int LEFT = 1;
    static final int UP = 2;
    static final int DOWN = 3;
    static final int FLEE = 0;
    static final int CHASE = 1;
    static final int FRIGHTENED = 2;
    static final float STEP_SECONDS = 0.15f;

    private static final int FRIGHT_STEPS = 240;
    private static final int START_X = 9;
    private static final int START_Y = 10;
    private static final int HOUSE_X = 9;
    private static final int HOUSE_Y = 8;
    private static final int[] DX = {1, -1, 0, 0};
    private static final int[] DY = {0, 0, -1, 1};

    /** The maze row by row: # wall, . dot, o power dot, H ghost house, blank an empty way. */
    private static final String[] PLAN = {
        "###################",
        "#........#........#",
        "#.##.###.#.###.##.#",
        "#o##.###.#.###.##o#",
        "#.................#",
        "#.##.#.#####.#.##.#",
        "#....#...#...#....#",
        "####.###.#.###.####",
        "   #.#...H...#.#   ",
        "####.#.#####.#.####",
        "#.................#",
        "#.##.###.#.###.##.#",
        "#....#...#...#....#",
        "###..#.#####.#..###",
        "#........#........#",
        "#.######.#.######.#",
        "#.................#",
        "###################"
    };
    private static final byte[] LAYOUT = read();

    /** One ghost: its square, heading, mode and the steps its fright has left. */
    static final class Ghost {
        int x;
        int y;
        int heading;
        int mode;
        int fright;
    }

    private final Random random;
    private final Ghost[] ghosts = {new Ghost(), new Ghost(), new Ghost(), new Ghost()};
    private final byte[] food = new byte[COLS * ROWS];
    private int remaining;
    private int pacX;
    private int pacY;
    private int heading;
    private int wanted;
    private int steps;
    private int score;
    private int lives;
    private boolean over;
    private boolean won;
    private float clock;

    PacmanGame(Random random) {
        this.random = random;
        restart();
    }

    private static byte[] read() {
        byte[] cells = new byte[COLS * ROWS];
        for (int i = 0; i < cells.length; i++) {
            cells[i] = (byte) switch (PLAN[i / COLS].charAt(i % COLS)) {
                case '#' -> WALL;
                case '.' -> DOT;
                case 'o' -> POWER;
                case 'H' -> 4;
                default -> 0;
            };
        }
        return cells;
    }

    void restart() {
        System.arraycopy(LAYOUT, 0, food, 0, food.length);
        remaining = 0;
        for (byte cell : food) {
            if (cell == DOT || cell == POWER) {
                remaining++;
            }
        }
        pacX = START_X;
        pacY = START_Y;
        heading = RIGHT;
        wanted = RIGHT;
        steps = 0;
        score = 0;
        lives = 3;
        over = false;
        won = false;
        clock = 0;
        for (int i = 0; i < ghosts.length; i++) {
            place(ghosts[i], 8 + i);
        }
    }

    private static void place(Ghost ghost, int x) {
        ghost.x = x;
        ghost.y = HOUSE_Y;
        ghost.heading = RIGHT;
        ghost.mode = FLEE;
        ghost.fright = 0;
    }

    /** Whether a step from the square in that direction would run into a wall or off the maze. */
    private static boolean blocked(int x, int y, int direction) {
        int nx = x + DX[direction];
        int ny = y + DY[direction];
        return nx < 0 || ny < 0 || nx >= COLS || ny >= ROWS || LAYOUT[ny * COLS + nx] == WALL;
    }

    /** Lets {@code seconds} pass; the game moves one step for every {@value #STEP_SECONDS} s. */
    void advance(float seconds) {
        if (over || won) {
            return;
        }
        clock += seconds;
        if (clock >= STEP_SECONDS) {
            clock -= STEP_SECONDS;
            step();
        }
    }

    /** One step of the player and then of each ghost. Package-visible for the tests. */
    void step() {
        walk();
        for (Ghost ghost : ghosts) {
            if (!roam(ghost)) {
                return;
            }
        }
        if (remaining <= 0) {
            won = true;
            score += 1000;
        }
    }

    private void walk() {
        if (!blocked(pacX, pacY, wanted)) {
            heading = wanted;
        }
        if (blocked(pacX, pacY, heading)) {
            return;
        }
        pacX += DX[heading];
        pacY += DY[heading];
        steps++;
        int at = pacY * COLS + pacX;
        byte found = food[at];
        if (found == DOT || found == POWER) {
            food[at] = 0;
            remaining--;
            score += found == DOT ? 10 : 50;
            if (found == POWER) {
                for (Ghost ghost : ghosts) {
                    ghost.mode = FRIGHTENED;
                    ghost.fright = FRIGHT_STEPS;
                }
            }
        }
    }

    /** Moves one ghost a step; false when it caught the player and a life went. */
    private boolean roam(Ghost ghost) {
        if (ghost.fright > 0) {
            ghost.fright--;
        }
        if (ghost.mode == FRIGHTENED && ghost.fright == 0) {
            ghost.mode = CHASE;
        }
        boolean wander = random.nextFloat() < 0.1f;
        if (wander || blocked(ghost.x, ghost.y, ghost.heading)) {
            ghost.heading = pick(ghost);
        }
        ghost.x += DX[ghost.heading];
        ghost.y += DY[ghost.heading];
        if (Math.abs(ghost.x - pacX) + Math.abs(ghost.y - pacY) > 1) {
            return true;
        }
        if (ghost.mode != FRIGHTENED) {
            lose();
            return false;
        }
        ghost.x = HOUSE_X;
        ghost.y = HOUSE_Y;
        ghost.mode = FLEE;
        ghost.fright = 0;
        score += 200;
        return true;
    }

    /** The open direction, not straight back, that leaves the ghost nearest (fleeing: farthest from) the player. */
    private int pick(Ghost ghost) {
        int sign = ghost.mode == CHASE ? 1 : -1;
        int choice = ghost.heading;
        int least = Integer.MAX_VALUE;
        for (int way = 0; way < DX.length; way++) {
            boolean back = way == (ghost.heading ^ 1);
            if (back || blocked(ghost.x, ghost.y, way)) {
                continue;
            }
            int across = ghost.x + DX[way] - pacX;
            int down = ghost.y + DY[way] - pacY;
            int rank = sign * (across * across + down * down);
            if (rank < least) {
                least = rank;
                choice = way;
            }
        }
        return choice;
    }

    private void lose() {
        if (--lives <= 0) {
            over = true;
            return;
        }
        pacX = START_X;
        pacY = START_Y;
        heading = RIGHT;
        wanted = RIGHT;
        for (Ghost ghost : ghosts) {
            place(ghost, 8 + random.nextInt(3));
        }
        clock = 0;
    }

    /** Asks to turn at the next step; taken as soon as the way is open. */
    void steer(int direction) {
        wanted = direction;
    }

    static int maze(int row, int column) {
        return LAYOUT[row * COLS + column];
    }

    int dot(int row, int column) {
        return food[row * COLS + column];
    }

    Ghost[] ghosts() {
        return ghosts;
    }

    int pacX() {
        return pacX;
    }

    int pacY() {
        return pacY;
    }

    /** Steps the player has walked; the mouth opens and closes with it. */
    int steps() {
        return steps;
    }

    int score() {
        return score;
    }

    int lives() {
        return lives;
    }

    boolean over() {
        return over;
    }

    boolean won() {
        return won;
    }
}
