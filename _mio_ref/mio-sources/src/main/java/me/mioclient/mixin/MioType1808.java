package me.mioclient.mixin;

import me.mioclient.ChamsModule;
import me.mioclient.GlintModule;
import me.mioclient.MioType0910;
import me.mioclient.MioType1757;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(RenderLayer.class)
public class MioType1808 {
   private static GlintModule m$$7QRAdb47KutyfYlwib8ovnLi8rJFjMAcWe1EoLFtzOuzXn1uRukBE99uT1sckInJejbCNK9NgsEMhtHONQcW1Dx9pIjWfCcNe;
   private static ChamsModule m$$pf4p4z9GqkcKUUHB2BIC14SzwTg1BCc0D9MBcTwN6chOQ1ulW8IOdd7FLysAt7BHiJlfKgazkKAiYWckkGKRqLp89L15ARafF;
   @Shadow
   @Final
   public RenderSetup renderSetup;
   private static int protectionSeed;

   @ModifyArg(
      method = "draw(Lnet/minecraft/client/render/BuiltBuffer;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gl/DynamicUniforms;write(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      ),
      index = 1
   )
   private Vector4fc m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Vector4fc var1) {
      Vector4f var2 = (Vector4f)var1;
      if (MioType1757.isGlint(this.renderSetup.pipeline) && ((GlintModule)NativeBridge.module(GlintModule.class)).isToggled()) {
         var2.mul(
            ((GlintModule)NativeBridge.module(GlintModule.class))
               .m$$VKAqKlqf7YOGKfHCceqjvJSX47Yq7U4uJmoFchIE9J2nptqOZlhCPELlRdKsOcXYsbrx89tRHa6CXcPoP1jntHxSbyoNXhfGv(
                  (33069 ^ protectionSeed >>> 16 & 65535) << 16 | 26825 - (protectionSeed & 65535) & 65535
               )
         );
      }

      if (MioType1757.isGlint(this.renderSetup.pipeline)
         && ChamsModule.m$$zUfZ4x6wnrFXvvtR0m2e6ltPyuW4q6zjCxakIZutVjJIyeDxXNWOGkH8ayPgFRxJxxRGgB7FBfmNpXtblSRPgQLWNLppQLb1I) {
         var2.set(
            ((ChamsModule)NativeBridge.module(ChamsModule.class))
               .m$$svhUZdoRkVXfKn18q54KwPQgHOCuW2kR0UdvIh9ugJ6SNC3SNqQy78qCiXnb6nnQQtsOrc6Yu2o6PP0Bet3kVlwPmPWNriI2K(
                  ((int)(62021L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -2355L) & 65535
               ),
            1.0F
         );
      }

      if (MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[(
               (1261529687 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (1261529687 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
            )
            ^ protectionSeed >>> 16]
         != (((int)(43479L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 60313L) & 65535)) {
         var2.mul(
            1.0F,
            1.0F,
            1.0F,
            MathHelper.clamp(
               MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[(
                           (int)(104047L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535
                        )
                        << 16
                     | (int)(104044L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535]
                  / 255.0F,
               0.0F,
               1.0F
            )
         );
      }

      return var2;
   }
}
