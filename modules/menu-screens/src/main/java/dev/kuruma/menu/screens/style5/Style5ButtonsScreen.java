package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.CommonComponents;

/**
 * A screen of style 5 that shows the buttons of the vanilla screen it stands in for as tiles
 * (ADR-0274): the settings hub and the credits list. The vanilla screen is initialised and keeps
 * every button, with its label, state and what it opens; a tile press is the button's own press, so
 * whatever the game or another mod puts on that screen appears here and works.
 */
class Style5ButtonsScreen extends Style5ListScreen {

    private final int columns;

    Style5ButtonsScreen(StartScreenContext context, Screen vanilla, String crumbKey, int columns) {
        super(context, vanilla, crumbKey);
        this.columns = columns;
    }

    @Override
    protected void init() {
        vanilla.init(width, height);
        super.init();
    }

    @Override
    protected int columns() {
        return columns;
    }

    /** Rows to show before the tiles, such as a heading; empty by default. */
    protected void leading(List<Row> out) {
    }

    @Override
    protected void build(List<Row> out, String text) {
        leading(out);
        String done = CommonComponents.GUI_DONE.getString();
        List<AbstractButton> buttons = new ArrayList<>();
        for (GuiEventListener child : vanilla.children()) {
            if (child instanceof AbstractButton button && button.visible && !button.getMessage().getString().equals(done)) {
                buttons.add(button);
            }
        }
        for (AbstractButton button : buttons) {
            String label = button.getMessage().getString();
            if (!text.isEmpty() && !label.toLowerCase(java.util.Locale.ROOT).contains(text)) {
                continue;
            }
            Runnable press = button.active ? () -> {
                button.onPress(new MouseButtonInfo(0, 0));
                refresh();
            } : null;
            out.add(Row.of(label, "", false, press));
        }
    }

    @Override
    protected boolean searchable() {
        return false;
    }

    @Override
    protected List<Action> actions() {
        return List.of(new Action(CommonComponents.GUI_DONE.getString(), this::onClose));
    }
}
