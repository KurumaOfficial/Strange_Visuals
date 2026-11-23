package kotakbaz.rain.mixin;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.fog.FogRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
    public @Accessor("guiRenderer") GuiRenderer rain$getGuiRenderer();

    public @Accessor("fogRenderer") FogRenderer rain$getFogRenderer();

    public @Accessor("guiState") GuiRenderState rain$getGuiState();
}
