package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.entity.feature.CapeFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CapeFeatureRenderer.class)
public class MioType1990 {
   private static NoRenderModule m$$oV0vk2SNYWSabpDrsUc5vqby2jdNMmtBL6ZF4aVaQWo4UE4IHj8lW9B50bKjgE9QVmlAfWADvSoQ4yiU4Jc31zucAAzeN85Ov;
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/PlayerEntityRenderState;FF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/entity/feature/CapeFeatureRenderer;hasCustomModelForLayer(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;)Z",
         ordinal = 1
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(boolean var1) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$Js5GQAqJX1nlSSyq80LEGiASCOzsHi03Va1RuwOAEhmSaR50Ni0CniYWFYsHZFw1aVRZS06GEu6Tzy0K2ec6oZjYDUxcWu63a(
                  (332816462 ^ protectionSeed) >>> (protectionSeed & 31) | (332816462 ^ protectionSeed) << 32 - (protectionSeed & 31)
               )
            == 0.0F
         ? false
         : var1;
   }
}
