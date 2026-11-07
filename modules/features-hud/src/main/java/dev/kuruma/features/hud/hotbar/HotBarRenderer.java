package dev.kuruma.features.hud.hotbar;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Soup-compatible HotBar renderer.
 *
 * <p>Default path: a 182x22 centered bar with a 20x20 selection ring, nine 16x16 item slots, an
 * optional offhand panel and the Soup experience-level string. Items and decorations use the
 * vanilla {@link GuiGraphics} item path, so sprite/item-version differences stay on the vanilla
 * baseline.</p>
 */
final class HotBarRenderer {
    private static final int SLOT_Y_OFFSET = 2;
    private static final int ITEM_Y_OFFSET = SLOT_Y_OFFSET + HotBarGeometry.ITEM_INSET;
    private static final int EXP_LEVEL_COLOR = 0xFF00FF00;
    private static final int EXP_LEVEL_SIZE = HotBarGeometry.EXP_LEVEL_FONT;

    private final HotBarSettings settings;
    private final HotBarState state;
    private final ThemeService theme;

    HotBarRenderer(HotBarSettings settings, HotBarState state, ThemeService theme) {
        this.settings = settings;
        this.state = state;
        this.theme = theme;
    }

    void render(GuiGraphics graphics, Player player, int x, int y) {
        ThemePalette palette = theme.palette();
        Minecraft minecraft = Minecraft.getInstance();

        HudPaint.panel(
            graphics,
            x - 0.5f,
            y - 0.5f,
            HotBarGeometry.WIDTH + 1.0f,
            HotBarGeometry.PANEL_HEIGHT,
            palette
        );
        KurumaRender.outlineRoundedRect(
            graphics,
            x + state.selectionX() + 1.0f,
            y + 1.0f,
            HotBarGeometry.SELECTION_SIZE,
            HotBarGeometry.SELECTION_SIZE,
            HotBarGeometry.SELECTION_RADIUS,
            HotBarGeometry.SELECTION_THICKNESS,
            theme.primaryClientColor()
        );

        Inventory inventory = player.getInventory();
        for (int slot = 0; slot < 9; slot++) {
            int slotX = HotBarGeometry.slotX(x, slot);
            int itemX = HotBarGeometry.itemX(x, slot);
            int itemY = y + ITEM_Y_OFFSET;
            ItemStack stack = inventory.getItem(slot);
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, itemX, itemY);
                graphics.renderItemDecorations(minecraft.font, stack, itemX, itemY);
            }
            if (settings.showBinds()) {
                drawBind(graphics, minecraft, slot, slotX, y + SLOT_Y_OFFSET, palette);
            }
        }

        ItemStack offhand = player.getOffhandItem();
        if (!offhand.isEmpty()) {
            int offX = HotBarGeometry.offhandX(
                x,
                player.getMainArm() == HumanoidArm.RIGHT
            );
            int offY = y + SLOT_Y_OFFSET;
            HudPaint.panel(
                graphics,
                offX - 2.5f,
                offY - 2.5f,
                HotBarGeometry.OFFHAND_PANEL_SIZE,
                HotBarGeometry.OFFHAND_PANEL_SIZE,
                palette
            );
            int itemX = offX + HotBarGeometry.ITEM_INSET;
            int itemY = offY + HotBarGeometry.ITEM_INSET;
            graphics.renderItem(offhand, itemX, itemY);
            graphics.renderItemDecorations(minecraft.font, offhand, itemX, itemY);
        }

        if (!player.isSpectator() && !player.isCreative()) {
            drawExperienceLevel(graphics, player, y);
        }

        if (settings.barsMode()) {
            HotBarBarsRenderer.render(
                graphics,
                player,
                settings,
                state,
                palette,
                graphics.guiWidth(),
                graphics.guiHeight()
            );
        }
    }

    private void drawExperienceLevel(GuiGraphics graphics, Player player, int y) {
        String text = state.experienceText();
        float width = KurumaFonts.width(text, EXP_LEVEL_SIZE, KurumaFontFamily.INTER_BOLD);
        int textX = Math.round(graphics.guiWidth() / 2.0f - width / 2.0f);
        int textY = Math.round(y - HotBarGeometry.EXP_LEVEL_Y_OFFSET);
        KurumaRender.text(
            graphics,
            text,
            textX,
            textY,
            EXP_LEVEL_COLOR,
            EXP_LEVEL_SIZE,
            KurumaFontFamily.INTER_BOLD
        );
    }

    private void drawBind(
        GuiGraphics graphics,
        Minecraft minecraft,
        int slot,
        int x,
        int y,
        ThemePalette palette
    ) {
        KeyMapping[] keys = minecraft.options.keyHotbarSlots;
        if (keys == null || slot >= keys.length) {
            return;
        }
        KeyMapping key = keys[slot];
        if (key == null || key.isUnbound()) {
            return;
        }
        String name = key.getTranslatedKeyMessage().getString();
        if (name.isBlank() || "NONE".equalsIgnoreCase(name)) {
            return;
        }
        KurumaRender.text(
            graphics,
            convertRussianToEnglish(name),
            x + 1,
            y + 2,
            palette.descriptionColor(),
            12,
            KurumaFontFamily.INTER_BOLD
        );
    }

    private static String convertRussianToEnglish(String text) {
        String russian = "йцукенгшщзхъфывапролджэячсмитьбю.ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ,";
        String english = "qwertyuiop[]asdfghjkl;'zxcvbnm,./QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>?";
        StringBuilder result = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            int index = russian.indexOf(character);
            result.append(index >= 0 ? english.charAt(index) : character);
        }
        return result.toString();
    }
}
