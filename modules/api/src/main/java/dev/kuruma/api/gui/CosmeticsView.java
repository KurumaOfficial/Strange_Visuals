package dev.kuruma.api.gui;

import java.util.List;

/** Geometry and localized labels of the pause panel. Input stays with the pause screen. */
public interface CosmeticsView {

    Bounds panel();
    Bounds doll();
    Bounds list();
    String title();
    String turnLabel();
    List<Row> rows();
    Bounds scrollThumb();
    int mouseX();
    int mouseY();

    enum Role { CATEGORY, ITEM, ACTION, SETTING }

    record Bounds(int x, int y, int width, int height) {
        public int right() { return x + width; }
        public int bottom() { return y + height; }

        public boolean contains(double px, double py) {
            return px >= x && py >= y && px < right() && py < bottom();
        }
    }

    record Row(Bounds bounds, Role role, String label, String value, boolean selected, int swatch) {}

    record Snapshot(Bounds panel, Bounds doll, Bounds list, String title, String turnLabel, List<Row> rows,
                    Bounds scrollThumb, int mouseX, int mouseY) implements CosmeticsView {}
}
