package dev.kuruma.hooks.gui;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.CosmeticsView.Bounds;
import dev.kuruma.api.gui.CosmeticsView.Role;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.lwjgl.glfw.GLFW;

/**
 * The pause menu's cosmetics card (ADR-0476): the player as a doll, turning slowly, what is worn and a button to
 * the wardrobe. A click anywhere on the card (or Enter while it has focus) opens the {@link WardrobeScreen}.
 */
public final class PauseCosmeticsWidget extends AbstractWidget {

    private static final int ROW_HEIGHT = 21;
    private static final int HEADING_HEIGHT = 14;
    private static final int NOTE_STEP = 11;
    /** Degrees a second the doll turns on the card. */
    private static final float SPIN = 24.0f;

    private final PauseCosmeticsLayout layout;
    private final ServiceRegistry services;
    private final Cosmetics cosmetics;
    private final GuiOverlays overlays;
    private final LocalizationService lang;
    private final List<CosmeticsView.Row> rows = new ArrayList<>();

    public PauseCosmeticsWidget(PauseCosmeticsLayout layout, ServiceRegistry services) {
        super(layout.panel().x(), layout.panel().y(), layout.panel().width(), layout.panel().height(),
            Component.literal(services.require(LocalizationService.class).get("cosmetics.open")));
        this.layout = layout;
        this.services = services;
        cosmetics = services.require(Cosmetics.class);
        overlays = services.require(GuiOverlays.class);
        lang = services.require(LocalizationService.class);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        var list = layout.list();
        rows.clear();
        int y = list.y();
        rows.add(new CosmeticsView.Row(new Bounds(list.x(), y, list.width(), ROW_HEIGHT), Role.ACTION, lang.get("cosmetics.open"),
            "›", isHovered() || isFocused(), 0, false));
        y += ROW_HEIGHT + 6;
        rows.add(new CosmeticsView.Row(new Bounds(list.x(), y, list.width(), HEADING_HEIGHT), Role.CATEGORY, lang.get("cosmetics.worn"),
            "", false, 0, false));
        y += HEADING_HEIGHT + 3;
        List<String> worn = new ArrayList<>();
        for (var category : cosmetics.categories()) {
            for (var item : cosmetics.items(category.id())) {
                if (item.equipped().getAsBoolean()) {
                    worn.add(item.nameKey().startsWith("=") ? item.nameKey().substring(1) : lang.get(item.nameKey()));
                }
            }
        }
        int room = Math.max(1, (list.bottom() - y) / NOTE_STEP);
        if (worn.isEmpty()) {
            rows.add(note(list, y, lang.get("cosmetics.worn.none")));
        }
        for (int i = 0; i < worn.size() && i < room; i++) {
            boolean last = i == room - 1 && worn.size() > room;
            rows.add(note(list, y, last ? String.format(lang.get("cosmetics.worn.more"), worn.size() - i) : "· " + worn.get(i)));
            y += NOTE_STEP;
        }
        overlays.drawCosmetics(graphics, new CosmeticsView.Snapshot(layout.panel(), layout.doll(), list, null, null,
            lang.get("cosmetics.title"), "", "", rows, null, mouseX, mouseY));
        var client = Minecraft.getInstance();
        if (client.player != null) {
            var box = layout.doll();
            float turn = (Util.getMillis() % 15_000L) * SPIN / 1000.0f;
            CosmeticDoll.draw(graphics, new Bounds(box.x() + 1, box.y() + 3, box.width() - 2, box.height() - 6), client.player, turn, 1.0f);
        }
    }

    private static CosmeticsView.Row note(Bounds list, int y, String text) {
        return new CosmeticsView.Row(new Bounds(list.x(), y, list.width(), NOTE_STEP), Role.NOTE, text, "", false, 0, false);
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean doubleClick) {
        open();
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        if (isFocused() && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE)) {
            open();
            return true;
        }
        return false;
    }

    private void open() {
        var client = Minecraft.getInstance();
        client.setScreen(new WardrobeScreen(client.screen, services));
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        defaultButtonNarrationText(output);
    }
}
