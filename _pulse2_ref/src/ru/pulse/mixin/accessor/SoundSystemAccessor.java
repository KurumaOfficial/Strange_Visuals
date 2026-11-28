package ru.pulse.mixin.accessor;

import net.minecraft.client.sounds.ChannelAccess;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({SoundEngine.class})
public interface SoundSystemAccessor {
   @Accessor("channelAccess")
   ChannelAccess pulse$getChannel();
}
