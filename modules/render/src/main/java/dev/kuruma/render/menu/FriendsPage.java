package dev.kuruma.render.menu;

import dev.kuruma.api.client.Friends;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

/**
 * The friends page: the field filters the list and Enter (or the plus) adds the typed name; Tab
 * completes from the players online, then from the friends. Each friend's badge says whether they
 * are on the server now; the cross removes them.
 */
public final class FriendsPage extends NamesPage {

    private static final String PERSON = "person";
    /** The longest player name. */
    private static final int MAX_NAME = 16;

    private final Friends friends;

    public FriendsPage(MenuWidgetHost screen, Friends friends) {
        // A friend's name is a player name: letters, digits and underscores.
        super(screen, new Field(codePoint -> Character.isLetterOrDigit(codePoint) || codePoint == '_', MAX_NAME));
        this.friends = friends;
    }

    @Override
    String icon() {
        return PERSON;
    }

    @Override
    String placeholder() {
        return screen.widgetText("friends.placeholder");
    }

    @Override
    public String hint() {
        return screen.widgetText("friends.hint");
    }

    @Override
    List<String> entries(String filter) {
        String query = filter.strip().toLowerCase(Locale.ROOT);
        List<String> shown = new ArrayList<>();
        for (String name : friends.names()) {
            if (query.isEmpty() || name.toLowerCase(Locale.ROOT).contains(query)) {
                shown.add(name);
            }
        }
        return shown;
    }

    @Override
    boolean canSubmit() {
        String name = field.text.strip();
        return !name.isEmpty() && !friends.isFriend(name);
    }

    private static boolean online(String name) {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        return connection != null && connection.getPlayerInfo(name) != null;
    }

    @Override
    String badge(String entry) {
        return screen.widgetText(online(entry) ? "friends.online" : "friends.offline");
    }

    @Override
    boolean good(String entry) {
        return online(entry);
    }

    @Override
    boolean removable(String entry) {
        return true;
    }

    @Override
    void remove(String entry) {
        friends.remove(entry);
    }

    @Override
    void enter() {
        String name = field.text.strip();
        if (!name.isEmpty() && !friends.isFriend(name) && friends.add(name)) {
            field.clear();
        }
    }

    @Override
    void complete() {
        String suggestion = suggestion();
        if (suggestion != null) {
            field.text = suggestion;
        }
    }

    @Override
    String completionRest() {
        String suggestion = suggestion();
        return suggestion == null ? null : suggestion.substring(field.text.length());
    }

    /** The first online player, then friend, whose name starts with the typed text. */
    private String suggestion() {
        String typed = field.text.toLowerCase(Locale.ROOT);
        if (typed.isEmpty()) {
            return null;
        }
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        if (connection != null) {
            for (PlayerInfo info : connection.getOnlinePlayers()) {
                String name = info.getProfile().name();
                if (name.toLowerCase(Locale.ROOT).startsWith(typed)) {
                    return name;
                }
            }
        }
        for (String name : friends.names()) {
            if (name.toLowerCase(Locale.ROOT).startsWith(typed)) {
                return name;
            }
        }
        return null;
    }

    @Override
    String emptyText() {
        return screen.widgetText(field.text.isEmpty() ? "friends.empty" : "no_match");
    }
}
