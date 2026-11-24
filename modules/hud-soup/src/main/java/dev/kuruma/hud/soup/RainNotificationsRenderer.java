package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.RainFont;
import dev.kuruma.render.RainLook;
import dev.kuruma.render.RainTones;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;

/**
 * Rain's notifications ({@code NotifyModule}, message notifications) at its HUD size of 120 %:
 * centred cards 26.64 high, radius 7.2, of Rain's panel over the blurred scene; 9.6 in, the glyph 8.4,
 * 6.0, a white hairline (100/255, 1.44 wide, a 3.5th of the height), 6.0, then the message in the
 * medium face 9.0, each styled run in its own colour (the title colour when it has none). Cards stack
 * downwards 4.8 apart, oldest on top, and rise 18 into place as they appear.
 *
 * <p>Kuruma's notices carry no category, so every card takes Rain's notice glyph (the one of its
 * preview); the fade and its timing are Kuruma's notification feed, and a card's place follows the
 * fade of the ones above it instead of Rain's separate 260 ms slide.
 */
final class RainNotificationsRenderer implements HudRenderer<NotificationsView> {

    private static final float S = RainCard.SCALE;
    private static final float HEIGHT = RainCard.HEADER;
    private static final float TEXT = 7.5f * S;
    private static final float ICON = 7.0f * S;
    private static final float PADDING = 8.0f * S;
    private static final float GAP = 5.0f * S;
    private static final float DIVIDER = 1.2f * S;
    private static final float STACK_GAP = 4.0f * S;
    private static final float RISE = 15.0f * S;
    private static final float RADIUS = 6.0f * S;
    private static final float GOOGLE_LINE = 1.252f;
    private static final String GLYPH = "S";
    private static final int DIVIDER_COLOR = 0x64FFFFFF;

    private final ClientTheme theme;
    private final RainTones tones = new RainTones();

    RainNotificationsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private record Run(String text, Integer color) {
    }

    private static List<Run> runs(Component text) {
        List<Run> runs = new ArrayList<>();
        text.visit((style, part) -> {
            if (!part.isEmpty()) {
                TextColor color = style.getColor();
                runs.add(new Run(part, color == null ? null : 0xFF000000 | color.getValue()));
            }
            return Optional.empty();
        }, net.minecraft.network.chat.Style.EMPTY);
        return runs;
    }

    private static float textWidth(List<Run> runs) {
        float width = 0;
        for (Run run : runs) {
            width += RainLook.width(RainFont.MEDIUM, run.text(), TEXT);
        }
        return width;
    }

    private static float width(List<Run> runs, boolean glyph) {
        float lead = glyph ? RainLook.width(RainFont.ICON, GLYPH, ICON) + GAP * 2.0f + DIVIDER : 0;
        return PADDING * 2.0f + lead + textWidth(runs);
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        view.refresh(System.currentTimeMillis());
        boolean glyph = view.icons().visible();
        float width = 0;
        int count = Math.max(view.size(), 1);
        if (view.size() == 0) {
            width = width(runs(view.example()), glyph);
        }
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, width(runs(view.text(i)), glyph));
        }
        box.size((float) Math.ceil(width), (float) Math.ceil(count * HEIGHT + (count - 1) * STACK_GAP));
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.pinX((float) Math.floor((screenWidth - box.width()) / 2.0f));
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.RAIN);
        tones.update(look, look.accent(theme));
        long now = System.currentTimeMillis();
        view.refresh(now);
        float centre = box.x() + box.width() / 2.0f;
        if (view.size() == 0) {
            card(graphics, view, runs(view.example()), centre, box.y(), box.opacity());
            return;
        }
        float offset = 0;
        for (int i = view.size() - 1; i >= 0; i--) {
            float appear = Math.clamp(view.appear(i, now), 0.0f, 1.0f);
            card(graphics, view, runs(view.text(i)), centre, box.y() + offset + RISE * (1.0f - appear),
                appear * box.opacity());
            offset += (HEIGHT + STACK_GAP) * appear;
        }
    }

    private void card(GuiGraphics graphics, NotificationsView view, List<Run> runs, float centre, float y,
                      float alpha) {
        if (alpha <= 0.0f) {
            return;
        }
        boolean glyph = view.icons().visible();
        float width = width(runs, glyph);
        float x = centre - width / 2.0f;
        RainLook.hudBlurred(graphics, x, y, width, HEIGHT, RADIUS, RainTones.multiplyAlpha(tones.panel, alpha));
        float pen = x + PADDING;
        if (glyph) {
            int icon = RainCard.glyphColor(view.icons(), theme, tones.title);
            RainLook.text(graphics, RainFont.ICON, GLYPH, pen, y + (HEIGHT - ICON) / 2.0f, ICON,
                RainTones.multiplyAlpha(icon, alpha));
            pen += RainLook.width(RainFont.ICON, GLYPH, ICON) + GAP;
            float line = HEIGHT / 3.5f;
            RainLook.hudBlurred(graphics, pen, y + (HEIGHT - line) / 2.0f, DIVIDER, line, 0,
                RainTones.multiplyAlpha(DIVIDER_COLOR, alpha));
            pen += DIVIDER + GAP;
        }
        float top = y + (HEIGHT - GOOGLE_LINE * TEXT) / 2.0f;
        for (Run run : runs) {
            int color = run.color() == null ? tones.title : run.color();
            RainLook.text(graphics, RainFont.MEDIUM, run.text(), pen, top, TEXT, RainTones.multiplyAlpha(color, alpha));
            pen += RainLook.width(RainFont.MEDIUM, run.text(), TEXT);
        }
    }
}
