package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ModulesListView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's module list: one client rect per enabled feature with its category's icon and
 * name, the widest first, aligned to the screen side the list sits on. While the layout is edited
 * and nothing is on, a few features stand in, as the reference's preview rows.
 *
 * <p>A line switched off fades over the modules list's own tenth of a second; the reference drops
 * it at once.
 */
final class ModulesListRenderer implements HudRenderer<ModulesListView> {

    private static final float ITEM_HEIGHT = 12.8f;
    private static final float ITEM_STEP = 13.6f;
    private static final float ICON = 7.5f;
    private static final int SIZE = 5;
    private static final float MIN_WIDTH = 60;
    private static final int PREVIEW = 5;
    /** The icons of the reference's preview rows, by row. */
    private static final FeatureCategory[] PREVIEW_ICONS = {
        FeatureCategory.VISUALS, FeatureCategory.CLIENT, FeatureCategory.WORLD, FeatureCategory.OTHER, FeatureCategory.HUD};

    private final Kit kit;
    private int[] order = new int[16];
    private float[] widths = new float[16];
    private int count;
    private boolean preview;

    ModulesListRenderer(Kit kit) {
        this.kit = kit;
    }

    private static float cardWidth(String name) {
        return Kit.width(SIZE, name) + 24;
    }

    @Override
    public void measure(ModulesListView view, HudBox box) {
        long now = System.currentTimeMillis();
        count = 0;
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                add(i, cardWidth(view.name(i)));
            }
        }
        preview = count == 0 && box.editing();
        if (preview) {
            for (int i = 0; i < Math.min(PREVIEW, view.candidates().size()); i++) {
                add(i, cardWidth(view.candidates().get(i)));
            }
        }
        // Widest first, as the reference sorts; an insertion sort allocates nothing.
        for (int i = 1; i < count; i++) {
            int index = order[i];
            float width = widths[i];
            int j = i - 1;
            while (j >= 0 && widths[j] < width) {
                order[j + 1] = order[j];
                widths[j + 1] = widths[j];
                j--;
            }
            order[j + 1] = index;
            widths[j + 1] = width;
        }
        float widest = MIN_WIDTH;
        for (int i = 0; i < count; i++) {
            widest = Math.max(widest, widths[i]);
        }
        box.size(widest, count == 0 ? 0 : ITEM_HEIGHT + (count - 1) * ITEM_STEP);
    }

    private void add(int index, float width) {
        if (count == order.length) {
            order = java.util.Arrays.copyOf(order, count * 2);
            widths = java.util.Arrays.copyOf(widths, count * 2);
        }
        order[count] = index;
        widths[count] = width;
        count++;
    }

    @Override
    public void draw(GuiGraphics graphics, ModulesListView view, HudBox box) {
        kit.update();
        long now = System.currentTimeMillis();
        float screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        boolean right = box.x() + box.width() / 2 > screenWidth / 2;
        float y = box.y();
        for (int row = 0; row < count; row++) {
            int index = order[row];
            String name = preview ? view.candidates().get(index) : view.name(index);
            FeatureCategory category = preview ? PREVIEW_ICONS[index] : view.category(index);
            float opacity = box.opacity() * (preview ? 1 : view.appear(index, now));
            float width = widths[row];
            float x = right ? box.x() + box.width() - width : box.x();
            kit.clientRect(graphics, x, y, width, ITEM_HEIGHT, opacity);
            Kit.image(graphics, Kit.icon(category), x + 4.5f, y + 2.7f, ICON, ICON, kit.text(210, opacity));
            Kit.text(graphics, SIZE, name, x + 14.5f, y + 8.65f, kit.text(220, opacity));
            y += ITEM_STEP;
        }
    }
}
