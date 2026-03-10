package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.hud.HudElementRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Armor HUD renderer for HUD Theme 1.
 *
 * <p>Renders 4 armor item slots on a semi-transparent background.</p>
 *
 * <h2>1:1 mapping from original Armor.drawArmorStacks():</h2>
 * <pre>
 *   drawItem(stack, x, y)  +  drawStackOverlay(textRenderer, stack, x, y)
 *   offsetX += 20  (= ITEM_SIZE 16 + ITEM_SPACING 4)
 * </pre>
 *
 * <h2>Dimensions (match original: super("Armor", 0, 0, 82, 22)):</h2>
 * <pre>
 *   bgWidth  = 4*20 - 4 + 6 = 82  (for 4 items)
 *   bgHeight = 16 + 6       = 22
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class ArmorHudRenderer implements HudElementRenderer {

    private static final int ITEM_SIZE    = 16;
    private static final int ITEM_SPACING = 4;   // item step = 20, matches offsetX += 20 in original
    private static final int PADDING      = 3;
    private static final int BG_COLOR     = 0x80000000; // 50% transparent black

    @Override
    @NotNull
    public String elementId() {
        return "armor";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Armor (Theme 1)";
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }

        List<ItemStack> items = collectArmorItems(client);
        if (items.isEmpty()) {
            return;
        }

        int n        = items.size();
        int bgWidth  = n * (ITEM_SIZE + ITEM_SPACING) - ITEM_SPACING + PADDING * 2;
        int bgHeight = ITEM_SIZE + PADDING * 2; // 22 px -- matches original height

        ctx.fill(x, y, x + bgWidth, y + bgHeight, BG_COLOR);

        int itemX = x + PADDING;
        int itemY = y + PADDING;
        for (ItemStack stack : items) {
            ctx.drawItem(stack, itemX, itemY);
            ctx.drawStackOverlay(client.textRenderer, stack, itemX, itemY);
            itemX += ITEM_SIZE + ITEM_SPACING;
        }
    }

    private static List<ItemStack> collectArmorItems(@NotNull MinecraftClient client) {
        List<ItemStack> items = new ArrayList<>(4);
        for (ItemStack stack : client.player.getArmorItems()) {
            if (!stack.isEmpty()) {
                items.add(stack);
            }
        }
        return items;
    }
}