package dev.kuruma.hud.style2;

import dev.kuruma.api.client.ClientTheme;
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
 * ones only. With all of them listed, the switched-on ones are brighter; with only switched-on ones,
 * rows grow in and out with their state. The header can be left out or darkened, and the icons
 * follow the HUD's icon choice (ADR-0026).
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
    private final float rowHeight;
    private final float headerHeight;
    private final float minWidth;
    private boolean preview;
    private int count;
    /** Whether a row keeps room for its category's icon (the layout's own look, unless the setting says otherwise; ADR-0356). */
    private boolean room = true;

    HotKeysRenderer(Kit kit) {
        this.kit = kit;
        rowHeight = kit.layout() == Style2HudLayout.LEGACY ? ROW : 13;
        headerHeight = kit.layout() == Style2HudLayout.LEGACY ? HEADER : 17;
        minWidth = kit.layout() == Style2HudLayout.LEGACY ? MIN_WIDTH : 80;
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
        room = view.categoryIcons().shown(true);
        float nameBlock = 0;
        float keys = 0;
        for (int i = 0; i < count; i++) {
            nameBlock = Math.max(nameBlock, kit.width(SIZE, name(view, i)) + (room ? NAME_ICON_GAP + ROW_ICON : 0));
            keys = Math.max(keys, kit.width(SIZE, key(view, i)));
        }
        float rows = PAD_X + nameBlock + ICON_BIND_GAP + keys + PAD_X;
        float header = view.showHeader() ? PAD_X + kit.width(HEADER_SIZE, kit.tr("binds")) + 8 + HEADER_ICON + PAD_X : 0;
        long now = System.currentTimeMillis();
        float rowsHeight = 0;
        for (int i = 0; i < count; i++) {
            rowsHeight += rowHeight * grow(view, i, now);
        }
        box.size(Math.max(minWidth, Math.max(rows, header)),
            count == 0 ? 0 : (view.showHeader() ? headerHeight : 0) + PAD_Y + rowsHeight + PAD_Y);
    }

    private float grow(HotKeysView view, int index, long now) {
        return preview || !view.activeOnly() ? 1 : Math.max(0, Math.min(1, view.appear(index, now)));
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
        kit.clientRect(graphics, ClientTheme.TintedPanel.KEYBINDS, x, y, width, box.height(), opacity);
        float header = kit.header(graphics, x, y, width, headerHeight, kit.tr("binds"), Kit.KEYBOARD, kit.text(210, opacity),
            view.showHeader(), view.darkenHeader(), view.icons(), opacity);
        float rowY = y + header + PAD_Y;
        long now = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            FeatureCategory category = preview ? PREVIEW_ICONS[i] : view.category(i);
            float grow = grow(view, i, now);
            if (grow > 0.01f) {
                // With every bound feature listed, the switched-on ones stand out brighter.
                boolean dim = !preview && !view.activeOnly() && !view.active(i);
                graphics.pose().pushMatrix();
                graphics.pose().translate(0, rowY);
                graphics.pose().scale(1, grow);
                row(graphics, x, 0, width, name(view, i), key(view, i), category, opacity * (dim ? 0.55f : 1), view.icons());
                graphics.pose().popMatrix();
            }
            rowY += rowHeight * grow;
        }
    }

    private void row(GuiGraphics graphics, float x, float y, float width, String name, String key,
                     FeatureCategory category, float opacity, dev.kuruma.api.hud.HudIconStyle icons) {
        float textY = y + rowHeight / 2 + 2.5f;
        float keyX = x + width - PAD_X - kit.width(SIZE, key);
        float maxName = Math.max(10, keyX - (x + PAD_X) - (room ? ROW_ICON + NAME_ICON_GAP : 0) - ICON_BIND_GAP);
        String shown = kit.trim(name, maxName, SIZE);
        kit.text(graphics, SIZE, shown, x + PAD_X, textY, kit.text(220, opacity));
        float iconX = x + PAD_X + kit.width(SIZE, shown) + NAME_ICON_GAP;
        if (room && (icons == null || icons.visible())) {
            Kit.image(graphics, Kit.icon(category), iconX, y + rowHeight / 2 - ROW_ICON / 2, ROW_ICON, ROW_ICON,
                kit.iconTint(icons, kit.text(210, opacity), opacity, System.currentTimeMillis()));
        }
        kit.text(graphics, SIZE, key, keyX, textY, kit.text(170, opacity));
    }
}
