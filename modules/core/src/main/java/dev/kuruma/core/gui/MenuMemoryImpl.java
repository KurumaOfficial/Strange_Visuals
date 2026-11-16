package dev.kuruma.core.gui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.core.config.ConfigSection;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/** The menu's memory as the {@code menu} block of the config: {@code {"expanded": [ids]}}. */
public final class MenuMemoryImpl implements MenuMemory, ConfigSection {

    static final String KEY = "menu";
    static final String EXPANDED = "expanded";

    private final Set<String> expanded = new LinkedHashSet<>();
    private Runnable changed = () -> { };

    @Override
    public boolean expanded(String featureId) {
        return expanded.contains(featureId);
    }

    @Override
    public void setExpanded(String featureId, boolean open) {
        Objects.requireNonNull(featureId, "featureId");
        if (open ? expanded.add(featureId) : expanded.remove(featureId)) {
            changed.run();
        }
    }

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public void read(JsonObject stored) {
        expanded.clear();
        if (stored.get(EXPANDED) instanceof JsonArray array) {
            for (JsonElement element : array) {
                if (element instanceof JsonPrimitive primitive && primitive.isString()) {
                    expanded.add(primitive.getAsString());
                }
            }
        }
    }

    @Override
    public void write(JsonObject block) {
        JsonArray array = new JsonArray();
        expanded.forEach(array::add);
        block.add(EXPANDED, array);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = Objects.requireNonNull(changed, "changed");
    }
}
