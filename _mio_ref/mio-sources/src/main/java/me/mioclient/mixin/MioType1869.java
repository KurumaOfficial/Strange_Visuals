package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import me.mioclient.NoRenderModule;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockModelRenderer.class)
public class MioType1869 {
   private static XrayModule m$$J92UHu15sei0hny7gWXJsH8lCKgAjWW0o74E73LRkAoS5ibvtEBg89RfuaLZ2l0Y4PUrfsxIj9legA8UzKPI0Qjemd92MxqxP;
   private static NoRenderModule m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz;
   private static int protectionSeed;

   @Inject(method = {"renderSmooth(Lnet/minecraft/world/BlockRenderView;Ljava/util/List;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZI)V", "renderFlat(Lnet/minecraft/world/BlockRenderView;Ljava/util/List;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZI)V"}, at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockRenderView var1, List var2, BlockState var3, BlockPos var4, MatrixStack var5, VertexConsumer var6, boolean var7, int var8, CallbackInfo var9
   ) {
      if (XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               (~(193104481 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
            .isToggled()
         && !XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(1011076476 ^ protectionSeed)
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               var4, var3.getBlock(), (48951 ^ protectionSeed >>> 16 & 65535) << 16 | 23769 - (protectionSeed & 65535) & 65535
            )
         && XrayModule.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG(
               (~(193104481 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
            .m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr(
               ((int)(91040L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 3643L) & 65535
            )) {
         var9.cancel();
      } else {
         if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
               var3, (~(1204041466 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )) {
            var9.cancel();
         }
      }
   }

   @ModifyArg(
      method = "renderQuad(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/util/math/MatrixStack$Entry;Lnet/minecraft/client/render/model/BakedQuad;Lnet/minecraft/client/render/block/BlockModelRenderer$LightmapCache;I)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/VertexConsumer;quad(Lnet/minecraft/client/util/math/MatrixStack$Entry;Lnet/minecraft/client/render/model/BakedQuad;[FFFFF[II)V"
      ),
      index = 6
   )
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, @Local(argsOnly = true) BlockPos var2, @Local(argsOnly = true) BlockState var3
   ) {
      if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()) {
         int var10001 = ((int)(48691L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16;
         int var10002 = (int)(90306L - (protectionSeed >>> 16 & 65535));
         int var10003 = protectionSeed & 65535;
         if (!((XrayModule)NativeBridge.module(XrayModule.class))
            .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
            .m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var10001 | var10002 ^ var10003 & 65535)) {
            var10001 = -130870418 - (protectionSeed & 65535);
            if (!((XrayModule)NativeBridge.module(XrayModule.class))
                  .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
                  .m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(
                     var10001 + (protectionSeed >>> 16 & 65535) ^ protectionSeed
                  )
               && !((XrayModule)NativeBridge.module(XrayModule.class))
                  .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     var2, var3.getBlock(), -1086894652 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
                  )) {
               return ((Integer)((XrayModule)NativeBridge.module(XrayModule.class))
                        .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
                        .getValue())
                     .intValue()
                  / 100.0F;
            }
         }
      }

      return var1;
   }
}
