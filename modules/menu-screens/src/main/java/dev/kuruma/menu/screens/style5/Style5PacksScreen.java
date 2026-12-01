package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionModel;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.util.Util;

/**
 * Style 5's resource pack list (ADR-0276), in place of vanilla's: the packs in use on top, highest priority
 * first, each with buttons to move it up or down or take it out; below them the packs available, each with a
 * button to add it. The selection, the order and the reload on Done are those of vanilla's pack model, which
 * the screen it stands in for keeps (its folder watch and file drops too), so what changes here changes there.
 */
final class Style5PacksScreen extends Style5ListScreen {

    private final PackSelectionScreen packs;
    private int ticks;

    Style5PacksScreen(StartScreenContext context, Screen vanilla) {
        super(context, vanilla, "startscreen.style5.packs");
        this.packs = (PackSelectionScreen) vanilla;
    }

    @Override
    protected void init() {
        // The model reports its changes to the screen's lists, which exist only after its init.
        vanilla.init(width, height);
        super.init();
    }

    @Override
    protected boolean searchable() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (++ticks % 10 == 0) {
            refresh();
        }
    }

    @Override
    protected void build(List<Row> out, String text) {
        PackSelectionModel model = packs.model;
        out.add(Row.heading(lang.get("startscreen.style5.packs.selected")));
        for (PackSelectionModel.Entry entry : model.getSelected().toList()) {
            add(out, entry, text, true);
        }
        out.add(Row.heading(lang.get("startscreen.style5.packs.available")));
        for (PackSelectionModel.Entry entry : model.getUnselected().toList()) {
            add(out, entry, text, false);
        }
    }

    private void add(List<Row> out, PackSelectionModel.Entry entry, String text, boolean selected) {
        String title = entry.getTitle().getString();
        if (!text.isEmpty() && !title.toLowerCase(Locale.ROOT).contains(text)) {
            return;
        }
        List<Chip> chips = new ArrayList<>(3);
        if (selected) {
            if (entry.canMoveUp()) {
                chips.add(new Chip(Glyph.UP, () -> {
                    entry.moveUp();
                    refresh();
                }));
            }
            if (entry.canMoveDown()) {
                chips.add(new Chip(Glyph.DOWN, () -> {
                    entry.moveDown();
                    refresh();
                }));
            }
            if (entry.canUnselect()) {
                chips.add(new Chip(Glyph.REMOVE, () -> {
                    entry.unselect();
                    refresh();
                }));
            }
        } else if (entry.canSelect()) {
            chips.add(new Chip(Glyph.ADD, () -> {
                entry.select();
                refresh();
            }));
        }
        out.add(new Row(title, entry.getDescription().getString(), false, false, 0, null, chips));
    }

    @Override
    protected List<Action> actions() {
        return List.of(new Action(lang.get("startscreen.style5.packs.folder"), () -> {
            Path dir = packs.packDir;
            Util.getPlatform().openPath(dir);
        }), new Action(CommonComponents.GUI_DONE.getString(), this::onClose));
    }

    @Override
    public void onFilesDrop(List<Path> files) {
        packs.onFilesDrop(files);
    }
}
