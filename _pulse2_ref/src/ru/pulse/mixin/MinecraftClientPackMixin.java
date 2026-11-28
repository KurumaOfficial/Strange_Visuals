package ru.pulse.mixin;

import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.RepositorySource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import pulse.qu;

@Mixin({Minecraft.class})
public class MinecraftClientPackMixin {
   @ModifyArg(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/repository/PackRepository;<init>([Lnet/minecraft/server/packs/repository/RepositorySource;)V"
      )},
      index = 0
   )
   private RepositorySource[] pulse$addResourcePackProvider(RepositorySource[] var1) {
      RepositorySource[] var2 = Arrays.copyOf(var1, var1.length + 1);
      var2[var1.length] = new qu();
      return var2;
   }
}
