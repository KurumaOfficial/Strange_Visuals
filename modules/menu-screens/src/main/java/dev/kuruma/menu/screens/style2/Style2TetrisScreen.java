package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.Draw;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;

/**
 * The falling blocks game on a violet-black field (ADR-0235): the 10 by 20 board of 18-pixel cells with
 * the landing shadow of the piece, the next piece, score, lines and level on the right with the keys, and
 * dimmed banners for a game that is over or paused.
 */
final class Style2TetrisScreen extends Style2GameScreen {

    private static final int CELL = 18;
    private static final int[] COLORS = {0xFF00FFFF, 0xFFFFFF00, 0xFFFF00FF, 0xFF00FF00, 0xFFFF0000, 0xFF0000FF, 0xFFFF8800};
    private static final int LEFT = 263;
    private static final int RIGHT = 262;
    private static final int UP = 265;
    private static final int DOWN = 264;
    private static final int SPACE = 32;

    private final TetrisGame game = new TetrisGame(new Random());
    private boolean paused;

    Style2TetrisScreen(Screen parent, StartScreenContext context) {
        super(parent, context);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        float seconds = frameSeconds();
        if (!paused) {
            game.advance(seconds);
        }
        int boardWidth = TetrisGame.COLS * CELL;
        int boardHeight = TetrisGame.ROWS * CELL;
        int bx = (width - boardWidth) / 2;
        int by = (height - boardHeight) / 2;
        graphics.fill(0, 0, width, height, 0xFF0A0014);
        Draw.roundRect(graphics, bx - 4, by - 4, boardWidth + 8, boardHeight + 8, 4, 0xFF1A0033);
        for (int r = 0; r < TetrisGame.ROWS; r++) {
            for (int c = 0; c < TetrisGame.COLS; c++) {
                int x = bx + c * CELL;
                int y = by + r * CELL;
                if (game.cell(r, c) > 0) {
                    cell(graphics, x, y, COLORS[game.cell(r, c) - 1]);
                } else {
                    graphics.fill(x, y, x + CELL, y + CELL, 0xFF1A1A2E);
                }
            }
        }
        if (!game.over()) {
            int[][] squares = TetrisGame.shape(game.piece(), game.rotation());
            int landing = game.landingRow();
            for (int r = 0; r < squares.length; r++) {
                for (int c = 0; c < squares.length; c++) {
                    if (squares[r][c] != 0 && landing + r >= 0) {
                        int x = bx + (game.pieceX() + c) * CELL;
                        int y = by + (landing + r) * CELL;
                        graphics.fill(x, y, x + CELL, y + CELL, 0x30FFFFFF);
                    }
                }
            }
            for (int r = 0; r < squares.length; r++) {
                for (int c = 0; c < squares.length; c++) {
                    if (squares[r][c] != 0 && game.pieceY() + r >= 0) {
                        cell(graphics, bx + (game.pieceX() + c) * CELL, by + (game.pieceY() + r) * CELL,
                            COLORS[game.piece()]);
                    }
                }
            }
        }
        side(graphics, bx + boardWidth + 16, by);
        if (game.over()) {
            banner(graphics, text("over"), 0xFFFF4444, -16, text("restart"));
        } else if (paused) {
            banner(graphics, text("paused"), LABEL, 0, null);
        }
    }

    private void side(GuiGraphics graphics, int sx, int by) {
        Style2Kit.text(graphics, 6, text("next"), sx, by, LABEL);
        int[][] preview = TetrisGame.shape(game.next(), 0);
        for (int r = 0; r < preview.length; r++) {
            for (int c = 0; c < preview.length; c++) {
                if (preview[r][c] != 0) {
                    cell(graphics, sx + c * CELL, by + 16 + r * CELL, COLORS[game.next()]);
                }
            }
        }
        int scoreY = by + 120;
        Style2Kit.text(graphics, 6, text("score") + ": " + game.score(), sx, scoreY, LABEL);
        Style2Kit.text(graphics, 6, text("lines") + ": " + game.lines(), sx, scoreY + 20, LABEL);
        Style2Kit.text(graphics, 6, text("level") + ": " + game.level(), sx, scoreY + 40, LABEL);
        int help = scoreY + 80;
        Style2Kit.text(graphics, 6, text("controls"), sx, help, HEADING);
        String[] keys = {"tetris.move", "tetris.turn", "tetris.down", "tetris.drop", "pause", "back"};
        for (int i = 0; i < keys.length; i++) {
            Style2Kit.text(graphics, 5, text(keys[i]), sx, help + 16 + i * 14, HINT);
        }
    }

    private static void cell(GuiGraphics graphics, float x, float y, int color) {
        Draw.roundRect(graphics, x + 1, y + 1, CELL - 2, CELL - 2, 2, color);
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
            case LEFT -> game.left();
            case RIGHT -> game.right();
            case DOWN -> game.down();
            case UP -> game.turn();
            case SPACE -> game.drop();
            default -> { }
        }
        return true;
    }
}
