package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * Notifications in style 4's way; the reference has none (ADR-0026). A panel 30 tall per message,
 * centred across the screen and stacked downwards 5 apart: with icons a bell (13) at the left, then
 * the message (13, in its own colours) 10 from each end. A message fades in as it drops 6 units
 * into its place, and the ones below close up as it fades out. While the layout is edited and
 * nothing is shown, the example message stands in.
 */
final class NotificationsRenderer implements HudRenderer<NotificationsView> {

    private static final float HEIGHT = 30;
    private static final float GAP = 5;
    private static final float SIZE = 13;
    private static final float ICON = 13;
    private static final float DROP = 6;

    private final Look look;
    private float width;

    NotificationsRenderer(Look look) {
        this.look = look;
    }

    private float cardWidth(NotificationsView view, Component text) {
        return 10 + (view.icons().visible() ? ICON + 7 : 0) + look.width(SIZE, text) + 10;
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        long now = System.currentTimeMillis();
        view.refresh(now);
        float widest = view.size() == 0 ? cardWidth(view, view.example()) : 0;
        for (int i = 0; i < view.size(); i++) {
            widest = Math.max(widest, cardWidth(view, view.text(i)));
        }
        width = Math.max(widest, 120);
        Look.size(box, width, HEIGHT);
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.pinX(Math.round((screenWidth - box.width()) / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        long now = System.currentTimeMillis();
        look.begin(graphics, box);
        if (view.size() == 0) {
            if (box.editing()) {
                card(view, view.example(), 0, 1, now);
            }
        } else {
            float offset = 0;
            for (int i = 0; i < view.size(); i++) {
                float appear = Math.max(0, Math.min(1, view.appear(i, now)));
                float eased = 1 - (1 - appear) * (1 - appear);
                card(view, view.text(i), offset - DROP * (1 - eased), appear, now);
                offset += (HEIGHT + GAP) * appear;
            }
        }
        look.end();
    }

    private void card(NotificationsView view, Component text, float y, float alpha, long now) {
        if (alpha < 0.004f) {
            return;
        }
        float cardWidth = cardWidth(view, text);
        float x = (width - cardWidth) / 2;
        look.panel(x, y, cardWidth, HEIGHT, 8, alpha);
        float textX = x + 10;
        float textY = Look.centered(SIZE, y + HEIGHT / 2);
        if (view.icons().visible()) {
            look.icon(Look.icon("bell"), textX, textY + 0.5f, ICON, look.iconColor(view.icons(), Look.WHITE, now), alpha);
            textX += ICON + 7;
        }
        look.text(SIZE, text, textX, textY, Look.WHITE, alpha);
    }
}
