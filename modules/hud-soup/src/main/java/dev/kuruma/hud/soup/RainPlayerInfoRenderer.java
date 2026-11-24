package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PlayerInfoView;
import dev.kuruma.render.RainFont;
import dev.kuruma.render.RainLook;
import dev.kuruma.render.RainTones;
import dev.kuruma.render.SurfaceLook;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;

/**
 * Rain's coordinates ({@code CoordinatesHUDModule}) at its HUD size of 120 %: a card 26.64 high,
 * radius 7.2, of Rain's panel over the blurred scene, a square band of the header colour on the
 * left (left corners round) with the glyph 12, then parts of a label in the regular face 6.36 (value
 * colour) and a value in the medium face 8.64 (title colour), 2.64 apart, a white hairline (99/255,
 * 1.44 wide, a 2.5th of the height) 6.6 either side between parts.
 *
 * <p>Rain shows only the block position; here each of Kuruma's readings is such a card: the position
 * as Rain's X, Y and Z, speed and server TPS as one labelled part each. One-panel style puts every
 * part in one card behind the first reading's glyph; split style gives each reading its card; the
 * stacked layout piles the cards. The row sits at the bottom left and lifts above an open chat.
 */
final class RainPlayerInfoRenderer implements HudRenderer<PlayerInfoView> {

    private static final float S = RainCard.SCALE;
    private static final float MARGIN = RainCard.MARGIN;
    private static final float HEIGHT = RainCard.HEADER;
    private static final float NUDGE = 2.5f * S;
    private static final float BAND = HEIGHT + NUDGE;
    private static final float PADDING = MARGIN * 1.15f;
    private static final float LABEL = 5.3f * S;
    private static final float VALUE = 7.2f * S;
    private static final float ICON = 10.0f * S;
    private static final float LABEL_GAP = 2.2f * S;
    private static final float DIVIDER_GAP = 5.5f * S;
    private static final float DIVIDER = 1.2f * S;
    private static final float DIVIDER_SLOT = DIVIDER_GAP * 2.0f + DIVIDER;
    private static final float RADIUS = 6.0f * S;
    private static final float CARD_GAP = MARGIN * 0.5f;
    private static final float GOOGLE_LINE = 1.252f;

    private final ClientTheme theme;
    private final RainTones tones = new RainTones();

    RainPlayerInfoRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private record Part(String label, String value) {
    }

    private record Card(String glyph, List<Part> parts) {
    }

    private static String glyph(PlayerInfoView.Reading reading) {
        return switch (reading) {
            case BPS -> "W";
            case TPS -> "q";
            case XYZ -> "s";
        };
    }

    private static List<Part> parts(PlayerInfoView view, int index) {
        String text = view.text(index);
        if (view.reading(index) == PlayerInfoView.Reading.XYZ) {
            String[] axes = text.split(", ");
            if (axes.length == 3) {
                return List.of(new Part("X", axes[0]), new Part("Y", axes[1]), new Part("Z", axes[2]));
            }
            return List.of(new Part("", text));
        }
        int space = text.lastIndexOf(' ');
        return space > 0 ? List.of(new Part(text.substring(space + 1), text.substring(0, space)))
            : List.of(new Part("", text));
    }

    private static List<Card> cards(PlayerInfoView view) {
        List<Card> cards = new ArrayList<>();
        if (view.size() == 0) {
            return cards;
        }
        boolean glyphs = view.icons().visible();
        if (view.style() == PlayerInfoView.Style.MONO && view.layout() == PlayerInfoView.Layout.HORIZONTAL) {
            List<Part> all = new ArrayList<>();
            for (int i = 0; i < view.size(); i++) {
                all.addAll(parts(view, i));
            }
            cards.add(new Card(glyphs ? glyph(view.reading(0)) : null, all));
            return cards;
        }
        for (int i = 0; i < view.size(); i++) {
            cards.add(new Card(glyphs ? glyph(view.reading(i)) : null, parts(view, i)));
        }
        return cards;
    }

    private static float partWidth(Part part) {
        return RainLook.width(RainFont.REGULAR, part.label(), LABEL) + LABEL_GAP
            + RainLook.width(RainFont.MEDIUM, part.value(), VALUE);
    }

    /** Rain's width: band, padding either side and the parts with their hairlines. */
    private static float width(Card card) {
        float content = 0;
        for (int i = 0; i < card.parts().size(); i++) {
            content += partWidth(card.parts().get(i)) + (i > 0 ? DIVIDER_SLOT : 0);
        }
        return (card.glyph() != null ? BAND : 0) + PADDING * 2.0f + content;
    }

    private static boolean chatOpen() {
        return Minecraft.getInstance().screen instanceof ChatScreen;
    }

    private static boolean stacked(PlayerInfoView view) {
        return view.layout() == PlayerInfoView.Layout.VERTICAL;
    }

    @Override
    public void measure(PlayerInfoView view, HudBox box) {
        List<Card> cards = cards(view);
        float width = 0;
        for (int i = 0; i < cards.size(); i++) {
            float card = width(cards.get(i));
            width = stacked(view) ? Math.max(width, card) : width + card + (i > 0 ? CARD_GAP : 0);
        }
        float height = stacked(view) ? cards.size() * HEIGHT + Math.max(cards.size() - 1, 0) * CARD_GAP : HEIGHT;
        box.size((float) Math.ceil(width), (float) Math.ceil(height));
        int screenHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        box.pinY((float) Math.floor(screenHeight + (chatOpen() ? -13 : 0) - height - 8));
    }

    @Override
    public void draw(GuiGraphics graphics, PlayerInfoView view, HudBox box) {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.RAIN);
        tones.update(look, look.accent(theme));
        float alpha = box.opacity();
        if (alpha < 0.01f) {
            return;
        }
        int divider = view.coloredSeparators()
            ? (view.separatorGradient() ? theme.accent((int) (System.currentTimeMillis() / 20 % 360))
                : look.accent(theme)) & 0xFFFFFF | 99 << 24
            : 0x63FFFFFF;
        int icon = RainCard.glyphColor(view.icons(), theme, tones.title);
        float x = box.x();
        float y = box.y();
        for (Card card : cards(view)) {
            float width = width(card);
            card(graphics, view, card, x, y, width, alpha, divider, icon);
            if (stacked(view)) {
                y += HEIGHT + CARD_GAP;
            } else {
                x += width + CARD_GAP;
            }
        }
    }

    private void card(GuiGraphics graphics, PlayerInfoView view, Card card, float x, float y, float width,
                      float alpha, int divider, int icon) {
        boolean band = card.glyph() != null;
        if (view.showBackground()) {
            RainLook.hudBlurred(graphics, x, y, width, HEIGHT, RADIUS,
                RainTones.withAlpha(tones.panel, (tones.panel >>> 24) / 255.0f * alpha));
            if (band) {
                RainLook.blurred(graphics, x, y, BAND - NUDGE, HEIGHT, RADIUS, 0, 0, RADIUS,
                    RainTones.withAlpha(tones.header, (tones.header >>> 24) / 255.0f * alpha), 0, 0, true);
            }
        }
        if (band) {
            RainLook.centeredText(graphics, RainFont.ICON, card.glyph(), x + BAND / 2.0f, y + (HEIGHT - ICON) * 0.5f,
                ICON, RainTones.withAlpha(icon, (icon >>> 24) / 255.0f * alpha));
        }
        int label = RainTones.withAlpha(tones.value, (tones.value >>> 24) / 255.0f * alpha);
        int value = RainTones.withAlpha(tones.title, (tones.title >>> 24) / 255.0f * alpha);
        int line = RainTones.withAlpha(divider, (divider >>> 24) / 255.0f * alpha);
        float labelTop = y + (HEIGHT - GOOGLE_LINE * LABEL) * 0.5f;
        float valueTop = y + (HEIGHT - GOOGLE_LINE * VALUE) * 0.5f;
        float pen = band ? x + BAND + PADDING - NUDGE : x + PADDING;
        for (int i = 0; i < card.parts().size(); i++) {
            Part part = card.parts().get(i);
            if (i > 0) {
                float lineHeight = HEIGHT / 2.5f;
                RainLook.hudBlurred(graphics, pen + DIVIDER_GAP, y + HEIGHT / 2.0f - lineHeight / 2.0f, DIVIDER,
                    lineHeight, 0, line);
                pen += DIVIDER_SLOT;
            }
            RainLook.text(graphics, RainFont.REGULAR, part.label(), pen, labelTop, LABEL, label);
            pen += RainLook.width(RainFont.REGULAR, part.label(), LABEL) + LABEL_GAP;
            RainLook.text(graphics, RainFont.MEDIUM, part.value(), pen, valueTop, VALUE, value);
            pen += RainLook.width(RainFont.MEDIUM, part.value(), VALUE);
        }
    }
}
