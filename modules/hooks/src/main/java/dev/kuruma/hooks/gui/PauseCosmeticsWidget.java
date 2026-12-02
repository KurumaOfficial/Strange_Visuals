package dev.kuruma.hooks.gui;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.CosmeticsView.Bounds;
import dev.kuruma.api.gui.CosmeticsView.Role;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/** The pause panel's focus, scrolling and cosmetic settings. */
public final class PauseCosmeticsWidget extends AbstractWidget {

    private static final int ROW_HEIGHT = 21;
    private static final int ROW_STEP = 24;

    private final PauseCosmeticsLayout layout;
    private final Cosmetics cosmetics;
    private final GuiOverlays overlays;
    private final LocalizationService lang;
    private final List<Control> controls = new ArrayList<>();
    private final List<CosmeticsView.Row> rows = new ArrayList<>();
    private Cosmetics.Item detail;
    private int scroll;
    private int focusedRow = -1;
    private EditBox editor;
    private Consumer<String> apply;
    private boolean invalid;
    private boolean turnDoll;

    public PauseCosmeticsWidget(PauseCosmeticsLayout layout, ServiceRegistry services) {
        super(layout.panel().x(), layout.panel().y(), layout.panel().width(), layout.panel().height(),
            Component.literal(services.require(LocalizationService.class).get("cosmetics.title")));
        this.layout = layout;
        cosmetics = services.require(Cosmetics.class);
        overlays = services.require(GuiOverlays.class);
        lang = services.require(LocalizationService.class);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        rebuild();
        var client = Minecraft.getInstance();
        String title = detail == null ? text("cosmetics.title") : text(detail.nameKey());
        overlays.drawCosmetics(graphics, new CosmeticsView.Snapshot(layout.panel(), layout.doll(), layout.list(),
            title, text("cosmetics.turn"), rows, thumb(), mouseX, mouseY));
        if (client.player != null) {
            var box = layout.doll();
            var model = new Bounds(box.x(), box.y(), box.width(), box.height() - 18);
            CosmeticDoll.draw(graphics, model, client.player, mouseX, mouseY, turnDoll);
        }
        if (editor != null) {
            renderEditor(graphics, client, mouseX, mouseY, delta);
        }
    }

    private void rebuild() {
        controls.clear();
        if (detail == null) {
            for (var category : cosmetics.categories()) {
                control(Role.CATEGORY, text(category.nameKey()), "", false, 0, null);
                for (var item : cosmetics.items(category.id())) {
                    boolean equipped = item.equipped().getAsBoolean();
                    control(Role.ITEM, text(item.nameKey()), status(equipped), equipped, 0, () -> select(item));
                }
            }
        } else {
            control(Role.ACTION, text("cosmetics.back"), "", false, 0, () -> select(null));
            boolean equipped = detail.equipped().getAsBoolean();
            control(Role.ACTION, text("cosmetics.equip"), status(equipped), equipped, 0, this::toggleEquipped);
            for (var setting : detail.settings()) {
                if (setting.group().isEmpty()) {
                    addSetting(setting);
                }
            }
        }
        scroll = Math.clamp(scroll, 0, maxScroll());
        rows.clear();
        for (int i = 0; i < controls.size(); i++) {
            var row = controls.get(i);
            rows.add(new CosmeticsView.Row(rowBounds(i), row.role(), row.label(), row.value(),
                row.selected() || i == focusedRow && isFocused(), row.swatch()));
        }
    }

    private void select(Cosmetics.Item item) {
        detail = item;
        scroll = 0;
        focusedRow = -1;
        dismissEditor();
    }

    private void toggleEquipped() {
        detail.equip().accept(!detail.equipped().getAsBoolean());
    }

    private void addSetting(Setting<?> setting) {
        if (!setting.isVisible()) {
            return;
        }
        String label = text(setting.nameKey());
        switch (setting) {
            case GroupSetting group -> {
                if (group.hasToggle()) {
                    control(Role.SETTING, label, status(group.get()), group.get(), 0, () -> group.set(!group.get()));
                } else {
                    control(Role.CATEGORY, label, "", false, 0, null);
                }
                for (var child : group.children()) {
                    addSetting(child);
                }
            }
            case BooleanSetting flag -> control(Role.SETTING, label, status(flag.get()), flag.get(), 0, () -> flag.set(!flag.get()));
            case EnumSetting<?> choice -> {
                String current = choiceLabel(choice);
                control(Role.SETTING, label, current, false, 0, () -> cycle(choice));
            }
            case FloatSetting number -> {
                String current = String.valueOf(number.get());
                control(Role.SETTING, label, current, false, 0, () -> edit(label, current, input -> {
                    float value = Float.parseFloat(input);
                    if (!Float.isFinite(value)) {
                        throw new NumberFormatException(input);
                    }
                    number.set(value);
                }));
            }
            case IntSetting number -> {
                String current = String.valueOf(number.get());
                control(Role.SETTING, label, current, false, 0, () -> edit(label, current, input -> number.set(Integer.parseInt(input))));
            }
            case ColorSetting color -> addColor(label, color.get(), color::set);
            case MultiColorSetting colors -> {
                control(Role.CATEGORY, label, "", false, 0, null);
                for (int i = 0; i < MultiColor.SLOTS; i++) {
                    int slot = i;
                    addColor(text("cosmetics.color") + " " + (slot + 1), colors.value().get(slot),
                        color -> colors.set(slot, color));
                }
            }
            case StringSetting string -> control(Role.SETTING, label, string.value(), false, 0,
                () -> edit(label, string.value(), string::set));
            case ActionSetting action -> control(Role.ACTION, label, "", false, 0, action::invoke);
            default -> {}
        }
    }

    private static <E extends Enum<E>> void cycle(EnumSetting<E> setting) {
        int next = (setting.options().indexOf(setting.value()) + 1) % setting.options().size();
        setting.set(setting.options().get(next));
    }

    private <E extends Enum<E>> String choiceLabel(EnumSetting<E> setting) {
        return text(setting.optionKey(setting.value()));
    }

    private void addColor(String label, int argb, Consumer<Integer> set) {
        String hex = HexFormat.of().withUpperCase().toHexDigits(argb);
        control(Role.SETTING, label, hex, false, argb, () -> edit(label, hex, value -> {
            String digits = value.startsWith("#") ? value.substring(1) : value;
            if (digits.length() == 6) {
                // Six-digit input preserves the setting's previous alpha channel.
                set.accept(argb & 0xFF000000 | HexFormat.fromHexDigits(digits));
            } else if (digits.length() == 8) {
                set.accept(HexFormat.fromHexDigits(digits));
            } else {
                throw new IllegalArgumentException("Expected RRGGBB or AARRGGBB");
            }
        }));
    }

    private void control(Role role, String label, String value, boolean selected, int swatch, Runnable action) {
        controls.add(new Control(role, label, value, selected, swatch, action));
    }

    private void edit(String label, String current, Consumer<String> action) {
        var box = layout.list();
        var client = Minecraft.getInstance();
        editor = new EditBox(client.font, box.x() + 4, box.bottom() - 38, box.width() - 9, 17, Component.literal(label));
        editor.setMaxLength(128);
        editor.setValue(current);
        editor.setFocused(true);
        editor.moveCursorToEnd(false);
        editor.setHighlightPos(0);
        apply = action;
        invalid = false;
    }

    private void renderEditor(GuiGraphics graphics, Minecraft client, int mouseX, int mouseY, float delta) {
        var box = layout.list();
        graphics.fill(box.x(), box.bottom() - 44, box.right(), box.bottom(), 0xF2191922);
        editor.render(graphics, mouseX, mouseY, delta);
        graphics.drawString(client.font, text(invalid ? "cosmetics.invalid" : "cosmetics.apply"),
            box.x() + 5, box.bottom() - 15, invalid ? 0xFFFF8A8A : 0xFFFFFFFF, false);
    }

    private void submitEditor() {
        try {
            apply.accept(editor.getValue().strip());
            dismissEditor();
        } catch (IllegalArgumentException invalidValue) {
            invalid = true;
        }
    }

    private void dismissEditor() {
        editor = null;
        apply = null;
        invalid = false;
    }

    private int maxScroll() {
        return Math.max(0, controls.size() * ROW_STEP - layout.list().height());
    }

    private Bounds rowBounds(int index) {
        var list = layout.list();
        return new Bounds(list.x(), list.y() + index * ROW_STEP - scroll, list.width() - 4, ROW_HEIGHT);
    }

    private Bounds thumb() {
        var list = layout.list();
        int max = maxScroll();
        if (max == 0) {
            return null;
        }
        int size = Math.max(14, list.height() * list.height() / (list.height() + max));
        int shift = (list.height() - size) * scroll / max;
        return new Bounds(list.right() - 2, list.y() + shift, 2, size);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        var list = layout.list();
        if (editor != null) {
            if (list.contains(event.x(), event.y()) && event.y() >= list.bottom() - 19) {
                submitEditor();
            } else if (!editor.mouseClicked(event, doubleClick)) {
                dismissEditor();
            }
            return;
        }
        if (layout.doll().contains(event.x(), event.y())) {
            turnDoll = !turnDoll;
            return;
        }
        if (list.contains(event.x(), event.y())) {
            for (int i = 0; i < controls.size(); i++) {
                if (rowBounds(i).contains(event.x(), event.y())) {
                    activate(i);
                    return;
                }
            }
        }
    }

    @Override
    public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (editor != null || !layout.list().contains(x, y) || maxScroll() == 0) {
            return false;
        }
        scroll = Math.clamp(scroll - (int) Math.round(vertical * ROW_STEP), 0, maxScroll());
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        if (editor != null) {
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                submitEditor();
                return true;
            }
            return editor.keyPressed(event);
        }
        if (!isFocused() || controls.isEmpty()) {
            return false;
        }
        if (key == GLFW.GLFW_KEY_DOWN || key == GLFW.GLFW_KEY_UP) {
            int step = key == GLFW.GLFW_KEY_DOWN ? 1 : -1;
            for (int i = focusedRow < 0 ? (step > 0 ? 0 : controls.size() - 1) : focusedRow + step;
                 i >= 0 && i < controls.size(); i += step) {
                if (controls.get(i).action() != null) {
                    focusedRow = i;
                    int top = i * ROW_STEP;
                    if (top < scroll || top + ROW_HEIGHT > scroll + layout.list().height()) {
                        scroll = Math.clamp(top, 0, maxScroll());
                    }
                    break;
                }
            }
            return true;
        }
        if (focusedRow >= 0 && focusedRow < controls.size() && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_SPACE)) {
            activate(focusedRow);
            return true;
        }
        return false;
    }

    private void activate(int index) {
        Runnable action = controls.get(index).action();
        if (action != null) {
            focusedRow = index;
            action.run();
        }
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        return editor != null && editor.charTyped(event);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        defaultButtonNarrationText(output);
    }

    private String status(boolean on) {
        return text(on ? "cosmetics.on" : "cosmetics.off");
    }

    /** The text for {@code key}; a key that begins with {@code =} is a name that is shown as it is. */
    private String text(String key) {
        return key.startsWith("=") ? key.substring(1) : lang.get(key);
    }

    private record Control(Role role, String label, String value, boolean selected, int swatch, Runnable action) {}
}
