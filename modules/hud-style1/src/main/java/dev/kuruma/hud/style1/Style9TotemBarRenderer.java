package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TotemBarView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Style 9's totem count (ADR-0399): the reference's "Totems", the game's totem at full size, 16 by 16, and, when there
 * is more than one, the count in its lower right corner as bare text - in the colour of the HUD text, in white while a
 * totem is in a hand. The square sits at the right end of the hotbar's row, where the other layouts' totem element is,
 * and rises with it.
 */
final class Style9TotemBarRenderer implements HudRenderer<TotemBarView> {

    private static final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);
    private static final float SIZE = 16;

    private final Style9Text text;

    Style9TotemBarRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(TotemBarView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        float right = minecraft.getWindow().getGuiScaledWidth() / 2f + 91;
        float row = minecraft.getWindow().getGuiScaledHeight() - 51 - view.raise();
        box.size(SIZE, SIZE);
        box.pin(Math.round(right - SIZE), Math.round(row + 4.5f - SIZE / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, TotemBarView view, HudBox box) {
        Style1Palette.use(text.theme());
        HudKit.item(graphics, TOTEM, box.x() - 1, box.y() - 1, 1.0f, false);
        if (view.count() > 1) {
            String count = Style6HitCounterRenderer.number(view.count());
            int color = view.held() > 0 ? Style9Text.VALUE : text.line(System.currentTimeMillis(), 0);
            // The reference's count ends at the square's right edge, 9 below its top.
            Style9Text.draw(graphics, count, box.x() + SIZE - Style9Text.width(count), box.y() + 3, color, box.opacity());
        }
    }
}
