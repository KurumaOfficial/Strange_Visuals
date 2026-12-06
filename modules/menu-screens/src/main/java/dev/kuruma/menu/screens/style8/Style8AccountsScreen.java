package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.localization.LocalizationService;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * The account manager of style 8's vanilla title (ADR-0491), laid out as the reference's: the title and the current
 * account at the top, a name field with "Add" under them, the kept names as a list (the one in play green, marked
 * active), and "Use", "Delete" and "Back" along the bottom. A press picks a name, a double press or "Use" plays as
 * it; names are 3 to 16 letters, digits or underscores.
 */
final class Style8AccountsScreen extends Screen {

    private static final int ROW_HEIGHT = 24;
    private static final int LIST_TOP = 64;

    private final Screen parent;
    private final LocalizationService lang;
    private final Style8Accounts accounts = Style8Accounts.standard();
    private EditBox field;
    private Button use;
    private Button delete;
    private String selected;
    private String error;
    private float scroll;

    Style8AccountsScreen(Screen parent, LocalizationService lang) {
        super(Component.literal(lang.get("startscreen.style8.accounts.title")));
        this.parent = parent;
        this.lang = lang;
        String active = Style8Accounts.active();
        for (String name : accounts.names()) {
            if (name.equalsIgnoreCase(active)) {
                selected = name;
            }
        }
    }

    @Override
    protected void init() {
        int fieldWidth = 180;
        int addWidth = 75;
        int left = width / 2 - (fieldWidth + 4 + addWidth) / 2;
        field = addRenderableWidget(new EditBox(font, left, 38, fieldWidth, 20, Component.literal(text("name"))));
        field.setMaxLength(16);
        field.setHint(Component.literal(text("placeholder")));
        field.setFilter(value -> value.chars().allMatch(c -> c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z'
            || c >= '0' && c <= '9' || c == '_'));
        addRenderableWidget(Button.builder(Component.literal(text("add")), button -> add())
            .bounds(left + fieldWidth + 4, 38, addWidth, 20).build());
        int buttonWidth = 98;
        int gap = 6;
        int buttonsLeft = width / 2 - (buttonWidth * 3 + gap * 2) / 2;
        int buttonsY = height - 38;
        use = addRenderableWidget(Button.builder(Component.literal(text("use")), button -> use(selected))
            .bounds(buttonsLeft, buttonsY, buttonWidth, 20).build());
        delete = addRenderableWidget(Button.builder(Component.literal(text("delete")), button -> remove())
            .bounds(buttonsLeft + buttonWidth + gap, buttonsY, buttonWidth, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_BACK, button -> onClose())
            .bounds(buttonsLeft + (buttonWidth + gap) * 2, buttonsY, buttonWidth, 20).build());
        setInitialFocus(field);
        refreshButtons();
    }

    private String text(String key) {
        return lang.get("startscreen.style8.accounts." + key);
    }

    private void add() {
        String name = field.getValue().strip();
        if (!Style8Accounts.valid(name)) {
            error = text("invalid");
        } else if (!accounts.add(name)) {
            error = text("exists");
        } else {
            error = null;
            field.setValue("");
            selected = name;
        }
        refreshButtons();
    }

    private void use(String name) {
        if (name != null) {
            Style8Accounts.use(name);
            error = null;
        }
    }

    private void remove() {
        if (selected != null) {
            accounts.remove(selected);
            selected = null;
            refreshButtons();
        }
    }

    private void refreshButtons() {
        if (use != null) {
            use.active = selected != null;
            delete.active = selected != null;
        }
    }

    private int rowWidth() {
        return Math.min(320, width - 40);
    }

    private int listBottom() {
        return height - 50;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, 12, 0xFFFFFFFF);
        String active = Style8Accounts.active();
        String current = String.format(Locale.ROOT, text("active"), active);
        int currentX = width / 2 - font.width(current) / 2;
        String prefix = current.substring(0, Math.max(0, current.length() - active.length()));
        graphics.drawString(font, prefix, currentX, 24, 0xFFFFFFFF);
        graphics.drawString(font, active, currentX + font.width(prefix), 24, 0xFF55FF55);
        List<String> names = accounts.names();
        int rowLeft = width / 2 - rowWidth() / 2;
        int view = listBottom() - LIST_TOP;
        scroll = Math.clamp(scroll, 0, Math.max(0, names.size() * ROW_HEIGHT - view));
        graphics.enableScissor(0, LIST_TOP, width, listBottom());
        for (int i = 0; i < names.size(); i++) {
            int y = LIST_TOP + i * ROW_HEIGHT - Math.round(scroll);
            if (y + ROW_HEIGHT < LIST_TOP || y > listBottom()) {
                continue;
            }
            String name = names.get(i);
            boolean picked = name.equals(selected);
            boolean hovered = mouseX >= rowLeft && mouseX < rowLeft + rowWidth() && mouseY >= y && mouseY < y + ROW_HEIGHT
                && mouseY >= LIST_TOP && mouseY < listBottom();
            boolean inPlay = name.equalsIgnoreCase(active);
            if (picked) {
                graphics.fill(rowLeft, y, rowLeft + rowWidth(), y + ROW_HEIGHT, 0xFF808080);
                graphics.fill(rowLeft + 1, y + 1, rowLeft + rowWidth() - 1, y + ROW_HEIGHT - 1, 0xFF000000);
            }
            int color = inPlay ? 0xFF55FF55 : hovered ? 0xFFFFFFA0 : 0xFFFFFFFF;
            graphics.drawString(font, name, rowLeft + 6, y + (ROW_HEIGHT - 8) / 2, color);
            if (inPlay) {
                String mark = "✔ " + text("in_play");
                graphics.drawString(font, mark, rowLeft + rowWidth() - 6 - font.width(mark), y + (ROW_HEIGHT - 8) / 2,
                    0xFF55FF55);
            }
        }
        graphics.disableScissor();
        if (names.isEmpty()) {
            graphics.drawCenteredString(font, text("empty"), width / 2, LIST_TOP + 12, 0xFFA0A0A0);
        }
        if (error != null) {
            graphics.drawCenteredString(font, "⚠ " + error, width / 2, height - 52, 0xFFFF5555);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int rowLeft = width / 2 - rowWidth() / 2;
        if (event.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT && event.x() >= rowLeft && event.x() < rowLeft + rowWidth()
            && event.y() >= LIST_TOP && event.y() < listBottom()) {
            int index = (int) ((event.y() - LIST_TOP + scroll) / ROW_HEIGHT);
            List<String> names = accounts.names();
            if (index >= 0 && index < names.size()) {
                selected = names.get(index);
                refreshButtons();
                if (doubleClick) {
                    use(selected);
                }
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scroll -= (float) scrollY * ROW_HEIGHT;
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if ((event.key() == GLFW.GLFW_KEY_ENTER || event.key() == GLFW.GLFW_KEY_KP_ENTER) && field.isFocused()) {
            add();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
