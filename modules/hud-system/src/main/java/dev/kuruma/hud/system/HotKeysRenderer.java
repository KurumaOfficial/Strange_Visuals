package dev.kuruma.hud.system;

import dev.kuruma.api.anim.SystemCurves;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's key binds: a list panel 245 wide titled at the top, a row of 20 per bind - the
 * feature's name in grey on the left, its key in white on the right - 5 apart. A row comes and
 * goes as its feature switches: its height and opacity ease in and out and it grows from 0.95.
 *
 * <p>Every setting works here (ADR-0026): without the header the rows sit on the panel alone; a
 * darkened header has a panel of its own, as the reference's; with icons each row shows its
 * category's icon before the name; listing every bound feature dims those switched off. The
 * layout editor shows two sample rows while nothing is bound.
 */
final class HotKeysRenderer implements HudRenderer<HotKeysView> {

    private static final float SIZE = 13;
    private static final float ICON = 13;
    private static final String[] PREVIEW_NAMES = {"AutoSwap", "ClickGUI"};
    private static final String[] PREVIEW_KEYS = {"R", "RShift"};
    private static final FeatureCategory[] PREVIEW_CATEGORIES = {FeatureCategory.CLIENT, FeatureCategory.HUD};

    private final Look look;
    private boolean preview;
    private int count;
    private float width;

    HotKeysRenderer(Look look) {
        this.look = look;
    }

    private String name(HotKeysView view, int index) {
        return preview ? PREVIEW_NAMES[index] : view.name(index);
    }

    private String key(HotKeysView view, int index) {
        return preview ? PREVIEW_KEYS[index] : view.key(index);
    }

    private float appear(HotKeysView view, int index, long now) {
        return preview || !view.activeOnly() ? 1 : Math.max(0, Math.min(1, view.appear(index, now)));
    }

    private static GuiTexture icon(FeatureCategory category) {
        return Look.icon(switch (category) {
            case VISUALS -> "visuals";
            case WORLD -> "world";
            case PARTICLES -> "particles";
            case CLIENT -> "client";
            case OTHER -> "other";
            case HUD -> "hud";
            case MCTIERS -> "mctiers";
        });
    }

    @Override
    public void measure(HotKeysView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? PREVIEW_NAMES.length : view.size();
        if (count == 0) {
            box.size(0, 0);
            return;
        }
        float icon = view.icons().visible() ? ICON + 5 : 0;
        float widest = Look.LIST_WIDTH;
        for (int i = 0; i < count; i++) {
            float keyBox = Math.max(20, Look.width(SIZE, key(view, i)) + 8);
            widest = Math.max(widest, 10 + icon + Look.width(SIZE, name(view, i)) + 10 + keyBox + 10);
        }
        width = widest;
        Look.size(box, width, Look.listHeight(rows(view), view.showHeader()));
    }

    /** The rows' height: each row and the gap after the one before, by how far it has appeared. */
    private float rows(HotKeysView view) {
        long now = System.currentTimeMillis();
        float height = 0;
        boolean first = true;
        for (int i = 0; i < count; i++) {
            float shown = appear(view, i, now);
            if (shown > 0.001f) {
                height += (first ? 0 : Look.ROW_GAP * shown) + Look.ROW * shown;
                first = false;
            }
        }
        return Math.max(height, 26);
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        if (count == 0) {
            return;
        }
        look.begin(graphics, box);
        float height = Look.listHeight(rows(view), view.showHeader());
        float top = look.listPanel(width, height, look.tr("binds"), view.showHeader(), view.darkenHeader());
        long now = System.currentTimeMillis();
        float offset = 0;
        for (int i = 0; i < count; i++) {
            float shown = appear(view, i, now);
            if (shown <= 0.001f) {
                continue;
            }
            float eased = SystemCurves.easeInOutCubic(shown);
            float rowHeight = Look.ROW * eased;
            float rowY = top + offset;
            float grow = 0.95f + 0.05f * SystemCurves.easeInOutQuad(shown);
            boolean dim = !preview && !view.activeOnly() && !view.active(i);
            float alpha = eased * (dim ? 0.55f : 1);
            graphics.pose().pushMatrix();
            graphics.pose().translate(width / 2, rowY + rowHeight / 2).scale(grow).translate(-width / 2, -(rowY + rowHeight / 2));
            float textY = rowY + (rowHeight - SIZE) * 0.5f;
            float x = 10;
            if (view.icons().visible()) {
                FeatureCategory category = preview ? PREVIEW_CATEGORIES[i] : view.category(i);
                look.icon(icon(category), x, textY, ICON, look.iconColor(view.icons(), Look.WHITE, now), alpha * 0.8f);
                x += ICON + 5;
            }
            String key = key(view, i);
            float keyWidth = Look.width(SIZE, key);
            float keyBox = Math.max(20, keyWidth + 8);
            float keyX = width - 10 - keyBox + (keyBox - keyWidth) * 0.5f;
            String name = Look.trim(name(view, i), SIZE, keyX - x - 10);
            look.text(SIZE, name, x, textY, Look.GREY, alpha);
            look.text(SIZE, key, keyX, textY - 1, Look.WHITE, alpha);
            graphics.pose().popMatrix();
            offset += (Look.ROW + Look.ROW_GAP) * shown;
        }
        look.end();
    }
}
