package kotakbaz.rain.ui.inventory;

import kotakbaz.rain.inventory.InventorySorter;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.text.Text;

public final class InventorySortButton extends ClickableWidget {
    private static final ItemStack HOPPER_ICON;
    private static final int CONTAINER_GAP = 2;
    private static final int BACKGROUND_COLOR = -3750202;
    private static final int SORTING_EDGE_HIGHLIGHT_COLOR = -11566;
    private static final int SORTING_BACKGROUND_COLOR = -2647141;
    private float sortingProgress;
    private static final int SORTING_EDGE_SHADOW_COLOR = -5738641;
    private static final float ITEM_SCALE = 0.875F;
    private static final int SORTING_HOVERED_BACKGROUND_COLOR = -1856854;
    private static final int EDGE_HIGHLIGHT_COLOR = -1;
    private static final int BORDER_COLOR = -13158601;
    private static final int HOVERED_BACKGROUND_COLOR = -2697514;
    private static final int ITEM_SIZE = 14;
    private static final int HEIGHT = 18;
    private static final int EDGE_SHADOW_COLOR = -7631989;
    private static final int WIDTH = 24;
    private long lastFrameNanos = System.nanoTime();

    private int channel(int var1, int var2) {
        return var1 >> var2 & 0xFF;
    }

    public InventorySortButton() {
        super(0, 0, 24, 18, Text.literal("Сортировка сундука"));
    }

    protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
        this.updateAnimation();
        this.updateMessage();
        int var5 = this.getX();
        int var6 = this.getY();
        int var7 = this.getRight();
        int var8 = this.getBottom();
        int var9 = this.isSelected() ? -2697514 : -3750202;
        int var10 = this.isSelected() ? -1856854 : -2647141;
        int var11 = this.interpolate(var9, var10, this.sortingProgress);
        int var12 = this.interpolate(-1, -11566, this.sortingProgress);
        int var13 = this.interpolate(-7631989, -5738641, this.sortingProgress);
        var1.fill(var5, var6, var7, var8, -13158601);
        var1.fill(var5 + 1, var6 + 1, var7 - 1, var8 - 1, var11);
        var1.fill(var5 + 1, var6 + 1, var7 - 1, var6 + 2, var12);
        var1.fill(var5 + 1, var6 + 1, var5 + 2, var8 - 1, var12);
        var1.fill(var7 - 2, var6 + 2, var7 - 1, var8 - 1, var13);
        var1.fill(var5 + 2, var8 - 2, var7 - 1, var8 - 1, var13);
        this.renderHopperIcon(var1, var5, var6);
        if (this.isHovered()) {
            var1.drawTooltip(this.getMessage(), var2, var3);
        }
    }

    public void onClick(Click var1, boolean var2) {
        if (MinecraftClient.getInstance().currentScreen instanceof HandledScreen var3) {
            if (var3.getScreenHandler() instanceof GenericContainerScreenHandler var6) {
                var3.endTouchDrag();
                InventorySorter.INSTANCE.toggle(var6);
                this.setFocused(false);
            }
        }
    }

    private int interpolate(int var1, int var2, float var3) {
        int var4 =
                this.channel(var1, 24)
                        + Math.round((this.channel(var2, 24) - this.channel(var1, 24)) * var3);
        int var5 =
                this.channel(var1, 16)
                        + Math.round((this.channel(var2, 16) - this.channel(var1, 16)) * var3);
        int var6 =
                this.channel(var1, 8)
                        + Math.round((this.channel(var2, 8) - this.channel(var1, 8)) * var3);
        int var7 =
                this.channel(var1, 0)
                        + Math.round((this.channel(var2, 0) - this.channel(var1, 0)) * var3);
        return var4 << 24 | var5 << 16 | var6 << 8 | var7;
    }

    protected void appendClickableNarrations(NarrationMessageBuilder var1) {
        this.appendDefaultNarrations(var1);
    }

    private void renderHopperIcon(DrawContext var1, int var2, int var3) {
        int var4 = var2 + 5;
        int var5 = var3 + 2;
        var1.getMatrices().pushMatrix();
        var1.getMatrices().translate(var4, var5);
        var1.getMatrices().scale(0.875F, 0.875F);
        var1.drawItem(HOPPER_ICON, 0, 0);
        var1.getMatrices().popMatrix();
    }

    private void updateMessage() {
        if (InventorySorter.INSTANCE.isStopping()) {
            this.setMessage(Text.literal("Завершаю сортировку..."));
        } else if (InventorySorter.INSTANCE.isSorting()) {
            this.setMessage(Text.literal("Сортировка сундука... Нажмите, чтобы остановить"));
        } else {
            this.setMessage(Text.literal("Сортировка сундука"));
        }
    }

    private void updateAnimation() {
        long var1 = System.nanoTime();
        float var3 = Math.min((float) (var1 - this.lastFrameNanos) / 1.0E9F, 0.1F);
        this.lastFrameNanos = var1;
        float var4 = InventorySorter.INSTANCE.isSorting() ? 1.0F : 0.0F;
        float var5 = 1.0F - (float) Math.exp(-var3 * 9.0F);
        this.sortingProgress = this.sortingProgress + (var4 - this.sortingProgress) * var5;
        if (Math.abs(var4 - this.sortingProgress) < 0.002F) {
            this.sortingProgress = var4;
        }
    }

    public void attachToContainer(int var1, int var2, int var3) {
        this.setX(var1 + var3 - 24);
        this.setY(var2 - 18 - 2);
    }

    static {
        HOPPER_ICON = Items.HOPPER.getDefaultStack();
    }
}
