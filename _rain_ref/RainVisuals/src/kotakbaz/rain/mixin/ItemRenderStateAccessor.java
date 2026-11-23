package kotakbaz.rain.mixin;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ItemRenderState.class)
public interface ItemRenderStateAccessor {
    public @Invoker("getFirstLayer") LayerRenderState rain$callGetFirstLayer();
}
