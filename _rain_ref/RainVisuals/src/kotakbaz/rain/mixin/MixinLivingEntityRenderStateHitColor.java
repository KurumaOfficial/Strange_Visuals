package kotakbaz.rain.mixin;

import kotakbaz.rain.render.access.EntityIdRenderStateAccess;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
public class MixinLivingEntityRenderStateHitColor implements EntityIdRenderStateAccess {
    @Unique private int rain$entityId = Integer.MIN_VALUE;

    public int rain$getEntityId() {
        return this.rain$entityId;
    }

    public void rain$setEntityId(int i) {
        this.rain$entityId = i;
    }
}
