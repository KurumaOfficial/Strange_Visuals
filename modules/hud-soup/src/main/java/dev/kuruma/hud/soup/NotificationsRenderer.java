package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * The reference's Notifications: centred blurred pills with a bell and the message, stacked
 * downwards, fading in and out.
 */
final class NotificationsRenderer implements HudRenderer<NotificationsView> {

    private static final GuiTexture BELL = GuiTexture.classpath("/assets/kuruma/textures/hud/bell.png");
    private static final float WIDTH = 100;
    private static final float HEIGHT = 15;
    private static final float ICON = 8;
    private static final float ICON_GAP = 3;
    private static final float PADDING = 5;
    private static final float TEXT_SIZE = 12;

    private final ClientTheme theme;

    NotificationsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.size(WIDTH, HEIGHT);
        box.pinX((int) ((screenWidth - WIDTH) / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        SoupPalette.use(theme.palette());
        long now = System.currentTimeMillis();
        view.refresh(now);
        if (view.size() == 0) {
            pill(graphics, view, box, view.example(), box.y(), box.opacity(), now);
            return;
        }
        float offset = 0;
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            pill(graphics, view, box, view.text(i), box.y() + offset, appear * box.opacity(), now);
            offset += (HEIGHT + 3) * appear;
        }
    }

    private void pill(GuiGraphics graphics, NotificationsView view, HudBox box, Component text, float y,
                      float alpha, long now) {
        float textWidth = dev.kuruma.render.Fonts.width(FontFamily.INTER, TEXT_SIZE / 2, text.getVisualOrderText());
        float width = ICON + ICON_GAP + textWidth + PADDING * 2;
        float x = box.x() + (WIDTH - width) / 2;
        Draw.frosted(graphics, x, y, width, HEIGHT, 3, Argb.fade(SoupPalette.rect(0.7f), alpha));
        if (view.icons().visible()) {
            Draw.sprite(graphics, BELL, x + PADDING, y + 3.5f, ICON, ICON,
                Argb.fade(HudKit.iconColor(view.icons(), theme, now), alpha));
        }
        Draw.text(graphics, FontFamily.INTER, TEXT_SIZE / 2, text.getVisualOrderText(),
            (int) (x + PADDING + ICON + ICON_GAP), y + 6.5f - 3, Argb.fade(SoupPalette.text(1), alpha));
    }
}
