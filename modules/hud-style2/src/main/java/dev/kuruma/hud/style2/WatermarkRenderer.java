package dev.kuruma.hud.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's watermark: the logo and the client's name, then a segment for each chosen part,
 * each after a thin bar. A segment slides in and fades as it is switched on, and the box eases to
 * its new width.
 *
 * <p>Every watermark setting works here, in this style's way (ADR-0026): the logo and the name are
 * parts the user can hide like the others; parts carry the client's icons when icons are shown;
 * separators can take the accent, still or pulsing; the panel can be left out; and "split" gives each
 * part a client rect of its own instead of separators. The parts keep the reference's order (name,
 * FPS, ping, time, server) with our extra parts among them.
 */
final class WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float HEIGHT = 20;
    private static final int SIZE = 7;
    private static final float WIDTH_SPEED = 0.18f;
    private static final float SEGMENT_SPEED = 0.22f;
    private static final float ICON = 8;
    private static final float SPLIT_GAP = 3;
    private static final Part[] ORDER = {
        Part.USER, Part.ROLE, Part.FPS, Part.PING, Part.MEMORY, Part.CPU, Part.TIME, Part.SERVER_IP};

    private final Kit kit;
    private final float height;
    private final float baseline;
    private final float logoSize;
    private final int nameSize;
    private final int detailSize;
    private final Kit.Clock clock = new Kit.Clock();
    private final float[] progress = new float[Part.values().length];
    private final GuiTexture[] icons = new GuiTexture[Part.values().length];
    private float width = Float.NaN;

    WatermarkRenderer(Kit kit) {
        this.kit = kit;
        height = kit.layout() == Style2HudLayout.LEGACY ? HEIGHT : 17;
        baseline = kit.layout() == Style2HudLayout.LEGACY ? 10.5f : 11;
        logoSize = kit.layout() == Style2HudLayout.MODERN ? 10 : 9;
        nameSize = kit.layout() == Style2HudLayout.MODERN ? 8 : SIZE;
        detailSize = kit.layout() == Style2HudLayout.LEGACY ? SIZE : 6;
        // The client's part icons, shared with the style 1 style; the reference had none.
        icons[Part.ROLE.ordinal()] = icon("role");
        icons[Part.USER.ordinal()] = icon("player");
        icons[Part.FPS.ordinal()] = icon("fps");
        icons[Part.SERVER_IP.ordinal()] = icon("server");
        icons[Part.PING.ordinal()] = icon("ping");
        icons[Part.MEMORY.ordinal()] = icon("ram");
        icons[Part.CPU.ordinal()] = icon("cpu");
    }

    private static GuiTexture icon(String name) {
        return GuiTexture.classpath("/assets/kuruma/textures/hud/style2/" + name + ".png");
    }

    private static boolean split(WatermarkView view) {
        return view.layout() == WatermarkView.Layout.SPLIT;
    }

    /** The logo and name segment: as the reference, either may be hidden. */
    private float head(WatermarkView view) {
        boolean logo = view.shows(Part.ICON);
        boolean name = view.shows(Part.CLIENT_NAME);
        if (!logo && !name) {
            return 0;
        }
        return (logo ? 6 + logoSize : 4) + (name ? kit.width(nameSize, view.text(Part.CLIENT_NAME)) + 6 : 1);
    }

    private float iconSpace(WatermarkView view, Part part) {
        return icons[part.ordinal()] != null && view.icons().visible() ? ICON + 2 : 0;
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        float frames = clock.frames();
        float target = head(view);
        boolean split = split(view);
        for (Part part : ORDER) {
            int index = part.ordinal();
            progress[index] = Kit.approach(progress[index], view.shows(part) ? 1 : 0, SEGMENT_SPEED, frames);
            if (progress[index] > 0.001f) {
                float segment = kit.width(detailSize, view.text(part)) + 6 + iconSpace(view, part) + (split ? 4 + SPLIT_GAP : 0);
                target += segment * progress[index];
            }
        }
        if (target <= 0) {
            target = 2;
        }
        width = Float.isNaN(width) ? target : Kit.lerp(width, target, WIDTH_SPEED, frames);
        box.size(width - 2, height);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        long now = System.currentTimeMillis();
        boolean split = split(view);
        float head = head(view);
        if (view.background()) {
            kit.clientRect(graphics, ClientTheme.TintedPanel.WATERMARK, x, y, split && head > 0 ? head - 2 : split ? 0 : box.width(), height, opacity);
        }
        int label = kit.text(kit.layout() == Style2HudLayout.MODERN ? 234 : 178, opacity);
        if (view.shows(Part.ICON)) {
            int mark = kit.layout() == Style2HudLayout.MODERN ? Kit.with(kit.accent(), 240, opacity) : label;
            float logoY = kit.layout() == Style2HudLayout.LEGACY ? 4 : (height - logoSize) * 0.5f;
            Kit.image(graphics, BrandMark.GUI, x + 4, y + logoY, logoSize, logoSize, mark);
        }
        if (view.shows(Part.CLIENT_NAME)) {
            kit.text(graphics, nameSize, view.text(Part.CLIENT_NAME), x + (view.shows(Part.ICON) ? 6 + logoSize : 4),
                y + baseline, label);
        }
        float cursor = x + head;
        int separatorIndex = 0;
        for (Part part : ORDER) {
            float p = progress[part.ordinal()];
            if (p <= 0.01f) {
                continue;
            }
            CharSequence text = view.text(part);
            float iconSpace = iconSpace(view, part);
            float segment = kit.width(detailSize, text) + 6 + iconSpace;
            float drawX = cursor - (1 - p) * 6;
            if (split) {
                drawX += SPLIT_GAP + 4;
                if (view.background()) {
                    kit.clientRect(graphics, ClientTheme.TintedPanel.WATERMARK, cursor + SPLIT_GAP, y, segment + 2, height, opacity * p);
                }
            } else if (cursor > x + 0.5f) {
                Kit.round(graphics, drawX - 3, y + 4, 1, 8, 0.5f, separator(view, p, opacity, now, separatorIndex++));
            }
            if (iconSpace > 0) {
                Kit.image(graphics, icons[part.ordinal()], drawX, y + 6, ICON, ICON,
                    kit.iconTint(view.icons(), kit.text((int) (178 * p), opacity), opacity, now));
            }
            kit.text(graphics, detailSize, text, drawX + iconSpace, y + baseline, kit.text((int) (178 * p), opacity));
            cursor += (segment + (split ? 4 + SPLIT_GAP : 0)) * p;
        }
    }

    /** A separator: the text colour as the reference, or the accent - still or pulsing along the bar. */
    private int separator(WatermarkView view, float p, float opacity, long now, int index) {
        if (!view.coloredSeparators()) {
            return kit.text((int) (150 * p), opacity);
        }
        int accent = kit.accent();
        int color = view.separatorGradient() ? ColorCycles.accentFade(accent, index * 30, now) : accent;
        return Kit.with(color, (int) (220 * p), opacity);
    }
}
