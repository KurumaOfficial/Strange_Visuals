package dev.kuruma.hud.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PotionsView;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

/**
 * The reference's effects, the longest first, in one of its two arrangements: columns - a narrow
 * card per effect with its icon, a vertical bar of the time left out of a minute and a half, and
 * the time - or a list under a header with the potion icon, a row per effect with its name, its
 * icon after the name and the time at the right edge. While the layout is edited and no effect is
 * active, the reference's three samples stand in. The reference does not mark an effect that is about
 * to run out; as every layout of the pool does (ADR-0026), its time here blinks twice a second
 * ({@link #blink}, ADR-0334).
 */
final class PotionsRenderer implements HudRenderer<PotionsView> {

    private static final float CARD_WIDTH = 24;
    private static final float CARD_HEIGHT = 48;
    private static final float GAP = 4;
    private static final float ROW = 16;
    private static final float HEADER = 20;
    private static final float PAD_X = 8;
    private static final float PAD_Y = 5;
    private static final int ICON = 10;
    private static final float HEADER_ICON = 10;
    private static final int SIZE = 5;
    private static final int HEADER_SIZE = 6;
    private static final float MIN_LIST_WIDTH = 96;
    private static final float NAME_ICON_GAP = 3;
    private static final float ICON_TIME_GAP = 5;
    private static final String[] PREVIEW_EFFECTS = {"speed", "strength", "jump_boost"};
    /** The sample effects' levels after their names, as the reference's samples: Strength 2. */
    private static final String[] PREVIEW_LEVELS = {"", " 2", ""};
    private static final String[] PREVIEW_COLUMN_TIMES = {"0:01", "0:16", "1:12"};
    private static final String[] PREVIEW_LIST_TIMES = {"3:42", "0:16", "1:12"};
    private static final float[] PREVIEW_PROGRESS = {0.10f, 0.45f, 0.85f};
    private static final Identifier[] PREVIEW_TEXTURES = new Identifier[PREVIEW_EFFECTS.length];

    static {
        for (int i = 0; i < PREVIEW_EFFECTS.length; i++) {
            PREVIEW_TEXTURES[i] = Identifier.withDefaultNamespace("textures/mob_effect/" + PREVIEW_EFFECTS[i] + ".png");
        }
    }

    private final Kit kit;
    private final float cardWidth;
    private final float cardHeight;
    private final float gap;
    private final int columns;
    private final java.util.Map<Identifier, Identifier> textures = new java.util.HashMap<>();
    private int[] order = new int[8];
    private int count;
    private boolean preview;
    private boolean list;

    PotionsRenderer(Kit kit) {
        this.kit = kit;
        cardWidth = kit.layout() == Style2HudLayout.LEGACY ? CARD_WIDTH : 22;
        cardHeight = switch (kit.layout()) {
            case LEGACY -> CARD_HEIGHT;
            case MODERN -> 58;
            case CLASSIC -> 39;
        };
        gap = kit.layout() == Style2HudLayout.MODERN ? 5 : GAP;
        columns = kit.layout() == Style2HudLayout.LEGACY ? Integer.MAX_VALUE : 6;
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        boolean separate = view.arrangement() == PotionsView.Arrangement.SEPARATE;
        list = view.arrangement() == PotionsView.Arrangement.LIST
            || separate && kit.layout() == Style2HudLayout.LEGACY;
        preview = view.size() == 0 && box.editing();
        count = preview ? (separate ? 1 : PREVIEW_EFFECTS.length) : view.size();
        if (order.length < count) {
            order = new int[Math.max(count, order.length * 2)];
        }
        for (int i = 0; i < count; i++) {
            order[i] = i;
        }
        if (!preview) {
            // The longest first, as the reference sorts; endless effects count as longest.
            for (int i = 1; i < count; i++) {
                int index = order[i];
                long ticks = ticks(view, index);
                int j = i - 1;
                while (j >= 0 && ticks(view, order[j]) < ticks) {
                    order[j + 1] = order[j];
                    j--;
                }
                order[j + 1] = index;
            }
        }
        if (count == 0) {
            box.size(0, 0);
        } else if (list) {
            box.size(listWidth(view), (view.showHeader() ? HEADER : 0) + PAD_Y + count * ROW + PAD_Y);
        } else {
            int across = Math.min(count, columns);
            int rows = 1 + (count - 1) / columns;
            box.size(across * cardWidth + (across - 1) * gap, rows * cardHeight + (rows - 1) * gap);
        }
    }

    /**
     * How much of its brightness the time of an effect keeps at {@code nowMillis}: all of it, or - while the
     * effect is about to run out - a wave twice a second between 40 and 100 percent.
     */
    static float blink(boolean ending, long nowMillis) {
        if (!ending) {
            return 1;
        }
        return 0.4f + 0.6f * (0.5f + 0.5f * (float) Math.cos(nowMillis / 1000.0 * Math.PI * 4));
    }

    /** The alpha of row {@code row}'s time: {@code base}, blinking when the effect is ending. */
    private int timeAlpha(PotionsView view, int row, int base, long now) {
        return preview ? base : Math.round(base * blink(view.ending(order[row]), now));
    }

    private static long ticks(PotionsView view, int index) {
        int ticks = view.ticksLeft(index);
        return ticks < 0 ? Long.MAX_VALUE : ticks;
    }

    private String name(PotionsView view, int row) {
        if (preview) {
            return net.minecraft.client.resources.language.I18n.get("effect.minecraft." + PREVIEW_EFFECTS[row])
                + PREVIEW_LEVELS[row];
        }
        return view.label(order[row]);
    }

    /** Ticks as the reference's capsules count them: {@code 30.0}, {@code 120}, or {@code ∞} for an endless effect. */
    static String seconds(int ticks) {
        if (ticks < 0) {
            return "∞";
        }
        float seconds = ticks / 20f;
        return seconds >= 100 ? Integer.toString(Math.round(seconds))
            : String.format(java.util.Locale.ROOT, "%.1f", seconds);
    }

    private String time(PotionsView view, int row) {
        if (preview) {
            return list ? PREVIEW_LIST_TIMES[row] : PREVIEW_COLUMN_TIMES[row];
        }
        return view.duration(order[row]);
    }

    private float progress(PotionsView view, int row) {
        if (preview) {
            return PREVIEW_PROGRESS[row];
        }
        if (kit.layout() != Style2HudLayout.LEGACY) {
            return view.durationProgress(order[row]);
        }
        int ticks = view.ticksLeft(order[row]);
        return ticks < 0 ? 1 : Math.min(1, Math.max(0, ticks / 20f / 90f));
    }

    private Identifier texture(PotionsView view, int row) {
        if (preview) {
            return PREVIEW_TEXTURES[row];
        }
        Identifier id = BuiltInRegistries.MOB_EFFECT.getKey(view.effect(order[row]).value());
        if (id == null) {
            return PREVIEW_TEXTURES[0];
        }
        return textures.computeIfAbsent(id, key -> key.withPath("textures/mob_effect/" + key.getPath() + ".png"));
    }

    private float listWidth(PotionsView view) {
        float names = 0;
        float times = 0;
        boolean named = view.showNames();
        for (int row = 0; row < count; row++) {
            names = Math.max(names, named ? kit.width(SIZE, name(view, row)) : 0);
            times = Math.max(times, kit.width(SIZE, time(view, row)));
        }
        float rows = PAD_X + names + (named ? NAME_ICON_GAP : 0) + ICON + ICON_TIME_GAP + times + PAD_X;
        float header = view.showHeader() ? PAD_X + kit.width(HEADER_SIZE, kit.tr("potions")) + 8 + HEADER_ICON + PAD_X : 0;
        return Math.max(named ? MIN_LIST_WIDTH : 0, Math.max(rows, header));
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        if (count == 0) {
            return;
        }
        kit.update();
        float opacity = box.opacity();
        if (list) {
            drawList(graphics, view, box, opacity);
            return;
        }
        long now = System.currentTimeMillis();
        for (int row = 0; row < count; row++) {
            float x = box.x() + row % columns * (cardWidth + gap);
            float y = box.y() + row / columns * (cardHeight + gap);
            if (kit.layout() == Style2HudLayout.LEGACY) {
                card(graphics, x, y, texture(view, row), time(view, row), progress(view, row),
                    view.timeBar().on(true), timeAlpha(view, row, 215, now), opacity);
            } else {
                float appear = preview ? 1 : view.appear(order[row], now);
                capsule(graphics, view, row, x, y, opacity * appear, now);
            }
        }
    }

    private void capsule(GuiGraphics graphics, PotionsView view, int row, float x, float y, float opacity, long now) {
        if (opacity <= 0.01f) {
            return;
        }
        kit.clientRect(graphics, ClientTheme.TintedPanel.POTIONS, x, y, cardWidth, cardHeight, opacity);
        HudIconStyle icons = view.icons();
        if (icons == null || icons.visible()) {
            effect(graphics, texture(view, row), x + cardWidth * 0.5f - 6, y + 5, 13, opacity);
        }
        if (view.timeBar().on(true)) {
            float trackHeight = cardHeight - 31;
            float barX = x + (cardWidth - 2) * 0.5f;
            float barY = y + 20;
            Kit.round(graphics, barX, barY, 2, trackHeight, 1, kit.text(54, opacity));
            float filled = trackHeight * progress(view, row);
            boolean harmful = !preview && !view.beneficial(order[row]);
            // Style 8's capsules, as its reference: white for a good effect, red for a harmful one (ADR-0488).
            int tint = kit.layout() == Style2HudLayout.MODERN ? harmful ? 0xFFFF5C5C : 0xFFFFFFFF
                : view.coloredEffects() && harmful ? 0xFFFF5C5C : kit.accent();
            if (filled > 0) {
                Kit.round(graphics, barX, barY + trackHeight - filled, 2, filled, 1, Kit.with(tint, 224, opacity));
            }
        }
        if (kit.layout() == Style2HudLayout.MODERN) {
            // The reference counts seconds with a tenth under a hundred, in the effect's colour.
            String seconds = preview ? time(view, row) : seconds(view.ticksLeft(order[row]));
            boolean harmful = !preview && !view.beneficial(order[row]);
            int color = Kit.with(harmful ? 0xFFFF5C5C : 0xFFFFFFFF, timeAlpha(view, row, 245, now), opacity);
            kit.text(graphics, 6, seconds, x + (cardWidth - kit.width(6, seconds)) * 0.5f, y + cardHeight - 5, color);
            return;
        }
        String time = time(view, row);
        kit.text(graphics, 5, time, x + (cardWidth - kit.width(5, time)) * 0.5f, y + cardHeight - 5,
            kit.text(timeAlpha(view, row, 218, now), opacity));
    }

    private void card(GuiGraphics graphics, float x, float y, Identifier texture, String time, float progress,
                      boolean bar, int timeAlpha, float opacity) {
        kit.clientRect(graphics, ClientTheme.TintedPanel.POTIONS, x, y, CARD_WIDTH, CARD_HEIGHT, opacity);
        effect(graphics, texture, x + CARD_WIDTH / 2 - 6, y + 4, 12, opacity);
        if (bar) {
            float barX = x + CARD_WIDTH / 2 - 1.5f;
            float barY = y + 18;
            Kit.round(graphics, barX, barY, 3, 20, 1, kit.text(55, opacity));
            float fill = 20 * progress;
            Kit.round(graphics, barX, barY + (20 - fill), 3, fill, 1, kit.text(225, opacity));
        }
        kit.text(graphics, 4, time, x + CARD_WIDTH / 2 - kit.width(4, time) / 2, y + 42.5f, kit.text(timeAlpha, opacity));
    }

    private void drawList(GuiGraphics graphics, PotionsView view, HudBox box, float opacity) {
        float x = box.x();
        float y = box.y();
        float width = box.width();
        kit.clientRect(graphics, ClientTheme.TintedPanel.POTIONS, x, y, width, box.height(), opacity);
        // The reference draws the header icon as it is, untinted (white); coloured icons take the accent.
        float header = kit.header(graphics, x, y, width, HEADER, kit.tr("potions"), Kit.POTION, Kit.with(0xFFFFFF, 255, opacity),
            view.showHeader(), view.darkenHeader(), view.icons(), opacity);
        float rowY = y + header + PAD_Y;
        long now = System.currentTimeMillis();
        for (int row = 0; row < count; row++) {
            String time = time(view, row);
            float textY = rowY + ROW / 2 + 2.5f;
            float timeX = x + width - PAD_X - kit.width(SIZE, time);
            float maxName = Math.max(10, timeX - (x + PAD_X) - ICON - NAME_ICON_GAP - ICON_TIME_GAP);
            boolean named = view.showNames();
            String name = named ? kit.trim(name(view, row), maxName, SIZE) : "";
            // Coloured effects: green for good ones, red for bad ones, as the element asks (ADR-0026).
            int nameColor = !preview && view.coloredEffects()
                ? Kit.with(view.beneficial(order[row]) ? 0x55FF55 : 0xFF5555, 220, opacity) : kit.text(220, opacity);
            if (named) {
                kit.text(graphics, SIZE, name, x + PAD_X, textY, nameColor);
            }
            float iconX = Math.min(x + PAD_X + (named ? kit.width(SIZE, name) + NAME_ICON_GAP : 0),
                timeX - ICON_TIME_GAP - ICON);
            effect(graphics, texture(view, row), iconX, rowY + ROW / 2 - ICON / 2f, ICON, opacity);
            kit.text(graphics, SIZE, time, timeX, textY, kit.text(timeAlpha(view, row, 170, now), opacity));
            if (view.timeBar().on(false)) {
                float barWidth = width - PAD_X * 2;
                Kit.round(graphics, x + PAD_X, rowY + ROW - 2, barWidth, 1.2f, 0.6f, kit.text(54, opacity));
                float filled = barWidth * progress(view, row);
                if (filled > 0.6f) {
                    boolean harmful = !preview && !view.beneficial(order[row]);
                    int tint = view.coloredEffects() && harmful ? 0xFFFF5C5C : kit.accent();
                    Kit.round(graphics, x + PAD_X, rowY + ROW - 2, filled, 1.2f, 0.6f, Kit.with(tint, 224, opacity));
                }
            }
            rowY += ROW;
        }
    }

    /** An effect icon at whole units, as the reference blits it from the 18-pixel effect texture. */
    private static void effect(GuiGraphics graphics, Identifier texture, float x, float y, int size, float opacity) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, (int) x, (int) y, 0, 0, size, size, 18, 18, 18, 18,
            Kit.with(0xFFFFFF, 255, opacity));
    }
}
