package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerBadgeView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The player badge of every HUD layout (ADR-0239): a rounded panel in the layout's design holding the
 * face of the player's own skin, the name and, under it, the role in the role's colour (or the
 * design's accent). With only one of the three shown the card shrinks to it.
 */
public final class PlayerBadgeCard implements HudRenderer<PlayerBadgeView> {

    private static final float PAD = 4;
    private static final float FACE_SIZE = 18;
    private static final float FACE_RADIUS = 4;
    private static final float GAP = 5;
    private static final float RADIUS = 7;
    private static final float NAME = 8;
    private static final float ROLE = 6.5f;
    private static final float LINES_GAP = 2;
    private static final float MIN_TEXT = 24;
    private static final FontFamily NAME_FACE = FontFamily.INTER_BOLD;
    private static final FontFamily ROLE_FACE = FontFamily.INTER;

    private final ClientTheme theme;
    private final SurfaceLook nativeLook;

    public PlayerBadgeCard(ClientTheme theme, SurfaceLook nativeLook) {
        this.theme = theme;
        this.nativeLook = nativeLook;
    }

    private SurfaceLook design() {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), nativeLook);
        return look == null ? SurfaceLook.STYLE1 : look;
    }

    @Override
    public void measure(PlayerBadgeView view, HudBox box) {
        SurfaceLook design = design();
        float width = PAD * 2;
        if (view.showAvatar()) {
            width += FACE_SIZE;
        }
        float text = textWidth(design, view);
        if (text > 0) {
            width += (view.showAvatar() ? GAP : 0) + Math.max(text, MIN_TEXT);
        }
        box.size(width, height(view));
    }

    private static float height(PlayerBadgeView view) {
        return Math.max(view.showAvatar() ? FACE_SIZE : 0, linesHeight(view)) + PAD * 2;
    }

    private static float linesHeight(PlayerBadgeView view) {
        float lines = 0;
        if (view.showName()) {
            lines += NAME;
        }
        if (view.showRole()) {
            lines += ROLE + (view.showName() ? LINES_GAP : 0);
        }
        return lines;
    }

    private static float textWidth(SurfaceLook design, PlayerBadgeView view) {
        float width = 0;
        if (view.showName()) {
            width = design.width(NAME_FACE, NAME, view.name());
        }
        if (view.showRole()) {
            width = Math.max(width, design.width(ROLE_FACE, ROLE, view.role()));
        }
        return width;
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerBadgeView view, HudBox box) {
        SurfaceLook design = design();
        Palette palette = design.paletteFor(theme);
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        float height = box.height();
        DesignPanel.draw(graphics, design, theme, palette, x, y, box.width(), height, RADIUS, opacity);
        float left = x + PAD;
        if (view.showAvatar()) {
            face(graphics, view.skin(), design, left, y + (height - FACE_SIZE) / 2, opacity);
            left += FACE_SIZE + GAP;
        }
        float top = y + (height - linesHeight(view)) / 2;
        if (view.showName()) {
            design.text(graphics, NAME_FACE, NAME, view.name(), left, top, Argb.fade(palette.text(), opacity));
            top += NAME + LINES_GAP;
        }
        if (view.showRole()) {
            int color = view.roleColor() != 0 ? view.roleColor() : design.accent(theme);
            design.text(graphics, ROLE_FACE, ROLE, view.role(), left, top, Argb.fade(0xFF000000 | color, opacity));
        }
    }

    private void face(GuiGraphics graphics, Identifier skin, SurfaceLook design, float x, float y, float opacity) {
        if (skin != null) {
            Draw.face(graphics, skin, x, y, FACE_SIZE, FACE_RADIUS, Argb.fade(0xFFFFFFFF, opacity));
        } else {
            Draw.roundRect(graphics, x, y, FACE_SIZE, FACE_SIZE, FACE_RADIUS,
                Argb.fade(design.accent(theme), opacity * 170 / 255f));
        }
    }
}
