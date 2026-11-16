package dev.kuruma.hud.soup;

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
 */
final class PotionsRenderer implements HudRenderer<PotionsView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/potion.png");
    private static final float HEADER = 16;
    private static final float PADDING = 5;
    private static final float LINE = 11;
    private static final float MIN_WIDTH = 80;
    private static final float TITLE_SIZE = 15;
    private static final float LINE_SIZE = 13;
    private static final int GOOD = 0xFF55FF55;
    private static final int BAD = 0xFFFF5555;

    private final ClientTheme theme;

    PotionsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        long now = System.currentTimeMillis();
        float width = MIN_WIDTH;
        float height = view.showHeader() ? HEADER + 7 : 7;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, (int) HudKit.width(LINE_SIZE, view.label(i) + view.duration(i)) + 30);
            height += (int) (LINE * view.appear(i, now));
        }
        box.size(width, height);
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        SoupPalette.use(theme.palette());
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float height = box.height();
        float opacity = box.opacity();
        int text = Argb.fade(SoupPalette.text(1), opacity);
        if (view.showHeader()) {
            int headerTint = view.darkenHeader() ? SoupPalette.rectDarker(0.9f) : SoupPalette.rect(0.7f);
            HudKit.panel(graphics, x, y, width, HEADER, 4, 4, 0, 0, headerTint, opacity);
            HudKit.panel(graphics, x, y + HEADER, width, height - HEADER, 0, 0, 4, 4, SoupPalette.rect(0.7f), opacity);
            HudKit.text(graphics, TITLE_SIZE, "Potions", (int) (x + PADDING), (int) (y + 6.5f), text);
            if (view.icons().visible()) {
                Draw.sprite(graphics, ICON, x + width - 8 - 4, y + 4, 8, 8,
                    Argb.fade(HudKit.iconColor(view.icons(), theme, now), opacity));
            }
        } else {
            HudKit.panel(graphics, x, y, width, height, 4, 4, 4, 4, SoupPalette.rect(0.7f), opacity);
        }
        float centerX = x + width / 2;
        float offset = view.showHeader() ? (int) (HEADER + 7) : 7;
        int separator = Argb.fade(SoupPalette.outline(0.75f, 0.5f), opacity);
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
            int nameColor = view.coloredEffects() ? (view.beneficial(i) ? GOOD : BAD) : SoupPalette.text(1);
            int timeColor = view.ending(i)
                ? HudKit.mix(SoupPalette.text(1), BAD, HudKit.blink(now, 1000, 8)) : SoupPalette.text(1);
            HudKit.text(graphics, LINE_SIZE, view.label(i), x + 18, lineY + 1, Argb.fade(nameColor, opacity));
            String time = view.duration(i);
            HudKit.text(graphics, LINE_SIZE, time, x + width - 5 - HudKit.width(LINE_SIZE, time), lineY + 1,
                Argb.fade(timeColor, opacity));
            graphics.pose().popMatrix();
            offset += (int) (LINE * appear);
        }
    }
}
