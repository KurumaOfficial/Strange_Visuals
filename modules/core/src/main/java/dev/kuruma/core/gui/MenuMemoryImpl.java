package dev.kuruma.core.gui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.client.ConfigSection;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/**
 * The menu's memory as the {@code menu} block of the config:
 * {@code {"expanded": [ids], "favourites": [ids], "dock": "bottom"}}.
 */
public final class MenuMemoryImpl implements MenuMemory, ConfigSection {

    static final String KEY = "menu";
    static final String EXPANDED = "expanded";
    static final String FAVOURITES = "favourites";
    static final String DOCK = "dock";
    private static final Set<String> SIDES = Set.of("bottom", "left", "right");

    private final Set<String> expanded = new LinkedHashSet<>();
    private final Set<String> favourites = new LinkedHashSet<>();
    private final Runnable favouriteAdded;
    private String dockSide = "bottom";
    private Runnable changed = () -> { };

    public MenuMemoryImpl() {
        this(() -> {});
    }

    public MenuMemoryImpl(Runnable favouriteAdded) {
        this.favouriteAdded = Objects.requireNonNull(favouriteAdded, "favouriteAdded");
    }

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
    public boolean favourite(String featureId) {
        return favourites.contains(featureId);
    }

    @Override
    public void setFavourite(String featureId, boolean favourite) {
        Objects.requireNonNull(featureId, "featureId");
        if (favourite ? favourites.add(featureId) : favourites.remove(featureId)) {
            changed.run();
            if (favourite) {
                favouriteAdded.run();
            }
        }
    }

    @Override
    public String dockSide() {
        return dockSide;
    }

    @Override
    public void setDockSide(String side) {
        Objects.requireNonNull(side, "side");
        if (SIDES.contains(side) && !side.equals(dockSide)) {
            dockSide = side;
            changed.run();
        }
    }

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public void read(JsonObject stored) {
        readIds(stored, EXPANDED, expanded);
        readIds(stored, FAVOURITES, favourites);
        dockSide = stored.get(DOCK) instanceof JsonPrimitive side && side.isString()
            && SIDES.contains(side.getAsString()) ? side.getAsString() : "bottom";
    }

    private static void readIds(JsonObject stored, String key, Set<String> into) {
        into.clear();
        if (stored.get(key) instanceof JsonArray array) {
            for (JsonElement element : array) {
                if (element instanceof JsonPrimitive primitive && primitive.isString()) {
                    into.add(primitive.getAsString());
                }
            }
        }
    }

    @Override
    public void write(JsonObject block) {
        JsonArray array = new JsonArray();
        expanded.forEach(array::add);
        block.add(EXPANDED, array);
        JsonArray starred = new JsonArray();
        favourites.forEach(starred::add);
        block.add(FAVOURITES, starred);
        block.addProperty(DOCK, dockSide);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = Objects.requireNonNull(changed, "changed");
    }
}
