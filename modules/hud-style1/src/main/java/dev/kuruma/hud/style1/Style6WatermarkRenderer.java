package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.Argb;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's watermark island: a pill 22 high and radius 11 with a band 1 wide round it, the mark
 * with a soft accent light under it, the client's name, then each part after a "/" 5 to either
 * side; in the Split layout every part has its own pill, 4 apart.
 */
final class Style6WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final Part[] PARTS = Part.values();
    private static final float HEIGHT = 22;
    private static final float PAD = 7;
    private static final float GAP = 5;
    private static final float SIZE = 7.5f;
    private static final float MARK = 12;
    private static final float SPLIT_GAP = 4;

    private final ClientTheme theme;

    Style6WatermarkRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private FontFamily font(Part part) {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6);
        return look.font(part == Part.CLIENT_NAME ? FontFamily.INTER_MEDIUM : FontFamily.INTER);
    }

    private float partWidth(WatermarkView view, Part part, boolean widest) {
        if (part == Part.ICON) {
            return MARK;
        }
        return Fonts.width(font(part), SIZE, widest ? view.widestText(part) : view.text(part));
    }

    private float slash() {
        return Fonts.width(font(Part.FPS), SIZE, "/");
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        boolean split = view.layout() == WatermarkView.Layout.SPLIT;
        float width = 0;
        int count = 0;
        for (Part part : PARTS) {
            if (!view.shows(part)) {
                continue;
            }
            float part0 = partWidth(view, part, true);
            if (split) {
                width += (count > 0 ? SPLIT_GAP : 0) + PAD * 2 + part0;
            } else {
                width += (count > 0 ? (part == Part.CLIENT_NAME && previousIcon(view, part) ? GAP : GAP * 2 + slash()) : 0)
                    + part0;
            }
            count++;
        }
        if (!split) {
            width += PAD * 2;
        }
        box.size((float) Math.ceil(Math.max(width, HEIGHT)), HEIGHT);
    }

    /** Whether the part shown just before {@code part} is the mark, which the name follows without a "/". */
    private static boolean previousIcon(WatermarkView view, Part part) {
        for (int i = part.ordinal() - 1; i >= 0; i--) {
            if (view.shows(PARTS[i])) {
                return PARTS[i] == Part.ICON;
            }
        }
        return false;
    }

    private void pill(GuiGraphics graphics, WatermarkView view, float x, float y, float width, float opacity,
                      SurfaceLook look) {
        if (!view.background()) {
            return;
        }
        int edgeTop;
        int edgeBottom;
        int fillTop;
        int fillBottom;
        if (look == SurfaceLook.STYLE6) {
            edgeTop = 0xFF131319;
            edgeBottom = 0xFF13131A;
            fillTop = 0xFF0D0D11;
            fillBottom = 0xFF111117;
        } else {
            int bg = look.palette(theme.palette()).mainGui() | 0xFF000000;
            edgeTop = Argb.mix(bg, 0xFFFFFFFF, 0.04f);
            edgeBottom = edgeTop;
            fillTop = Argb.mix(bg, 0xFF000000, 0.235f);
            fillBottom = bg;
        }
        Draw.gradientRect(graphics, x - 1, y - 1, width + 2, HEIGHT + 2, 12, Argb.fade(edgeTop, opacity),
            Argb.fade(edgeTop, opacity), Argb.fade(edgeBottom, opacity), Argb.fade(edgeBottom, opacity));
        Draw.gradientRect(graphics, x, y, width, HEIGHT, 11, Argb.fade(fillTop, opacity), Argb.fade(fillTop, opacity),
            Argb.fade(fillBottom, opacity), Argb.fade(fillBottom, opacity));
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        long now = System.currentTimeMillis();
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6);
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        boolean split = view.layout() == WatermarkView.Layout.SPLIT;
        int accent = look.accent(theme);
        int name = Argb.fade(0xFFFFFFFF, opacity);
        int value = Argb.fade(look == SurfaceLook.STYLE6 ? 0xFFDFDFF3 : look.palette(theme.palette()).text(), opacity);
        int separator = view.coloredSeparators()
            ? Argb.fade(view.separatorGradient() ? theme.accent((int) (now / 20 % 360)) : accent, opacity)
            : Argb.fade(0x4DFFFFFF, opacity);
        if (!split) {
            pill(graphics, view, x, y, box.width(), opacity, look);
        }
        float pen = split ? x : x + PAD;
        float middle = y + HEIGHT / 2;
        int count = 0;
        for (Part part : PARTS) {
            if (!view.shows(part)) {
                continue;
            }
            float width = partWidth(view, part, true);
            if (split) {
                if (count > 0) {
                    pen += SPLIT_GAP;
                }
                pill(graphics, view, pen, y, width + PAD * 2, opacity, look);
                pen += PAD;
            } else if (count > 0) {
                if (part == Part.CLIENT_NAME && previousIcon(view, part)) {
                    pen += GAP;
                } else {
                    pen += GAP;
                    Draw.text(graphics, font(Part.FPS), SIZE, "/", pen,
                        middle - Fonts.lineHeight(font(Part.FPS), SIZE) / 2 - 0.5f, separator);
                    pen += slash() + GAP;
                }
            }
            if (part == Part.ICON) {
                if (view.icons().visible()) {
                    Draw.glowDot(graphics, pen + MARK / 2, middle + 2, 6.5f, Argb.fade(0x644C2ED4, opacity));
                    Draw.sprite(graphics, BrandMark.GUI, pen, middle - MARK / 2, MARK, MARK,
                        Argb.fade(HudKit.iconColor(view.icons(), theme, now) | 0xFF000000, opacity));
                }
            } else {
                Draw.text(graphics, font(part), SIZE, view.text(part), pen,
                    middle - Fonts.lineHeight(font(part), SIZE) / 2 - 0.5f, part == Part.CLIENT_NAME ? name : value);
            }
            pen += width;
            if (split) {
                pen += PAD;
            }
            count++;
        }
    }
}
