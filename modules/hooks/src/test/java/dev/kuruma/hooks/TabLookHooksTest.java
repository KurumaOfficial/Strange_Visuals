package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The sixth style's player-list order and latency colours. */
final class TabLookHooksTest {

    @Test
    void thePlayerComesFirstThenFriends() {
        assertEquals(0, TabLookHooks.rank(true, true));
        assertEquals(2, TabLookHooks.rank(false, true));
        assertEquals(3, TabLookHooks.rank(false, false));
    }

    @Test
    void latencyIsColouredByHowHighItIs() {
        assertEquals(0xFF9E9E9E, TabLookHooks.pingColor(-1));
        assertEquals(0xFF00E676, TabLookHooks.pingColor(49));
        assertEquals(0xFFAEEA00, TabLookHooks.pingColor(50));
        assertEquals(0xFFFFEB3B, TabLookHooks.pingColor(149));
        assertEquals(0xFFFFA726, TabLookHooks.pingColor(249));
        assertEquals(0xFFFF5252, TabLookHooks.pingColor(250));
    }
}
