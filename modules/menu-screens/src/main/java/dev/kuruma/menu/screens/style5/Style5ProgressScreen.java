package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/**
 * Style 5's connecting and loading screens (ADR-0277): a card 420 wide on the dimmed scene, or on the main
 * menu's art before a world exists - a spinner, the title, the server's name and address, a bar and the
 * stage; while connecting, a Cancel button too. Connecting shows a bar that runs to and fro and the
 * game's own status text; loading fills the bar with the server's progress, or runs it while there is none.
 *
 * <p>Vanilla's screen stays the one that connects, loads, ticks and cancels: this screen draws, and
 * forwards {@code init}, {@code tick} and {@code removed} to it. Cancel is the press of vanilla's Cancel
 * button; the screen has no other way out, as vanilla's has none.
 */
final class Style5ProgressScreen extends UnitScreen {

    enum Kind { CONNECT, LOADING }

    private static final float CARD_WIDTH = 420;
    private static final float PAD = 28;

    private final Kind kind;
    private final Screen vanilla;
    private final LocalizationService lang;
    private final Style5Kit.Hover cancelHover = new Style5Kit.Hover();
    private float smoothed;
    private String title = "";
    private String cancel = "";

    Style5ProgressScreen(StartScreenContext context, Screen vanilla, Kind kind) {
        super(vanilla.getTitle(), context, 1);
        this.vanilla = vanilla;
        this.kind = kind;
        this.lang = context.services().require(LocalizationService.class);
    }

    @Override
    protected float guiPerUnit(ClientTheme theme) {
        return height / Style5Kit.DESIGN_HEIGHT;
    }

    @Override
    protected void init() {
        vanilla.init(width, height);
        title = lang.get(kind == Kind.CONNECT ? "startscreen.style5.connect.title" : "startscreen.style5.loading.title");
        cancel = CommonComponents.GUI_CANCEL.getString();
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
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return vanilla.isPauseScreen();
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (minecraft.level != null) {
            renderBlurredBackground(graphics);
            graphics.fill(0, 0, width, height, 0xB3050807);
        }
    }

    /** Presses vanilla's Cancel button. */
    private void cancelConnection() {
        for (GuiEventListener child : vanilla.children()) {
            if (child instanceof Button button) {
                button.onPress(new MouseButtonInfo(0, 0));
                return;
            }
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        beginUnits(graphics, mouseX, mouseY);
        long clock = System.currentTimeMillis();
        if (minecraft.level == null) {
            Style5Kit.backdrop(graphics, wide, high);
        }
        boolean withCancel = kind == Kind.CONNECT;
        float[] box = cardBox(wide, high, withCancel);
        float h = box[3];
        float x = box[0];
        float y = box[1];
        Style5Kit.window(graphics, x, y, box[2], h);
        float centre = x + box[2] * 0.5f;
        float pen = y + 30 + 44 + 18;
        spinner(graphics, centre, y + 52, clock);
        float titleSize = 16;
        Draw.text(graphics, FontFamily.INTER_BOLD, titleSize, title, centre - Fonts.width(FontFamily.INTER_BOLD, titleSize, title) / 2,
            pen, Style5Kit.TEXT);
        pen += Fonts.lineHeight(FontFamily.INTER_BOLD, titleSize) + 9;
        pen += target(graphics, centre, pen) + 20;
        float barWidth = CARD_WIDTH - 2 * PAD;
        float barX = centre - barWidth / 2;
        Draw.roundRect(graphics, barX, pen, barWidth, 3, 1.5f, 0x14FFFFFF);
        float progress = progress();
        if (progress >= 0) {
            smoothed += (progress - smoothed) * 0.12f;
            float filled = Math.max(3, barWidth * Mth.clamp(smoothed, 0, 1));
            Draw.glow(graphics, barX, pen, filled, 3, 1.5f, 3, 0x66_7EDFB4, 0x66_7EDFB4, 0x66_7EDFB4, 0x66_7EDFB4);
            Draw.roundRect(graphics, barX, pen, filled, 3, 1.5f, Style5Kit.ACCENT);
        } else {
            float segment = barWidth * 0.38f;
            double sweep = Math.abs(Math.sin(clock / 1400.0 * Math.PI));
            float segmentX = barX + (barWidth - segment) * (float) (sweep * sweep * (3 - 2 * sweep));
            Draw.glow(graphics, segmentX, pen, segment, 3, 1.5f, 3, 0x66_7EDFB4, 0x66_7EDFB4, 0x66_7EDFB4, 0x66_7EDFB4);
            Draw.roundRect(graphics, segmentX, pen, segment, 3, 1.5f, Style5Kit.ACCENT);
        }
        pen += 3 + 9;
        String stage = stage();
        float stageSize = 12;
        CharSequence fitted = Style5ListScreen.fit(FontFamily.INTER_MEDIUM, stageSize, stage, barWidth);
        Draw.text(graphics, FontFamily.INTER_MEDIUM, stageSize, fitted,
            centre - Fonts.width(FontFamily.INTER_MEDIUM, stageSize, fitted) / 2, pen, Style5Kit.MUTED2);
        pen += Fonts.lineHeight(FontFamily.INTER_MEDIUM, stageSize) + 20;
        if (withCancel) {
            float buttonH = 42;
            boolean over = over(x + PAD, pen, barWidth, buttonH);
            float hover = cancelHover.update(over, clock);
            Style5Kit.material(graphics, x + PAD, pen - hover, barWidth, buttonH, Style5Kit.BUTTON_RADIUS, hover, true);
            float size = 12.5f;
            float content = 14 + 9 + Fonts.width(FontFamily.INTER_MEDIUM, size, cancel);
            float left = x + PAD + (barWidth - content) / 2;
            float middle = pen - hover + buttonH / 2;
            Draw.line(graphics, left + 3, middle - 4, left + 11, middle + 4, 1.6f, Style5Kit.MUTED);
            Draw.line(graphics, left + 3, middle + 4, left + 11, middle - 4, 1.6f, Style5Kit.MUTED);
            Draw.text(graphics, FontFamily.INTER_MEDIUM, size, cancel, left + 23,
                middle - Fonts.lineHeight(FontFamily.INTER_MEDIUM, size) / 2, Style5Kit.TEXT2);
            region(x + PAD, pen, barWidth, buttonH, this::cancelConnection);
            if (over) {
                point();
            }
        }
        Style5Kit.brackets(graphics, x, y, CARD_WIDTH, h);
        endUnits(graphics);
    }

    /** The server's name and address on one line, centred; returns its height. */
    private float target(GuiGraphics graphics, float centre, float top) {
        ServerData server = minecraft.getCurrentServer();
        // While connecting, the game has not yet named the server (a direct connection never does).
        String name = server != null ? server.name : kind == Kind.CONNECT ? "" : lang.get("startscreen.style5.pause.singleplayer");
        String address = server == null || server.isLan() ? "" : server.ip;
        float nameSize = 12;
        float limit = CARD_WIDTH - 2 * PAD;
        boolean withAddress = !address.isEmpty() && !name.toLowerCase(java.util.Locale.ROOT).contains(address.toLowerCase(java.util.Locale.ROOT));
        float addressWidth = withAddress ? Fonts.width(FontFamily.INTER_MEDIUM, 12.5f, address) : 0;
        float dot = withAddress ? 10 : 0;
        CharSequence shown = Style5ListScreen.fit(FontFamily.INTER_BOLD, nameSize, name, limit - dot - addressWidth);
        float rowWidth = Fonts.width(FontFamily.INTER_BOLD, nameSize, shown) + dot + addressWidth;
        float pen = centre - rowWidth / 2;
        Draw.text(graphics, FontFamily.INTER_BOLD, nameSize, shown, pen, top, Style5Kit.TEXT3);
        if (withAddress) {
            pen += Fonts.width(FontFamily.INTER_BOLD, nameSize, shown) + dot / 2 - 1;
            Draw.roundRect(graphics, pen, top + Fonts.lineHeight(FontFamily.INTER_BOLD, nameSize) / 2 - 1.5f, 3, 3, 1.5f,
                Style5Kit.MUTED4);
            pen += dot / 2 + 1;
            Draw.text(graphics, FontFamily.INTER_MEDIUM, 12.5f, address, pen, top, Style5Kit.MUTED2);
        }
        return Fonts.lineHeight(FontFamily.INTER_BOLD, nameSize);
    }

    /** What stage the screen is at, in the game's own words where it has them. */
    private String stage() {
        if (kind == Kind.CONNECT) {
            Component status = ((ConnectScreen) vanilla).status;
            return status == null ? "" : status.getString();
        }
        LevelLoadTracker tracker = ((LevelLoadingScreen) vanilla).loadTracker;
        if (tracker != null && tracker.hasProgress()) {
            return Component.translatable("multiplayer.downloadingTerrain").getString() + "  "
                + Math.round(Mth.clamp(tracker.serverProgress(), 0, 1) * 100) + "%";
        }
        return Component.translatable("multiplayer.downloadingTerrain").getString();
    }

    /** The loading progress from 0 to 1, or -1 when there is none to show. */
    private float progress() {
        if (kind != Kind.LOADING) {
            return -1;
        }
        LevelLoadTracker tracker = ((LevelLoadingScreen) vanilla).loadTracker;
        return tracker != null && tracker.hasProgress() ? tracker.serverProgress() : -1;
    }

    /** A ring with an accent arc of about 110 degrees going round it. */
    /** The card's left, top, width and height on a screen of {@code wide} by {@code high}. */
    private static float[] cardBox(float wide, float high, boolean tall) {
        float h = tall ? 268 : 206;
        return new float[] {(wide - CARD_WIDTH) / 2, high / 2 - h * 0.54f, CARD_WIDTH, h};
    }

    private static void spinner(GuiGraphics graphics, float cx, float cy, long now) {
        float radius = 18;
        float thick = 3;
        int ring = 0x17FFFFFF;
        int steps = 48;
        for (int i = 0; i < steps; i++) {
            double a0 = Math.PI * 2 * i / steps;
            double a1 = Math.PI * 2 * (i + 1) / steps;
            Draw.line(graphics, cx + (float) Math.cos(a0) * radius, cy + (float) Math.sin(a0) * radius,
                cx + (float) Math.cos(a1) * radius, cy + (float) Math.sin(a1) * radius, thick, ring);
        }
        double base = Math.toRadians((now % 1100) / 1100.0 * 360);
        double span = Math.toRadians(110);
        int arc = 22;
        for (int i = 0; i < arc; i++) {
            double a0 = base + span * i / arc;
            double a1 = base + span * (i + 1) / arc;
            float fade = 0.35f + 0.65f * (i / (float) arc);
            Draw.line(graphics, cx + (float) Math.cos(a0) * radius, cy + (float) Math.sin(a0) * radius,
                cx + (float) Math.cos(a1) * radius, cy + (float) Math.sin(a1) * radius, thick, Argb.fade(Style5Kit.ACCENT, fade));
        }
        Draw.roundRect(graphics, cx - 2, cy - 2, 4, 4, 2, Argb.fade(Style5Kit.ACCENT, 0.9f));
    }
}
