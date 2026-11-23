package dev.kuruma.features.client;

final class LowArmorAlert {

    private String item;
    private String name;
    private int maximum;
    private boolean warned;
    private long lastWarning;

    /** Returns the rounded durability percentage for a new warning, or {@code -1}. */
    int observe(String item, String name, int maximum, int damage, int threshold, boolean showOnce, long cooldown, long now) {
        if (maximum <= 0) {
            return -1;
        }
        if (!item.equals(this.item) || maximum != this.maximum || !name.equals(this.name)) {
            this.item = item;
            this.name = name;
            this.maximum = maximum;
            warned = false;
        }
        int remaining = Math.round((maximum - Math.clamp(damage, 0, maximum)) * 100f / maximum);
        if (remaining > threshold || warned && (showOnce || now - lastWarning < cooldown)) {
            return -1;
        }
        warned = true;
        lastWarning = now;
        return remaining;
    }

    void reset() {
        item = null;
        name = null;
        maximum = 0;
        warned = false;
    }
}
