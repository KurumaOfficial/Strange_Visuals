package dev.kuruma.core.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.core.config.ConfigSection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/** The friends list and its block {@code friends: {names: [...]}} in the config file. */
public final class FriendList implements Friends, ConfigSection {

    private static final String KEY = "friends";
    private static final int MAX_NAME = 16;

    private final List<String> names = new ArrayList<>();
    private final List<String> view = Collections.unmodifiableList(names);
    private final List<Runnable> listeners = new CopyOnWriteArrayList<>();
    private final Consumer<InterfaceEvent> cues;
    private Runnable changed = () -> {};

    public FriendList() {
        this(event -> {});
    }

    public FriendList(Consumer<InterfaceEvent> cues) {
        this.cues = Objects.requireNonNull(cues, "cues");
    }

    @Override
    public List<String> names() {
        return view;
    }

    @Override
    public boolean isFriend(String name) {
        return name != null && names.contains(name);
    }

    @Override
    public boolean isFriend(Entity entity) {
        return entity instanceof Player player && isFriend(player.getName().getString());
    }

    @Override
    public boolean add(String name) {
        String trimmed = name == null ? "" : name.strip();
        if (trimmed.isEmpty() || trimmed.length() > MAX_NAME || names.contains(trimmed)) {
            return false;
        }
        names.add(trimmed);
        changed();
        cues.accept(InterfaceEvent.FRIEND_ADD);
        return true;
    }

    @Override
    public boolean remove(String name) {
        if (name == null || !names.removeIf(friend -> friend.equalsIgnoreCase(name.strip()))) {
            return false;
        }
        changed();
        cues.accept(InterfaceEvent.FRIEND_REMOVE);
        return true;
    }

    @Override
    public void clear() {
        if (!names.isEmpty()) {
            names.clear();
            changed();
            cues.accept(InterfaceEvent.FRIEND_REMOVE);
        }
    }

    private void changed() {
        changed.run();
        for (Runnable listener : listeners) {
            listener.run();
        }
    }

    @Override
    public void addListener(Runnable listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Runnable listener) {
        listeners.remove(listener);
    }

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public void read(JsonObject stored) {
        names.clear();
        if (stored.get("names") instanceof JsonArray array) {
            for (JsonElement element : array) {
                if (element instanceof JsonPrimitive primitive && primitive.isString()) {
                    String name = primitive.getAsString().strip();
                    if (!name.isEmpty() && name.length() <= MAX_NAME && !names.contains(name)) {
                        names.add(name);
                    }
                }
            }
        }
    }

    @Override
    public void write(JsonObject block) {
        JsonArray array = new JsonArray();
        names.forEach(array::add);
        block.add("names", array);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = Objects.requireNonNull(changed, "changed");
    }
}
