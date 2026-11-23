package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.NoRenderModule;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.DefaultTerrainRenderPasses;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.TerrainRenderPass;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.Material;
import net.caffeinemc.mods.sodium.client.render.model.MutableQuadViewImpl;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer", remap = false)
public abstract class MioType1866 {
   private static XrayModule m$$Z65JXdO5e5rBrqS58NFux79ycpGc6QyYrZPdzhnnIUVtgXuA0YDvih2jkr7VBLc0NTa9KLBszn0K6ZsrHvVODcbCmhD2dsFfm;
   private static NoRenderModule m$$YhtCBstjM3CluqbfLuYZHn0Mbov8p3W6WE3YBIhm8xaV4DRWIZRXa1esFfSnzsD2hpNRj0paULtBAsnOwNI3N9jVKxigQyUK3;
   @Unique
   private static boolean m$$cqASkRh8wtdKlWOKimNkcfRXaGpVvzLLAx2Q6hrC0f6AcRkWiYYfYvxoNHaAh58BX4KW0CnWjUvZhayhqiiJwqg3J8nTCEvBw;
   @Unique
   private BlockPos m$$xqheqD2urpdLjhYo2ZpskgE5ZoXrX2rFrkDQGEC7DaCRnkcVHxuab0auSNSUNWRRYabcoyb2y8TM3PWo3FoQyQ3CLQ2Ptd9Dx;
   @Unique
   private BlockState m$$jpdEeYvuJhAmyUFbTxrGfVtuWEhjSC0V8LM3t7eznXNMjDEVJCmfk5UBmtZC3La2Sr6x8qAUqH8PNjtGQc0eX812xyenxbqCa;
   private static int protectionSeed;

   @Shadow
   protected abstract void bufferQuad(MutableQuadViewImpl var1, float[] var2, Material var3);

   @Inject(method = "renderModel", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockStateModel var1, BlockState var2, BlockPos var3, BlockPos var4, CallbackInfo var5
   ) {
      if (MinecraftClient.getInstance().player != null) {
         if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(
               var2, 2067689526 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
            )) {
            var5.cancel();
         }

         this.m$$xqheqD2urpdLjhYo2ZpskgE5ZoXrX2rFrkDQGEC7DaCRnkcVHxuab0auSNSUNWRRYabcoyb2y8TM3PWo3FoQyQ3CLQ2Ptd9Dx = var3;
         this.m$$jpdEeYvuJhAmyUFbTxrGfVtuWEhjSC0V8LM3t7eznXNMjDEVJCmfk5UBmtZC3La2Sr6x8qAUqH8PNjtGQc0eX812xyenxbqCa = var2;
         if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()
            && !((XrayModule)NativeBridge.module(XrayModule.class))
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  var3,
                  var2.getBlock(),
                  ((-900127285 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-900127285 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )
            && ((XrayModule)NativeBridge.module(XrayModule.class))
               .m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr(
                  (54608 ^ protectionSeed >>> 16 & 65535) << 16 | 8384 - (protectionSeed & 65535) & 65535
               )) {
            var5.cancel();
         } else {
            if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
                  var2, -2052155727 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
               )) {
               var5.cancel();
            }
         }
      }
   }

   @Inject(method = "bufferQuad", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MutableQuadViewImpl var1, float[] var2, Material var3, CallbackInfo var4
   ) {
      if (!m$$cqASkRh8wtdKlWOKimNkcfRXaGpVvzLLAx2Q6hrC0f6AcRkWiYYfYvxoNHaAh58BX4KW0CnWjUvZhayhqiiJwqg3J8nTCEvBw) {
         if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()) {
            m$$cqASkRh8wtdKlWOKimNkcfRXaGpVvzLLAx2Q6hrC0f6AcRkWiYYfYvxoNHaAh58BX4KW0CnWjUvZhayhqiiJwqg3J8nTCEvBw = true;
            this.bufferQuad(var1, var2, DefaultMaterials.TRANSLUCENT);
            m$$cqASkRh8wtdKlWOKimNkcfRXaGpVvzLLAx2Q6hrC0f6AcRkWiYYfYvxoNHaAh58BX4KW0CnWjUvZhayhqiiJwqg3J8nTCEvBw = false;
            var4.cancel();
         }
      }
   }

   @Inject(method = "attemptPassDowngrade", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Sprite var1, TerrainRenderPass var2, CallbackInfoReturnable var3
   ) {
      if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()) {
         var3.setReturnValue(DefaultTerrainRenderPasses.TRANSLUCENT);
      }
   }

   @ModifyExpressionValue(method = "bufferQuad", at = @At(value = "INVOKE", target = "Lnet/caffeinemc/mods/sodium/api/util/ColorARGB;toABGR(I)I"))
   private int m$$XYlEuGJwbFA8qMPnqlOrUb9v43LuwBYbwPuM0f0t5XVmvBMxnqzwAYiwCcE3pgVfd2B2GiHt5sUgBhZ9pa3nWx4jJA7W20NUg(int var1) {
      if (this.m$$xqheqD2urpdLjhYo2ZpskgE5ZoXrX2rFrkDQGEC7DaCRnkcVHxuab0auSNSUNWRRYabcoyb2y8TM3PWo3FoQyQ3CLQ2Ptd9Dx != null
         && this.m$$jpdEeYvuJhAmyUFbTxrGfVtuWEhjSC0V8LM3t7eznXNMjDEVJCmfk5UBmtZC3La2Sr6x8qAUqH8PNjtGQc0eX812xyenxbqCa != null) {
         if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()
            && !((XrayModule)NativeBridge.module(XrayModule.class))
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  this.m$$xqheqD2urpdLjhYo2ZpskgE5ZoXrX2rFrkDQGEC7DaCRnkcVHxuab0auSNSUNWRRYabcoyb2y8TM3PWo3FoQyQ3CLQ2Ptd9Dx,
                  this.m$$jpdEeYvuJhAmyUFbTxrGfVtuWEhjSC0V8LM3t7eznXNMjDEVJCmfk5UBmtZC3La2Sr6x8qAUqH8PNjtGQc0eX812xyenxbqCa.getBlock(),
                  (~(-1997069283 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
               )
            && !((XrayModule)NativeBridge.module(XrayModule.class))
               .m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr(
                  ((895993972 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (895993972 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                     ^ protectionSeed << 8
               )) {
            int var2 = Math.round(
               255.0F
                  * (
                     ((Integer)((XrayModule)NativeBridge.module(XrayModule.class))
                              .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
                              .getValue())
                           .intValue()
                        / 100.0F
                  )
            );
            return ColorHelper.toAbgr(ColorHelper.withAlpha(var2, ColorHelper.fromAbgr(var1)));
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }
}
