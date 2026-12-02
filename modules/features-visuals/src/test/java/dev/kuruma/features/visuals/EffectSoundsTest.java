package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The kill effects' recordings are not placed in the world, so how loud they are by distance is theirs to settle (ADR-0316). */
final class EffectSoundsTest {

    @Test
    void fullWhenNearQuieterWhenFarAndNeverSilent() {
        assertEquals(1.0f, EffectSounds.distanceGain(0.0));
        assertEquals(1.0f, EffectSounds.distanceGain(EffectSounds.NEAR * EffectSounds.NEAR));
        assertEquals(EffectSounds.FAR_GAIN, EffectSounds.distanceGain(EffectSounds.FAR * EffectSounds.FAR), 1.0e-6f);
        assertEquals(EffectSounds.FAR_GAIN, EffectSounds.distanceGain(100.0 * 100.0), 1.0e-6f);
        float previous = 1.0f;
        for (double d = 0.0; d <= 30.0; d += 0.5) {
            float gain = EffectSounds.distanceGain(d * d);
            assertTrue(gain <= previous + 1.0e-6f && gain >= EffectSounds.FAR_GAIN - 1.0e-6f, "at " + d);
            previous = gain;
        }
    }

    @Test
    void theSettingsReachTheEffectsAsTheyWereWritten() {
        EffectSounds sounds = new EffectSounds();
        assertTrue(sounds.files());
        sounds.configure(true, 0.5f, EffectSounds.Source.VANILLA);
        assertTrue(!sounds.files());
        sounds.configure(false, 1.0f, EffectSounds.Source.FILES);
        assertTrue(sounds.files());
    }

    @Test
    void aFileIsAFlatSoundOfThePlayersCategoryAtTheSettingsVolumeScaledByDistance() {
        RecordingSounds recorded = new RecordingSounds();
        EffectSounds sounds = new EffectSounds();
        sounds.bind(recorded);
        sounds.configure(true, 0.5f, EffectSounds.Source.FILES);
        sounds.playFile("kill/prison_open", 1.0f, 1.0f, 0.0);
        sounds.playFile("kill/shahed_left", 0.8f, 1.1f, 20.0 * 20.0);
        assertEquals(2, recorded.flats.size());
        RecordingSounds.Flat near = recorded.flats.get(0);
        assertEquals("kill/prison_open", near.event());
        assertEquals(net.minecraft.sounds.SoundSource.PLAYERS, near.category());
        assertEquals(0.5f, near.volume());
        assertEquals(1.0f, near.pitch());
        RecordingSounds.Flat far = recorded.flats.get(1);
        assertEquals(0.8f * 0.5f * EffectSounds.FAR_GAIN, far.volume(), 1.0e-6f);
        assertEquals(1.1f, far.pitch());
    }

    @Test
    void aFileIsSilentWhenSoundsAreOffOrQuietOrHaveNoService() {
        RecordingSounds recorded = new RecordingSounds();
        EffectSounds sounds = new EffectSounds();
        sounds.playFile("kill/prison_open", 1.0f, 1.0f, 0.0);
        sounds.bind(recorded);
        sounds.configure(false, 1.0f, EffectSounds.Source.FILES);
        sounds.playFile("kill/prison_open", 1.0f, 1.0f, 0.0);
        sounds.configure(true, 0.0f, EffectSounds.Source.FILES);
        sounds.playFile("kill/prison_open", 1.0f, 1.0f, 0.0);
        assertTrue(recorded.flats.isEmpty());
    }

    @Test
    void theDroneComesFromTheSideTheFileIsNamedFor() {
        // The drone's file for a side is named for where its sound starts: the left file is louder on the left while it comes.
        int left = 0;
        int right = 0;
        for (int i = 0; i < 64; i++) {
            ShahedRig rig = new ShahedRig(i / 64.0f, 0.0f, 1.0f, DroneShape.body());
            assertEquals(1.0f, Math.abs(rig.side));
            // Looking along +z the viewer's right is -x: the drone that starts on the right starts at -x.
            assertEquals(rig.side > 0.0f, rig.heading.x < 0.0f);
            if (rig.side > 0.0f) {
                right++;
            } else {
                left++;
            }
        }
        assertTrue(left > 0 && right > 0);
    }
}
