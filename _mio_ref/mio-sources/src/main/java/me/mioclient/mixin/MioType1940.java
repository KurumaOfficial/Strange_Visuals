package me.mioclient.mixin;

import java.awt.Color;
import me.mioclient.KillEffectsModule;
import me.mioclient.MioContract0345;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.entity.LightningEntityRenderer;
import net.minecraft.client.render.entity.state.LightningEntityRenderState;
import net.minecraft.entity.LightningEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LightningEntityRenderer.class)
public final class MioType1940 {
   private static KillEffectsModule m$$FtYok8zxROyPmDHUg9QtOHoKzqRIew3O0DcSKcaowYxksK6ptjjzgyKk2z400Ze6d1yHZ0ISMiiyRTTGasrmZFmzdcZdU7bLG;
   @Unique
   private static LightningEntity m$$cVySS1rYQ1cnR6waNnckWkMqkZ0b8Ym5mtwpGwKzlpwCJ49c7dFNTz0azFP1QB3LCXNc6EpArHZi8AJbStsh3VkgPttH9PVhn;
   private static int protectionSeed;

   @Inject(method = "updateRenderState(Lnet/minecraft/entity/LightningEntity;Lnet/minecraft/client/render/entity/state/LightningEntityRenderState;F)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      LightningEntity var1, LightningEntityRenderState var2, float var3, CallbackInfo var4
   ) {
      m$$cVySS1rYQ1cnR6waNnckWkMqkZ0b8Ym5mtwpGwKzlpwCJ49c7dFNTz0azFP1QB3LCXNc6EpArHZi8AJbStsh3VkgPttH9PVhn = var1;
   }

   @ModifyArgs(
      method = "drawBranch(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;FFIFFFFFFFZZZZ)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;color(FFFF)Lnet/minecraft/client/render/VertexConsumer;")
   )
   private static void m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv(Args var0) {
      if (m$$cVySS1rYQ1cnR6waNnckWkMqkZ0b8Ym5mtwpGwKzlpwCJ49c7dFNTz0azFP1QB3LCXNc6EpArHZi8AJbStsh3VkgPttH9PVhn != null) {
         if (((MioContract0345)m$$cVySS1rYQ1cnR6waNnckWkMqkZ0b8Ym5mtwpGwKzlpwCJ49c7dFNTz0azFP1QB3LCXNc6EpArHZi8AJbStsh3VkgPttH9PVhn).mio$isClient()
            && ((KillEffectsModule)NativeBridge.module(KillEffectsModule.class)).isToggled()
            && (Boolean)((KillEffectsModule)NativeBridge.module(KillEffectsModule.class))
               .m$$K1UNYZIjwC0mtV5M2Ld8m36ibQM70OsVs5uQMvDQ6eBG4xWnTfL6yIz8dcQ4SufkJE8KvGTiyw0eVZ9ez0IxxJQ0B7o1dBFMl
               .getValue()) {
            Color var1 = (Color)((KillEffectsModule)NativeBridge.module(KillEffectsModule.class))
               .m$$QBUegwADIlyb0WG8ZiTqCL3ttvd3PNOb7p6Px21teNbR3TElrtkmyoxeEuPuKPkRfUNzVwrw02d0O3AweHLdeYqKs5gpw43qS
               .getValue();
            var0.set(0, var1.getRed() / 255.0F);
            var0.set(1, var1.getGreen() / 255.0F);
            var0.set(
               ((-1548338788 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-1548338788 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                  ^ protectionSeed >>> 8,
               var1.getBlue() / 255.0F
            );
         }
      }
   }
}
