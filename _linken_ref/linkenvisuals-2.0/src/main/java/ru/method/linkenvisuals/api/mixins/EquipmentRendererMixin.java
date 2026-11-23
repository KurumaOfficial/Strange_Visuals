package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import ru.method.linkenvisuals.utils.render.ArmorRenderStateHolder;
import ru.method.linkenvisuals.utils.render.HitColorRenderHelper;

@Mixin(net.minecraft.client.render.entity.equipment.EquipmentRenderer.class)
public abstract class EquipmentRendererMixin {

    @ModifyArg(
            method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/util/Identifier;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/model/Model;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"
            ),
            index = 4
    )
    private int linkenvisuals$tintArmorHitColor(int originalColor) {
        LivingEntityRenderState state = ArmorRenderStateHolder.get();
        return HitColorRenderHelper.tint(state, originalColor, true);
    }
}
