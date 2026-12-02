package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/**
 * The frame of style 5's settings sub-screens (ADR-0273): a window 1060 wide near the top of the
 * screen with a top bar - a back button, "Settings / name" and, where it fits, a search field - rows
 * 44 high 8 apart that scroll, and a footer with the action buttons. The framed window and its
 * brackets are the pause menu's. A subclass supplies the rows and the footer buttons.
 *
 * <p>The vanilla screen this one stands in for stays the owner of what happens when the player
 * leaves: closing runs {@code vanilla.onClose()}, which saves the options and goes back to where the
 * player came from; {@code tick} and {@code removed} are forwarded to it.
 */
abstract class Style5ListScreen extends UnitScreen {

    static final float WINDOW_WIDTH = 1060;
    static final float WINDOW_TOP = 130;
    static final float PAD = 22;
    static final float TOP_BAR = 64;
    static final float FOOTER = 64;
    static final float ROW = 44;
    static final float HEADING = 30;
    static final float ROW_TALL = 60;
    static final float GAP = 8;

    /** A small round button at the right end of a row. */
    enum Glyph { UP, DOWN, ADD, REMOVE, RESET, PLAY, EDIT }

    record Chip(Glyph glyph, Runnable press) {
    }

    /**
     * One row. A heading has no background and no action; {@code detail} is right-aligned muted text;
     * {@code selected} gives the accent bar and a tick; {@code detailColor} tints the detail (0 for the
     * muted default); a {@code subtitle} makes the row taller, with a second line under the title.
     */
    record Row(String title, String detail, boolean selected, boolean heading, int detailColor, Runnable click,
               List<Chip> chips, String subtitle) {

        Row(String title, String detail, boolean selected, boolean heading, int detailColor, Runnable click,
            List<Chip> chips) {
            this(title, detail, selected, heading, detailColor, click, chips, "");
        }

        static Row heading(String title) {
            return new Row(title, "", false, true, 0, null, List.of());
        }

        static Row of(String title, String detail, boolean selected, Runnable click) {
            return new Row(title, detail, selected, false, 0, click, List.of());
        }
    }

    /** A footer button; the last one is the primary in the accent. */
    record Action(String label, Runnable press) {
    }

    protected final Screen vanilla;
    protected final LocalizationService lang;
    private final String crumbKey;
    private final List<Row> rows = new ArrayList<>();
    private final List<Style5Kit.Hover> hovers = new ArrayList<>();
    private final List<Style5Kit.Hover> footerHovers = new ArrayList<>();
    private final Style5Kit.Hover backHover = new Style5Kit.Hover();
    private String crumb = "";
    private String settings = "";
    private String searchHint = "";
    private String query = "";
    private boolean searching;
    private boolean dirty = true;
    private float scroll;
    private float maxScroll;
    private float[] rowTops = new float[16];
    private float[] rowLefts = new float[16];
    private float[] rowWidths = new float[16];
    private float contentHeight;

    Style5ListScreen(StartScreenContext context, Screen vanilla, String crumbKey) {
        super(vanilla.getTitle(), context, 1);
        this.vanilla = vanilla;
        this.crumbKey = crumbKey;
        this.lang = context.services().require(LocalizationService.class);
    }

    // --- what a subclass gives -------------------------------------------------------------------

    /** Fills {@code out} with the rows for the search {@code text} (lower case, trimmed; empty for all). */
    protected abstract void build(List<Row> out, String text);

    /** The footer buttons, left to right; the last is the primary. */
    protected abstract List<Action> actions();

    /** Whether the top bar has a search field. */
    protected boolean searchable() {
        return false;
    }

    /** The muted line in the middle of the body while there are no rows (empty for none). */
    protected String emptyText(String search) {
        return "";
    }

    /** How many rows stand side by side (headings always take the whole width). */
    protected int columns() {
        return 1;
    }

    /** Asks for the rows to be built again on the next frame. */
    protected final void refresh() {
        dirty = true;
    }

    /** Whether the subclass has the keyboard (e.g. while it waits for a key to bind). */
    protected boolean capturing() {
        return false;
    }

    // --- screen ----------------------------------------------------------------------------------

    @Override
    protected float guiPerUnit(ClientTheme theme) {
        return height / Style5Kit.DESIGN_HEIGHT;
    }

    @Override
    protected void init() {
        settings = lang.get("startscreen.style5.settings");
        crumb = lang.get(crumbKey);
        searchHint = lang.get("startscreen.style5.search");
        refresh();
    }

    @Override
    public void tick() {
        vanilla.tick();
    }

    @Override
    public void removed() {
        vanilla.removed();
    }

    @Override
    public void onClose() {
        vanilla.onClose();
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (minecraft.level != null) {
            renderBlurredBackground(graphics);
            graphics.fill(0, 0, width, height, 0xB3050807);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (maxScroll > 0) {
            scroll = Mth.clamp(scroll - (float) scrollY * 44, 0, maxScroll);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (searching && searchable() && !capturing()) {
            if (query.length() < 40 && event.isAllowedChatCharacter()) {
                query += event.codepointAsString();
                scroll = 0;
                refresh();
            }
            return true;
        }
        return super.charTyped(event);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (capturing()) {
            return false;
        }
        if (searching && searchable() && event.key() == 259) {
            if (!query.isEmpty()) {
                query = query.substring(0, query.length() - 1);
                scroll = 0;
                refresh();
            }
            return true;
        }
        if (searching && event.isEscape() && !query.isEmpty()) {
            query = "";
            searching = false;
            refresh();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (dirty) {
            rows.clear();
            build(rows, query.trim().toLowerCase(java.util.Locale.ROOT));
            dirty = false;
            while (hovers.size() < rows.size()) {
                hovers.add(new Style5Kit.Hover());
            }
        }
        beginUnits(graphics, mouseX, mouseY);
        long now = System.currentTimeMillis();
        if (minecraft.level == null) {
            Style5Kit.backdrop(graphics, wide, high);
        }
        float w = Math.min(WINDOW_WIDTH, wide - 80);
        float x = (wide - w) / 2;
        float y = WINDOW_TOP * Math.min(1, high / Style5Kit.DESIGN_HEIGHT);
        layout(w - 2 * PAD);
        float maxHeight = high - y - 74;
        float h = Math.min(TOP_BAR + contentHeight + FOOTER, Math.max(TOP_BAR + 2 * ROW + FOOTER, maxHeight));
        Style5Kit.window(graphics, x, y, w, h);
        topBar(graphics, x, y, w, now);
        Draw.rect(graphics, x, y + TOP_BAR - 1, w, 1, 0x12FFFFFF);
        float bodyTop = y + TOP_BAR;
        float bodyHeight = h - TOP_BAR - FOOTER;
        body(graphics, x, bodyTop, w, bodyHeight, now);
        float footerTop = y + h - FOOTER;
        Draw.rect(graphics, x, footerTop, w, 1, 0x12FFFFFF);
        footer(graphics, x, footerTop, w, now);
        Style5Kit.brackets(graphics, x, y, w, h);
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private static float rowHeight(Row row) {
        return row.heading ? HEADING : row.subtitle.isEmpty() ? ROW : ROW_TALL;
    }

    /** Places every row in a column grid below the body's top: tops, lefts and widths, and the content height. */
    private void layout(float inner) {
        if (rowTops.length < rows.size()) {
            rowTops = new float[rows.size()];
            rowLefts = new float[rows.size()];
            rowWidths = new float[rows.size()];
        }
        int columns = Math.max(1, columns());
        float cell = (inner - (columns - 1) * GAP) / columns;
        float y = 18;
        int column = 0;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (row.heading) {
                if (column != 0) {
                    y += ROW + GAP;
                    column = 0;
                }
                rowTops[i] = y;
                rowLefts[i] = 0;
                rowWidths[i] = inner;
                y += HEADING + GAP;
            } else {
                rowTops[i] = y;
                rowLefts[i] = column * (cell + GAP);
                rowWidths[i] = cell;
                column++;
                if (column == columns) {
                    column = 0;
                    y += rowHeight(row) + GAP;
                }
            }
        }
        if (column != 0) {
            y += ROW + GAP;
        }
        contentHeight = y + 10;
    }

    private void topBar(GuiGraphics graphics, float x, float y, float w, long now) {
        float middle = y + TOP_BAR / 2;
        float side = 36;
        float backX = x + PAD;
        float backY = middle - side / 2;
        boolean overBack = over(backX, backY, side, side);
        float hover = backHover.update(overBack, now);
        Style5Kit.material(graphics, backX, backY - hover, side, side, Style5Kit.BUTTON_RADIUS, hover, false);
        int arrow = Argb.mix(Style5Kit.MUTED, Style5Kit.TEXT2, hover);
        float cx = backX + side / 2 - hover * 0;
        float cy = backY - hover + side / 2;
        Draw.line(graphics, cx + 3, cy - 6, cx - 3, cy, 2, arrow);
        Draw.line(graphics, cx - 3, cy, cx + 3, cy + 6, 2, arrow);
        region(backX, backY, side, side, this::onClose);
        if (overBack) {
            point();
        }
        float pen = backX + side + 16;
        float small = 13;
        Draw.text(graphics, FontFamily.INTER_MEDIUM, small, settings, pen,
            middle - Fonts.lineHeight(FontFamily.INTER_MEDIUM, small) / 2, Style5Kit.MUTED2);
        pen += Fonts.width(FontFamily.INTER_MEDIUM, small, settings) + 8;
        Draw.text(graphics, FontFamily.INTER_MEDIUM, small, "/", pen,
            middle - Fonts.lineHeight(FontFamily.INTER_MEDIUM, small) / 2, Style5Kit.MUTED4);
        pen += Fonts.width(FontFamily.INTER_MEDIUM, small, "/") + 8;
        Draw.text(graphics, FontFamily.INTER_BOLD, 17, crumb, pen,
            middle - Fonts.lineHeight(FontFamily.INTER_BOLD, 17) / 2, Style5Kit.TEXT);
        if (searchable()) {
            float fieldW = 250;
            float fieldH = 36;
            float fieldX = x + w - PAD - fieldW;
            float fieldY = middle - fieldH / 2;
            boolean overField = over(fieldX, fieldY, fieldW, fieldH);
            Style5Kit.material(graphics, fieldX, fieldY, fieldW, fieldH, Style5Kit.BUTTON_RADIUS,
                searching || overField ? 1 : 0, false);
            float textY = fieldY + (fieldH - Fonts.lineHeight(FontFamily.INTER_MEDIUM, 12.5f)) / 2;
            float textX = fieldX + 16;
            if (query.isEmpty()) {
                Draw.text(graphics, FontFamily.INTER_MEDIUM, 12.5f, searchHint, textX, textY, Style5Kit.MUTED3);
            } else {
                Draw.text(graphics, FontFamily.INTER_MEDIUM, 12.5f, query, textX, textY, Style5Kit.TEXT2);
            }
            if (searching && (System.currentTimeMillis() / 500) % 2 == 0) {
                float caret = textX + (query.isEmpty() ? 0 : Fonts.width(FontFamily.INTER_MEDIUM, 12.5f, query)) + 1;
                Draw.rect(graphics, caret, fieldY + 10, 1, fieldH - 20, Style5Kit.TEXT2);
            }
            region(fieldX, fieldY, fieldW, fieldH, () -> searching = true);
            if (overField) {
                point();
            }
        }
    }

    private void body(GuiGraphics graphics, float x, float top, float w, float height, long now) {
        float inner = w - 2 * PAD - 10;
        layout(inner);
        maxScroll = Math.max(0, contentHeight - height);
        scroll = Mth.clamp(scroll, 0, maxScroll);
        graphics.enableScissor((int) Math.floor(x), (int) Math.floor(top), (int) Math.ceil(x + w), (int) Math.ceil(top + height));
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float rowH = rowHeight(row);
            float rowY = top + rowTops[i] - scroll;
            if (rowY + rowH > top && rowY < top + height) {
                drawRow(graphics, row, hovers.get(i), x + PAD + rowLefts[i], rowY, rowWidths[i], rowH, top, height, now);
            }
        }
        graphics.disableScissor();
        String empty = rows.isEmpty() ? emptyText(query.trim()) : "";
        if (!empty.isEmpty()) {
            float size = 14;
            float width = Fonts.width(FontFamily.INTER_MEDIUM, size, empty);
            Draw.text(graphics, FontFamily.INTER_MEDIUM, size, empty, x + (w - width) / 2,
                top + (height - Fonts.lineHeight(FontFamily.INTER_MEDIUM, size)) / 2, Style5Kit.MUTED2);
        }
        if (maxScroll > 0) {
            float track = height - 36;
            float thumb = Math.max(30, track * height / contentHeight);
            float thumbY = top + 18 + (track - thumb) * (scroll / maxScroll);
            Draw.roundRect(graphics, x + w - PAD + 2, top + 18, 3, track, 1.5f, 0x0DFFFFFF);
            Draw.roundRect(graphics, x + w - PAD + 2, thumbY, 3, thumb, 1.5f, Argb.fade(Style5Kit.ACCENT, 0.6f));
        }
    }

    private void drawRow(GuiGraphics graphics, Row row, Style5Kit.Hover hoverState, float x, float y, float w, float h,
                         float bodyTop, float bodyHeight, long now) {
        if (row.heading) {
            Draw.text(graphics, FontFamily.INTER_BOLD, 10.5f, row.title.toUpperCase(java.util.Locale.ROOT), x + 4,
                y + (h - Fonts.lineHeight(FontFamily.INTER_BOLD, 10.5f)) / 2 + 4, Style5Kit.MUTED2);
            return;
        }
        boolean inBody = pointerY >= bodyTop && pointerY <= bodyTop + bodyHeight;
        boolean over = inBody && over(x, y, w, h);
        float hover = hoverState.update(over, now);
        Style5Kit.material(graphics, x, y - hover, w, h, Style5Kit.BUTTON_RADIUS, hover, false);
        float top = y - hover;
        if (row.selected) {
            Draw.roundRect(graphics, x, top + 8, 3, h - 16, 1.5f, Style5Kit.ACCENT);
        }
        float size = 13;
        boolean tall = !row.subtitle.isEmpty();
        float textY = tall ? top + 11 : top + (h - Fonts.lineHeight(FontFamily.INTER_MEDIUM, size)) / 2;
        float right = x + w - 16;
        List<Chip> chips = row.chips;
        for (int c = chips.size() - 1; c >= 0; c--) {
            Chip chip = chips.get(c);
            float s = 28;
            float chipX = right - s;
            float chipY = top + (h - s) / 2;
            boolean overChip = inBody && over(chipX, chipY, s, s);
            Style5Kit.material(graphics, chipX, chipY, s, s, 7, overChip ? 1 : 0, chip.glyph == Glyph.REMOVE);
            glyph(graphics, chip.glyph, chipX + s / 2, chipY + s / 2,
                overChip ? Style5Kit.TEXT : Style5Kit.MUTED);
            if (inBody) {
                region(chipX, chipY, s, s, chip.press);
            }
            if (overChip) {
                point();
            }
            right = chipX - 8;
        }
        if (row.selected) {
            float cx = right - 8;
            float cy = top + h / 2;
            Draw.line(graphics, cx - 5, cy, cx - 1.5f, cy + 4, 2, Style5Kit.ACCENT);
            Draw.line(graphics, cx - 1.5f, cy + 4, cx + 5, cy - 4, 2, Style5Kit.ACCENT);
            right -= 24;
        }
        if (!row.detail.isEmpty()) {
            int color = row.detailColor != 0 ? row.detailColor : Style5Kit.MUTED;
            CharSequence detail = fit(FontFamily.INTER_MEDIUM, 12, row.detail, w * 0.4f);
            float detailWidth = Fonts.width(FontFamily.INTER_MEDIUM, 12, detail);
            Draw.text(graphics, FontFamily.INTER_MEDIUM, 12, detail, right - detailWidth,
                top + (h - Fonts.lineHeight(FontFamily.INTER_MEDIUM, 12)) / 2, color);
            right -= detailWidth + 12;
        }
        graphics.enableScissor((int) Math.floor(Math.max(x, 0)), (int) Math.floor(Math.max(y, bodyTop)),
            (int) Math.ceil(right), (int) Math.ceil(Math.min(y + h, bodyTop + bodyHeight)));
        Draw.text(graphics, FontFamily.INTER_MEDIUM, size, row.title, x + 18, textY,
            Argb.mix(Style5Kit.TEXT3, Style5Kit.TEXT, hover));
        if (tall) {
            Draw.text(graphics, FontFamily.INTER_MEDIUM, 11.5f, row.subtitle, x + 18,
                top + h - 11 - Fonts.lineHeight(FontFamily.INTER_MEDIUM, 11.5f), Style5Kit.MUTED2);
        }
        graphics.disableScissor();
        if (row.click != null && inBody) {
            region(x, y, Math.max(0, right - x), h, row.click);
            if (over) {
                point();
            }
        }
    }

    /** A 14-unit symbol drawn with lines, centred on ({@code cx}, {@code cy}). */
    private static void glyph(GuiGraphics graphics, Glyph glyph, float cx, float cy, int color) {
        switch (glyph) {
            case UP -> {
                Draw.line(graphics, cx - 5, cy + 2.5f, cx, cy - 3, 2, color);
                Draw.line(graphics, cx, cy - 3, cx + 5, cy + 2.5f, 2, color);
            }
            case DOWN -> {
                Draw.line(graphics, cx - 5, cy - 2.5f, cx, cy + 3, 2, color);
                Draw.line(graphics, cx, cy + 3, cx + 5, cy - 2.5f, 2, color);
            }
            case ADD -> {
                Draw.line(graphics, cx - 5, cy, cx + 5, cy, 2, color);
                Draw.line(graphics, cx, cy - 5, cx, cy + 5, 2, color);
            }
            case REMOVE -> {
                Draw.line(graphics, cx - 4, cy - 4, cx + 4, cy + 4, 2, color);
                Draw.line(graphics, cx - 4, cy + 4, cx + 4, cy - 4, 2, color);
            }
            case PLAY -> {
                Draw.line(graphics, cx - 3, cy - 5, cx - 3, cy + 5, 2, color);
                Draw.line(graphics, cx - 3, cy - 5, cx + 5, cy, 2, color);
                Draw.line(graphics, cx - 3, cy + 5, cx + 5, cy, 2, color);
            }
            case EDIT -> {
                Draw.line(graphics, cx - 5, cy + 5, cx + 4, cy - 4, 2.4f, color);
                Draw.line(graphics, cx - 5, cy + 5, cx - 5, cy + 2, 2, color);
            }
            case RESET -> {
                Draw.line(graphics, cx - 5, cy + 3, cx - 5, cy - 3, 2, color);
                Draw.line(graphics, cx - 5, cy - 3, cx + 5, cy - 3, 2, color);
                Draw.line(graphics, cx + 5, cy - 3, cx + 5, cy + 3, 2, color);
            }
        }
    }

    private void footer(GuiGraphics graphics, float x, float top, float w, long now) {
        List<Action> actions = actions();
        while (footerHovers.size() < actions.size()) {
            footerHovers.add(new Style5Kit.Hover());
        }
        float buttonH = 40;
        float buttonY = top + (FOOTER - buttonH) / 2;
        float right = x + w - PAD;
        for (int i = actions.size() - 1; i >= 0; i--) {
            Action action = actions.get(i);
            boolean primary = i == actions.size() - 1;
            float width = Math.max(110, Fonts.width(FontFamily.INTER_BOLD, 12.5f, action.label) + 44);
            float bx = right - width;
            boolean over = over(bx, buttonY, width, buttonH);
            float hover = footerHovers.get(i).update(over, now);
            Style5Kit.textButton(graphics, bx, buttonY, width, buttonH, primary, action.label, hover, false);
            region(bx, buttonY, width, buttonH, action.press);
            if (over) {
                point();
            }
            right = bx - 10;
        }
    }

    /** {@code text} cut with an ellipsis to fit {@code limit} units, between characters and not inside an emoji. */
    static CharSequence fit(FontFamily face, float size, String text, float limit) {
        if (Fonts.width(face, size, text) <= limit) {
            return text;
        }
        int end = text.length();
        while (end > 1 && Fonts.width(face, size, text.substring(0, end) + "...") > limit) {
            end = text.offsetByCodePoints(end, -1);
        }
        return text.substring(0, end) + "...";
    }

    /** The translated {@code key} of the game, for the labels the game already has. */
    protected static String game(String key) {
        return Component.translatable(key).getString();
    }
}
