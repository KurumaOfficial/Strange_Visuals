package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PotionsView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.RenderPipelines;

/**
 * The reference's Potions: a header with the title and a potion icon, then one line per effect -
 * its icon, a separator, the name and level, and the time on the right, which flashes red in the
 * last six seconds. Lines grow in and shrink out.
 *
 * <p>Columns, the style 2 arrangement, are drawn here in this style's way when chosen
 * (ADR-0026): a rounded card per effect with its icon, a vertical bar of the time left out of a minute
 * and a half in the accent gradient (green or red for coloured effects) and the time, which flashes as
 * in the list; the header, when shown, is a strip above the cards. Cards widen in and narrow out.
 */
final class PotionsRenderer implements HudRenderer<PotionsView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/potion.png");
    private static final float HEADER = 16;
    private static final float PADDING = 5;
    private static final float LINE = 11;
    private static final float MIN_WIDTH = 80;
    /** The least width of a list that writes no names: the icon, the line and the time. */
    private static final float BARE_WIDTH = 52;
    private static final float TITLE_SIZE = 15;
    private static final float LINE_SIZE = 13;
    private static final int GOOD = 0xFF55FF55;
    private static final int BAD = 0xFFFF5555;
    private static final float CARD_WIDTH = 24;
    private static final float CARD_HEIGHT = 46;
    private static final float CARD_GAP = 3;
    private static final float BAR_HEIGHT = 18;
    /** The time a full bar stands for, as the style 2 columns. */
    private static final float FULL_SECONDS = 90;

    private final ClientTheme theme;
    private final boolean style5;

    PotionsRenderer(ClientTheme theme, boolean style5) {
        this.theme = theme;
        this.style5 = style5;
    }

    private static boolean columns(PotionsView view) {
        return view.arrangement() == PotionsView.Arrangement.COLUMNS;
    }

    private static boolean emptySlot(PotionsView view, HudBox box) {
        return box.editing() && view.arrangement() == PotionsView.Arrangement.SEPARATE && view.size() == 0;
    }

    private boolean compactSlot(PotionsView view) {
        return style5 && view.arrangement() == PotionsView.Arrangement.SEPARATE;
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        if (compactSlot(view)) {
            box.size(CARD_WIDTH, CARD_HEIGHT);
            return;
        }
        long now = System.currentTimeMillis();
        if (columns(view)) {
            float cards = 0;
            for (int i = 0; i < view.size(); i++) {
                cards += (CARD_WIDTH + CARD_GAP) * view.appear(i, now);
            }
            cards = Math.max(0, cards - CARD_GAP);
            float header = view.showHeader() ? HEADER + CARD_GAP : 0;
            float title = view.showHeader() ? HudKit.width(TITLE_SIZE, "Potions") + 25 : 0;
            box.size(Math.max(Math.max(cards, title), CARD_WIDTH), header + CARD_HEIGHT);
            return;
        }
        boolean named = view.showNames();
        float width = named ? MIN_WIDTH : BARE_WIDTH;
        float height = view.showHeader() ? HEADER + 7 : 7;
        if (emptySlot(view, box)) {
            height += LINE;
        }
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, (int) HudKit.width(LINE_SIZE, (named ? view.label(i) : "") + view.duration(i)) + 30);
            height += (int) (LINE * view.appear(i, now));
        }
        box.size(width, height);
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float height = box.height();
        float opacity = box.opacity();
        int text = Argb.fade(Style1Palette.text(1), opacity);
        if (compactSlot(view)) {
            if (view.size() > 0) {
                card(graphics, view, 0, x, y, opacity * view.appear(0, now), now);
            } else if (box.editing()) {
                HudKit.panel(graphics, x, y, width, height, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
                HudKit.text(graphics, LINE_SIZE, "—", x + (width - HudKit.width(LINE_SIZE, "—")) / 2,
                    y + height / 2, text);
            }
            return;
        }
        if (columns(view)) {
            drawColumns(graphics, view, x, y, width, opacity, now);
            return;
        }
        if (view.showHeader()) {
            HudKit.headed(graphics, x, y, width, HEADER, height, view.darkenHeader(), opacity);
            HudKit.text(graphics, TITLE_SIZE, "Potions", (int) (x + PADDING), (int) (y + 6.5f), text);
            if (view.icons().visible()) {
                Draw.sprite(graphics, ICON, x + width - 8 - 4, y + 4, 8, 8,
                    Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            }
        } else {
            HudKit.panel(graphics, x, y, width, height, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
        }
        if (emptySlot(view, box)) {
            HudKit.text(graphics, LINE_SIZE, "—", x + PADDING, y + 8, text);
            return;
        }
        float centerX = x + width / 2;
        float offset = view.showHeader() ? (int) (HEADER + 7) : 7;
        int separator = Argb.fade(Style1Palette.outline(0.75f, 0.5f), opacity);
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            float lineY = y + offset;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, lineY);
            graphics.pose().scale(1, appear);
            graphics.pose().translate(-centerX, -lineY);
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(view.effect(i)),
                (int) (x + 5), (int) lineY - 2, 8, 8, Argb.fade(0xFFFFFFFF, opacity));
            Draw.rect(graphics, x + 14, lineY - 1, 0.5f, 7, separator);
            int nameColor = view.coloredEffects() ? (view.beneficial(i) ? GOOD : BAD) : Style1Palette.text(1);
            int timeColor = view.ending(i)
                ? HudKit.mix(Style1Palette.text(1), BAD, HudKit.blink(now, 1000, 8)) : Style1Palette.text(1);
            if (view.showNames()) {
                HudKit.text(graphics, LINE_SIZE, view.label(i), x + 18, lineY + 1, Argb.fade(nameColor, opacity));
            }
            String time = view.duration(i);
            HudKit.text(graphics, LINE_SIZE, time, x + width - 5 - HudKit.width(LINE_SIZE, time), lineY + 1,
                Argb.fade(timeColor, opacity));
            if (view.timeBar().on(false)) {
                rowBar(graphics, view, i, x + 5, lineY + 8, width - 10, opacity);
            }
            graphics.pose().popMatrix();
            offset += (int) (LINE * appear);
        }
    }

    /** The thin bar of the time an effect has left, under its row of the list. */
    private void rowBar(GuiGraphics graphics, PotionsView view, int index, float x, float y, float width, float opacity) {
        Draw.roundRect(graphics, x, y, width, 1, 0.5f, Argb.fade(Style1Palette.text(0.15f), opacity));
        float fill = width * view.durationProgress(index);
        if (fill > 0.5f) {
            int color = view.coloredEffects() ? (view.beneficial(index) ? GOOD : BAD) : Style1Palette.accent(theme, 0);
            Draw.roundRect(graphics, x, y, fill, 1, 0.5f, Argb.fade(color, opacity));
        }
    }

    private void drawColumns(GuiGraphics graphics, PotionsView view, float x, float y, float width, float opacity,
                             long now) {
        float top = y;
        if (view.showHeader()) {
            int tint = view.darkenHeader() ? Style1Palette.rectDarker(0.9f) : Style1Palette.rect(0.7f);
            HudKit.panel(graphics, x, y, width, HEADER, 4, 4, 4, 4, tint, opacity);
            HudKit.text(graphics, TITLE_SIZE, "Potions", (int) (x + PADDING), (int) (y + 6.5f),
                Argb.fade(Style1Palette.text(1), opacity));
            if (view.icons().visible()) {
                Draw.sprite(graphics, ICON, x + width - 12, y + 4, 8, 8,
                    Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            }
            top += HEADER + CARD_GAP;
        }
        float cardX = x;
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            if (appear <= 0) {
                continue;
            }
            float centerX = cardX + CARD_WIDTH * appear / 2;
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, top);
            graphics.pose().scale(appear, 1);
            graphics.pose().translate(-(cardX + CARD_WIDTH / 2), -top);
            card(graphics, view, i, cardX, top, opacity * appear, now);
            graphics.pose().popMatrix();
            cardX += (CARD_WIDTH + CARD_GAP) * appear;
        }
    }

    private void card(GuiGraphics graphics, PotionsView view, int index, float x, float y, float opacity, long now) {
        HudKit.panel(graphics, x, y, CARD_WIDTH, CARD_HEIGHT, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(view.effect(index)),
            (int) (x + CARD_WIDTH / 2 - 5), (int) (y + 4), 10, 10, Argb.fade(0xFFFFFFFF, opacity));
        int ticks = view.ticksLeft(index);
        float progress = ticks < 0 ? 1 : Math.clamp(ticks / 20f / FULL_SECONDS, 0, 1);
        float barX = x + CARD_WIDTH / 2 - 1.5f;
        float barY = y + 17;
        boolean bar = view.timeBar().on(true);
        if (bar) {
            Draw.roundRect(graphics, barX, barY, 3, BAR_HEIGHT, 1, Argb.fade(Style1Palette.mainGui(), opacity));
        }
        float fill = bar ? BAR_HEIGHT * progress : 0;
        if (fill > 0) {
            float fillY = barY + BAR_HEIGHT - fill;
            if (view.coloredEffects()) {
                Draw.roundRect(graphics, barX, fillY, 3, fill, 1,
                    Argb.fade(view.beneficial(index) ? GOOD : BAD, opacity));
            } else {
                Draw.gradientRect(graphics, barX, fillY, 3, fill, 1,
                    Argb.fade(Style1Palette.accent(theme, index * 40), opacity), Argb.fade(Style1Palette.accent(theme, index * 40 + 90), opacity),
                    Argb.fade(Style1Palette.accent(theme, index * 40 + 180), opacity), Argb.fade(Style1Palette.accent(theme, index * 40 + 270), opacity));
            }
        }
        String time = view.duration(index);
        int timeColor = view.ending(index)
            ? HudKit.mix(Style1Palette.text(1), BAD, HudKit.blink(now, 1000, 8)) : Style1Palette.text(1);
        float size = 11;
        HudKit.text(graphics, size, time, x + CARD_WIDTH / 2 - HudKit.width(size, time) / 2, y + 38.5f,
            Argb.fade(timeColor, opacity));
    }
}
