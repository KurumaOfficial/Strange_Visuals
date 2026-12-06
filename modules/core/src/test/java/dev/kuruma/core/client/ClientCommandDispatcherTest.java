package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestion;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.commands.SharedSuggestionProvider;
import org.junit.jupiter.api.Test;

/**
 * Dot commands are answered by their first word, and the chat reads them through the dispatcher's
 * own brigadier tree: what it claims, what it offers next and where a command may end.
 */
class ClientCommandDispatcherTest {

    private final ClientCommandDispatcher commands = new ClientCommandDispatcher();
    private final List<List<String>> notes = new ArrayList<>();
    private final FriendList friends = new FriendList();

    private void registerFriendAndNote() {
        commands.register(FriendCommand.syntax(friends), args -> notes.add(List.of("friend", String.join(" ", args))));
        commands.register("note", args -> notes.add(args));
    }

    private ParseResults<SharedSuggestionProvider> parse(String typed) {
        // The chat parses past the dot; the suggestion providers used here do not need a source.
        return commands.syntax().parse(typed, null);
    }

    private List<String> offered(String typed) {
        return commands.syntax().getCompletionSuggestions(parse(typed)).join().getList().stream()
            .map(Suggestion::getText).toList();
    }

    @Test
    void handlesTheFirstWordCaseIgnoredAndPassesTheRest() {
        registerFriendAndNote();
        assertTrue(commands.handle("Note buy  milk"));
        assertTrue(commands.handle("friend list"));
        assertEquals(List.of(List.of("buy", "milk"), List.of("friend", "list")), notes);
        assertFalse(commands.handle("unknown words"));
        assertFalse(commands.handle(" note leading space is chat"));
        assertFalse(commands.handle(""));
    }

    @Test
    void namesAreBareAndUnique() {
        registerFriendAndNote();
        assertThrows(IllegalArgumentException.class, () -> commands.register(".wp", args -> { }));
        assertThrows(IllegalArgumentException.class, () -> commands.register("two words", args -> { }));
        assertThrows(IllegalArgumentException.class, () -> commands.register("NOTE", args -> { }));
        assertThrows(IllegalArgumentException.class, () -> commands.register(
            LiteralArgumentBuilder.<SharedSuggestionProvider>literal("Upper"), args -> { }));
        assertEquals(List.of("friend", "note"), commands.names());
    }

    @Test
    void claimsOnlyTextOnItsWayToARegisteredCommand() {
        registerFriendAndNote();
        assertTrue(commands.claims("."));
        assertTrue(commands.claims(".fr"));
        assertTrue(commands.claims(".FRIEND"));
        assertTrue(commands.claims(".friend add Steve"));
        assertTrue(commands.claims(".note "));
        assertFalse(commands.claims(".frx"), "no command starts so: plain chat");
        assertFalse(commands.claims(".friendly hello"));
        assertFalse(commands.claims(". friend"));
        assertFalse(commands.claims("..."));
        assertFalse(commands.claims("/friend add Steve"), "slash commands stay the server's");
        assertFalse(commands.claims("friend"));
        assertFalse(commands.claims(null));
    }

    @Test
    void offersTheCommandsThenTheirWords() {
        registerFriendAndNote();
        friends.add("Alex");
        friends.add("Steve");
        assertEquals(List.of("friend", "note"), offered(""));
        assertEquals(List.of("friend"), offered("fr"));
        assertEquals(List.of("add", "clear", "list", "remove"), offered("friend "));
        assertEquals(List.of("remove"), offered("friend re"));
        assertEquals(List.of("Alex", "Steve"), offered("friend remove "));
        assertEquals(List.of("Steve"), offered("friend remove St"));
    }

    @Test
    void endsOnlyWhereTheSyntaxSays() {
        registerFriendAndNote();
        assertNull(parse("friend").getContext().getCommand(), "the bare word is incomplete: red, as vanilla");
        assertNull(parse("friend remove").getContext().getCommand());
        assertNotNull(parse("friend remove Steve").getContext().getCommand());
        assertNotNull(parse("friend list").getContext().getCommand());
        ParseResults<SharedSuggestionProvider> unknown = parse("friend wave");
        assertTrue(unknown.getReader().canRead(), "an unknown word is left unread: vanilla marks it");
        assertNotNull(parse("note").getContext().getCommand(), "a free command ends anywhere");
        assertNotNull(parse("note anything at all, 1 2 3").getContext().getCommand());
        assertFalse(parse("note anything at all, 1 2 3").getReader().canRead());
    }

    @Test
    void unregisteredCommandsLeaveTheTree() {
        registerFriendAndNote();
        commands.unregister("NOTE");
        assertEquals(List.of("friend"), offered(""));
        assertFalse(commands.handle("note x"));
        assertFalse(commands.claims(".no"));
        commands.register("note", args -> { });
        assertEquals(List.of("friend", "note"), offered(""));
    }
}
