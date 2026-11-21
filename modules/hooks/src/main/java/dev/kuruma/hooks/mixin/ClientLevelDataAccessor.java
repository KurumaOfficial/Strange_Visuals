package dev.kuruma.hooks.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Gives the client clock's own tick access to its unmodified stored value. */
@Mixin(ClientLevel.ClientLevelData.class)
public interface ClientLevelDataAccessor {

    @Accessor("dayTime")
    long kuruma$storedDayTime();
}
