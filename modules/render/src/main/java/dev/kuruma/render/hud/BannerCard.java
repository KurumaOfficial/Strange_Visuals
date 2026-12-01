package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.BannerView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The short notice of every layout (ADR-0230): a title and a line under it in one panel of the
 * layout's design, centred on the screen horizontally, fading in and out with the view's own
 * fade. The title turns from the text colour to red as the view's danger grows.
 */
public final class BannerCard implements HudRenderer<BannerView> {

    /** The warning colour the title reaches at full danger. */
    private static final int ALERT = 0xFFFF5555;

    private static final float MIN_WIDTH = 90;

    private final InfoPaint paint;

    /** @param nativeLook the layout's own design, used when the user keeps it */
    public BannerCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.paint = new InfoPaint(theme, nativeLook);
    }

    @Override
    public void measure(BannerView view, HudBox box) {
        paint.resolve();
        view.frame(System.currentTimeMillis());
        float inner = Math.max(paint.width(view.title()), paint.width(view.detail()));
        int lines = view.detail().isEmpty() ? 1 : 2;
        // An empty notice still measures something while the HUD is edited, so it can be grabbed.
        float width = Math.max(inner + InfoPaint.PAD_X * 2, MIN_WIDTH);
        box.size(width, paint.lineHeight() * lines + InfoPaint.PAD_Y * 2 + (lines - 1) * 2);
        box.pinX((Minecraft.getInstance().getWindow().getGuiScaledWidth() - width) / 2f);
    }

    @Override
    public void draw(GuiGraphics graphics, BannerView view, HudBox box) {
        paint.resolve();
        float alpha = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (alpha <= 0) {
            return;
        }
        paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), alpha);
        float y = box.y() + InfoPaint.PAD_Y;
        String title = view.title();
        paint.text(graphics, title, box.x() + (box.width() - paint.width(title)) / 2f, y,
            Argb.mix(paint.text(), ALERT, view.danger()), alpha);
        String detail = view.detail();
        if (!detail.isEmpty()) {
            paint.text(graphics, detail, box.x() + (box.width() - paint.width(detail)) / 2f,
                y + paint.lineHeight() + 2, paint.description(), alpha);
        }
    }
}
