package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import org.junit.jupiter.api.Test;

/** The properties of the client's sounds that are not placed in the world, in the one place that sets them (ADR-0352). */
final class FlatSoundsTest {

    /** The volume and pitch as the sound was made with, before the game multiplies them by its sound's own (not resolved here). */
    private static float field(Object sound, String name) throws ReflectiveOperationException {
        Field field = net.minecraft.client.resources.sounds.AbstractSoundInstance.class.getDeclaredField(name);
        field.setAccessible(true);
        return field.getFloat(sound);
    }

    @Test
    void aFlatSoundIsRelativeUnattenuatedFromNoPointAndPlaysOnce() throws ReflectiveOperationException {
        SimpleSoundInstance sound = ClientSounds.flat("weather/bell", SoundSource.WEATHER, 0.7f, 1.25f);
        assertEquals(Identifier.fromNamespaceAndPath("kuruma", "weather/bell"), sound.getIdentifier());
        assertEquals(SoundSource.WEATHER, sound.getSource());
        assertEquals(0.7f, field(sound, "volume"));
        assertEquals(1.25f, field(sound, "pitch"));
        assertTrue(sound.isRelative());
        assertEquals(SoundInstance.Attenuation.NONE, sound.getAttenuation());
        assertFalse(sound.isLooping());
        assertEquals(0, sound.getDelay());
        assertEquals(0.0, sound.getX());
        assertEquals(0.0, sound.getY());
        assertEquals(0.0, sound.getZ());
    }

    @Test
    void theKillFilesAreFlatSoundsOfThePlayersCategory() {
        SimpleSoundInstance sound = ClientSounds.flat("kill/prison_open", SoundSource.PLAYERS, 0.45f, 1.0f);
        assertEquals(Identifier.fromNamespaceAndPath("kuruma", "kill/prison_open"), sound.getIdentifier());
        assertEquals(SoundSource.PLAYERS, sound.getSource());
        assertTrue(sound.isRelative());
    }

    @Test
    void aLoopIsRelativeUnattenuatedLoopingAndStartsSilent() {
        FadingLoop loop = new FadingLoop("weather/snow", SoundSource.WEATHER, 0.5f);
        assertEquals(Identifier.fromNamespaceAndPath("kuruma", "weather/snow"), loop.getIdentifier());
        assertEquals(SoundSource.WEATHER, loop.getSource());
        assertTrue(loop.isRelative());
        assertTrue(loop.isLooping());
        assertEquals(SoundInstance.Attenuation.NONE, loop.getAttenuation());
        assertEquals(0, loop.getDelay());
        assertEquals(0.0f, loop.level());
        assertFalse(loop.isStopped());
    }

    @Test
    void aLoopCountsTheTicksItHasBeenPlayingForTheCycleTurns() {
        FadingLoop loop = new FadingLoop("weather/snow", SoundSource.WEATHER, 0.5f);
        assertEquals(0, loop.ageTicks());
        for (int tick = 0; tick < 37; tick++) {
            loop.tick();
        }
        assertEquals(37, loop.ageTicks());
    }

    @Test
    void aLoopRisesToItsVolumeByATwentiethATickAndFollowsTheNewOne() {
        FadingLoop loop = new FadingLoop("weather/snow", SoundSource.WEATHER, 0.12f);
        loop.tick();
        assertEquals(FadingLoop.FADE_PER_TICK, loop.level(), 1.0e-6f);
        loop.tick();
        loop.tick();
        assertEquals(0.12f, loop.level(), 1.0e-6f);
        loop.tick();
        assertEquals(0.12f, loop.level(), 1.0e-6f);
        loop.fadeTo(0.02f);
        loop.tick();
        assertEquals(0.07f, loop.level(), 1.0e-6f);
        loop.tick();
        assertEquals(0.02f, loop.level(), 1.0e-6f);
        assertFalse(loop.isStopped());
    }

    @Test
    void aLoopThatFadesOutFallsToSilenceAndStopsItself() {
        FadingLoop loop = new FadingLoop("weather/downpour", SoundSource.WEATHER, 0.1f);
        loop.tick();
        loop.tick();
        loop.fadeOut();
        loop.tick();
        assertEquals(0.05f, loop.level(), 1.0e-6f);
        assertFalse(loop.isStopped());
        loop.tick();
        assertEquals(0.0f, loop.level());
        assertTrue(loop.isStopped());
    }
}
