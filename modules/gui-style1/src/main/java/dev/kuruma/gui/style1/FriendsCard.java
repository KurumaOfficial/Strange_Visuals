package dev.kuruma.gui.style1;

import dev.kuruma.api.client.Friends;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;

/**
 * The home page's friends list: the field searches the list and Enter adds the typed name; Tab
 * completes from the players online, then from the friends. Each entry has a trash icon.
 */
final class FriendsCard extends HomeCard {

    private final Friends friends;
    private final MenuHost host;

    FriendsCard(Friends friends, MenuHost host) {
        // A friend's name is a player name: letters, digits and underscores.
        super(codePoint -> Character.isLetterOrDigit(codePoint) || codePoint == '_');
        this.friends = friends;
        this.host = host;
    }

    @Override
    List<String> entries() {
        String query = field.text.toLowerCase(Locale.ROOT);
        List<String> shown = new ArrayList<>();
        for (String name : friends.names()) {
            if (query.isEmpty() || name.toLowerCase(Locale.ROOT).contains(query)) {
                shown.add(name);
            }
        }
        return shown;
    }

    @Override
    String title(Ui ui) {
        return ui.lang.get("gui.style1.friends.title");
    }

    @Override
    String placeholder(Ui ui) {
        return ui.lang.get("gui.style1.friends.placeholder");
    }

    @Override
    String hint(Ui ui) {
        return ui.lang.get(field.text.isEmpty() ? "gui.style1.friends.hint_empty" : "gui.style1.friends.hint_add");
    }

    @Override
    String[] empty(Ui ui) {
        return new String[] {ui.lang.get("gui.style1.friends.empty_title"), ui.lang.get("gui.style1.friends.empty_subtitle")};
    }

    @Override
    void drawEntry(Ui ui, String entry, float entryY, boolean hovered, int alpha) {
        ui.text(12, entry, x + PADDING + 5, entryY + 6, faded(Style1Colors.text(), alpha));
        int icon = hovered ? ui.accent : Style1Colors.description();
        ui.sprite(TRASH, trashX(), entryY + (ENTRY - ICON) / 2, ICON, ICON, faded(icon, alpha));
    }

    private float trashX() {
        return x + width - PADDING - ICON - 4;
    }

    @Override
    void clickEntry(String entry, float entryY, double mouseX, double mouseY) {
        // The reference tests an 8-unit icon here, slightly smaller than the 8.4 it draws.
        if (onIcon(mouseX, mouseY, x + width - PADDING - 8 - 4, entryY, 8)) {
            friends.remove(entry);
        }
    }

    @Override
    boolean key(int key) {
        return field.key(key, this::add, this::complete);
    }

    private void add() {
        String name = field.text.strip();
        if (!name.isEmpty() && !friends.isFriend(name) && friends.add(name)) {
            field.clear();
        }
    }

    private void complete() {
        String suggestion = suggestion();
        if (suggestion != null) {
            field.set(suggestion);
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
}
