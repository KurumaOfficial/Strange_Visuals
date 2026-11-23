package kotakbaz.rain.ui.tooltip;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

import java.util.List;

public final class ContainerTooltipComponent implements TooltipComponent {
    private static final int COLUMNS = 9;
    private static final int ROWS = 3;
    private static final int WIDTH = 162;
    private static final int HEIGHT = 54;
    private static final int SLOT_SIZE = 18;
    private final List<ItemStack> items;
    private static final Identifier SLOT_SPRITE;

    public int getHeight(TextRenderer var1) {
        return 54;
    }

    public int getWidth(TextRenderer var1) {
        return 162;
    }

    public ContainerTooltipComponent(ContainerTooltipData var1) {
        this.items = var1.items();
    }

    public void drawItems(
            TextRenderer var1, int var2, int var3, int var4, int var5, DrawContext var6) {
        int var7 = var2 + Math.max(0, (var4 - 162) / 2);

        for (int var8 = 0; var8 < 27; var8++) {
            int var9 = var7 + var8 % 9 * 18;
            int var10 = var3 + var8 / 9 * 18;
            var6.drawGuiTexture(RenderPipelines.GUI_TEXTURED, SLOT_SPRITE, var9, var10, 18, 18);
            if (var8 < this.items.size()) {
                ItemStack var11 = (ItemStack) this.items.get(var8);
                if (!var11.isEmpty()) {
                    var6.drawItem(var11, var9 + 1, var10 + 1);
                    var6.drawStackOverlay(var1, var11, var9 + 1, var10 + 1);
                }
            }
        }
    }

    static {
        SLOT_SPRITE = Identifier.ofVanilla("container/slot");
    }
}
