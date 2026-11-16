package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class FriendListTest {

    @Test
    void namesMatchExactlyAndRemoveIgnoringCase() {
        FriendList friends = new FriendList();
        assertTrue(friends.add("Steve"));
        assertFalse(friends.add("Steve"));
        assertTrue(friends.isFriend("Steve"));
        assertFalse(friends.isFriend("steve"));
        assertTrue(friends.remove("STEVE"));
        assertTrue(friends.names().isEmpty());
    }

    @Test
    void blankAndOverlongNamesAreRefused() {
        FriendList friends = new FriendList();
        assertFalse(friends.add("  "));
        assertFalse(friends.add("ABCDEFGHIJKLMNOPQ"));
    }

    @Test
    void savesAndReadsTheNames() {
        FriendList friends = new FriendList();
        List<String> saves = new ArrayList<>();
        friends.listen(() -> saves.add("saved"));
        friends.add("Alex");
        friends.add("Steve");
        assertEquals(2, saves.size());
        JsonObject block = new JsonObject();
        friends.write(block);
        FriendList read = new FriendList();
        read.read(block);
        assertEquals(List.of("Alex", "Steve"), read.names());
    }

    @Test
    void ignoresBrokenEntries() {
        JsonObject block = new JsonObject();
        JsonArray names = new JsonArray();
        names.add("Alex");
        names.add(5);
        names.add("Alex");
        names.add(" ");
        block.add("names", names);
        FriendList friends = new FriendList();
        friends.read(block);
        assertEquals(List.of("Alex"), friends.names());
    }

    @Test
    void commandAddsListsAndRemoves() {
        FriendList friends = new FriendList();
        List<String> replies = new ArrayList<>();
        dev.kuruma.api.localization.LocalizationService keys = new dev.kuruma.api.localization.LocalizationService() {
            @Override
            public String get(String key) {
                return key + " %s";
            }

            @Override
            public boolean has(String key) {
                return true;
            }

            @Override
            public String language() {
                return "en_us";
            }

            @Override
            public boolean setLanguage(String language) {
                return false;
            }

            @Override
            public void addListener(Runnable listener) {
            }

            @Override
            public void removeListener(Runnable listener) {
            }
        };
        FriendCommand command = new FriendCommand(friends, () -> keys, replies::add);
        command.accept(List.of("add", "Alex"));
        command.accept(List.of("add", "Alex"));
        command.accept(List.of("list"));
        command.accept(List.of("remove", "alex"));
        command.accept(List.of("remove", "alex"));
        command.accept(List.of());
        assertEquals(List.of("message.friend.added Alex", "message.friend.already Alex", "message.friend.list Alex",
            "message.friend.removed alex", "message.friend.notfound alex", "message.friend.usage %s"), replies);
        assertTrue(friends.names().isEmpty());
    }
}
