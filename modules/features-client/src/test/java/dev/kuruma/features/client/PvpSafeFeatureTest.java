package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The boss bar texts PvP Safe takes for PvP: "pvp" or "пвп" in any case, or "дуэль". */
class PvpSafeFeatureTest {

    @Test
    void readsPvpBossBars() {
        assertTrue(PvpSafeFeature.isPvp("PvP 15 сек."));
        assertTrue(PvpSafeFeature.isPvp("Режим ПВП: 30"));
        assertTrue(PvpSafeFeature.isPvp("Дуэль с Steve"));
        assertFalse(PvpSafeFeature.isPvp("Ender Dragon"));
        assertFalse(PvpSafeFeature.isPvp(""));
    }
}
