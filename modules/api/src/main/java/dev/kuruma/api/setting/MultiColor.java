package dev.kuruma.api.setting;

/**
 * Exactly four ARGB colours. Gradient settings always carry all four slots; how many of them a
 * feature uses is decided by a separate setting.
 */
public record MultiColor(int first, int second, int third, int fourth) {

    public static final int SLOTS = 4;

    /** @throws IndexOutOfBoundsException if {@code index} is not in {@code 0..3} */
    public int get(int index) {
        return switch (index) {
            case 0 -> first;
            case 1 -> second;
            case 2 -> third;
            case 3 -> fourth;
            default -> throw new IndexOutOfBoundsException("Colour slot " + index + " is outside 0.." + (SLOTS - 1));
        };
    }

    /**
     * Returns a copy with one slot replaced.
     *
     * @throws IndexOutOfBoundsException if {@code index} is not in {@code 0..3}
     */
    public MultiColor with(int index, int argb) {
        return switch (index) {
            case 0 -> new MultiColor(argb, second, third, fourth);
            case 1 -> new MultiColor(first, argb, third, fourth);
            case 2 -> new MultiColor(first, second, argb, fourth);
            case 3 -> new MultiColor(first, second, third, argb);
            default -> throw new IndexOutOfBoundsException("Colour slot " + index + " is outside 0.." + (SLOTS - 1));
        };
    }
}
