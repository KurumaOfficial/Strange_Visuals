package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BipedEntityRenderer.class)
public class MioType1928 {
   private static NoRenderModule m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv;

   @ModifyReturnValue(method = "getEquippedStack(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)Lnet/minecraft/item/ItemStack;", at = @At("RETURN"))
   private static ItemStack m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(ItemStack var0) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$mv6ECnGZBmegyJYV1HIzfiF60eSO0xQji0wFcDEMuTYsNfhw8ULMsaWEW08NZbmxPJmfrtG1jdaLC1kackb8yVoxe08VAF2b3
               .getValue()))
            && var0.isOf(Items.ELYTRA)
         ? ItemStack.EMPTY
         : var0;
   }
}
