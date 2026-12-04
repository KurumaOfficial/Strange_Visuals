package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PresenceApplicationTest {

    @Test
    void noIdMeansDoNotConnect() {
        assertEquals("", PresenceApplication.resolve("", ""));
        assertEquals("", PresenceApplication.resolve(null, null));
        assertEquals("", PresenceApplication.resolve("   ", "  "));
        assertEquals("", PresenceApplication.resolve("12345", "abc"));
    }

    @Test
    void theOwnIdWinsOverTheBuiltInOneWhenValid() {
        assertEquals("123456789012345678", PresenceApplication.resolve(" 123456789012345678 ", ""));
        assertEquals("123456789012345678", PresenceApplication.resolve("", "123456789012345678"));
        assertEquals("111111111111111111", PresenceApplication.resolve("111111111111111111", "123456789012345678"));
        assertEquals("123456789012345678", PresenceApplication.resolve("not an id", "123456789012345678"));
    }

    @Test
    void anIdIsSeventeenToTwentyDigits() {
        assertFalse(PresenceApplication.isValid("1234567890123456"));
        assertTrue(PresenceApplication.isValid("12345678901234567"));
        assertTrue(PresenceApplication.isValid("12345678901234567890"));
        assertFalse(PresenceApplication.isValid("123456789012345678901"));
        assertFalse(PresenceApplication.isValid("12345678901234567x"));
    }
}
