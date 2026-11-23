package me.mioclient.mixin;

import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess.Builder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientWorld.class)
public interface MioContract1966 {
   @Accessor("pendingUpdateManager")
   PendingUpdateManager getPendingUpdateManager();

   @Accessor("environmentAttributeAccess")
   @Mutable
   void mio$setEnvironmentAttributeAccess(WorldEnvironmentAttributeAccess var1);

   @Invoker("addClientSideAttributes")
   Builder mio$addClientSideAttributes(Builder var1);
}
