package me.mioclient.mixin;

import me.mioclient.MioType0910;
import me.mioclient.NoRenderModule;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockRenderLayers.class)
public class MioType1870 {
   private static NoRenderModule m$$bLv25ROy8cIZCb4yLP3P2lEx45vZOXX5NTFCxasTKtdTUiebJDAC501OcWD3tFBkEZN12sCxnSexzg1TsNGOqePJMCn4NJrV0;
   private static XrayModule m$$LykGyot0PF8VWIuUnRX7BPz4q3w7SgzFUecMc7NYCMFb6HItdVqxt835ndei7RqxYR04SdjstFzVE5obvC57eaFPqkEBJg7XN;
   private static int protectionSeed;

   @Inject(method = "getEntityBlockLayer(Lnet/minecraft/block/BlockState;)Lnet/minecraft/client/render/RenderLayer;", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockState var0, CallbackInfoReturnable var1
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$jLAbJHbUsJJWUCngEiEn1N1teuhzkall4lnmN8xaylWFQlHSrP4tKQzA58KXzy9vReiaBDeO1elz8DsVafsQhPzrE1aH13RdB(
                  (-837159770 ^ protectionSeed) >>> (protectionSeed & 31) | (-837159770 ^ protectionSeed) << 32 - (protectionSeed & 31)
               )
            != 1.0F
         && MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[(
                  (-1038980610 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1038980610 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
               )
               ^ protectionSeed >>> 16]
            != (
               ((1955938821 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1955938821 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )) {
         var1.setReturnValue(TexturedRenderLayers.getItemTranslucentCull());
      }
   }

   @Inject(method = "getBlockLayer(Lnet/minecraft/block/BlockState;)Lnet/minecraft/client/render/BlockRenderLayer;", at = @At("HEAD"), cancellable = true)
   private static void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      BlockState var0, CallbackInfoReturnable var1
   ) {
      if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()) {
         int var10001 = (-1795140519 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11;
         if (!((XrayModule)NativeBridge.module(XrayModule.class))
            .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
            .m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(
               (var10001 | (-1795140519 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21) ^ protectionSeed >>> 16
            )) {
            var10001 = (-946890630 ^ protectionSeed) >>> (protectionSeed & 31);
            int var10002 = -946890630 ^ protectionSeed;
            if (!((XrayModule)NativeBridge.module(XrayModule.class))
                  .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
                  .m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(
                     var10001 | var10002 << 32 - (protectionSeed & 31)
                  )
               && !((XrayModule)NativeBridge.module(XrayModule.class))
                  .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     BlockPos.ORIGIN, var0.getBlock(), (64644 ^ protectionSeed >>> 16 & 65535) << 16 | 33017 - (protectionSeed & 65535) & 65535
                  )) {
               var1.setReturnValue(BlockRenderLayer.TRANSLUCENT);
            }
         }
      }
   }
}
