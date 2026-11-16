package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's watermark: the logo and the client's name, then a segment for each chosen part,
 * each after a thin bar. A segment slides in and fades as it is switched on, and the box eases to
 * its new width.
 *
 * <p>The logo and name always show, as in the reference; the parts follow the watermark's own
 * choice, in the reference's order (name, FPS, ping, time, server) with our extra parts among them.
 */
final class WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final String TITLE = "Kuruma Visuals";
    private static final float HEIGHT = 20;
    private static final int SIZE = 7;
    private static final float WIDTH_SPEED = 0.18f;
    private static final float SEGMENT_SPEED = 0.22f;
    private static final Part[] ORDER = {
        Part.USER, Part.ROLE, Part.FPS, Part.PING, Part.MEMORY, Part.CPU, Part.TIME, Part.SERVER_IP};

    private final Kit kit;
    private final Kit.Clock clock = new Kit.Clock();
    private final float[] progress = new float[Part.values().length];
    private float width = Float.NaN;

    WatermarkRenderer(Kit kit) {
        this.kit = kit;
    }

    private float base() {
        return 15 + Kit.width(SIZE, TITLE) + 6;
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        float frames = clock.frames();
        float target = base();
        for (Part part : ORDER) {
            int index = part.ordinal();
            progress[index] = Kit.approach(progress[index], view.shows(part) ? 1 : 0, SEGMENT_SPEED, frames);
            if (progress[index] > 0.001f) {
                target += (Kit.width(SIZE, view.text(part)) + 6) * progress[index];
            }
        }
        width = Float.isNaN(width) ? target : Kit.lerp(width, target, WIDTH_SPEED, frames);
        box.size(width - 2, HEIGHT);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        kit.clientRect(graphics, x, y, box.width(), HEIGHT, opacity);
        int label = kit.text(178, opacity);
        Kit.image(graphics, Kit.LOGO, x + 4.09f, y + 4, 8.17f, 8, label);
        Kit.text(graphics, SIZE, TITLE, x + 15, y + 10.5f, label);
        float cursor = x + base();
        for (Part part : ORDER) {
            float p = progress[part.ordinal()];
            if (p <= 0.01f) {
                continue;
            }
            CharSequence text = view.text(part);
            float drawX = cursor - (1 - p) * 6;
            Kit.round(graphics, drawX - 3, y + 4, 1, 8, 0.5f, kit.text((int) (150 * p), opacity));
            Kit.text(graphics, SIZE, text, drawX, y + 10.5f, kit.text((int) (178 * p), opacity));
            cursor += (Kit.width(SIZE, text) + 6) * p;
        }
    }
}
