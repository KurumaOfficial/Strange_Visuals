package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.api.client.ArmorTint;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.HitColorRenderState;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

/** Applies HitColor and Armor Color to the base textures of the worn humanoid armor layers. */
@Mixin(EquipmentLayerRenderer.class)
abstract class EquipmentLayerRendererMixin {

    @ModifyArg(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
        slice = @Slice(
            from = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"),
            to = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorEntityGlint()Lnet/minecraft/client/renderer/rendertype/RenderType;")),
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"),
        index = 6, allow = 1)
    private int kuruma$tintArmor(int argb, @Local(argsOnly = true) LayerType layer, @Local(argsOnly = true) Object renderState,
                                 @Local(argsOnly = true) ItemStack piece) {
        int tinted = HitColorRenderState.tintArmor(layer, renderState, argb);
        if (layer == LayerType.HUMANOID || layer == LayerType.HUMANOID_LEGGINGS) {
            ArmorTint armor = RuntimeBridge.override(OverrideSlots.ARMOR_TINT);
            if (armor != null && renderState instanceof HumanoidRenderState humanoid && !humanoid.isInvisible
                && !humanoid.isInvisibleToPlayer) {
                return armor.tint(humanoid, piece, tinted);
            }
        }
        return tinted;
    }
}
