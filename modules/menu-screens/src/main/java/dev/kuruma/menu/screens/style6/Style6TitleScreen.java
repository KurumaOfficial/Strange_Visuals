package dev.kuruma.menu.screens.style6;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.MovingBackground;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.FrameTexture;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

/**
 * Style 6's main menu (ADR-0172): the chosen moving background under a
 * dark veil, the client mark and name over two wide buttons 256 by 24 (singleplayer, multiplayer)
 * and a row of square buttons 24 by 24 (options, language, mods folder, quit), the player's name in
 * the top left, the theme picker and the switch to vanilla's menu in the top right and the version in
 * the bottom left. The background fades in over 0.4 s once it is ready and crossfades over 0.35 s
 * when another is chosen.
 *
 * <p>Departures: the reference's store button, gift, balance and account manager use its own
 * service and accounts and are left out (the account chip shows the name only), so the menu has
 * two wide buttons and four square ones; its logo glyph is the client mark.
 */
final class Style6TitleScreen extends UnitScreen {

    private static final String STYLE = "style6";
    private static final float WIDE = 256;

    private final LocalizationService lang;
    private final ClientBranding branding;
    private final Style6Look look = new Style6Look();
    private final Style6ThemePicker picker;
    private final Style6Kit.Hover[] wideHovers = {new Style6Kit.Hover(), new Style6Kit.Hover()};
    private final Style6Kit.Hover[] squareHovers = {new Style6Kit.Hover(), new Style6Kit.Hover(), new Style6Kit.Hover(),
        new Style6Kit.Hover()};
    private final Style6Kit.Hover themes = new Style6Kit.Hover();
    private final Style6Kit.Hover vanilla = new Style6Kit.Hover();
    private final Runnable[] wideActions;
    private final Runnable[] squareActions;
    private final String[] wideIcons = {Style6Kit.SINGLEPLAYER, Style6Kit.MULTIPLAYER};
    private final String[] squareIcons = {Style6Kit.OPTIONS, Style6Kit.LANGUAGE, Style6Kit.FOLDER, Style6Kit.QUIT};
    private final Tween crossfade = new Tween(1);
    private final Tween appear = new Tween(0);
    private final String version = SharedConstants.getCurrentVersion().name();
    private Style6Background background;
    private Style6Background previous;
    private MovingBackground current;
    private MovingBackground fading;
    private boolean appeared;
    private final String[] labels = new String[2];
    private String themesTitle = "";
    private String themesNote = "";
    private String themesActive = "";
    private String themesReset = "";
    private String versionName = "";
    private String versionLine = "";

    Style6TitleScreen(StartScreenContext context) {
        super(Component.literal(context.services().require(ClientBranding.class).name()), context, 2);
        lang = context.services().require(LocalizationService.class);
        branding = context.services().require(ClientBranding.class);
        background = Style6Background.byId(context.background(STYLE, Style6Background.DEFAULT.id()));
        current = new MovingBackground(background.gif(), look);
        picker = new Style6ThemePicker(this, () -> background, this::choose);
        wideActions = new Runnable[] {
            () -> minecraft.setScreen(new SelectWorldScreen(this)),
            () -> minecraft.setScreen(new JoinMultiplayerScreen(this))};
        squareActions = new Runnable[] {
            () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)),
            () -> minecraft.setScreen(new LanguageSelectScreen(this, minecraft.options, minecraft.getLanguageManager())),
            () -> Util.getPlatform().openPath(minecraft.gameDirectory.toPath().resolve("mods")),
            minecraft::stop};
    }

    private void choose(Style6Background chosen) {
        context.chooseBackground(STYLE, chosen.id());
        if (chosen == background) {
            return;
        }
        if (fading != null) {
            fading.close();
        }
        previous = background;
        fading = current;
        background = chosen;
        current = new MovingBackground(chosen.gif(), new Style6Look());
        crossfade.set(0).to(1, 0.3500000179616184, Tween.OUT_QUAD, System.currentTimeMillis());
    }

    /** Reads the texts again: a new layout follows a change of language. */
    @Override
    protected void init() {
        labels[0] = text("singleplayer");
        labels[1] = text("multiplayer");
        themesTitle = text("themes.title");
        themesNote = text("themes.note");
        themesActive = text("themes.active");
        themesReset = text("themes.reset");
    }

    /** The version line, made again only when the client's name changes. */
    private String versionLine() {
        String name = branding.name();
        if (!name.equals(versionName)) {
            versionName = name;
            versionLine = name + " " + version;
        }
        return versionLine;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.currentTimeMillis();
        beginUnits(graphics, mouseX, mouseY);
        boolean overlay = picker.visible(now);
        boolean free = !overlay;
        drawBackground(graphics, now);
        drawCentre(graphics, free, now);
        drawAccount(graphics);
        Style6Kit.version(graphics, versionLine(), high);
        drawCorner(graphics, free, now);
        if (overlay) {
            float progress = picker.progress(now);
            Draw.rect(graphics, 0, 0, wide, high, (int) (progress * 150.0f) << 24);
            picker.texts(themesTitle, themesNote, themesActive, themesReset);
            picker.draw(graphics, wide, high, now);
        }
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private String text(String key) {
        return lang.get("startscreen.style6." + key);
    }

    private void drawBackground(GuiGraphics graphics, long now) {
        FrameTexture frame = current.frame(now);
        if (frame != null && !appeared) {
            appeared = true;
            appear.set(0).to(1, 0.40000003087310054, Tween.OUT_QUAD, now);
        }
        float shown = appeared ? Math.max(0, Math.min(1, appear.value(now))) : 0;
        float mixed = crossfade.value(now);
        Draw.rect(graphics, 0, 0, wide, high, Style6Kit.BACKDROP);
        if (previous != null && mixed < 1) {
            FrameTexture old = fading.frame(now);
            if (old != null) {
                Draw.sprite(graphics, old, 0, 0, wide, high, Style6Kit.fade(Style6Kit.WHITE, shown));
            }
            if (frame != null) {
                Draw.sprite(graphics, frame, 0, 0, wide, high, Style6Kit.fade(Style6Kit.WHITE, shown * mixed));
            }
        } else {
            if (previous != null) {
                previous = null;
                fading.close();
                fading = null;
            }
            if (frame != null) {
                Draw.sprite(graphics, frame, 0, 0, wide, high, Style6Kit.fade(Style6Kit.WHITE, shown));
            } else {
                Draw.rect(graphics, 0, 0, wide, high, 0xFFFF00FF);
            }
        }
        Draw.gradientRect(graphics, 0, 0, wide, high, 0, Style6Kit.VEIL_TOP, Style6Kit.VEIL_TOP, Style6Kit.VEIL_BOTTOM,
            Style6Kit.VEIL_BOTTOM);
    }

    private void drawCentre(GuiGraphics graphics, boolean free, long now) {
        float markHeight = Style6Kit.height(FontFamily.STYLE6_ICONS, 20);
        float nameHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 16);
        float row = Math.max(markHeight, nameHeight);
        float buttons = wideActions.length * 24 + (wideActions.length - 1) * 6;
        float block = row + 32 + buttons + 32 + 24;
        float top = high / 2 - block / 2;
        float centre = wide / 2;
        String name = branding.name();
        float markWidth = Style6Kit.width(FontFamily.STYLE6_ICONS, 20, Style6Kit.LOGO);
        float titleWidth = markWidth + 8 + Style6Kit.width(FontFamily.SF_PRO_MEDIUM, 16, name);
        float left = centre - titleWidth / 2;
        float middle = top + row / 2;
        Style6Kit.mark(graphics, 20, left, middle - markHeight / 2, Style6Kit.ACCENT);
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 16, name, left + markWidth + 8, middle - nameHeight / 2, Style6Kit.WHITE);
        float x = centre - WIDE / 2;
        float y = top + row + 32;
        for (int i = 0; i < wideActions.length; i++) {
            float by = y + i * 30;
            boolean hovered = free && over(x, by, WIDE, 24);
            float hover = wideHovers[i].update(hovered, now);
            if (hovered) {
                point();
            }
            if (free) {
                region(x, by, WIDE, 24, wideActions[i]);
            }
            drawWide(graphics, x, by, labels[i], wideIcons[i], hover);
        }
        float rowWidth = squareActions.length * 24 + (squareActions.length - 1) * 6;
        float sx = centre - rowWidth / 2;
        float sy = y + buttons + 32;
        for (int i = 0; i < squareActions.length; i++) {
            float bx = sx + i * 30;
            boolean quit = i == squareActions.length - 1;
            boolean hovered = free && over(bx, sy, 24, 24);
            float hover = squareHovers[i].update(hovered, now);
            if (hovered) {
                point();
            }
            if (free) {
                region(bx, sy, 24, 24, squareActions[i]);
            }
            Style6Kit.squareButton(graphics, bx, sy, squareIcons[i], quit ? Style6Kit.RED_SOFT : Style6Kit.HOVER,
                quit ? Style6Kit.RED : Style6Kit.WHITE, hover);
        }
    }

    /** A wide button of the main menu: glyph and label centred together, from dim to white. */
    private static void drawWide(GuiGraphics graphics, float x, float y, String label, String glyph, float hover) {
        Draw.roundRect(graphics, x, y, WIDE, 24, 8, Style6Kit.mix(Style6Kit.IDLE, Style6Kit.HOVER, hover));
        int ink = Style6Kit.mix(Style6Kit.DIM, Style6Kit.WHITE, hover);
        float glyphWidth = Style6Kit.width(FontFamily.STYLE6_ICONS, 8, glyph);
        float total = glyphWidth + 6 + Style6Kit.width(FontFamily.SF_PRO_MEDIUM, 8, label);
        float left = x + (WIDE - total) / 2;
        Style6Kit.glyph(graphics, 8, glyph, left, y + (24 - Style6Kit.height(FontFamily.STYLE6_ICONS, 8)) / 2, ink);
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 8, label, left + glyphWidth + 6,
            y + (24 - Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 8)) / 2, ink);
    }

    /** The player's name in the top left: the default skin's face 8 by 8 and the name, on a chip. */
    private void drawAccount(GuiGraphics graphics) {
        String name = minecraft.getUser().getName();
        if (name == null || name.isEmpty()) {
            name = "Player";
        }
        float textHeight = Style6Kit.height(FontFamily.SF_PRO_MEDIUM, 6);
        float h = Math.max(8, textHeight) + 8;
        float w = 4 + 8 + 2 + Style6Kit.width(FontFamily.SF_PRO_MEDIUM, 6, name) + 4;
        Draw.roundRect(graphics, 16, 16, w, h, 4, Style6Kit.HOVER);
        float faceX = Math.round(16 + 4.0f);
        float faceY = Math.round(16 + (h - 8) / 2);
        Draw.face(graphics, DefaultPlayerSkin.getDefaultTexture(), faceX, faceY, 8, 2, Style6Kit.WHITE);
        Style6Kit.text(graphics, FontFamily.SF_PRO_MEDIUM, 6, name, faceX + 8 + 2, 16 + (h - textHeight) / 2, Style6Kit.LIGHT);
    }

    /** The theme picker and the switch to vanilla's menu, 16 from the top right corner. */
    private void drawCorner(GuiGraphics graphics, boolean free, long now) {
        float themesWidth = small(Style6Kit.THEMES);
        float themesX = wide - 16 - themesWidth;
        float vanillaWidth = small(Style6Kit.VANILLA);
        float vanillaX = themesX - 2 - vanillaWidth;
        drawSmall(graphics, vanillaX, Style6Kit.VANILLA, vanilla, free, now, context::useVanilla);
        drawSmall(graphics, themesX, Style6Kit.THEMES, themes, free, now, () -> picker.open(System.currentTimeMillis()));
    }

    private static float small(String glyph) {
        return 8 + Style6Kit.width(FontFamily.STYLE6_ICONS, 8, glyph);
    }

    private void drawSmall(GuiGraphics graphics, float x, String glyph, Style6Kit.Hover hover, boolean free, long now,
                           Runnable action) {
        float w = small(glyph);
        boolean hovered = free && over(x, 16, w, 16);
        float value = hover.update(hovered, now);
        if (hovered) {
            point();
        }
        Draw.roundRect(graphics, x, 16, w, 16, 6, Style6Kit.mix(Style6Kit.IDLE, Style6Kit.HOVER, value));
        float glyphWidth = Style6Kit.width(FontFamily.STYLE6_ICONS, 8, glyph);
        Style6Kit.glyph(graphics, 8, glyph, x + (w - glyphWidth) / 2, 16 + (16 - Style6Kit.height(FontFamily.STYLE6_ICONS, 8)) / 2,
            Style6Kit.mix(Style6Kit.DIM, Style6Kit.WHITE, value));
        if (free) {
            region(x, 16, w, 16, action);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (picker.isOpen()) {
            picker.click((float) event.x() / unit, (float) event.y() / unit, System.currentTimeMillis());
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public void removed() {
        current.close();
        if (fading != null) {
            fading.close();
        }
    }
}
