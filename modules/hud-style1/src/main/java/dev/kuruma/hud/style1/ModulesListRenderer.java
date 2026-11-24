package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ModulesListView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's ModulesList: a pill per line, longest first, sliding in from the near edge as
 * it fades in and gliding to its new row when the order changes, with an accent strip along the
 * edge of the screen it is closer to.
 */
final class ModulesListRenderer implements HudRenderer<ModulesListView> {

    private static final float SIZE = 15;
    private static final float LINE = 12;
    private static final float PADDING = 4;
    private static final float STRIP = 2.5f;

    private final ClientTheme theme;
    private final Map<String, Float> rows = new HashMap<>();
    private long lastFrame;

    ModulesListRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static float maxWidth(ModulesListView view) {
        float max = 0;
        for (String name : view.candidates()) {
            max = Math.max(max, HudKit.boldWidth(SIZE, name));
        }
        return max;
    }

    @Override
    public void measure(ModulesListView view, HudBox box) {
        long now = System.currentTimeMillis();
        int visible = 0;
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                visible++;
            }
        }
        if (visible == 0) {
            box.size(HudKit.boldWidth(SIZE, view.placeholder()) + 10, 16);
        } else {
            box.size(maxWidth(view) + PADDING * 2 + (view.sideLine() ? STRIP : 0), visible * LINE);
        }
    }

    @Override
    public void draw(GuiGraphics graphics, ModulesListView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        long nanos = System.nanoTime();
        float frameTicks = lastFrame == 0 ? 1 : Math.min(20, (nanos - lastFrame) / 50_000_000f);
        lastFrame = nanos;
        float opacity = box.opacity();

        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) >= 0.01f) {
                order.add(i);
            }
        }
        if (order.isEmpty()) {
            rows.clear();
            String text = view.placeholder();
            if (view.showBackground()) {
                HudKit.panel(graphics, box.x(), box.y(), HudKit.boldWidth(SIZE, text) + 10, 16, 3, 3, 3, 3,
                    Style1Palette.rect(0.7f), opacity);
            }
            HudKit.boldText(graphics, SIZE, text, box.x() + 5, box.y() + 5.5f, Argb.fade(Style1Palette.text(1), opacity));
            return;
        }
        Comparator<Integer> longest = view.sortMode() == ModulesListView.SortMode.LENGTH
            ? Comparator.comparingDouble(i -> -HudKit.boldWidth(SIZE, view.name(i)))
            : Comparator.comparingInt(i -> -view.settingCount(i));
        order.sort(longest);

        float step = 1 - (float) Math.pow(0.7, frameTicks);
        Map<String, Float> next = new HashMap<>();
        for (int row = 0; row < order.size(); row++) {
            String key = view.key(order.get(row));
            float current = rows.getOrDefault(key, 0f);
            next.put(key, current + (row * LINE - current) * step);
        }
        rows.clear();
        rows.putAll(next);

        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        boolean right = box.x() > screenWidth / 2f;
        boolean strip = view.sideLine();
        float total = box.width();
        int accent = Style1Palette.accent(theme);
        for (int row = 0; row < order.size(); row++) {
            int index = order.get(row);
            String name = view.name(index);
            float progress = view.appear(index, now);
            float alpha = progress * opacity;
            float textWidth = HudKit.boldWidth(SIZE, name);
            float background = textWidth + PADDING * 2;
            float lineWidth = background + (strip ? STRIP : 0);
            float y = box.y() + rows.get(view.key(index));
            float backgroundX;
            float stripX;
            if (right) {
                backgroundX = box.x() + total - lineWidth + (strip ? STRIP - 0.4f : 0);
                stripX = box.x() + total - STRIP;
            } else {
                backgroundX = box.x() + (strip ? STRIP - 2.1f : 0);
                stripX = box.x();
            }
            float slide = (1 - progress) * 20 * (right ? 1 : -1);
            graphics.pose().pushMatrix();
            graphics.pose().translate(slide, 0);
            if (view.showBackground()) {
                HudKit.panel(graphics, backgroundX, y, background, LINE, 3, 3, 3, 3, Style1Palette.rect(0.7f), alpha);
            }
            int lineColor = accent;
            if (strip) {
                lineColor = view.gradientSideLine() ? HudKit.fade(accent, now, row * 20) : accent;
                Draw.rect(graphics, stripX, y, STRIP, LINE + 0.45f, Argb.fade(lineColor, alpha));
            }
            int textColor;
            if (view.gradientText()) {
                textColor = view.gradientSideLine() ? lineColor : HudKit.fade(accent, now, row * 70);
            } else {
                textColor = Style1Palette.text(1);
            }
            HudKit.boldText(graphics, SIZE, name, backgroundX + PADDING, y + 4, Argb.fade(textColor, alpha));
            graphics.pose().popMatrix();
        }
    }
}
