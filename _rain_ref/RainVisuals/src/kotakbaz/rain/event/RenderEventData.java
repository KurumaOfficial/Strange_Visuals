package kotakbaz.rain.event;

import net.minecraft.client.util.math.MatrixStack;

import org.jetbrains.annotations.NotNull;

public interface RenderEventData {
    public float getPartialTicks();

    public @NotNull MatrixStack getMatrices();
}
