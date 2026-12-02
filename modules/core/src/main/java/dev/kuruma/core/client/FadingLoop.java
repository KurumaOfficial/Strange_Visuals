package dev.kuruma.core.client;

import dev.kuruma.api.client.Sounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

/**
 * One looping recording of the client's namespace, not placed in the world, that rises to its volume and falls to silence by
 * a twentieth a tick (about a second), and stops itself once it has fallen after {@link #fadeOut} (ADR-0352). Client thread.
 */
final class FadingLoop extends AbstractTickableSoundInstance implements Sounds.Loop {

    static final float FADE_PER_TICK = 0.05f;

    private float target;
    private boolean fading;
    private boolean stopped;
    private int age;

    FadingLoop(String event, SoundSource category, float volume) {
        super(SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("kuruma", event)), category,
            RandomSource.create());
        this.target = volume;
        this.volume = 0.0f;
        this.looping = true;
        this.delay = 0;
        this.attenuation = SoundInstance.Attenuation.NONE;
        this.relative = true;
    }

    @Override
    public void fadeTo(float volume) {
        this.target = volume;
    }

    @Override
    public void fadeOut() {
        fading = true;
        target = 0.0f;
    }

    @Override
    public void stopNow() {
        Minecraft.getInstance().getSoundManager().stop(this);
    }

    @Override
    public void tick() {
        age++;
        float goal = fading ? 0.0f : target;
        if (volume < goal) {
            volume = Math.min(goal, volume + FADE_PER_TICK);
        } else if (volume > goal) {
            volume = Math.max(goal, volume - FADE_PER_TICK);
        }
        if (fading && volume <= 0.0f) {
            stopped = true;
            stop();
        }
    }

    @Override
    public boolean isStopped() {
        return stopped || super.isStopped();
    }

    @Override
    public int ageTicks() {
        return age;
    }

    /** The volume now, before the game scales it by its sound's own. */
    float level() {
        return volume;
    }
}
