package ru.pulse.mixin.handanim.accessor;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Options.class})
public interface OptionsAccessor {
   @Accessor("keyMappings")
   KeyMapping[] handanim$getKeyMappings();

   @Accessor("keyMappings")
   void handanim$setKeyMappings(KeyMapping[] var1);
}
