package kotakbaz.rain.mixin;

import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GuiRenderState.class)
public interface GuiRenderStateAccessor {
    public @Accessor("currentLayerBounds") void rain$setLastElementBounds(ScreenRect screenrect);
}
