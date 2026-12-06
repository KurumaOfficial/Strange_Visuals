package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Style8AccountsTest {

    @TempDir
    Path folder;

    @Test
    void namesAreThreeToSixteenLettersDigitsOrUnderscores() {
        assertTrue(Style8Accounts.valid("Steve_99"));
        assertTrue(Style8Accounts.valid(" abc "));
        assertFalse(Style8Accounts.valid("ab"));
        assertFalse(Style8Accounts.valid("a_name_far_too_long"));
        assertFalse(Style8Accounts.valid("bad name"));
        assertFalse(Style8Accounts.valid("ник"));
        assertFalse(Style8Accounts.valid(null));
    }

    @Test
    void keptNamesSurviveARestartWithoutDoublesAndWithoutTheRemovedOne() {
        Path file = folder.resolve("config/kuruma/accounts.json");
        Style8Accounts first = new Style8Accounts(file);
        assertTrue(first.add("Alpha"));
        assertTrue(first.add("Beta_2"));
        assertFalse(first.add("alpha"), "a name kept already, case ignored");
        assertFalse(first.add("x"), "not a valid name");
        first.remove("Alpha");
        assertTrue(Files.isRegularFile(file));
        assertEquals(List.of("Beta_2"), new Style8Accounts(file).names());
    }

    @Test
    void aBrokenFileStartsAnEmptyList() throws Exception {
        Path file = folder.resolve("accounts.json");
        Files.writeString(file, "{not json");
        assertEquals(List.of(), new Style8Accounts(file).names());
    }
}
