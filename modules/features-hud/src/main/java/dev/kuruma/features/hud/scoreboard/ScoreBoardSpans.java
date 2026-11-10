package dev.kuruma.features.hud.scoreboard;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.ArrayList;
import java.util.List;

/**
 * Converts a scoreboard component into flat, pre-styled text spans.
 *
 * <p>Minecraft component styles are inherited through {@link Component#toFlatList(Style)}. The
 * conversion keeps explicit per-span colors and bold state so team prefixes/suffixes and nested
 * styles render like Soup instead of collapsing to one team color.</p>
 */
final class ScoreBoardSpans {
    /** Span color value that means "use the row fallback color". */
    static final int DEFAULT_COLOR = -1;

    private ScoreBoardSpans() {
    }

    static List<ScoreBoardSpan> of(Component component) {
        List<Component> flat = component.toFlatList(Style.EMPTY);
        List<ScoreBoardSpan> spans = new ArrayList<>(flat.size());
        for (int i = 0; i < flat.size(); i++) {
            Component part = flat.get(i);
            String text = part.getString();
            if (text.isEmpty()) {
                continue;
            }
            Style style = part.getStyle();
            TextColor color = style.getColor();
            int argb = color == null ? DEFAULT_COLOR : 0xFF000000 | color.getValue();
            boolean bold = style.isBold();
            if (!spans.isEmpty()) {
                ScoreBoardSpan previous = spans.get(spans.size() - 1);
                if (previous.color() == argb && previous.bold() == bold) {
                    spans.set(
                        spans.size() - 1,
                        new ScoreBoardSpan(previous.text() + text, argb, bold)
                    );
                    continue;
                }
            }
            spans.add(new ScoreBoardSpan(text, argb, bold));
        }
        return List.copyOf(spans);
    }
}
