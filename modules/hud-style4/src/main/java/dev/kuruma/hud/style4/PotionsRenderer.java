package dev.kuruma.hud.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PotionsView;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffects;

/**
 * The reference's effects: a list panel at least 245 wide, a row of 20 per effect, 5 apart - the
 * effect's icon (20) at the left, its name in grey 160 after it, its time in white centred in a box
 * at least 40 wide at the right. Rows come and go as the key binds' do.
 *
 * <p>Every setting works here (ADR-0026): the header can be left out or given its own panel;
 * coloured effects show the name green or red by whether the effect helps; an ending effect's time
 * blinks; without icons the row starts at the name; "columns" lays the effects side by side, a
 * panel 54 by 60 each with the icon, the time and the level; effects run longest first, as in the
 * other styles; the layout editor shows two sample effects while there are none.
 */
final class PotionsRenderer implements HudRenderer<PotionsView> {

    private static final float SIZE = 13;
    private static final int GOOD = 0xFF55FF55;
    private static final int BAD = 0xFFFF5555;
    private static final float CARD_WIDTH = 54;
    private static final float CARD_HEIGHT = 60;
    private static final float CARD_GAP = 5;
    private static final String[] PREVIEW_LABELS = {"Speed II", "Strength"};
    private static final String[] PREVIEW_TIMES = {"1:30", "0:45"};

    private final Look look;
    private int count;
    private boolean preview;
    private boolean columns;
    private float width;
    private int[] order = new int[8];

    PotionsRenderer(Look look) {
        this.look = look;
    }

    private String label(PotionsView view, int row) {
        return preview ? PREVIEW_LABELS[row] : view.label(order[row]);
    }

    private String time(PotionsView view, int row) {
        return preview ? PREVIEW_TIMES[row] : view.duration(order[row]);
    }

    private float appear(PotionsView view, int row, long now) {
        return preview ? 1 : Math.max(0, Math.min(1, view.appear(order[row], now)));
    }

    /** The effects, the longest first. */
    private void sort(PotionsView view) {
        if (order.length < count) {
            order = new int[count * 2];
        }
        for (int i = 0; i < count; i++) {
            order[i] = i;
        }
        if (preview) {
            return;
        }
        for (int i = 1; i < count; i++) {
            int current = order[i];
            int ticks = view.ticksLeft(current);
            int j = i - 1;
            while (j >= 0 && view.ticksLeft(order[j]) < ticks) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = current;
        }
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? (view.arrangement() == PotionsView.Arrangement.SEPARATE ? 1 : PREVIEW_LABELS.length) : view.size();
        if (count == 0) {
            box.size(0, 0);
            return;
        }
        sort(view);
        columns = view.arrangement() == PotionsView.Arrangement.COLUMNS;
        long now = System.currentTimeMillis();
        if (columns) {
            float across = 0;
            for (int row = 0; row < count; row++) {
                across += (CARD_WIDTH + CARD_GAP) * appear(view, row, now);
            }
            Look.size(box, Math.max(across - CARD_GAP, 1), CARD_HEIGHT);
            place(view, box);
            return;
        }
        float widest = view.showNames() ? 225 : 120;
        float rows = 0;
        boolean first = true;
        for (int row = 0; row < count; row++) {
            float shown = appear(view, row, now);
            if (shown > 0.001f) {
                rows += (first ? 0 : Look.ROW_GAP * shown) + Look.ROW * shown;
                first = false;
            }
        }
        width = widest + 20;
        Look.size(box, width, Look.listHeight(Math.max(rows, 26), view.showHeader()));
        place(view, box);
    }

    /** The first place of the effects' list (ADR-0348); the separate slots keep their own. */
    private void place(PotionsView view, HudBox box) {
        if (view.arrangement() != PotionsView.Arrangement.SEPARATE) {
            TopRowStart.place(box, TopRowStart.Card.EFFECTS);
        }
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        if (count == 0) {
            return;
        }
        look.begin(graphics, box);
        long now = System.currentTimeMillis();
        if (columns) {
            drawColumns(graphics, view, now);
        } else {
            drawList(graphics, view, box, now);
        }
        look.end();
    }

    private void drawList(GuiGraphics graphics, PotionsView view, HudBox box, long now) {
        float height = box.height() / Look.scale();
        float top = look.listPanel(width, height, look.tr("potions"), view.showHeader(), view.darkenHeader());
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
                icon(graphics, view, row, x, rowY + 1, 20, eased);
                x += 20 + 7;
            }
            float textY = rowY + (rowHeight - SIZE) * 0.5f;
            int nameColor = !preview && view.coloredEffects()
                ? (view.beneficial(order[row]) ? GOOD : BAD) : Look.NAME;
            String time = time(view, row);
            float timeWidth = look.width(SIZE, time);
            float timeBox = Math.max(40, timeWidth + 8);
            if (view.showNames()) {
                // The card keeps its width (ADR-0348): a long name is cut before the time.
                look.text(SIZE, look.trim(label(view, row), SIZE, width - 10 - timeBox - 7 - x), x, textY, nameColor, eased);
            }
            float timeX = width - 10 - timeBox + (timeBox - timeWidth) * 0.5f;
            look.text(SIZE, time, timeX, textY - 1, Look.WHITE, eased * blink(view, row, now));
            if (view.timeBar().on(false)) {
                float lineWidth = width - 10 - x;
                float lineY = rowY + rowHeight + 1.5f;
                look.fill(x, lineY, lineWidth, 2, 1, Argb.fade(0x26FFFFFF, eased));
                float filled = lineWidth * progress(view, row);
                if (filled > 0.001f) {
                    look.fill(x, lineY, Math.max(2, filled), 2, 1, Argb.fade(0xB3FFFFFF, eased));
                }
            }
            graphics.pose().popMatrix();
            offset += (Look.ROW + Look.ROW_GAP) * shown;
        }
    }

    /** Side by side: a panel per effect with its icon, its time and its level. */
    private void drawColumns(GuiGraphics graphics, PotionsView view, long now) {
        float x = 0;
        for (int row = 0; row < count; row++) {
            float shown = appear(view, row, now);
            if (shown <= 0.001f) {
                continue;
            }
            float eased = Style4Curves.easeInOutCubic(shown);
            look.panel(x, 0, CARD_WIDTH, CARD_HEIGHT, 8, eased);
            if (view.icons().visible()) {
                icon(graphics, view, row, x + (CARD_WIDTH - 20) / 2, 8, 20, eased);
            }
            String time = time(view, row);
            int color = !preview && view.coloredEffects() ? (view.beneficial(order[row]) ? GOOD : BAD) : Look.WHITE;
            look.text(11, time, x + (CARD_WIDTH - look.width(11, time)) / 2, 34, color, eased * blink(view, row, now));
            String label = label(view, row);
            int space = label.lastIndexOf(' ');
            String level = space > 0 ? label.substring(space + 1) : "";
            if (!level.isEmpty() && level.chars().allMatch(c -> "IVXLCDM0123456789".indexOf(c) >= 0)) {
                look.text(9, level, x + (CARD_WIDTH - look.width(9, level)) / 2, 47, Look.NAME, eased);
            }
            if (view.timeBar().on(false)) {
                look.fill(x + 8, CARD_HEIGHT - 8, CARD_WIDTH - 16, 2, 1, Argb.fade(0x26FFFFFF, eased));
                float filled = (CARD_WIDTH - 16) * progress(view, row);
                if (filled > 0.001f) {
                    look.fill(x + 8, CARD_HEIGHT - 8, Math.max(2, filled), 2, 1, Argb.fade(0xB3FFFFFF, eased));
                }
            }
            x += (CARD_WIDTH + CARD_GAP) * shown;
        }
    }

    /** What is left of the effect, 0..1; the sample effects show a fixed share. */
    private float progress(PotionsView view, int row) {
        return preview ? (row == 0 ? 0.65f : 0.35f) : view.durationProgress(order[row]);
    }

    /** An ending effect's time blinks twice a second. */
    private float blink(PotionsView view, int row, long now) {
        if (preview || !view.ending(order[row])) {
            return 1;
        }
        return 0.4f + 0.6f * (0.5f + 0.5f * (float) Math.cos(now / 1000.0 * Math.PI * 4));
    }

    private void icon(GuiGraphics graphics, PotionsView view, int row, float x, float y, float size, float alpha) {
        var effect = preview
            ? (row == 0 ? MobEffects.SPEED : MobEffects.STRENGTH)
            : view.effect(order[row]);
        if (effect == null || BuiltInRegistries.MOB_EFFECT.getKey(effect.value()) == null) {
            look.panel(x, y, size, size, 4, alpha * 0.3f);
            return;
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y).scale(size / 18f);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(effect), 0, 0, 18, 18,
            Argb.fade(0xFFFFFFFF, alpha * look.opacity));
        graphics.pose().popMatrix();
    }
}
