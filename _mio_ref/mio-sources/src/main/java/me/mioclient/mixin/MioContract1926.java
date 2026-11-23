package me.mioclient.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MioContract1926 {
   @Invoker("doAttack")
   boolean attack();

   @Invoker("doItemUse")
   void interact();

   @Accessor("itemUseCooldown")
   void setItemUseCooldown(int var1);

   @Accessor("itemUseCooldown")
   int getItemUseCooldown();

   @Accessor("disconnecting")
   boolean mio$isDisconnecting();

   @Mutable
   @Accessor("framebuffer")
   void mio$setFramebuffer(Framebuffer var1);

   @Accessor("framebuffer")
   Framebuffer mio$getFrambuffer();
}
