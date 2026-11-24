package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TotemBarView;
import dev.kuruma.render.Argb;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The totems in the card look (ADR-0115): the layout's panel 16 high whose right edge meets the
 * hotbar's, centred on the row style 6 draws its icons in; the game's totem at three quarters, then
 * the count in bold at the reference's size 14, in the accent while a totem is in a hand.
 */
final class TotemBarRenderer implements HudRenderer<TotemBarView> {

    private static final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);
    private static final float HEIGHT = 16;
    private static final float ITEM = 12;
    private static final float PAD = 3;
    private static final float SIZE = 14;

    private final ClientTheme theme;

    TotemBarRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(TotemBarView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        float width = PAD + ITEM + PAD + HudKit.boldWidth(SIZE, Style6HitCounterRenderer.number(view.count())) + PAD + 1;
        float right = minecraft.getWindow().getGuiScaledWidth() / 2f + 91;
        float row = minecraft.getWindow().getGuiScaledHeight() - 51 - view.raise();
        box.size((float) Math.ceil(width), HEIGHT);
        box.pin(Math.round(right - (float) Math.ceil(width)), Math.round(row + 4.5f - HEIGHT / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, TotemBarView view, HudBox box) {
        Style1Palette.use(theme);
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        HudKit.panel(graphics, x, y, box.width(), HEIGHT, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
        HudKit.item(graphics, TOTEM, x + PAD - 1, y + (HEIGHT - ITEM) / 2 - 1, ITEM / 16, false);
        int color = view.held() > 0 ? Style1Palette.accent(theme) | 0xFF000000 : Style1Palette.text(1);
        float line = HudKit.cell(SIZE) / 2;
        HudKit.boldText(graphics, SIZE, Style6HitCounterRenderer.number(view.count()), x + PAD + ITEM + PAD,
            y + HEIGHT / 2 - line / 2 + 3, Argb.fade(color, opacity));
    }
}
