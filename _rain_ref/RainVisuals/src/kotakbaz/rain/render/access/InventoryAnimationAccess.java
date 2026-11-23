package kotakbaz.rain.render.access;

import net.minecraft.client.gui.DrawContext;

public interface InventoryAnimationAccess {
    public float rain$getInventoryAnimationProgress();

    public void rain$popInventoryAnimation(DrawContext var1);

    public boolean rain$pushInventoryAnimation(DrawContext var1);
}
