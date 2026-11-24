package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The command layout fix: only all-Russian-layout command words are moved to the Latin layout. */
final class CommandLayoutTest {

    @Test
    void aRussianLayoutCommandWordIsMovedAndItsArgumentsKept() {
        assertEquals("/sethome дом", CommandLayout.fix("/ыуерщьу дом"));
        assertEquals("/sethome", CommandLayout.fix(".ыуерщьу"));
        assertEquals("/tp2", CommandLayout.fix("/ез2"));
    }

    @Test
    void otherMessagesPassUnchanged() {
        assertEquals("/home", CommandLayout.fix("/home"));
        assertEquals("/ыуhome", CommandLayout.fix("/ыуhome"));
        assertEquals("привет", CommandLayout.fix("привет"));
        assertEquals("/ 1", CommandLayout.fix("/ 1"));
        assertEquals("/123", CommandLayout.fix("/123"));
    }
}
