package dev.kuruma.gui.style1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;

/** Word wrapping as the reference does it: break before a word that would cross the width. */
final class TextWrap {

    private TextWrap() {
    }

    /**
     * @param width measures a piece of text
     * @return the lines; a word wider than {@code maxWidth} gets a line of its own
     */
    static List<String> wrap(String text, float maxWidth, ToDoubleFunction<String> width) {
        List<String> lines = new ArrayList<>(2);
        StringBuilder line = new StringBuilder();
        double lineWidth = 0;
        double space = width.applyAsDouble(" ");
        for (String word : text.split(" ")) {
            double wordWidth = width.applyAsDouble(word);
            if (lineWidth + wordWidth > maxWidth && !line.isEmpty()) {
                lines.add(line.toString());
                line.setLength(0);
                lineWidth = 0;
            } else if (lineWidth > 0) {
                line.append(' ');
                lineWidth += space;
            }
            line.append(word);
            lineWidth += wordWidth;
        }
        lines.add(line.toString());
        return lines;
    }
}
