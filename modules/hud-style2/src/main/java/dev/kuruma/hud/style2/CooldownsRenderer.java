package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The reference's cooldowns: a card per item group, the longest left first, with the item small
 * at the left, a thin bar, the seconds left and a bar filling as the cooldown passes. While the
 * layout is edited and nothing cools down, the reference's two samples stand in. A header card
 * with the title and a clock stands above them unless the element leaves its header out.
 *
 * <p>The reference's card has no name; with the element's names setting on (ADR-0026) the item's name is
 * written dim at the right end of the seconds line, in what is left of it, cut with "..." (ADR-0335). The
 * card's size does not change.
 */
final class CooldownsRenderer implements HudRenderer<CooldownsView> {

    private static final float WIDTH = 92;
    private static final float HEIGHT = 20;
    private static final float GAP = 4;
    /** From the card's left edge to the seconds, and the right padding. */
    private static final float TEXT_X = 22;
    private static final float PAD_RIGHT = 6;
    private static final float NAME_GAP = 5;
    /** A name narrower than this is not worth writing. */
    private static final float MIN_NAME = 14;
    private static final int TEXT_SIZE = 4;
    private static final float HEADER = 20;
    /** The client's clock icon (shared with style 1's cooldowns); the reference has none. */
    private static final GuiTexture CLOCK = GuiTexture.classpath("/assets/kuruma/textures/hud/style2/clock.png");
    private static final ItemStack[] PREVIEW_ITEMS = {
        new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), new ItemStack(Items.ENDER_PEARL)};
    private static final int[] PREVIEW_SECONDS = {128, 16};
    private static final float[] PREVIEW_FILL = {0.12f, 0.76f};

    private final Kit kit;
    private int[] order = new int[8];
    private int count;
    private boolean preview;

    CooldownsRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(CooldownsView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? PREVIEW_ITEMS.length : view.size();
        if (order.length < count) {
            order = new int[Math.max(count, order.length * 2)];
        }
        for (int i = 0; i < count; i++) {
            order[i] = i;
        }
        if (!preview) {
            for (int i = 1; i < count; i++) {
                int index = order[i];
                int j = i - 1;
                while (j >= 0 && view.ticksLeft(order[j]) < view.ticksLeft(index)) {
                    order[j + 1] = order[j];
                    j--;
                }
                order[j + 1] = index;
            }
        }
        float header = view.showHeader() ? HEADER + GAP : 0;
        box.size(WIDTH, count == 0 ? 0 : header + count * HEIGHT + (count - 1) * GAP);
    }

    @Override
    public void draw(GuiGraphics graphics, CooldownsView view, HudBox box) {
        kit.update();
        long now = System.currentTimeMillis();
        float top = box.y();
        if (view.showHeader() && count > 0) {
            // The reference has no header here; its own header card, as the style's other panels (ADR-0026).
            float opacity = box.opacity();
            kit.clientRect(graphics, box.x(), top, WIDTH, HEADER, opacity);
            if (view.darkenHeader()) {
                kit.darkBand(graphics, box.x(), top, WIDTH, HEADER, opacity);
            }
            kit.text(graphics, 6, kit.tr("cooldowns"), box.x() + 8, top + 13, kit.text(215, opacity));
            var icons = view.icons();
            if (icons == null || icons.visible()) {
                Kit.image(graphics, CLOCK, box.x() + WIDTH - 8 - 10, top + 5, 10, 10,
                    kit.iconTint(icons, kit.text(210, opacity), opacity, now));
            }
            top += HEADER + GAP;
        }
        for (int row = 0; row < count; row++) {
            float x = box.x();
            float y = top + row * (HEIGHT + GAP);
            ItemStack stack;
            String name;
            int seconds;
            float fill;
            float opacity = box.opacity();
            if (preview) {
                stack = PREVIEW_ITEMS[row];
                name = view.showNames() ? stack.getHoverName().getString() : "";
                seconds = PREVIEW_SECONDS[row];
                fill = PREVIEW_FILL[row];
            } else {
                int index = order[row];
                stack = view.stack(index);
                name = view.showNames() ? view.name(index).getString() : "";
                // The reference shows whole seconds rounded up, at least one.
                seconds = Math.max(1, (view.ticksLeft(index) + 19) / 20);
                fill = view.progress(index);
                opacity *= view.appear(index, now);
            }
            card(graphics, x, y, stack, name, kit.tr("seconds").replace("%s", Integer.toString(seconds)), fill,
                view.timeBar().on(true), opacity);
        }
    }

    /**
     * The name a card writes: nothing when {@code name} is empty (the setting is off) or the room left of the
     * seconds is too small, else the name cut to the room.
     *
     * @param room the width between the end of the seconds and the card's right padding
     */
    static String shownName(String name, float room, java.util.function.ToDoubleFunction<String> width) {
        if (name == null || name.isEmpty() || room < MIN_NAME) {
            return "";
        }
        return Kit.trim(name, room, width);
    }

    private void card(GuiGraphics graphics, float x, float y, ItemStack stack, String name, String time, float fill,
                      boolean bar, float opacity) {
        kit.clientRect(graphics, x, y, WIDTH, HEIGHT, opacity);
        Kit.item(graphics, stack, x + 5, y + 3, 0.62f);
        Kit.round(graphics, x + 16, y + 4, 1.2f, 12, 0.6f, kit.text(45, opacity));
        kit.text(graphics, TEXT_SIZE, time, x + TEXT_X, y + 8.3f, kit.text(230, opacity));
        float timeWidth = kit.width(TEXT_SIZE, time);
        String written = shownName(name, WIDTH - PAD_RIGHT - TEXT_X - timeWidth - NAME_GAP, text -> kit.width(TEXT_SIZE, text));
        if (!written.isEmpty()) {
            kit.text(graphics, TEXT_SIZE, written, x + WIDTH - PAD_RIGHT - kit.width(TEXT_SIZE, written), y + 8.3f,
                kit.text(150, opacity));
        }
        if (!bar) {
            return;
        }
        float barX = x + 22;
        float barY = y + 14.2f;
        float barWidth = WIDTH - 28;
        float barHeight = 3;
        Kit.round(graphics, barX, barY, barWidth, barHeight, barHeight / 2, kit.text(60, opacity));
        float filled = barWidth * Math.min(1, Math.max(0, fill));
        if (filled > 0.01f) {
            filled = Math.max(filled, barHeight);
            Kit.round(graphics, barX, barY, Math.min(filled, barWidth), barHeight, barHeight / 2, kit.text(235, opacity));
        }
    }
}
