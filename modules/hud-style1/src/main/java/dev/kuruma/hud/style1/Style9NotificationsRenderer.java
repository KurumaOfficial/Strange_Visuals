package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.Argb;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * Style 9's notifications (ADR-0399): the stack as lines of bare text centred on the screen, one under the other, each
 * fading in and out, in the colour of the HUD text (a message's own colours stay), the reference draws no pill. A message's own
 * colours leave no room for a shadow, so it has none. With nothing to show the example line stands in for the editor.
 */
final class Style9NotificationsRenderer implements HudRenderer<NotificationsView> {

    private static final float WIDTH = 160;

    private final Style9Text text;

    Style9NotificationsRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.size(WIDTH, Style9Text.LINE);
        box.pinX((int) ((screenWidth - WIDTH) / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        view.refresh(now);
        if (view.size() == 0) {
            line(graphics, box, view.example(), box.y(), box.opacity(), now, 0);
            return;
        }
        float offset = 0;
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            line(graphics, box, view.text(i), box.y() + offset, appear * box.opacity(), now, offset);
            offset += Style9Text.LINE * appear;
        }
    }

    private void line(GuiGraphics graphics, HudBox box, Component message, float y, float alpha, long now, float down) {
        float width = HudKit.styledWidth(Style9Text.SIZE, message);
        float x = box.x() + (WIDTH - width) / 2;
        HudKit.styled(graphics, Style9Text.SIZE, message, x, y + 4, Argb.fade(text.line(now, down), alpha));
    }
}
