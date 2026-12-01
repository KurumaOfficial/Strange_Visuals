package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Fall Damage's card (ADR-0251): the game's own damage arithmetic, and the card's defaults. */
final class FallDamageFeatureTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }


    @Test
    void rawDamageIsTheFallPastTheSafeDistanceRoundedDown() {
        assertEquals(7, FallDamageFeature.rawDamage(10, 3, 1));
        assertEquals(0, FallDamageFeature.rawDamage(3, 3, 1));
        assertEquals(0, FallDamageFeature.rawDamage(3.9, 3, 1));
        assertEquals(1, FallDamageFeature.rawDamage(4, 3, 1));
        assertEquals(5, FallDamageFeature.rawDamage(13, 3, 0.5));
        assertEquals(12, FallDamageFeature.rawDamage(10, -2, 1), "a lower safe distance is more damage");
    }

    @Test
    void resistanceTakesAFifthPerLevelAndEnchantmentsTheirShareAfterIt() {
        assertEquals(10f, FallDamageFeature.reduced(10, -1, 0));
        assertEquals(8f, FallDamageFeature.reduced(10, 0, 0));
        assertEquals(6f, FallDamageFeature.reduced(10, 1, 0));
        assertEquals(0f, FallDamageFeature.reduced(10, 4, 0), "Resistance V is immune");
        assertEquals(5.2f, FallDamageFeature.reduced(10, -1, 12), 1e-5f);
        assertEquals(2f, FallDamageFeature.reduced(10, -1, 40), 1e-5f, "the protection is capped at 20");
        assertEquals(4.16f, FallDamageFeature.reduced(10, 0, 12), 1e-5f, "Resistance first, then the enchantments");
    }

    @Test
    void theDamageIsWrittenWithoutATailWhenWhole() {
        assertEquals("7", FallDamageFeature.points(7));
        assertEquals("5.2", FallDamageFeature.points(5.2f));
    }

    @Test
    void theCardIsHiddenUntilTheFallStartsAndHasASizeSetting() {
        FallDamageFeature card = new FallDamageFeature();
        assertFalse(card.hasContent());
        assertEquals(1f, card.scale());
        assertEquals("0.0", card.value());
        assertTrue(card.detail().isEmpty());
    }
}
