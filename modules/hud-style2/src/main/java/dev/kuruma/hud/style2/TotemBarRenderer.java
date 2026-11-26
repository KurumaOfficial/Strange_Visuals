package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TotemBarView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The totems in this style's way (ADR-0115): the client rect 16 high whose right edge meets the
 * hotbar's, centred on the row style 6 draws its icons in; the game's totem at three quarters and
 * the count at size 7, in the main colour while a totem is in a hand.
 */
final class TotemBarRenderer implements HudRenderer<TotemBarView> {

    private static final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);
    private static final float HEIGHT = 16;
    private static final float ITEM = 12;
    private static final float PAD = 3;
    private static final int SIZE = 7;

    private final Kit kit;

    TotemBarRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(TotemBarView view, HudBox box) {
        kit.update();
        var window = Minecraft.getInstance().getWindow();
        float width = (float) Math.ceil(PAD + ITEM + PAD + kit.width(SIZE, HitCounterRenderer.number(view.count())) + PAD + 2);
        float right = window.getGuiScaledWidth() / 2f + 91;
        float row = window.getGuiScaledHeight() - 51 - view.raise();
        box.size(width, HEIGHT);
        box.pin(Math.round(right - width), Math.round(row + 4.5f - HEIGHT / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, TotemBarView view, HudBox box) {
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        kit.clientRect(graphics, x, y, box.width(), HEIGHT, opacity);
        Kit.item(graphics, TOTEM, x + PAD, y + (HEIGHT - ITEM) / 2, ITEM / 16);
        int color = view.held() > 0 ? kit.main(255, opacity) : kit.text(220, opacity);
        kit.text(graphics, SIZE, HitCounterRenderer.number(view.count()), x + PAD + ITEM + PAD, y + HEIGHT / 2 + 2.5f, color);
    }
}
