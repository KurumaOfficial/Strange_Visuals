package dev.kuruma.gui.style4;

import dev.kuruma.api.client.Friends;
import dev.kuruma.render.GuiTexture;
import java.util.List;

/**
 * The friends page: a card per friend saying whether they are online, with a button that removes
 * them; Tab completes the typed name from the players online, then from the friends.
 */
final class FriendsPage extends NamesPage {

    private static final List<GuiTexture> BUTTONS = List.of(Ui.icon("remove"));

    private final Friends friends;

    FriendsPage(Style4Screen screen, Friends friends) {
        super(screen, new Field(codePoint -> Character.isLetterOrDigit(codePoint) || codePoint == '_', 16));
        this.friends = friends;
    }

    @Override
    List<String> names() {
        return friends.names();
    }

    @Override
    String placeholder() {
        return screen.lang("gui.style4.friends.placeholder");
    }

    @Override
    String empty() {
        return screen.lang("gui.style4.friends.empty");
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

    private static boolean online(String name) {
        net.minecraft.client.multiplayer.ClientPacketListener connection =
            net.minecraft.client.Minecraft.getInstance().getConnection();
        return connection != null && connection.getPlayerInfo(name) != null;
    }

    @Override
    String note(String name) {
        return screen.lang(online(name) ? "gui.style4.friends.online" : "gui.style4.friends.offline");
    }

    @Override
    String completion() {
        String typed = field.text.toLowerCase(java.util.Locale.ROOT);
        if (typed.isEmpty()) {
            return null;
        }
        net.minecraft.client.multiplayer.ClientPacketListener connection =
            net.minecraft.client.Minecraft.getInstance().getConnection();
        if (connection != null) {
            for (net.minecraft.client.multiplayer.PlayerInfo info : connection.getOnlinePlayers()) {
                String name = info.getProfile().name();
                if (name.toLowerCase(java.util.Locale.ROOT).startsWith(typed)) {
                    return field.text + name.substring(typed.length());
                }
            }
        }
        for (String name : friends.names()) {
            if (name.toLowerCase(java.util.Locale.ROOT).startsWith(typed)) {
                return field.text + name.substring(typed.length());
            }
        }
        return null;
    }
}
