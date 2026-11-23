package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.awt.Color;
import me.mioclient.MioType1757;
import me.mioclient.TooltipsModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipBackgroundRenderer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TooltipBackgroundRenderer.class)
public class MioType1830 {
   private static TooltipsModule m$$bWUj43wonku1NykhT8RTT3ZsLOydsQVl7WSAHKLRon3PcYsRUmBVmUyEcLYkG6p8tYpk9o8TFT4aolFHLR1EraF0osGblPoEr;
   private static int protectionSeed;

   @WrapWithCondition(
      method = "render(Lnet/minecraft/client/gui/DrawContext;IIIILnet/minecraft/util/Identifier;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V",
         ordinal = 1
      )
   )
   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var0, RenderPipeline var1, Identifier var2, int var3, int var4, int var5, int var6
   ) {
      Color var7 = ((TooltipsModule)NativeBridge.module(TooltipsModule.class))
         .m$$3tTnUCSVkLJ3Nn8cSyJtvPd556pMHBSm0ophBpBUOfMggkboKZ3h4V5hSpOovg3VP8AKsVxnTi0mp27PehUolVnIRBwM7ta67(
            ((int)(88601L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
               | (int)(25502L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
         );
      if (((TooltipsModule)NativeBridge.module(TooltipsModule.class)).isToggled() && var7 != null) {
         var0.drawGuiTexture(
            MioType1757.m$$78b1c7QhT78HLkAZDFGkTcanq809sbuXgRXpHosOM53S2UpFlOveD6qsywSRat3YFwtCapYGZYuK6Oj2szko27E0qlpHgXs91,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7.hashCode()
         );
         return false;
      } else {
         return true;
      }
   }
}
