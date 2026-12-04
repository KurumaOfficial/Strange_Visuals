package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.BannerView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's greeting and "server not responding" notice (ADR-0411): the reference's "Welcomer" and "LagOMeter" as bare
 * text centred on the screen, the title in the colour of the HUD text - turning red as the danger grows - and the detail
 * under it in white, fading in and out with the view's own fade.
 */
final class Style9BannerRenderer implements HudRenderer<BannerView> {

    private static final int ALERT = 0xFFFF5555;
    private static final float MIN_WIDTH = 90;

    private final Style9Text text;

    Style9BannerRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(BannerView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float width = Math.max(Math.max(Style9Text.width(view.title()), Style9Text.width(view.detail())), MIN_WIDTH);
        box.size((float) Math.ceil(width), view.detail().isEmpty() ? Style9Text.LINE : Style9Text.LINE * 2);
        box.pinX((Minecraft.getInstance().getWindow().getGuiScaledWidth() - width) / 2f);
    }

    @Override
    public void draw(GuiGraphics graphics, BannerView view, HudBox box) {
        Style1Palette.use(text.theme());
        float alpha = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (alpha <= 0) {
            return;
        }
        String title = view.title();
        Style9Text.draw(graphics, title, box.x() + (box.width() - Style9Text.width(title)) / 2f, box.y(),
            Argb.mix(text.line(System.currentTimeMillis(), 0), ALERT, view.danger()), alpha);
        String detail = view.detail();
        if (!detail.isEmpty()) {
            Style9Text.draw(graphics, detail, box.x() + (box.width() - Style9Text.width(detail)) / 2f,
                box.y() + Style9Text.LINE, Style9Text.VALUE, alpha);
        }
    }
}
