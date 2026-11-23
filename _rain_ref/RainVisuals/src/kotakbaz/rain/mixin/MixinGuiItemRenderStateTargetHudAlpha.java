package kotakbaz.rain.mixin;

import kotakbaz.rain.render.access.TargetHudAlphaAccess;

import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemGuiElementRenderState.class)
public class MixinGuiItemRenderStateTargetHudAlpha implements TargetHudAlphaAccess {
    @Unique private float rain$targetHudAlpha = 1.0F;

    public void rain$setTargetHudAlpha(float f) {
        this.rain$targetHudAlpha = f;
    }

    public float rain$getTargetHudAlpha() {
        return this.rain$targetHudAlpha;
    }
}
