package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.CommonComponents;

/**
 * Style 5's key list (ADR-0275), in place of vanilla's: the bindings by category, each with its key at the
 * right (red when another binding shares it) and a button that puts it back to the default; a click on a
 * row waits for the next key or mouse button. The waiting and the binding itself are vanilla's - the
 * screen it stands in for gets the key - so a modifier, Escape (unbinds) and the mouse buttons behave as there.
 */
final class Style5KeybindsScreen extends Style5ListScreen {

    private final KeyBindsScreen keys;

    Style5KeybindsScreen(StartScreenContext context, Screen vanilla) {
        super(context, vanilla, "startscreen.style5.keys");
        this.keys = (KeyBindsScreen) vanilla;
    }

    @Override
    protected boolean searchable() {
        return true;
    }

    @Override
    protected boolean capturing() {
        return keys.selectedKey != null;
    }

    @Override
    protected void build(List<Row> out, String text) {
        KeyMapping[] mappings = minecraft.options.keyMappings.clone();
        Arrays.sort(mappings);
        List<KeyMapping> all = Arrays.asList(mappings);
        net.minecraft.client.KeyMapping.Category category = null;
        for (KeyMapping mapping : all) {
            String name = game(mapping.getName());
            if (!text.isEmpty() && !name.toLowerCase(Locale.ROOT).contains(text)) {
                continue;
            }
            if (!mapping.getCategory().equals(category)) {
                category = mapping.getCategory();
                out.add(Row.heading(category.label().getString()));
            }
            boolean waiting = mapping == keys.selectedKey;
            String key = waiting ? "> " + lang.get("startscreen.style5.keys.press") + " <" : mapping.getTranslatedKeyMessage().getString();
            int color = waiting ? Style5Kit.ACCENT : conflicts(mapping, all) ? Style5Kit.DANGER : 0;
            List<Chip> chips = mapping.isDefault() ? List.of()
                : List.of(new Chip(Glyph.RESET, () -> {
                    mapping.setKey(mapping.getDefaultKey());
                    KeyMapping.resetMapping();
                    refresh();
                }));
            out.add(new Row(name, key, false, false, color, () -> {
                keys.selectedKey = mapping;
                refresh();
            }, chips));
        }
    }

    private static boolean conflicts(KeyMapping mapping, List<KeyMapping> all) {
        if (mapping.isUnbound()) {
            return false;
        }
        for (KeyMapping other : all) {
            if (other != mapping && mapping.same(other)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected List<Action> actions() {
        return List.of(new Action(lang.get("startscreen.style5.keys.reset"), () -> {
            for (KeyMapping mapping : minecraft.options.keyMappings) {
                mapping.setKey(mapping.getDefaultKey());
            }
            KeyMapping.resetMapping();
            refresh();
        }), new Action(CommonComponents.GUI_DONE.getString(), this::onClose));
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (capturing()) {
            boolean handled = keys.keyPressed(event);
            refresh();
            return handled;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (capturing()) {
            boolean handled = keys.mouseClicked(event, doubleClick);
            refresh();
            return handled;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public void onClose() {
        keys.selectedKey = null;
        super.onClose();
    }
}
