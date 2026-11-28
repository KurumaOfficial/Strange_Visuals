package ru.pulse.mixin.accessor;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MultiPlayerGameMode.class})
public interface ClientPlayerInteractionManagerInvoker {
   @Invoker("ensureHasSentCarriedItem")
   void pulse$syncSelectedSlot();
}
