package dev.kuruma.hud.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Cooldowns in style 4's way; the reference has none (ADR-0026). A list panel as the effects': a
 * row per item, the longest left first - the item (18) at the left, its name in grey 160 after it,
 * the seconds left in white centred in a box at least 40 wide at the right - with a line in the
 * gap under the row filling as the cooldown passes. Rows come and go as the effects' do. The
 * header can be left out or given its own panel; without icons the rows start at the name.
 */
final class CooldownsRenderer implements HudRenderer<CooldownsView> {

    private static final float SIZE = 13;
    private static final ItemStack[] PREVIEW_ITEMS = {new ItemStack(Items.ENDER_PEARL), new ItemStack(Items.CHORUS_FRUIT)};
    private static final int[] PREVIEW_SECONDS = {12, 4};
    private static final float[] PREVIEW_FILL = {0.2f, 0.75f};

    private final Look look;
    private int[] order = new int[8];
    private int count;
    private boolean preview;
    private float width;

    CooldownsRenderer(Look look) {
        this.look = look;
    }

    private String name(CooldownsView view, int row) {
        return preview ? PREVIEW_ITEMS[row].getHoverName().getString() : view.name(order[row]).getString();
    }

    private String time(CooldownsView view, int row) {
        int seconds = preview ? PREVIEW_SECONDS[row] : Math.max(1, view.secondsLeft(order[row]));
        return look.tr("seconds").replace("%s", Integer.toString(seconds));
    }

    private float appear(CooldownsView view, int row, long now) {
        return preview ? 1 : Math.max(0, Math.min(1, view.appear(order[row], now)));
    }

    @Override
    public void measure(CooldownsView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? PREVIEW_ITEMS.length : view.size();
        if (count == 0) {
            box.size(0, 0);
            return;
        }
        if (order.length < count) {
            order = new int[count * 2];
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
        long now = System.currentTimeMillis();
        float icon = view.icons().visible() ? 27 : 0;
        boolean named = view.showNames();
        float widest = named ? 225 : 120;
        float rows = 0;
        boolean first = true;
        for (int row = 0; row < count; row++) {
            float timeBox = Math.max(40, look.width(SIZE, time(view, row)) + 8);
            widest = Math.max(widest, icon + (named ? look.width(SIZE, name(view, row)) : 0) + 7 + timeBox);
            float shown = appear(view, row, now);
            if (shown > 0.001f) {
                rows += (first ? 0 : Look.ROW_GAP * shown) + Look.ROW * shown;
                first = false;
            }
        }
        width = widest + 20;
        Look.size(box, width, Look.listHeight(Math.max(rows, 26), view.showHeader()));
    }

    @Override
    public void draw(GuiGraphics graphics, CooldownsView view, HudBox box) {
        if (count == 0) {
            return;
        }
        look.begin(graphics, box);
        long now = System.currentTimeMillis();
        float height = box.height() / Look.scale();
        float top = look.listPanel(width, height, look.tr("cooldowns"), view.showHeader(), view.darkenHeader());
        float offset = 0;
        for (int row = 0; row < count; row++) {
            float shown = appear(view, row, now);
            if (shown <= 0.001f) {
                continue;
            }
            float eased = Style4Curves.easeInOutCubic(shown);
            float rowHeight = Look.ROW * eased;
            float rowY = top + offset;
            float grow = 0.95f + 0.05f * Style4Curves.easeInOutQuad(shown);
            graphics.pose().pushMatrix();
            graphics.pose().translate(width / 2, rowY + rowHeight / 2).scale(grow)
                .translate(-width / 2, -(rowY + rowHeight / 2));
            float x = 10;
            if (view.icons().visible()) {
                ItemStack stack = preview ? PREVIEW_ITEMS[row] : view.stack(order[row]);
                // The game's items cannot be faded, so an item comes and goes with the row's size.
                graphics.pose().pushMatrix();
                graphics.pose().translate(x + 10, rowY + 10).scale(eased).translate(-(x + 10), -(rowY + 10));
                look.item(stack, x + 1, rowY + 1, 18);
                graphics.pose().popMatrix();
                x += 20 + 7;
            }
            float textY = rowY + (rowHeight - SIZE) * 0.5f;
            if (view.showNames()) {
                look.text(SIZE, name(view, row), x, textY, Look.NAME, eased);
            }
            String time = time(view, row);
            float timeWidth = look.width(SIZE, time);
            float timeBox = Math.max(40, timeWidth + 8);
            look.text(SIZE, time, width - 10 - timeBox + (timeBox - timeWidth) * 0.5f, textY - 1, Look.WHITE, eased);
            float fill = Math.max(0, Math.min(1, preview ? PREVIEW_FILL[row] : view.progress(order[row])));
            float lineX = x;
            float lineWidth = width - 10 - lineX;
            float lineY = rowY + rowHeight + 1.5f;
            if (view.timeBar().on(true)) {
                look.fill(lineX, lineY, lineWidth, 2, 1, Argb.fade(0x26FFFFFF, eased));
            }
            if (view.timeBar().on(true) && fill > 0.001f) {
                look.fill(lineX, lineY, Math.max(2, lineWidth * fill), 2, 1, Argb.fade(0xB3FFFFFF, eased));
            }
            graphics.pose().popMatrix();
            offset += (Look.ROW + Look.ROW_GAP) * shown;
        }
        look.end();
    }
}
