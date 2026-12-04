package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * Style 9's armour (ADR-0411): the reference's "Armor", the four pieces as full-size items 18 apart, the head first, in a
 * row right of the screen's centre above the status bars (left of it for a left-handed player) or, upright, in a column.
 * What shows of the wear is the player's setting: the item's own bar, the share left in percent or the points left as bare
 * text above the piece (right of it in the column) at 0.7 size in the colour of the piece's bar, or nothing. A background
 * is the style's flat plate behind the pieces worn. A slot with no piece leaves no gap, as in the reference. It starts
 * at the reference's place and the player may move it.
 */
final class Style9ArmorRenderer implements HudRenderer<ArmorView> {

    private static final float CELL = 18;
    private static final float ITEM = 16;
    private static final float TEXT_SCALE = 0.7f;
    private static final float TEXT_ROOM = 8;
    private static final String[] PERCENTS = new String[101];
    private static final String[] POINTS = new String[4096];

    private final Style9Text text;

    Style9ArmorRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    private static float length() {
        return ArmorView.SLOTS * CELL - (CELL - ITEM);
    }

    @Override
    public void measure(ArmorView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        boolean column = view.vertical();
        float width = column ? ITEM + 18 : length();
        float height = column ? length() : ITEM + TEXT_ROOM;
        box.size((float) Math.ceil(width), (float) Math.ceil(height));
        float raise = view.styledHotbar() ? 8 : 0;
        float x = view.rightHanded() ? screenWidth / 2f + 15 : screenWidth / 2f - 15 - width;
        box.startAt(Math.round(x), Math.round(screenHeight - 66 - raise - (column ? length() - ITEM : height)));
    }

    private static String percent(int share) {
        int clamped = Math.max(0, Math.min(100, share));
        String text = PERCENTS[clamped];
        if (text == null) {
            text = clamped + "%";
            PERCENTS[clamped] = text;
        }
        return text;
    }

    private static String points(int left) {
        if (left < 0 || left >= POINTS.length) {
            return Integer.toString(Math.max(0, left));
        }
        String text = POINTS[left];
        if (text == null) {
            text = Integer.toString(left);
            POINTS[left] = text;
        }
        return text;
    }

    @Override
    public void draw(GuiGraphics graphics, ArmorView view, HudBox box) {
        Style1Palette.use(text.theme());
        Minecraft minecraft = Minecraft.getInstance();
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        boolean column = view.vertical();
        int worn = 0;
        for (int i = 0; i < ArmorView.SLOTS; i++) {
            if (!view.stack(i).isEmpty()) {
                worn++;
            }
        }
        if (view.background() && worn > 0) {
            float run = worn * CELL - (CELL - ITEM);
            Style9Text.plate(graphics, box.x() - 2, box.y() - 2, (column ? box.width() : run) + 4,
                (column ? run : box.height()) + 4, opacity);
        }
        ArmorView.Durability wear = view.style6Durability();
        int placed = 0;
        for (int i = 0; i < ArmorView.SLOTS; i++) {
            // The view lists the feet first; the reference draws the head first.
            ItemStack stack = view.stack(ArmorView.SLOTS - 1 - i);
            if (stack.isEmpty()) {
                continue;
            }
            // The reference steps on only past a piece that is worn: an empty slot leaves no gap.
            float slotX = column ? box.x() : box.x() + placed * CELL;
            float slotY = column ? box.y() + placed * CELL : box.y() + TEXT_ROOM;
            placed++;
            HudKit.item(graphics, stack, slotX - 1, slotY - 1, 1.0f, wear == ArmorView.Durability.BAR);
            if (!stack.isDamageableItem() || wear == ArmorView.Durability.BAR || wear == ArmorView.Durability.HIDDEN) {
                continue;
            }
            int max = Math.max(stack.getMaxDamage(), 1);
            int left = Math.max(max - stack.getDamageValue(), 0);
            String label = wear == ArmorView.Durability.PERCENT ? percent(Math.round(left * 100f / max)) : points(left);
            float scaledWidth = Style9Text.width(label) * TEXT_SCALE;
            float textX = column ? slotX + CELL : slotX + (ITEM - scaledWidth) / 2;
            float textY = column ? slotY + (ITEM - Style9Text.LINE * TEXT_SCALE) / 2 - 1 : slotY - Style9Text.LINE * TEXT_SCALE + 2;
            graphics.pose().pushMatrix();
            graphics.pose().translate(textX, textY);
            graphics.pose().scale(TEXT_SCALE, TEXT_SCALE);
            Style9Text.draw(graphics, label, 0, 0, 0xFF000000 | stack.getBarColor(), opacity);
            graphics.pose().popMatrix();
        }
    }
}
