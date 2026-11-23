package kotakbaz.rain.ui.inventory;

import kotakbaz.rain.server.TeamSelector;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.text.Text;

public final class AutoSortButton extends ClickableWidget {
    private static final int ACTIVE_DOT_COLOR = -38037;
    private static final int ACTIVE_BACKGROUND_COLOR = -4671304;
    private static final int HEIGHT = 9;
    private float activeProgress;
    private static final int BORDER_COLOR = -13158601;
    private static final int BACKGROUND_COLOR = -3750202;
    private static final int ACTIVE_EDGE_SHADOW_COLOR = -8947849;
    private static final int TOP_MARGIN = 4;
    private static final int EDGE_SHADOW_COLOR = -7631989;
    private static final int RIGHT_MARGIN = 4;
    private long lastFrameNanos = System.nanoTime();
    private static final int DOT_COLOR = -921103;
    private static final int ACTIVE_EDGE_HIGHLIGHT_COLOR = -1447447;
    private static final int EDGE_HIGHLIGHT_COLOR = -1;
    private static final int ACTIVE_HOVERED_BACKGROUND_COLOR = -3618616;
    private static final int WIDTH = 9;
    private static final int HOVERED_BACKGROUND_COLOR = -2697514;

    protected void appendClickableNarrations(NarrationMessageBuilder var1) {
        this.appendDefaultNarrations(var1);
    }

    public AutoSortButton() {
        super(0, 0, 9, 9, Text.literal("Найти анархию с минимальным онлайном"));
    }

    public void onClick(Click var1, boolean var2) {
        if (MinecraftClient.getInstance().currentScreen instanceof HandledScreen var3) {
            if (var3.getScreenHandler() instanceof GenericContainerScreenHandler var6) {
                var3.endTouchDrag();
                TeamSelector.INSTANCE.toggle(var6, var3.getTitle());
                this.setFocused(false);
            }
        }
    }

    private int channel(int var1, int var2) {
        return var1 >> var2 & 0xFF;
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

    private void updateAnimation() {
        long var1 = System.nanoTime();
        float var3 = Math.min((float) (var1 - this.lastFrameNanos) / 1.0E9F, 0.1F);
        this.lastFrameNanos = var1;
        float var4 = TeamSelector.INSTANCE.isRunning() ? 1.0F : 0.0F;
        float var5 = 1.0F - (float) Math.exp(-var3 * 9.0F);
        this.activeProgress = this.activeProgress + (var4 - this.activeProgress) * var5;
        if (Math.abs(var4 - this.activeProgress) < 0.002F) {
            this.activeProgress = var4;
        }
    }

    private void renderDot(DrawContext var1, int var2, int var3) {
        int var4 = var2 + 4;
        int var5 = var3 + 4;
        int var6 = this.interpolate(-921103, -38037, this.activeProgress);
        var1.fill(var4 - 1, var5 - 1, var4 + 2, var5 + 2, var6);
    }

    protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
        this.updateAnimation();
        this.setMessage(Text.literal(TeamSelector.INSTANCE.getStatusText()));
        int var5 = this.getX();
        int var6 = this.getY();
        int var7 = this.getRight();
        int var8 = this.getBottom();
        int var9 = this.isSelected() ? -2697514 : -3750202;
        int var10 = this.isSelected() ? -3618616 : -4671304;
        int var11 = this.interpolate(var9, var10, this.activeProgress);
        int var12 = this.interpolate(-1, -1447447, this.activeProgress);
        int var13 = this.interpolate(-7631989, -8947849, this.activeProgress);
        var1.fill(var5, var6, var7, var8, -13158601);
        var1.fill(var5 + 1, var6 + 1, var7 - 1, var8 - 1, var11);
        var1.fill(var5 + 1, var6 + 1, var7 - 1, var6 + 2, var12);
        var1.fill(var5 + 1, var6 + 1, var5 + 2, var8 - 1, var12);
        var1.fill(var7 - 2, var6 + 2, var7 - 1, var8 - 1, var13);
        var1.fill(var5 + 2, var8 - 2, var7 - 1, var8 - 1, var13);
        this.renderDot(var1, var5, var6);
        if (this.isHovered()) {
            var1.drawTooltip(this.getMessage(), var2, var3);
        }
    }

    public void attachToContainer(int var1, int var2, int var3) {
        this.setX(var1 + var3 - 9 - 4);
        this.setY(var2 + 4);
    }
}
