package dev.kuruma.render.hud;

import dev.kuruma.render.Fonts;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;

/**
 * The width of the widest of a list of names, kept between frames (ADR-0322). An element that is kept as wide as
 * the widest name it could ever show (the modules list) measured every name in every frame, though the names change
 * only when the language, the letter case or the set of features does. Here the widest is measured again only when the
 * names, the look that measures them or the state of the text filter are not what they were; the answer is the same
 * number a fresh measuring gives. Render thread only.
 */
public final class WidestText {

    private final List<String> names = new ArrayList<>();
    private Object look;
    private Object filter;
    private boolean known;
    private float widest;

    /**
     * The widest of {@code candidates} by {@code width}.
     *
     * @param look whatever decides how {@code width} measures, by identity: the same object, the same measure
     */
    public float of(List<String> candidates, Object look, ToDoubleFunction<String> width) {
        Object state = Fonts.filterState();
        if (!known || look != this.look || state != filter || !names.equals(candidates)) {
            float max = 0;
            for (String name : candidates) {
                max = Math.max(max, (float) width.applyAsDouble(name));
            }
            widest = max;
            this.look = look;
            filter = state;
            names.clear();
            names.addAll(candidates);
            known = true;
        }
        return widest;
    }
}
