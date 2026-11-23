package kotakbaz.rain.mixin;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EntityRenderState.class)
public interface EntityRenderStateAccessor {
    public @Accessor("displayName") Text rain$getDisplayName();

    public @Accessor("nameLabelPos") Vec3d rain$getNameLabelPos();

    public @Accessor("sneaking") boolean rain$isSneaking();
}
