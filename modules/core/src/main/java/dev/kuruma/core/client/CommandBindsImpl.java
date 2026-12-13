package dev.kuruma.core.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.CommandBinds;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Predicate;

/** Keeps chat drafts local to this installation, outside shareable feature profiles. */
public final class CommandBindsImpl implements CommandBinds, ConfigSection {
    private final Map<Integer, String> drafts = new TreeMap<>();
    private final Map<Integer, String> view = Collections.unmodifiableMap(drafts);
    private final Predicate<String> open;
    private Runnable changed = () -> { };

    public CommandBindsImpl(Predicate<String> open) {
        this.open = open;
    }

    /** Called only after the menu and feature bindings have declined the press. */
    public boolean pressed(int code) {
        String draft = drafts.get(code);
        return draft != null && open.test(draft);
    }

    @Override
    public Map<Integer, String> entries() {
        return view;
    }

    private static boolean validKey(int code) {
        return code != KeyBindSetting.UNBOUND && KeyBindSetting.isValidCode(code);
    }

    @Override
    public void set(int code, String draft) {
        if (!validKey(code) || draft != null && !CommandBinds.valid(draft)) {
            return;
        }
        String previous = draft == null ? drafts.remove(code) : drafts.put(code, draft);
        if (!Objects.equals(previous, draft)) {
            changed.run();
        }
    }

    @Override
    public void clear() {
        if (!drafts.isEmpty()) {
            drafts.clear();
            changed.run();
        }
    }

    @Override
    public String key() {
        return "commandBinds";
    }

    @Override
    public void read(JsonObject stored) {
        drafts.clear();
        stored.entrySet().forEach(entry -> {
            if (!entry.getKey().matches("[0-9]{1,3}")) {
                return;
            }
            int code = Integer.parseInt(entry.getKey());
            if (validKey(code) && entry.getValue() instanceof JsonPrimitive text && text.isString()
                && CommandBinds.valid(text.getAsString())) {
                drafts.put(code, text.getAsString());
            }
        });
    }

    @Override
    public void write(JsonObject block) {
        block.keySet().clear();
        drafts.forEach((code, text) -> block.addProperty(code.toString(), text));
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = changed;
    }
}
