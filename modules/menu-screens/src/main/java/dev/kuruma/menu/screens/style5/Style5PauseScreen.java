package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.PausePanelHost;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.PauseModButtons;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.achievement.StatsScreen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;

/**
 * Style 5's pause menu (ADR-0188): a framed window 440 wide over the dimmed scene, a little above
 * the middle - "Menu" with the server's name, a dot and the latency in its top bar; back to the game
 * across the width in the accent; the sections two to a row (options, advancements, statistics and
 * the buttons other mods add, an odd last one across the width); a rule; and leaving. Section rows
 * are 44 high, 8 apart. The client's cosmetic panel stands on the right as on vanilla's pause menu,
 * and the window moves to the middle of what is left.
 *
 * <p>Departures: the reference collects every button of vanilla's menu; here vanilla's own
 * sections are named and the others come from {@link PauseModButtons}. Its account tile and its
 * window scroll are left out.
 */
final class Style5PauseScreen extends UnitScreen implements PausePanelHost {

    private static final float WIDTH = 440;
    private static final float PAD = 22;
    private static final float TOP_BAR = 56;
    private static final float ROW = 44;
    private static final float GAP = 8;

    private final LocalizationService lang;
    private final List<String> labels = new ArrayList<>();
    private final List<Runnable> actions = new ArrayList<>();
    private final List<Style5Kit.Hover> hovers = new ArrayList<>();
    private final Style5Kit.Hover back = new Style5Kit.Hover();
    private final Style5Kit.Hover leave = new Style5Kit.Hover();
    private AbstractWidget panel;
    private float centreGui = -1;
    private String title = "";
    private String backLabel = "";
    private String leaveLabel = "";
    private String server = "";
    private final StringBuilder latency = new StringBuilder(8);

    Style5PauseScreen(StartScreenContext context) {
        super(Component.translatable("menu.game"), context, 1);
        lang = context.services().require(LocalizationService.class);
    }

    @Override
    protected float guiPerUnit(ClientTheme theme) {
        return height / Style5Kit.DESIGN_HEIGHT;
    }

    @Override
    protected void init() {
        panel = null;
        centreGui = -1;
        title = lang.get("startscreen.style5.pause.title");
        backLabel = Component.translatable("menu.returnToGame").getString();
        boolean local = minecraft.isLocalServer();
        leaveLabel = Component.translatable(local ? "menu.returnToMenu" : "menu.disconnect").getString();
        ServerData data = minecraft.getCurrentServer();
        server = local || data == null ? lang.get("startscreen.style5.pause.singleplayer") : data.name;
        labels.clear();
        actions.clear();
        labels.add(Component.translatable("menu.options").getString());
        actions.add(() -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)));
        labels.add(Component.translatable("gui.advancements").getString());
        actions.add(() -> minecraft.setScreen(new AdvancementsScreen(minecraft.player.connection.getAdvancements(), this)));
        labels.add(Component.translatable("gui.stats").getString());
        actions.add(() -> minecraft.setScreen(new StatsScreen(this, minecraft.player.getStats())));
        for (PauseModButtons.Entry entry : PauseModButtons.collect(width, height, Set.of(leaveLabel))) {
            labels.add(entry.label());
            actions.add(entry.press());
        }
        while (hovers.size() < labels.size()) {
            hovers.add(new Style5Kit.Hover());
        }
    }

    @Override
    public void showPanel(AbstractWidget widget, int centreX) {
        if (panel != null) {
            removeWidget(panel);
        }
        panel = addRenderableWidget(widget);
        centreGui = centreX;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBlurredBackground(graphics);
        graphics.fill(0, 0, width, height, 0x99050807);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        beginUnits(graphics, mouseX, mouseY);
        long now = System.currentTimeMillis();
        int rows = (labels.size() + 1) / 2;
        float sections = rows == 0 ? 0 : rows * ROW + (rows - 1) * GAP;
        float h = TOP_BAR + 18 + ROW + GAP + sections + 2 * 6 + 1 + GAP + ROW + 20;
        float centre = centreGui < 0 ? wide / 2 : centreGui / unit;
        float x = centre - WIDTH / 2;
        float y = high / 2 - h * 0.53f;
        Style5Kit.window(graphics, x, y, WIDTH, h);
        topBar(graphics, x, y);
        Draw.rect(graphics, x, y + TOP_BAR - 1, WIDTH, 1, 0x12FFFFFF);
        float row = y + TOP_BAR + 18;
        float inner = WIDTH - 2 * PAD;
        boolean overBack = over(x + PAD, row, inner, ROW);
        Style5Kit.button(graphics, x + PAD, row, inner, ROW, true, Style5Kit.PLAYERS, backLabel, Style5Kit.INK,
            back.update(overBack, now), true, false);
        region(x + PAD, row, inner, ROW, this::onClose);
        pointIf(overBack);
        row += ROW + GAP;
        float half = (inner - GAP) / 2;
        for (int i = 0; i < labels.size(); i++) {
            boolean wideTile = i == labels.size() - 1 && labels.size() % 2 == 1;
            float tileX = x + PAD + (i % 2) * (half + GAP);
            float tileY = row + (i / 2) * (ROW + GAP);
            float tileW = wideTile ? inner : half;
            boolean over = over(tileX, tileY, tileW, ROW);
            pointIf(over);
            float hover = hovers.get(i).update(over, now);
            Style5Kit.material(graphics, tileX, tileY - hover, tileW, ROW, Style5Kit.BUTTON_RADIUS, hover, false);
            float size = 12.5f;
            Draw.text(graphics, FontFamily.INTER_MEDIUM, size, labels.get(i), tileX + 16,
                tileY - hover + (ROW - Fonts.lineHeight(FontFamily.INTER_MEDIUM, size)) / 2,
                Argb.mix(Style5Kit.TEXT3, Style5Kit.TEXT, hover));
            region(tileX, tileY, tileW, ROW, actions.get(i));
        }
        row += sections + 6;
        Draw.rect(graphics, x + PAD, row, inner, 1, 0x12FFFFFF);
        row += 1 + GAP;
        boolean overLeave = over(x + PAD, row, inner, ROW);
        pointIf(overLeave);
        Style5Kit.button(graphics, x + PAD, row, inner, ROW, false, Style5Kit.POWER, leaveLabel, Style5Kit.DANGER,
            leave.update(overLeave, now), true, true);
        region(x + PAD, row, inner, ROW, () -> context.leave(this));
        Style5Kit.brackets(graphics, x, y, WIDTH, h);
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void pointIf(boolean over) {
        if (over) {
            point();
        }
    }

    /** "Menu" on the left; the server's name, a glowing dot and the latency on the right. */
    private void topBar(GuiGraphics graphics, float x, float y) {
        float middle = y + TOP_BAR / 2;
        float titleSize = 17;
        Draw.text(graphics, FontFamily.INTER_BOLD, titleSize, title, x + PAD,
            middle - Fonts.lineHeight(FontFamily.INTER_BOLD, titleSize) / 2, Style5Kit.TEXT);
        boolean local = minecraft.isLocalServer();
        float right = x + WIDTH - PAD;
        latency.setLength(0);
        if (!local && minecraft.player != null && minecraft.getConnection() != null) {
            PlayerInfo info = minecraft.getConnection().getPlayerInfo(minecraft.player.getUUID());
            latency.append(info == null ? 0 : info.getLatency()).append(' ').append(lang.get("startscreen.style5.pause.ms"));
            float latencyWidth = Fonts.width(FontFamily.INTER_MEDIUM, 10, latency);
            Draw.text(graphics, FontFamily.INTER_MEDIUM, 10, latency, right - latencyWidth,
                middle - Fonts.lineHeight(FontFamily.INTER_MEDIUM, 10) / 2, Style5Kit.MUTED3);
            right -= latencyWidth + 8;
        }
        float size = 9.5f;
        float nameWidth = Fonts.width(FontFamily.INTER_BOLD, size, server);
        float limit = right - (x + PAD + Fonts.width(FontFamily.INTER_BOLD, titleSize, title) + 12) - (local ? 0 : 14);
        float shown = Math.min(nameWidth, Math.max(0, limit));
        boolean clipped = shown < nameWidth;
        if (clipped) {
            // The pose's scale applies to the clip too: it is given in units.
            graphics.enableScissor((int) Math.floor(right - shown), (int) Math.floor(y), (int) Math.ceil(right),
                (int) Math.ceil(y + TOP_BAR));
        }
        Draw.text(graphics, FontFamily.INTER_BOLD, size, server, right - nameWidth,
            middle - Fonts.lineHeight(FontFamily.INTER_BOLD, size) / 2, Style5Kit.TEXT3);
        if (clipped) {
            graphics.disableScissor();
        }
        if (!local) {
            float dotX = right - shown - 11;
            Draw.glowDot(graphics, dotX + 3, middle, 5, Argb.fade(Style5Kit.ACCENT, 0.5f));
            Draw.roundRect(graphics, dotX, middle - 3, 6, 6, 3, Style5Kit.ACCENT);
        }
    }
}
