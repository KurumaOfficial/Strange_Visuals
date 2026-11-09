package dev.kuruma.features.client.nameprotect;

import dev.kuruma.api.social.FriendService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class NameProtectFeatureTest {
    @Test
    void replacesOwnNameOnlyWhileEnabled() {
        NameProtectFeature feature = new NameProtectFeature(new TestFriends(List.of()), "Player428");

        assertEquals("Player428 joined", feature.protect("Player428 joined"));

        feature.onEnable();
        assertEquals("Protect joined", feature.protect("Player428 joined"));
        assertEquals("Protect", feature.protect("player428"));
        assertEquals("Hello Protect!", feature.protect("Hello Player428!"));
        assertEquals("Hello Protect's", feature.protect("Hello Player428's"));
        assertEquals("Hello \u00a7Protect", feature.protect("Hello \u00a7Player428"));
    }

    @Test
    void respectsWordBoundaries() {
        NameProtectFeature feature = new NameProtectFeature(new TestFriends(List.of()), "Player428");
        feature.onEnable();

        assertEquals("NotPlayer428", feature.protect("NotPlayer428"));
        assertEquals("Player4280", feature.protect("Player4280"));
        assertEquals("Player_428", feature.protect("Player_428"));
        assertEquals("xPlayer428x", feature.protect("xPlayer428x"));
    }

    @Test
    void replacesFriendNamesWhenEnabled() {
        TestFriends friends = new TestFriends(List.of("BestFriend"));
        NameProtectFeature feature = new NameProtectFeature(friends, "Player428");
        feature.onEnable();

        assertEquals("Protect and Protect", feature.protect("Player428 and BestFriend"));

        set(feature, "friends", false);
        assertEquals("Protect and BestFriend", feature.protect("Player428 and BestFriend"));
    }

    @Test
    void usesConfiguredReplacementAndDisablesCleanly() {
        NameProtectFeature feature = new NameProtectFeature(new TestFriends(List.of()), "Player428");
        feature.onEnable();
        set(feature, "name", "Hidden");

        assertEquals("Hidden", feature.protect("Player428"));

        feature.onDisable();
        assertEquals("Player428", feature.protect("Player428"));
    }

    @Test
    void replacementIsLimitedToSixteenCharacters() {
        NameProtectFeature feature = new NameProtectFeature(new TestFriends(List.of()), "Player428");
        feature.onEnable();
        set(feature, "name", "ABCDEFGHIJKLMNOPQRSTUV");

        assertEquals("ABCDEFGHIJKLMNOP", feature.protect("Player428"));
    }

    @SuppressWarnings("unchecked")
    private static void set(NameProtectFeature feature, String id, Object value) {
        ((dev.kuruma.api.setting.Setting<Object>) feature.settings().stream()
            .filter(setting -> setting.id().equals(id))
            .findFirst()
            .orElseThrow()).set(value);
    }

    private static final class TestFriends implements FriendService {
        private final List<String> names;

        TestFriends(List<String> names) {
            this.names = names;
        }

        @Override
        public boolean isFriend(UUID playerId) {
            return false;
        }

        @Override
        public List<String> friendNames() {
            return names;
        }
    }
}
