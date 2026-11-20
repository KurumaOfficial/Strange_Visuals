package dev.kuruma.gui.system;

import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.render.GuiTexture;
import java.util.List;

/**
 * The configs page: a card per config with buttons that load and delete it; the config in use is
 * marked. A new config is saved from the field.
 */
final class ConfigsPage extends NamesPage {

    private static final List<GuiTexture> BUTTONS = List.of(Ui.icon("delete"), Ui.icon("load"));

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

    @Override
    List<GuiTexture> buttons(String name) {
        return BUTTONS;
    }

    @Override
    void pressButton(String name, int index) {
        if (index == 0) {
            profiles.delete(name);
        } else {
            profiles.load(name);
        }
    }

    @Override
    String note(String name) {
        return name.equals(profiles.active()) ? screen.lang("gui.system.configs.active") : null;
    }
}
