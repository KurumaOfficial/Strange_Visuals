package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Notifications.Kind;
import dev.kuruma.api.client.Notifications.Notice;
import dev.kuruma.api.client.Notifications.Presentation;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/** The local notification island in the sixth HUD layout. */
final class Style6NotificationsRenderer implements HudRenderer<NotificationsView> {

    private static final GuiTexture BELL = GuiTexture.classpath("/assets/kuruma/textures/hud/bell.png");
    private static final float PADDING = 8;
    private static final float GAP = 5;
    private static final float ICON = 16;
    private static final float TITLE = 8;
    private static final float DETAIL = 7;
    private static final float HEIGHT = 25;
    private static final float DETAIL_HEIGHT = 33;
    private static final float STATUS_HEIGHT = 13;
    private static final float RADIUS = 11;
    private static final float MAX_WIDTH = 236;

    private final Style6Unit unit;
    private final Style6Card colors;
    private final List<Row> rows = new ArrayList<>();

    Style6NotificationsRenderer(ClientTheme theme, Style6Unit unit) {
        this.unit = unit;
        this.colors = new Style6Card(theme);
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        colors.use(1);
        long now = System.currentTimeMillis();
        view.refresh(now);
        rows.clear();
        boolean icon = view.icons().visible();
        float screenWidth = unit.screenWidth();
        float maxWidth = Math.max(0, Math.min(screenWidth - 2 * PADDING, MAX_WIDTH));
        if (view.size() == 0 && box.editing()) {
            rows.add(row(null, view.example().getString(), "", icon, 1, maxWidth));
        }
        for (int index : visibleRows(view, now)) {
            float appear = Math.clamp(view.appear(index, now), 0, 1);
            if (appear <= 0) {
                continue;
            }
            Notice notice = view.notice(index);
            Presentation detail = notice == null ? null : notice.presentation();
            if (detail == null) {
                rows.add(row(null, view.text(index).getString(), "", icon, appear, maxWidth));
            } else {
                rows.add(row(detail.kind(), detail.title().getString(), detail.detail().getString(), icon, appear, maxWidth));
            }
        }
        float width = 0;
        float height = 0;
        float offset = 0;
        for (Row row : rows) {
            width = Math.max(width, row.width());
            height = Math.max(height, offset + row.height());
            offset += (row.height() + GAP) * row.appear();
        }
        box.size(width, height);
        box.pinX((screenWidth - width) / 2);
    }

    /** The latest presentation of each local event wins, even when the feed is sorted by expiry. */
    static List<Integer> visibleRows(NotificationsView view, long now) {
        var latest = new HashMap<String, Integer>();
        for (int i = 0; i < view.size(); i++) {
            Notice notice = view.notice(i);
            if (notice != null && notice.presentation() != null && view.appear(i, now) > 0) {
                Integer previous = latest.get(notice.presentation().key());
                if (previous == null || view.notice(previous).postedAt() <= notice.postedAt()) {
                    latest.put(notice.presentation().key(), i);
                }
            }
        }
        var indices = new ArrayList<Integer>(view.size());
        for (int i = 0; i < view.size(); i++) {
            Notice notice = view.notice(i);
            if (notice == null || notice.presentation() == null
                || Integer.valueOf(i).equals(latest.get(notice.presentation().key()))) {
                indices.add(i);
            }
        }
        return indices;
    }

    private Row row(Kind kind, String title, String detail, boolean icon, float appear, float maxWidth) {
        boolean toggle = kind == Kind.ENABLED || kind == Kind.DISABLED;
        boolean iconShown = icon && !toggle && maxWidth > 2 * PADDING + ICON + GAP;
        float extra = PADDING * 2 + (iconShown ? ICON + GAP : 0);
        float status = toggle ? Fonts.width(colors.medium, DETAIL, detail) + 2 * GAP : 0;
        boolean showStatus = toggle && status + extra + GAP < maxWidth;
        float titleRoom = Math.max(0, maxWidth - extra - (showStatus ? GAP + status : 0));
        title = fit(colors.medium, TITLE, title, titleRoom);
        float titleWidth = Fonts.width(colors.medium, TITLE, title);
        if (showStatus) {
            return new Row(kind, title, detail, false, status, Math.min(maxWidth, extra + titleWidth + GAP + status),
                HEIGHT, appear);
        }
        detail = fit(colors.regular, DETAIL, detail, maxWidth - extra);
        float body = Fonts.width(colors.regular, DETAIL, detail);
        return new Row(kind, title, detail, iconShown, 0, Math.min(maxWidth, extra + Math.max(titleWidth, body)),
            detail.isEmpty() ? HEIGHT : DETAIL_HEIGHT, appear);
    }

    private static String fit(FontFamily family, float size, String text, float room) {
        if (Fonts.width(family, size, text) <= room) {
            return text;
        }
        String ellipsis = "…";
        float limit = room - Fonts.width(family, size, ellipsis);
        if (limit < 0) {
            return "";
        }
        int end = 0;
        while (end < text.length()) {
            int next = text.offsetByCodePoints(end, 1);
            if (Fonts.width(family, size, text.substring(0, next)) > limit) {
                break;
            }
            end = next;
        }
        return text.substring(0, end).stripTrailing() + ellipsis;
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        float center = box.x() + box.width() / 2;
        float y = box.y();
        for (Row row : rows) {
            drawRow(graphics, row, center, y - (1 - row.appear()) * GAP, box.opacity() * row.appear());
            y += (row.height() + GAP) * row.appear();
        }
    }

    private void drawRow(GuiGraphics graphics, Row row, float center, float y, float opacity) {
        if (opacity <= 0 || row.width() <= 2) {
            return;
        }
        float x = center - row.width() / 2;
        float middle = y + row.height() / 2;
        int edge = Argb.fade(colors.line, opacity);
        int top = Argb.fade(colors.top, opacity);
        int bottom = Argb.fade(colors.bottom, opacity);
        Draw.roundRect(graphics, x, y, row.width(), row.height(), RADIUS, edge);
        Draw.gradientRect(graphics, x + 1, y + 1, row.width() - 2, row.height() - 2, RADIUS - 1,
            top, top, bottom, bottom);
        float textX = x + PADDING;
        int accent = accent(row.kind());
        if (row.icon()) {
            icon(graphics, row.kind(), textX, middle, accent, opacity);
            textX += ICON + GAP;
        }
        int titleColor = Argb.fade(colors.title, opacity);
        if (row.statusWidth() > 0) {
            float statusX = x + row.width() - PADDING - row.statusWidth();
            Draw.roundRect(graphics, statusX, middle - STATUS_HEIGHT / 2, row.statusWidth(), STATUS_HEIGHT,
                STATUS_HEIGHT / 2, Argb.fade(Argb.mix(colors.bottom, accent, 0.22f), opacity));
            Draw.centeredText(graphics, colors.medium, DETAIL, row.detail(), statusX + row.statusWidth() / 2,
                centeredY(colors.medium, DETAIL, middle), Argb.fade(Argb.mix(colors.title, accent, 0.35f), opacity));
            Draw.text(graphics, colors.medium, TITLE, row.title(), textX,
                centeredY(colors.medium, TITLE, middle), titleColor);
        } else if (row.detail().isEmpty()) {
            Draw.text(graphics, colors.medium, TITLE, row.title(), textX,
                centeredY(colors.medium, TITLE, middle), titleColor);
        } else {
            Draw.text(graphics, colors.medium, TITLE, row.title(), textX,
                centeredY(colors.medium, TITLE, middle - GAP), titleColor);
            Draw.text(graphics, colors.regular, DETAIL, row.detail(), textX,
                centeredY(colors.regular, DETAIL, middle + GAP), Argb.fade(colors.text, opacity));
        }
    }

    private void icon(GuiGraphics graphics, Kind kind, float x, float centerY, int accent, float opacity) {
        int ink = Argb.fade(Argb.mix(colors.title, accent, 0.43f), opacity);
        Draw.roundRect(graphics, x, centerY - ICON / 2, ICON, ICON, 6,
            Argb.fade(Argb.mix(colors.bottom, accent, 0.22f), opacity));
        if (kind == Kind.WARNING || kind == Kind.EFFECT) {
            Draw.centeredText(graphics, colors.medium, TITLE, kind == Kind.WARNING ? "!" : "−",
                x + ICON / 2, centeredY(colors.medium, TITLE, centerY), ink);
        } else {
            Draw.sprite(graphics, BELL, x + 4, centerY - 4, 8, 8, ink);
        }
    }

    private int accent(Kind kind) {
        if (kind == null) {
            return colors.accentTop;
        }
        return switch (kind) {
            case ENABLED -> 0xFF65D596;
            case DISABLED -> 0xFFEB817E;
            case WARNING -> 0xFFE6AD69;
            case EFFECT -> colors.accentTop;
        };
    }

    private static float centeredY(FontFamily font, float size, float middle) {
        return middle - Fonts.lineHeight(font, size) / 2;
    }

    private record Row(Kind kind, String title, String detail, boolean icon, float statusWidth, float width, float height,
                       float appear) {
    }
}
