package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import kotakbaz.rain.module.modules.render.HitColorModule;
import kotakbaz.rain.render.access.EquipmentOverlayAccess;
import kotakbaz.rain.render.state.ArmorOverlayState;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.util.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EquipmentRenderer.class)
public class MixinEquipmentRendererHitColor implements EquipmentOverlayAccess {
    @Unique private int rain$overlayCoords = OverlayTexture.DEFAULT_UV;

    public void rain$setOverlayCoords(int i) {
        this.rain$overlayCoords = i;
    }

    @WrapOperation(
            method =
                    "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/RenderLayers;armorCutoutNoCull(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;"))
    private RenderLayer rain$replaceArmorLayer(
            Identifier identifier, Operation<RenderLayer> operation) {
        return this.rain$shouldColorArmor()
                ? RenderLayers.entityCutoutNoCull(identifier)
                : (RenderLayer) operation.call(new Object[] {identifier});
    }

    @ModifyArg(
            method =
                    "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/command/RenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"),
            index = 5)
    private int rain$replaceArmorOverlay(int i) {
        return this.rain$resolveOverlay(i);
    }

    @Unique
    private boolean rain$shouldColorArmor() {
        return HitColorModule.INSTANCE.isEnabled() && HitColorModule.INSTANCE.shouldColorArmor();
    }

    @WrapOperation(
            method =
                    "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/TexturedRenderLayers;getArmorTrims(Z)Lnet/minecraft/client/render/RenderLayer;"))
    private RenderLayer rain$replaceTrimLayer(boolean flag, Operation<RenderLayer> operation) {
        if (!this.rain$shouldColorArmor()) {
            return (RenderLayer) operation.call(new Object[] {flag});
        } else {
            return flag
                    ? RenderLayers.entityCutoutNoCullZOffset(
                            TexturedRenderLayers.ARMOR_TRIMS_ATLAS_TEXTURE)
                    : RenderLayers.entityCutoutNoCull(
                            TexturedRenderLayers.ARMOR_TRIMS_ATLAS_TEXTURE);
        }
    }

    @Unique
    private int rain$resolveOverlay(int i) {
        return this.rain$shouldColorArmor() ? ArmorOverlayState.resolveArmorOverlay(i) : i;
    }
}
