package dev.kuruma.core.client;

import dev.kuruma.api.client.Sounds;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

/** Plays the client's sounds through the world, at the player; client thread. */
public final class ClientSounds implements Sounds {

    private final Map<String, SoundEvent> events = new HashMap<>();

    @Override
    public void play(String name, float volume, float pitch) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        SoundEvent event = events.computeIfAbsent(name,
            key -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("kuruma", key)));
        minecraft.level.playSound(minecraft.player, minecraft.player.blockPosition(), event, SoundSource.BLOCKS,
            volume, pitch);
    }
}
