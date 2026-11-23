package kotakbaz.rain.mixin;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntityRenderState.class)
public interface LivingEntityRenderStateAccessor {
    public @Accessor("bodyYaw") void rain$setBodyYaw(float f);

    public @Accessor("bodyYaw") float rain$getBodyYaw();
}
