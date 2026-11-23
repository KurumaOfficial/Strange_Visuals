package kotakbaz.rain.ui.inventory;

import kotakbaz.rain.client.RainClient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

public final class InventoryManagerButton extends ClickableWidget {
    private static final ItemStack CHEST_ICON;
    private static final int HEIGHT = 18;
    private static final int EDGE_HIGHLIGHT_COLOR = -1;
    private static final float ITEM_SCALE = 0.875F;
    private static final int INVENTORY_GAP = 2;
    private static final int EDGE_SHADOW_COLOR = -7631989;
    private static final int BORDER_COLOR = -13158601;
    private static final int ITEM_SIZE = 14;
    private static final int WIDTH = 24;
    private static final int HOVERED_BACKGROUND_COLOR = -2697514;
    private static final int BACKGROUND_COLOR = -3750202;

    public InventoryManagerButton() {
        super(0, 0, 24, 18, Text.literal("Менеджер инвентарей "));
    }

    public void attachToInventory(int var1, int var2, int var3) {
        this.setX(var1 + var3 - 24);
        this.setY(var2 - 18 - 2);
    }

    protected void appendClickableNarrations(NarrationMessageBuilder var1) {
        this.appendDefaultNarrations(var1);
    }

    private void renderChestIcon(DrawContext var1, int var2, int var3) {
        int var4 = var2 + 5;
        int var5 = var3 + 2;
        var1.getMatrices().pushMatrix();
        var1.getMatrices().translate(var4, var5);
        var1.getMatrices().scale(0.875F, 0.875F);
        var1.drawItem(CHEST_ICON, 0, 0);
        var1.getMatrices().popMatrix();
    }

    protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
        int var5 = this.getX();
        int var6 = this.getY();
        int var7 = this.getRight();
        int var8 = this.getBottom();
        int var9 = this.isSelected() ? -2697514 : -3750202;
        var1.fill(var5, var6, var7, var8, -13158601);
        var1.fill(var5 + 1, var6 + 1, var7 - 1, var8 - 1, var9);
        var1.fill(var5 + 1, var6 + 1, var7 - 1, var6 + 2, -1);
        var1.fill(var5 + 1, var6 + 1, var5 + 2, var8 - 1, -1);
        var1.fill(var7 - 2, var6 + 2, var7 - 1, var8 - 1, -7631989);
        var1.fill(var5 + 2, var8 - 2, var7 - 1, var8 - 1, -7631989);
        this.renderChestIcon(var1, var5, var6);
        if (this.isHovered()) {
            var1.drawTooltip(this.getMessage(), var2, var3);
        }
    }

    public void onClick(Click var1, boolean var2) {
        if (MinecraftClient.getInstance().currentScreen instanceof HandledScreen var3) {
            var3.endTouchDrag();
        }

        RainClient.INSTANCE.setCustomScreen(InventoryManagerScreen.INSTANCE);
    }

    static {
        CHEST_ICON = Items.CHEST.getDefaultStack();
    }
}
