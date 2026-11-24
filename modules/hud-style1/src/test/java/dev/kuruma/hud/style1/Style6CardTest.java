package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Style6CardTest {

    @Test
    void headerIconIsTheChannelAverageOfTheAccentPair() {
        assertEquals(0xFF5C40D6, Style6Card.average(0xFF7353FF, 0xFF462EAE));
    }

    @Test
    void averageRoundsDownAndKeepsAlpha() {
        assertEquals(0x7F7F7F7F, Style6Card.average(0xFFFFFFFF, 0x00000000));
    }
}
