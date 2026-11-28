package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

/**
 * What the two games of style 2 share (ADR-0235): the screen that returns to the games menu on Esc,
 * keeps the game running while it is open, tells time in frames and draws the dimmed banner of a
 * finished or paused game.
 */
abstract class Style2GameScreen extends Screen {

    protected static final int LABEL = 0xFFAAAAAA;
    protected static final int HINT = 0xFF666666;
    protected static final int HEADING = 0xFF888888;
    protected static final int GLFW_ESCAPE = 256;
    protected static final int GLFW_ENTER = 257;
    protected static final int GLFW_KP_ENTER = 335;
    protected static final int GLFW_P = 80;

    private final Screen parent;
    protected final LocalizationService lang;
    private long last = System.nanoTime();

    protected Style2GameScreen(Screen parent, StartScreenContext context) {
        super(Component.empty());
        this.parent = parent;
        this.lang = context.services().require(LocalizationService.class);
    }

    /** Seconds since the last frame, at most a quarter, so that a stall does not play out as one jump. */
    protected final float frameSeconds() {
        long now = System.nanoTime();
        float seconds = Math.min(0.25f, (now - last) / 1_000_000_000f);
        last = now;
        return seconds;
    }

    protected final String text(String key) {
        return lang.get("startscreen.style2.games." + key);
    }

    /** A dimmed screen with a heading in the middle and, under it, a line of hint. */
    protected final void banner(GuiGraphics graphics, String heading, int color, float offset, String hint) {
        graphics.fill(0, 0, width, height, 0x88000000);
        Style2Kit.text(graphics, 14, heading, (width - Style2Kit.width(14, heading)) / 2.0f, height / 2.0f + offset, color);
        if (hint != null) {
            Style2Kit.text(graphics, 6, hint, (width - Style2Kit.width(6, hint)) / 2.0f, height / 2.0f + 14, LABEL);
        }
    }

    /** The game fills the whole screen, so the menu backdrop is not drawn under it. */
    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == GLFW_ESCAPE) {
            onClose();
            return true;
        }
        return handle(event.key());
    }

    /** A key other than Esc; the game takes every key so that no menu key reaches the screen below. */
    protected abstract boolean handle(int key);

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
