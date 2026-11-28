package ru.pulse.mixin.accessor;

import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({AbstractSoundInstance.class})
public interface AbstractSoundInstanceAccessor {
   @Accessor("volume")
   float pulse$getVolume();

   @Accessor("volume")
   void pulse$setVolume(float var1);

   @Accessor("pitch")
   float pulse$getPitch();

   @Accessor("pitch")
   void pulse$setPitch(float var1);
}
