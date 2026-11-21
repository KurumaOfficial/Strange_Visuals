package dev.kuruma.api.setting;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.resources.Identifier;

/**
 * Item themes by item id ({@code minecraft:diamond_sword}), in the order they were added.
 * Immutable: every change returns a new value. Ids are kept in their full form: lower case, with
 * the namespace ({@code minecraft} when none was given).
 */
public final class ItemThemes {

    public static final ItemThemes NONE = new ItemThemes(Map.of());

    private final Map<String, ItemTheme> themes;

    private ItemThemes(Map<String, ItemTheme> themes) {
        this.themes = themes;
    }

    /**
     * @throws IllegalArgumentException if an id is not an item id or two name the same item
     */
    public static ItemThemes of(Map<String, ItemTheme> themes) {
        Map<String, ItemTheme> kept = new LinkedHashMap<>();
        for (Map.Entry<String, ItemTheme> entry : themes.entrySet()) {
            String id = normalise(entry.getKey());
            if (id == null) {
                throw new IllegalArgumentException("'" + entry.getKey() + "' is not an item id");
            }
            if (kept.put(id, Objects.requireNonNull(entry.getValue(), "theme")) != null) {
                throw new IllegalArgumentException("Item '" + id + "' is given twice");
            }
        }
        return kept.isEmpty() ? NONE : new ItemThemes(Collections.unmodifiableMap(kept));
    }

    /** {@code raw} in full form, or {@code null} when it is not an item id. */
    public static String normalise(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        Identifier id = Identifier.tryParse(raw.strip().toLowerCase(Locale.ROOT));
        return id == null ? null : id.toString();
    }

    /** The theme of the item, or {@code null}. */
    public ItemTheme get(String itemId) {
        String id = normalise(itemId);
        return id == null ? null : themes.get(id);
    }

    /** Every item's theme, in order; unmodifiable. */
    public Map<String, ItemTheme> asMap() {
        return themes;
    }

    public int size() {
        return themes.size();
    }

    /** This with {@code itemId} painted with {@code theme}, its other values kept if it had any. */
    public ItemThemes withTheme(String itemId, dev.kuruma.api.anim.StrangeShaderTheme theme) {
        String id = Objects.requireNonNull(normalise(itemId), "itemId");
        ItemTheme old = themes.get(id);
        Map<String, ItemTheme> next = new LinkedHashMap<>(themes);
        next.put(id, old == null ? ItemTheme.of(theme) : old.withTheme(theme));
        return new ItemThemes(Collections.unmodifiableMap(next));
    }

    /** This without {@code itemId}. */
    public ItemThemes without(String itemId) {
        String id = normalise(itemId);
        if (id == null || !themes.containsKey(id)) {
            return this;
        }
        Map<String, ItemTheme> next = new LinkedHashMap<>(themes);
        next.remove(id);
        return next.isEmpty() ? NONE : new ItemThemes(Collections.unmodifiableMap(next));
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof ItemThemes that && themes.equals(that.themes);
    }

    @Override
    public int hashCode() {
        return themes.hashCode();
    }

    @Override
    public String toString() {
        return "ItemThemes" + themes;
    }
}
