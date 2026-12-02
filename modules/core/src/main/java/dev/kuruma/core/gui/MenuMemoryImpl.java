package dev.kuruma.core.gui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.client.ConfigSection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * The menu's memory as the {@code menu} block of the config:
 * {@code {"expanded": [ids], "favourites": [ids], "dock": "bottom", "recentkeys": [codes],
 * "keyswelcome": true}}.
 */
public final class MenuMemoryImpl implements MenuMemory, ConfigSection {

    static final String KEY = "menu";
    static final String EXPANDED = "expanded";
    static final String FAVOURITES = "favourites";
    static final String DOCK = "dock";
    static final String RECENT_KEYS = "recentkeys";
    static final String KEYS_WELCOME = "keyswelcome";
    static final String PANELS = "panels";
    private static final Set<String> SIDES = Set.of("bottom", "left", "right");

    private final Set<String> expanded = new LinkedHashSet<>();
    private final Set<String> favourites = new LinkedHashSet<>();
    private final Runnable favouriteAdded;
    private final List<Integer> recentKeys = new ArrayList<>();
    private final List<Integer> recentKeysView = Collections.unmodifiableList(recentKeys);
    private final java.util.Map<String, float[]> panels = new java.util.LinkedHashMap<>();
    private String dockSide = "bottom";
    private boolean keysWelcomeClosed;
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
    public List<Integer> recentKeys() {
        return recentKeysView;
    }

    @Override
    public void noteKey(int code) {
        if (!recentKeys.isEmpty() && recentKeys.getFirst() == code) {
            return;
        }
        recentKeys.remove(Integer.valueOf(code));
        recentKeys.addFirst(code);
        while (recentKeys.size() > MenuMemory.RECENT_KEYS) {
            recentKeys.removeLast();
        }
        changed.run();
    }

    @Override
    public void forgetKey(int code) {
        if (recentKeys.remove(Integer.valueOf(code))) {
            changed.run();
        }
    }

    @Override
    public void forgetKeys() {
        if (!recentKeys.isEmpty()) {
            recentKeys.clear();
            changed.run();
        }
    }

    @Override
    public float[] panelAt(String panelId) {
        return panels.get(panelId);
    }

    @Override
    public void setPanelAt(String panelId, float x, float y) {
        Objects.requireNonNull(panelId, "panelId");
        if (!Float.isFinite(x) || !Float.isFinite(y)) {
            return;
        }
        float[] now = panels.get(panelId);
        if (now == null) {
            panels.put(panelId, new float[] {x, y});
            changed.run();
        } else if (now[0] != x || now[1] != y) {
            now[0] = x;
            now[1] = y;
            changed.run();
        }
    }

    @Override
    public void forgetPanels() {
        if (!panels.isEmpty()) {
            panels.clear();
            changed.run();
        }
    }

    @Override
    public boolean keysWelcomeClosed() {
        return keysWelcomeClosed;
    }

    @Override
    public void closeKeysWelcome() {
        if (!keysWelcomeClosed) {
            keysWelcomeClosed = true;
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
        recentKeys.clear();
        if (stored.get(RECENT_KEYS) instanceof JsonArray codes) {
            for (JsonElement element : codes) {
                if (element instanceof JsonPrimitive primitive && primitive.isNumber()
                    && recentKeys.size() < MenuMemory.RECENT_KEYS && !recentKeys.contains(primitive.getAsInt())) {
                    recentKeys.add(primitive.getAsInt());
                }
            }
        }
        keysWelcomeClosed = stored.get(KEYS_WELCOME) instanceof JsonPrimitive closed && closed.isBoolean()
            && closed.getAsBoolean();
        panels.clear();
        if (stored.get(PANELS) instanceof JsonObject placed) {
            for (var entry : placed.entrySet()) {
                if (entry.getValue() instanceof JsonArray pair && pair.size() == 2
                    && pair.get(0) instanceof JsonPrimitive x && x.isNumber()
                    && pair.get(1) instanceof JsonPrimitive y && y.isNumber()
                    && Float.isFinite(x.getAsFloat()) && Float.isFinite(y.getAsFloat())) {
                    panels.put(entry.getKey(), new float[] {x.getAsFloat(), y.getAsFloat()});
                }
            }
        }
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
        JsonArray keys = new JsonArray();
        recentKeys.forEach(keys::add);
        block.add(RECENT_KEYS, keys);
        block.addProperty(KEYS_WELCOME, keysWelcomeClosed);
        if (!panels.isEmpty()) {
            JsonObject placed = new JsonObject();
            panels.forEach((id, at) -> {
                JsonArray pair = new JsonArray();
                pair.add(at[0]);
                pair.add(at[1]);
                placed.add(id, pair);
            });
            block.add(PANELS, placed);
        }
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = Objects.requireNonNull(changed, "changed");
    }
}
