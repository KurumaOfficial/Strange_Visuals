package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerInfoView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's coordinates panel, one per chosen reading: an icon, a thin bar, and the reading
 * centred in the rest, at least 54 units wide. The readings sit side by side or one under another,
 * as the player info's layout says, 4 units apart.
 *
 * <p>The reference had coordinates only; speed and ticks take the same panel with an icon of the
 * reference's set (its arrow, pointing ahead, and its Minecraft head).
 *
 * <p>Every player info setting works here, in this style's way (ADR-0026): "mono" sets all readings
 * on one client rect with a bar between them, the backing can be left out, icons follow the HUD's
 * icon choice, and the bars can take the accent, still or pulsing.
 */
final class PlayerInfoRenderer implements HudRenderer<PlayerInfoView> {

    private static final float HEIGHT = 18;
    private static final float MIN_WIDTH = 54;
    private static final float ICON_SPACE = 18;
    private static final float GAP = 4;
    private static final int SIZE = 7;
    private static final GuiTexture ARROW = GuiTexture.classpath("/assets/kuruma/textures/hud/strange_legacy/arrow.png");
    private static final GuiTexture SERVER = GuiTexture.classpath("/assets/kuruma/textures/hud/strange_legacy/icon.png");

    private final Kit kit;

    PlayerInfoRenderer(Kit kit) {
        this.kit = kit;
    }

    private static float panelWidth(String text) {
        return Math.max(MIN_WIDTH, Kit.width(SIZE, text) + ICON_SPACE + 8);
    }

    @Override
    public void measure(PlayerInfoView view, HudBox box) {
        boolean vertical = view.layout() == PlayerInfoView.Layout.VERTICAL;
        float width = 0;
        float height = 0;
        for (int i = 0; i < view.size(); i++) {
            float panel = panelWidth(view.text(i));
            if (vertical) {
                width = Math.max(width, panel);
                height += (i == 0 ? 0 : GAP) + HEIGHT;
            } else {
                width += (i == 0 ? 0 : GAP) + panel;
                height = HEIGHT;
            }
        }
        box.size(width, height);
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerInfoView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        boolean vertical = view.layout() == PlayerInfoView.Layout.VERTICAL;
        boolean mono = view.style() == PlayerInfoView.Style.MONO;
        float x = box.x();
        float y = box.y();
        long now = System.currentTimeMillis();
        if (mono && view.showBackground()) {
            kit.clientRect(graphics, box.x(), box.y(), box.width(), box.height(), opacity);
        }
        for (int i = 0; i < view.size(); i++) {
            String text = view.text(i);
            float width = vertical && mono ? box.width() : panelWidth(text);
            if (mono && i > 0) {
                // One rect for all: a bar between the readings in place of the gap.
                int bar = separator(view, opacity, now, i, 45);
                if (vertical) {
                    Kit.round(graphics, x + 4, y - GAP / 2 - 0.5f, width - 8, 1, 0.5f, bar);
                } else {
                    Kit.round(graphics, x - GAP / 2 - 0.5f, y + 3.5f, 1, 11, 0.5f, bar);
                }
            }
            panel(graphics, view, view.reading(i), text, x, y, width, opacity, !mono && view.showBackground(), now, i);
            if (vertical) {
                y += HEIGHT + GAP;
            } else {
                x += width + GAP;
            }
        }
    }

    private void panel(GuiGraphics graphics, PlayerInfoView view, PlayerInfoView.Reading reading, String text, float x,
                       float y, float width, float opacity, boolean backing, long now, int index) {
        if (backing) {
            kit.clientRect(graphics, x, y, width, HEIGHT, opacity);
        }
        var icons = view.icons();
        boolean shown = icons == null || icons.visible();
        float textStart = x + 4;
        if (shown) {
            float icon = 8;
            float iconX = x + (ICON_SPACE - icon) / 2 + 1;
            float iconY = y + (HEIGHT - icon) / 2;
            int iconColor = kit.iconTint(icons, kit.text(220, opacity), opacity, now);
            switch (reading) {
                case XYZ -> Kit.image(graphics, Kit.COORD, iconX, iconY, icon, icon, iconColor);
                // The reference's arrow points back; flipped, it points ahead.
                case BPS -> Draw.sprite(graphics, ARROW, iconX, iconY, icon, icon, 1, 0, 0, 1, iconColor);
                case TPS -> Kit.image(graphics, SERVER, iconX, iconY, icon, icon, iconColor);
            }
            float separator = x + ICON_SPACE - 5;
            Kit.round(graphics, separator, y + 3.5f, 1, 11, 0.5f, separator(view, opacity, now, index, 45));
            textStart = separator + 4;
        }
        float textWidth = Kit.width(SIZE, text);
        float areaX = textStart;
        float areaWidth = width - (areaX - x) - 4;
        Kit.text(graphics, SIZE, text, areaX + (areaWidth - textWidth) / 2, y + 11.2f, kit.text(230, opacity));
    }

    /** A bar: the text colour at {@code alpha} as the reference, or the accent - still or pulsing. */
    private int separator(PlayerInfoView view, float opacity, long now, int index, int alpha) {
        if (!view.coloredSeparators()) {
            return kit.text(alpha, opacity);
        }
        int accent = kit.theme().accent();
        int color = view.separatorGradient() ? dev.kuruma.api.anim.ColorCycles.accentFade(accent, index * 30, now) : accent;
        return Kit.with(color, 200, opacity);
    }
}
