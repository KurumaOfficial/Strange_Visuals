package kotakbaz.rain.mixin;

import kotakbaz.rain.render.access.EquipmentOverlayAccess;

import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ArmorFeatureRenderer.class)
public abstract class MixinArmorFeatureRendererHitColor implements EquipmentOverlayAccess {
    @Final @Shadow private EquipmentRenderer equipmentRenderer;

    public void rain$setOverlayCoords(int i) {
        if (this.equipmentRenderer instanceof EquipmentOverlayAccess equipmentOverlayAccess) {
            equipmentOverlayAccess.rain$setOverlayCoords(i);
        }
    }
}
