package dev.kuruma.gui.system;

import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.render.GuiTexture;
import java.util.List;

/**
 * The configs page: a card per config with buttons that load and delete it (never the last one);
 * a click on a card loads it, a right click renames it in place; the config in use is marked.
 * Enter loads the typed config or saves a new one by that name, Del deletes the typed one.
 */
final class ConfigsPage extends NamesPage {

    private static final List<GuiTexture> BUTTONS = List.of(Ui.icon("delete"), Ui.icon("load"));
    private static final List<GuiTexture> LOAD_ONLY = List.of(Ui.icon("load"));

    private final ConfigProfiles profiles;

    ConfigsPage(SystemScreen screen, ConfigProfiles profiles) {
        super(screen, new Field(codePoint -> Character.isLetterOrDigit(codePoint) || codePoint == '_'
            || codePoint == '-' || codePoint == ' ', 32));
        this.profiles = profiles;
    }

    @Override
    List<String> names() {
        return profiles.names();
    }

    @Override
    String placeholder() {
        return screen.lang("gui.system.configs.placeholder");
    }

    @Override
    String empty() {
        return screen.lang("gui.system.configs.empty");
    }

    @Override
    boolean add(String name) {
        return profiles.valid(name) && (profiles.exists(name) ? profiles.load(name) : profiles.create(name));
    }

    private boolean deletable() {
        return profiles.names().size() > 1;
    }

    @Override
    List<GuiTexture> buttons(String name) {
        return deletable() ? BUTTONS : LOAD_ONLY;
    }

    @Override
    void pressButton(String name, int index) {
        if (index == 0 && deletable()) {
            profiles.delete(name);
        } else {
            profiles.load(name);
        }
    }

    @Override
    void pressCard(String name) {
        profiles.load(name);
    }

    @Override
    boolean renamable() {
        return true;
    }

    @Override
    void rename(String from, String to) {
        if (profiles.valid(to) && !profiles.exists(to)) {
            profiles.rename(from, to);
        }
    }

    @Override
    void deleteTyped() {
        String typed = field.text.strip();
        if (deletable() && profiles.exists(typed) && profiles.delete(typed)) {
            field.text = "";
        }
    }

    @Override
    String note(String name) {
        return name.equals(profiles.active()) ? screen.lang("gui.system.configs.active") : null;
    }
}
