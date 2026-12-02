package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The deck of the totem effect "joker" (ADR-0266), as rows of vertices in the model-form format
 * ({@link PhoenixWings#FLOATS} floats): {@link #CARDS} cards, each one square with corners at plus and minus one,
 * and the flash and the halo behind the joker, squares of kinds 1 and 2. The vertex shader lays the cards out in a
 * whirl and a fan and the fragment shader paints their faces from the numbers here. Pivot: the card's number (0 is
 * the joker), its suit 0 to 3 and its rank 1 to 10; aux: a random number, the kind and the card's share of the deck
 * 0 to 1; tint: three more random numbers.
 */
final class JokerDeck {

    /** The joker and thirty-one others. */
    static final int CARDS = 32;

    private JokerDeck() {
    }

    static int totalVertices() {
        return (CARDS + 2) * 6;
    }

    static List<float[]> build(long seed) {
        Random random = new Random(seed);
        float[][] square = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};
        List<float[]> out = new ArrayList<>(totalVertices());
        for (int i = 0; i < CARDS; i++) {
            float suit = i == 0 ? 0 : i % 4;
            float rank = i == 0 ? 0 : 1 + (i * 3 + i / 4) % 10;
            float rnd = random.nextFloat();
            float share = i / (float) (CARDS - 1);
            float t0 = random.nextFloat();
            float t1 = random.nextFloat();
            float t2 = random.nextFloat();
            for (float[] c : square) {
                out.add(new float[] {c[0], c[1], 0, 0, 0, i, suit, rank, rnd, 0, share, 0, 0, 0, 0, t0, t1, t2});
            }
        }
        for (float kind = 1; kind <= 2; kind++) {
            for (float[] c : square) {
                out.add(new float[] {c[0], c[1], 0, 0, 0, 0, 0, 0, 0, kind, 0, 0, 0, 0, 0, 0, 0, 0});
            }
        }
        return out;
    }
}
