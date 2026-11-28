package ru.pulse.mixin.accessor;

import com.mojang.authlib.services.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Minecraft.class})
public interface MinecraftClientAccessor {
   @Accessor("user")
   User getSession();

   @Mutable
   @Accessor("user")
   void setSession(User var1);

   @Accessor("profileFuture")
   CompletableFuture<ProfileResult> getGameProfileFuture();

   @Mutable
   @Accessor("profileFuture")
   void setGameProfileFuture(CompletableFuture<ProfileResult> var1);

   @Accessor("rightClickDelay")
   void pulse$setItemUseCooldown(int var1);

   @Invoker("startUseItem")
   void invokeDoItemUse();

   @Invoker("startAttack")
   boolean invokeDoAttack();
}
