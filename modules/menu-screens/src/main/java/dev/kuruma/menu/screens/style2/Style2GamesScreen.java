package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

/**
 * Style 2's games screen (ADR-0235): the title in violet, two wide buttons - the falling blocks
 * game and the maze game - and a back button, fading in over 20 frames; 1 and 2 start the games.
 */
final class Style2GamesScreen extends Screen {

    private static final int VIOLET = 0xFF7B2FFF;

    private final StartScreenContext context;
    private final Screen parent;
    private final LocalizationService lang;
    private final List<Button> buttons = new ArrayList<>();
    private float alpha;

    Style2GamesScreen(StartScreenContext context, Screen parent) {
        super(Component.empty());
        this.context = context;
        this.parent = parent;
        this.lang = context.services().require(LocalizationService.class);
    }

    @Override
    protected void init() {
        alpha = 0.0f;
        buttons.clear();
        int buttonWidth = 160;
        int buttonHeight = 40;
        int gap = 12;
        int centre = width / 2;
        int startY = height / 2 - buttonHeight - gap / 2;
        add(centre - buttonWidth / 2, startY, buttonWidth, buttonHeight, "startscreen.style2.games.tetris",
            () -> minecraft.setScreen(new Style2TetrisScreen(this, context)));
        add(centre - buttonWidth / 2, startY + buttonHeight + gap, buttonWidth, buttonHeight,
            "startscreen.style2.games.pacman", () -> minecraft.setScreen(new Style2PacmanScreen(this, context)));
        add(centre - 50, startY + (buttonHeight + gap) * 2 + 8, 100, 20, "startscreen.style2.back", this::onClose);
    }

    private void add(int x, int y, int w, int h, String key, Runnable action) {
        Button button = Button.builder(Component.literal(lang.get(key)), b -> action.run()).bounds(x, y, w, h).build();
        button.setAlpha(0.0f);
        buttons.add(addRenderableWidget(button));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        alpha = Math.min(1.0f, alpha + 0.05f);
        for (Button button : buttons) {
            button.setAlpha(alpha);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        String title = lang.get("startscreen.style2.games.title");
        Style2Kit.text(graphics, 14, title, (width - Style2Kit.width(14, title)) / 2.0f, height / 2.0f - 70, VIOLET);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == 49 || event.key() == 321) {
            minecraft.setScreen(new Style2TetrisScreen(this, context));
            return true;
        }
        if (event.key() == 50 || event.key() == 322) {
            minecraft.setScreen(new Style2PacmanScreen(this, context));
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
