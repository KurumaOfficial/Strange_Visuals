package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.AmbienceModule;
import me.mioclient.MioContract1416;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.biome.Biome.Precipitation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WeatherRendering.class)
public class MioType1821 implements MioContract1416 {
   private static AmbienceModule m$$eu7i0W7UXBcxv4XgQdZT78t5npKMpiSeLwtQz2km1uo1vZG8PidZlRXPHGMBRDgrjg15SgyEx2YyITVCBlE3IXJLAJ7Y6Bvc0;
   private static int protectionSeed;

   @ModifyExpressionValue(method = "renderPieces(Lnet/minecraft/client/render/VertexConsumer;Ljava/util/List;Lnet/minecraft/util/math/Vec3d;FIF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/ColorHelper;getWhite(F)I"))
   private int m$$KyzlN4CZOYsM8qnlhDBE89RhcONlil21tRDbLiaeeKvXWpbogVqPRUwgYCK3Ece6JRwcA6blaUZeLMTFkIy0kga1p0J0WmQj6(int var1) {
      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && (Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN
            .getValue()) {
         float var2 = ((Integer)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
                  .m$$xJTB9CqbhcH34Q0CSciKxcXbJCrp8l2wPkqCMrCsHIAjkA1V2dTPhsI20sVzQYpe63FUzCFZM4du0XJMzmJtqc7TC1F4ZKg2D
                  .getValue())
               .intValue()
            / 100.0F;
         int var3 = (int)(ColorHelper.getAlpha(var1) * var2) & (-621132330 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1);
         return var3 << (-621132495 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1)
            | var1
               & (
                  (170 ^ protectionSeed & 0xFF) << 24
                     | (126 ^ protectionSeed >>> 8 & 0xFF) << 16
                     | (117 ^ protectionSeed >>> 16 & 0xFF) << 8
                     | 168 ^ protectionSeed >>> 24 & 0xFF
               );
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(
      method = "getPrecipitationAt(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/biome/Biome$Precipitation;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/biome/Biome;getPrecipitation(Lnet/minecraft/util/math/BlockPos;I)Lnet/minecraft/world/biome/Biome$Precipitation;"
      )
   )
   private Precipitation m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Precipitation var1) {
      Precipitation var2 = ((AmbienceModule.MioEnum0583)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5
            .getValue())
         .m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe();
      return ((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
            && ((java.lang.Boolean)(((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN
               .getValue()))
            && var2 != null
         ? var2
         : var1;
   }

   @ModifyExpressionValue(
      method = "buildPrecipitationPieces(Lnet/minecraft/world/World;IFLnet/minecraft/util/math/Vec3d;Lnet/minecraft/client/render/state/WeatherRenderState;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getTopY(Lnet/minecraft/world/Heightmap$Type;II)I")
   )
   private int m$$J92UHu15sei0hny7gWXJsH8lCKgAjWW0o74E73LRkAoS5ibvtEBg89RfuaLZ2l0Y4PUrfsxIj9legA8UzKPI0Qjemd92MxqxP(int var1) {
      return ((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
            && ((java.lang.Boolean)(((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN
               .getValue()))
            && ((java.lang.Boolean)(((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$M1IA21P0HoZiYp47ZdYBJQCYLD7hgG8xEPn2m4tYGHwiwJUKTNBDYnhUdMftREQ6XecmJ7I6sSxFTUXo8LZWbxv5rt5LFr6rx
               .getValue()))
            && ((AmbienceModule.MioEnum0583)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
                  .m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5
                  .getValue())
               .m$$gg5wJHczbg8dargScLX5qnMC9pRcElvrNRJVWcCMfu7VXMpB2zJZh41XDivtmOpSLkTIGaUamc6mWQg3wSeqAdcLSNqacBdBC()
         ? 1526351145 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
         : var1;
   }
}
