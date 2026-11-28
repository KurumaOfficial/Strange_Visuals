package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.Draw;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

/**
 * The maze game on a black field (ADR-0235): blue walls on 20-pixel cells, small and large dots, four ghosts
 * (blue when frightened), the yellow player, and score, lives and the keys on the right.
 */
final class Style2PacmanScreen extends Style2GameScreen {

    private static final int CELL = 20;
    private static final int DOT_COLOR = 0xFFFFB8AE;
    private static final int[] GHOSTS = {0xFFFF0000, 0xFFFFB8FF, 0xFF00FFFF, 0xFFFFB852};
    private static final int LEFT = 263;
    private static final int RIGHT = 262;
    private static final int UP = 265;
    private static final int DOWN = 264;

    private final PacmanGame game = new PacmanGame(new Random());
    private boolean paused;

    Style2PacmanScreen(Screen parent, StartScreenContext context) {
        super(parent, context);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        float seconds = frameSeconds();
        if (!paused) {
            game.advance(seconds);
        }
        int mazeWidth = PacmanGame.COLS * CELL;
        int mazeHeight = PacmanGame.ROWS * CELL;
        int mx = (width - mazeWidth) / 2;
        int my = (height - mazeHeight) / 2;
        graphics.fill(0, 0, width, height, 0xFF000000);
        for (int r = 0; r < PacmanGame.ROWS; r++) {
            for (int c = 0; c < PacmanGame.COLS; c++) {
                int x = mx + c * CELL;
                int y = my + r * CELL;
                if (PacmanGame.maze(r, c) == PacmanGame.WALL) {
                    graphics.fill(x, y, x + CELL, y + CELL, 0xFF2121DE);
                } else if (game.dot(r, c) == PacmanGame.DOT) {
                    graphics.fill(x + CELL / 2 - 2, y + CELL / 2 - 2, x + CELL / 2 + 2, y + CELL / 2 + 2, DOT_COLOR);
                } else if (game.dot(r, c) == PacmanGame.POWER) {
                    graphics.fill(x + 2, y + 2, x + CELL - 2, y + CELL - 2, DOT_COLOR);
                }
            }
        }
        for (int i = 0; i < game.ghosts().length; i++) {
            PacmanGame.Ghost ghost = game.ghosts()[i];
            int color = ghost.mode == PacmanGame.FRIGHTENED ? 0xFF2121FF : GHOSTS[i];
            Draw.roundRect(graphics, mx + ghost.x * CELL + 1, my + ghost.y * CELL + 1, CELL - 2, CELL - 2, 4, color);
        }
        Draw.roundRect(graphics, mx + game.pacX() * CELL + 1, my + game.pacY() * CELL + 1, CELL - 2, CELL - 2, 8,
            0xFFFFFF00);
        int hud = mx + mazeWidth + 16;
        Style2Kit.text(graphics, 6, text("score") + ": " + game.score(), hud, my, DOT_COLOR);
        Style2Kit.text(graphics, 6, text("lives") + ": " + game.lives(), hud, my + 20, DOT_COLOR);
        Style2Kit.text(graphics, 6, text("level") + ": 1", hud, my + 40, DOT_COLOR);
        Style2Kit.text(graphics, 6, text("controls"), hud, my + 80, HEADING);
        String[] keys = {"pacman.move", "pause", "back"};
        for (int i = 0; i < keys.length; i++) {
            Style2Kit.text(graphics, 5, text(keys[i]), hud, my + 96 + i * 14, HINT);
        }
        if (game.won()) {
            banner(graphics, text("won"), 0xFF00FF00, -10, null);
        } else if (game.over()) {
            banner(graphics, text("over"), 0xFFFF4444, -16, text("restart"));
        } else if (paused) {
            banner(graphics, text("paused"), LABEL, 0, null);
        }
    }

    @Override
    protected boolean handle(int key) {
        if (game.over()) {
            if (key == GLFW_ENTER || key == GLFW_KP_ENTER) {
                game.restart();
                paused = false;
            }
            return true;
        }
        if (key == GLFW_P) {
            paused = !paused;
            return true;
        }
        if (paused) {
            return true;
        }
        switch (key) {
            case RIGHT -> game.steer(PacmanGame.RIGHT);
            case LEFT -> game.steer(PacmanGame.LEFT);
            case UP -> game.steer(PacmanGame.UP);
            case DOWN -> game.steer(PacmanGame.DOWN);
            default -> { }
        }
        return true;
    }
}
