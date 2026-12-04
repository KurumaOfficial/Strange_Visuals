package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.api.client.ArmorTint;
import dev.kuruma.api.client.HurtOverlay;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.HitColorRenderState;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

/**
 * Applies HitColor and Armor Color to the base textures of the worn humanoid armor layers, and lets the seventh style's hurt
 * flash cover the armor (ADR-0454): vanilla draws armor through a pipeline that has no overlay and passes none, so while an
 * entity flashes the layers are drawn with the entity's own overlay through the equivalent entity pipeline that has one.
 * An entity that is not flashing keeps vanilla's render types untouched.
 */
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

    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType kuruma$flashingLayer(Identifier texture, Operation<RenderType> original,
                                            @Local(argsOnly = true) Object renderState) {
        return kuruma$flashOverlay(renderState) == OverlayTexture.NO_OVERLAY
            ? original.call(texture) : RenderTypes.entityCutoutNoCull(texture);
    }

    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet(Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType kuruma$flashingTrim(boolean decal, Operation<RenderType> original,
                                           @Local(argsOnly = true) Object renderState) {
        if (kuruma$flashOverlay(renderState) == OverlayTexture.NO_OVERLAY) {
            return original.call(decal);
        }
        return decal ? RenderTypes.entityCutoutNoCullZOffset(Sheets.ARMOR_TRIMS_SHEET)
            : RenderTypes.entityCutoutNoCull(Sheets.ARMOR_TRIMS_SHEET);
    }

    /** The body layers' overlay: the entity's, while it flashes. */
    @ModifyArg(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
        slice = @Slice(
            from = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"),
            to = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorEntityGlint()Lnet/minecraft/client/renderer/rendertype/RenderType;")),
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"),
        index = 5, allow = 1)
    private int kuruma$flashingLayerOverlay(int overlay, @Local(argsOnly = true) Object renderState) {
        int flash = kuruma$flashOverlay(renderState);
        return flash == OverlayTexture.NO_OVERLAY ? overlay : flash;
    }

    /** The trim's overlay, after the glint, which stays as vanilla draws it. */
    @ModifyArg(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
        slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet(Z)Lnet/minecraft/client/renderer/rendertype/RenderType;")),
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"),
        index = 5, allow = 1)
    private int kuruma$flashingTrimOverlay(int overlay, @Local(argsOnly = true) Object renderState) {
        int flash = kuruma$flashOverlay(renderState);
        return flash == OverlayTexture.NO_OVERLAY ? overlay : flash;
    }

    @Unique
    private static int kuruma$flashOverlay(Object renderState) {
        HurtOverlay hurt = RuntimeBridge.override(OverrideSlots.HURT_OVERLAY);
        return hurt == null ? OverlayTexture.NO_OVERLAY : HitColorRenderState.armorOverlay(hurt, renderState);
    }
}
