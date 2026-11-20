package dev.kuruma.gui.system;

import dev.kuruma.api.client.Friends;
import dev.kuruma.render.GuiTexture;
import java.util.List;

/** The friends page: a card per friend with a button that removes them. */
final class FriendsPage extends NamesPage {

    private static final List<GuiTexture> BUTTONS = List.of(Ui.icon("remove"));

    private final Friends friends;

    FriendsPage(SystemScreen screen, Friends friends) {
        super(screen, new Field(codePoint -> Character.isLetterOrDigit(codePoint) || codePoint == '_', 16));
        this.friends = friends;
    }

    @Override
    List<String> names() {
        return friends.names();
    }

    @Override
    String placeholder() {
        return screen.lang("gui.system.friends.placeholder");
    }

    @Override
    String empty() {
        return screen.lang("gui.system.friends.empty");
    }

    @Override
    boolean add(String name) {
        // A name already listed is taken too: there is nothing left to add.
        return friends.isFriend(name) || friends.add(name);
    }

    @Override
    List<GuiTexture> buttons(String name) {
        return BUTTONS;
    }

    @Override
    void pressButton(String name, int index) {
        friends.remove(name);
    }
}
