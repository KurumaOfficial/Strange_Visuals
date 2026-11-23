package kotakbaz.rain.mixin;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LayerRenderState.class)
public interface ItemRenderStateLayerAccessor {
    public @Accessor("renderLayer") RenderLayer rain$getRenderLayer();

    public @Accessor("transform") Transformation rain$getTransform();
}
