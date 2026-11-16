package dev.kuruma.hud.soup;

import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's Armor beside the vanilla hotbar: two slices of the hotbar texture as the
 * background, the four armour pieces boots first, on the side away from the main hand.
 */
final class ArmorRenderer implements HudRenderer<ArmorView> {

    private static final Identifier HOTBAR = Identifier.withDefaultNamespace("hud/hotbar");
    private static final int SLICE = 41;

    @Override
    public void measure(ArmorView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        box.size(82, 22);
        box.pin(screenWidth / 2 + (view.rightHanded() ? 100 : -187), screenHeight - (view.styledHotbar() ? 27 : 19));
    }

    private final dev.kuruma.api.client.ClientTheme theme;

    ArmorRenderer(dev.kuruma.api.client.ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void draw(GuiGraphics graphics, ArmorView view, HudBox box) {
        int x = (int) box.x();
        int y = (int) box.y();
        if (view.styledHotbar()) {
            SoupPalette.use(theme.palette());
            HudKit.panel(graphics, x - 0.5f, y - 0.5f, 83, 23, 3, 3, 3, 3, SoupPalette.rect(0.7f), box.opacity());
            Minecraft minecraft = Minecraft.getInstance();
            for (int i = 0; i < ArmorView.SLOTS; i++) {
                ItemStack stack = view.stack(i);
                graphics.renderItem(stack, x + 3 + i * 20, y + 3);
                graphics.renderItemDecorations(minecraft.font, stack, x + 3 + i * 20, y + 3);
            }
            return;
        }
        graphics.enableScissor(x - 3, y - 3, x - 3 + SLICE, y - 3 + 22);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR, x - 3, y - 3, 182, 22);
        graphics.disableScissor();
        graphics.enableScissor(x + SLICE - 3, y - 3, x + SLICE - 3 + SLICE, y - 3 + 22);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR, x - 103, y - 3, 182, 22);
        graphics.disableScissor();
        Minecraft minecraft = Minecraft.getInstance();
        for (int i = 0; i < ArmorView.SLOTS; i++) {
            ItemStack stack = view.stack(i);
            graphics.renderItem(stack, x + i * 20, y);
            graphics.renderItemDecorations(minecraft.font, stack, x + i * 20, y);
        }
    }
}
