package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.XrayModule;
import me.mioclient.portable.NativeBridge;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/DefaultFluidRenderer", remap = false)
public class MioType1935 {
   private static XrayModule m$$GDcO6uGRCZlSlEUSlx0AeTHC3ojfaPTclqxeZcF4SG04ch9iJwG0f1xXdGrtnjlhq9DK8JarLfhRdzgubXN5pcQNztsdQmdFR;
   @Unique
   private BlockPos m$$doXopVWq0ozBGKWOuRGIHAyZ25YyhHSoAgG2MVpzgvt7z9thZrLdfEykH6wR3Ry89AZwDGKtQ1pAi5teVBTBsH8fgnAIjuihG;
   @Unique
   private BlockState m$$ggVFhDNWlipuzq8ieKdNPUUMrAmBXWzICJ7xpdHhaddthNSrnDhJHiZ9rToyb05hQrgtYMZN10guCF4kwwQyEoCni0KNHfknH;
   private static int protectionSeed;

   @ModifyArg(method = "updateQuad", at = @At(value = "INVOKE", target = "Lnet/caffeinemc/mods/sodium/api/util/ColorARGB;toABGR(I)I"), index = 0)
   public int m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      int var1, @Local(argsOnly = true) LevelSlice var2, @Local(argsOnly = true) BlockPos var3
   ) {
      this.m$$doXopVWq0ozBGKWOuRGIHAyZ25YyhHSoAgG2MVpzgvt7z9thZrLdfEykH6wR3Ry89AZwDGKtQ1pAi5teVBTBsH8fgnAIjuihG = var3;
      this.m$$ggVFhDNWlipuzq8ieKdNPUUMrAmBXWzICJ7xpdHhaddthNSrnDhJHiZ9rToyb05hQrgtYMZN10guCF4kwwQyEoCni0KNHfknH = var2.getBlockState(
         this.m$$doXopVWq0ozBGKWOuRGIHAyZ25YyhHSoAgG2MVpzgvt7z9thZrLdfEykH6wR3Ry89AZwDGKtQ1pAi5teVBTBsH8fgnAIjuihG
      );
      if (((XrayModule)NativeBridge.module(XrayModule.class)).isToggled()
         && !((XrayModule)NativeBridge.module(XrayModule.class))
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               this.m$$doXopVWq0ozBGKWOuRGIHAyZ25YyhHSoAgG2MVpzgvt7z9thZrLdfEykH6wR3Ry89AZwDGKtQ1pAi5teVBTBsH8fgnAIjuihG,
               this.m$$ggVFhDNWlipuzq8ieKdNPUUMrAmBXWzICJ7xpdHhaddthNSrnDhJHiZ9rToyb05hQrgtYMZN10guCF4kwwQyEoCni0KNHfknH.getBlock(),
               ((int)(17263L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(88574L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            )
         && !((XrayModule)NativeBridge.module(XrayModule.class))
            .m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr(
               97676549 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )) {
         int var4 = Math.round(
            255.0F
               * (
                  ((Integer)((XrayModule)NativeBridge.module(XrayModule.class))
                           .m$$zZBt1mbhP3u0d7K0WaA9a6iZWUha8KWvR7DbL9q2oMuruJ0M2vBklYPSHOB9mmx0L5ceeoUXcXViaqtJ3nP19KCdkUaOEqdUR
                           .getValue())
                        .intValue()
                     / 100.0F
               )
         );
         return ColorHelper.withAlpha(var4, var1);
      } else {
         return var1;
      }
   }
}
