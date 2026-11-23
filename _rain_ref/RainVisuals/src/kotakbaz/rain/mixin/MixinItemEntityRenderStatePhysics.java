package kotakbaz.rain.mixin;

import kotakbaz.rain.render.access.ViewModelTransformAccess;

import net.minecraft.client.render.entity.state.ItemEntityRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemEntityRenderState.class)
public class MixinItemEntityRenderStatePhysics implements ViewModelTransformAccess {
    @Unique private boolean rain$isBlock;
    @Unique private float rain$xRot;
    @Unique private boolean rain$additionalOffset;
    @Unique private float rain$yRot;

    public float rain$getYRot() {
        return this.rain$yRot;
    }

    public boolean rain$hasAdditionalOffset() {
        return this.rain$additionalOffset;
    }

    public void rain$setBlock(boolean flag) {
        this.rain$isBlock = flag;
    }

    public void rain$setAdditionalOffset(boolean flag) {
        this.rain$additionalOffset = flag;
    }

    public void rain$setXRot(float f) {
        this.rain$xRot = f;
    }

    public void rain$setYRot(float f) {
        this.rain$yRot = f;
    }

    public boolean rain$isBlock() {
        return this.rain$isBlock;
    }

    public float rain$getXRot() {
        return this.rain$xRot;
    }
}
