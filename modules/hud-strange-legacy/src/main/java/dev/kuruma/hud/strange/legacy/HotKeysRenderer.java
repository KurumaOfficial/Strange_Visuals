package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's binds panel: a header with the title and a keyboard icon over a thin line, then
 * a row per bound feature with its name, its category's icon right after the name, and the key at
 * the right edge. While the layout is edited and nothing is bound, two sample rows stand in.
 *
 * <p>Which features are listed is the hot keys element's choice; the reference listed the enabled
 * ones only.
 */
final class HotKeysRenderer implements HudRenderer<HotKeysView> {

    private static final float ROW = 16;
    private static final float HEADER = 20;
    private static final float PAD_X = 8;
    private static final float PAD_Y = 5;
    private static final int SIZE = 5;
    private static final int HEADER_SIZE = 6;
    private static final float HEADER_ICON = 10;
    private static final float ROW_ICON = 9;
    private static final float MIN_WIDTH = 92;
    private static final float NAME_ICON_GAP = 4;
    private static final float ICON_BIND_GAP = 8;
    private static final String[] PREVIEW_NAMES = {"AutoSwap", "ClickGUI"};
    private static final String[] PREVIEW_KEYS = {"R", "M"};
    private static final FeatureCategory[] PREVIEW_ICONS = {FeatureCategory.CLIENT, FeatureCategory.HUD};

    private final Kit kit;
    private boolean preview;
    private int count;

    HotKeysRenderer(Kit kit) {
        this.kit = kit;
    }

    private String name(HotKeysView view, int index) {
        return preview ? PREVIEW_NAMES[index] : view.name(index);
    }

    private String key(HotKeysView view, int index) {
        return preview ? PREVIEW_KEYS[index] : view.key(index);
    }

    @Override
    public void measure(HotKeysView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? PREVIEW_NAMES.length : view.size();
        float nameBlock = 0;
        float keys = 0;
        for (int i = 0; i < count; i++) {
            nameBlock = Math.max(nameBlock, Kit.width(SIZE, name(view, i)) + NAME_ICON_GAP + ROW_ICON);
            keys = Math.max(keys, Kit.width(SIZE, key(view, i)));
        }
        float rows = PAD_X + nameBlock + ICON_BIND_GAP + keys + PAD_X;
        float header = PAD_X + Kit.width(HEADER_SIZE, kit.tr("binds")) + 8 + HEADER_ICON + PAD_X;
        box.size(Math.max(MIN_WIDTH, Math.max(rows, header)), count == 0 ? 0 : HEADER + PAD_Y + count * ROW + PAD_Y);
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        if (count == 0) {
            return;
        }
        kit.update();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        kit.clientRect(graphics, x, y, width, box.height(), opacity);
        Kit.text(graphics, HEADER_SIZE, kit.tr("binds"), x + PAD_X, y + PAD_Y + 10.8f, kit.text(215, opacity));
        Kit.image(graphics, Kit.KEYBOARD, x + width - PAD_X - HEADER_ICON, y + PAD_Y + 2, HEADER_ICON, HEADER_ICON,
            kit.text(210, opacity));
        Kit.round(graphics, x + PAD_X, y + HEADER, width - PAD_X * 2, 0.9f, 0.4f, kit.text(78, opacity));
        float rowY = y + HEADER + PAD_Y;
        for (int i = 0; i < count; i++) {
            FeatureCategory category = preview ? PREVIEW_ICONS[i] : view.category(i);
            row(graphics, x, rowY, width, name(view, i), key(view, i), category, opacity);
            rowY += ROW;
        }
    }

    private void row(GuiGraphics graphics, float x, float y, float width, String name, String key,
                     FeatureCategory category, float opacity) {
        float textY = y + ROW / 2 + 2.5f;
        float keyX = x + width - PAD_X - Kit.width(SIZE, key);
        float maxName = Math.max(10, keyX - (x + PAD_X) - ROW_ICON - NAME_ICON_GAP - ICON_BIND_GAP);
        String shown = Kit.trim(name, maxName, SIZE);
        Kit.text(graphics, SIZE, shown, x + PAD_X, textY, kit.text(220, opacity));
        float iconX = x + PAD_X + Kit.width(SIZE, shown) + NAME_ICON_GAP;
        Kit.image(graphics, Kit.icon(category), iconX, y + ROW / 2 - ROW_ICON / 2, ROW_ICON, ROW_ICON,
            kit.text(210, opacity));
        Kit.text(graphics, SIZE, key, keyX, textY, kit.text(170, opacity));
    }
}
