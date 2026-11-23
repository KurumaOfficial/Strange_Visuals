package kotakbaz.rain.mixin;

import kotakbaz.rain.render.state.AlphaOverride;

import net.minecraft.client.render.command.BatchingRenderCommandQueue;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BatchingRenderCommandQueue.class)
public class MixinSubmitNodeCollectionSoulAlpha {
    @ModifyVariable(method = "submitModel", at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private int rain$applySoulModelAlpha(int i) {
        return AlphaOverride.applyAlpha(i);
    }

    @ModifyVariable(method = "submitModelPart", at = @At("HEAD"), argsOnly = true, ordinal = 2)
    private int rain$applySoulModelPartAlpha(int i) {
        return AlphaOverride.applyAlpha(i);
    }
}
