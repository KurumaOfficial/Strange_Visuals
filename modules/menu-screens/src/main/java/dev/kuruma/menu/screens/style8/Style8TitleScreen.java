package dev.kuruma.menu.screens.style8;

import com.mojang.authlib.GameProfile;
import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.Argb;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.HsvColor;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix3x2f;

/**
 * Style 8's main menu (ADR-0220), laid out in GUI units as the reference lays it out: a column of
 * four rows (singleplayer, multiplayer, settings, quit) on the left under the client's mark, its name
 * and the slogan, a card with the player's face, name and the game's version and date below them, a big
 * faint copy of the mark behind on the right, and the cosmos shader for a background. It opens in
 * 0.46 s, every part a little after the one before, and fades for 0.24 s before the row pressed acts.
 *
 * <p>Departures: the reference's two links to its own channels, its opening sound, its accounts screen
 * (behind the card) and the "mods" row (it opens another mod's screen) are left out; the rows' icons are
 * the client's own line icons in the reference's places (ADR-0490).
 */
final class Style8TitleScreen extends Screen {

    static final String STYLE = "style8";
    private static final float OPEN_MS = 460.0f;
    private static final float CLOSE_MS = 240.0f;
    private static final float ROW_HEIGHT = 28.0f;
    private static final float ROW_GAP = 6.0f;
    private static final float CARD_HEIGHT = 22.0f;
    private static final float CARD_GAP = 20.0f;
    private static final float BRAND_HEIGHT = 36.0f;
    private static final float SLOGAN_GAP = 8.0f;
    private static final float SLOGAN_HEIGHT = 28.0f;
    private static final float BRAND_GAP = 22.0f;
    private static final int ROWS = 4;
    private static final int WHITE = 0xFFFFFF;
    private static final DateTimeFormatter TODAY = DateTimeFormatter.ofPattern("dd.MM.yy", Locale.ROOT);
    private static final FontFamily FONT = FontFamily.SF_PRO_MEDIUM;
    private static final String SLOGAN_TOP = "Free to use,";
    private static final String SLOGAN_BOTTOM = "Yours to shape.";

    private final StartScreenContext context;
    private final LocalizationService lang;
    private final ClientBranding branding;
    private final ClientTheme theme;
    private final Style8Spring[] hovers = new Style8Spring[ROWS];
    private final String[] labels = new String[ROWS];
    private final String version = SharedConstants.getCurrentVersion().name();
    private long openedAt;
    private long lastFrame = System.nanoTime();
    private boolean closing;
    private long closingAt;
    private Runnable pending;
    private Identifier skin;

    Style8TitleScreen(StartScreenContext context) {
        super(Component.literal(context.services().require(ClientBranding.class).name()));
        this.context = context;
        this.lang = context.services().require(LocalizationService.class);
        this.branding = context.services().require(ClientBranding.class);
        this.theme = context.services().require(ClientTheme.class);
        for (int i = 0; i < ROWS; i++) {
            hovers[i] = new Style8Spring(280.0, 22.0);
        }
    }

    /** Starts the opening, and reads the texts again: a new layout follows a change of language. */
    @Override
    protected void init() {
        String[] keys = {"singleplayer", "multiplayer", "settings", "quit"};
        for (int i = 0; i < ROWS; i++) {
            labels[i] = lang.get("startscreen.style8." + keys[i]);
        }
        openedAt = Util.getMillis();
        closing = false;
        pending = null;
    }

    // ---- layout ----

    private float columnX() {
        return Math.max(34.0f, width * 0.07f);
    }

    private float columnWidth() {
        return Math.min(210.0f, Math.max(168.0f, width * 0.18f));
    }

    private float brandTop() {
        float block = BRAND_HEIGHT + SLOGAN_GAP + SLOGAN_HEIGHT + BRAND_GAP + ROWS * ROW_HEIGHT + (ROWS - 1) * ROW_GAP
            + CARD_GAP + CARD_HEIGHT;
        return Math.max(16.0f, height * 0.5f - block * 0.5f);
    }

    private float rowY(int index) {
        return brandTop() + BRAND_HEIGHT + SLOGAN_GAP + SLOGAN_HEIGHT + BRAND_GAP + index * (ROW_HEIGHT + ROW_GAP);
    }

    private float cardY() {
        return rowY(ROWS - 1) + ROW_HEIGHT + CARD_GAP;
    }

    // ---- time ----

    /** How far the menu is shown: 0 to 1, easing out as it opens and fading faster as it closes. */
    private float visibility() {
        long now = Util.getMillis();
        if (closing) {
            float t = Math.min((now - closingAt) / CLOSE_MS, 1.0f);
            return 1.0f - t * t;
        }
        float t = Math.min((now - openedAt) / OPEN_MS, 1.0f);
        float rest = 1.0f - t;
        return 1.0f - rest * rest * rest;
    }

    /** Eases the part that starts at {@code delay} of the opening. */
    private static float step(float visible, float delay) {
        float t = Math.clamp((visible - delay) / Math.max(0.08f, 1.0f - delay), 0.0f, 1.0f);
        float rest = 1.0f - t;
        return 1.0f - rest * rest * rest;
    }

    private void leaveThrough(Runnable action) {
        if (!closing) {
            closing = true;
            closingAt = Util.getMillis();
            pending = action;
        }
    }

    private static int alpha(int rgb, float alpha) {
        return Math.clamp(Math.round(alpha), 0, 255) << 24 | rgb & 0xFFFFFF;
    }

    /** The accent a little lighter: the colour of the glow, the slogan and the pressed row. */
    private int cool() {
        return HsvColor.lighten(theme.accent() & 0xFFFFFF, 0.25f);
    }

    // ---- drawing ----

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        double seconds = Math.min((now - lastFrame) / 1_000_000_000.0, 0.05);
        lastFrame = now;
        float visible = visibility();
        if (closing && (visible <= 0.02f || Util.getMillis() - closingAt >= CLOSE_MS)) {
            Runnable action = pending;
            pending = null;
            if (action != null) {
                action.run();
            }
            return;
        }
        Style8Backdrop.picture(graphics, width, height, visible);
        Draw.gradientRect(graphics, 0, 0, width, height, 0, 0x00000000, 0x00000000, 0x66020403, 0x66020403);
        drawMark(graphics, visible);
        drawBrand(graphics, visible);
        drawSlogan(graphics, visible);
        drawRows(graphics, mouseX, mouseY, seconds, visible);
        drawCard(graphics, visible);
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
    }

    /** The big faint mark behind the menu, breathing slowly. */
    private void drawMark(GuiGraphics graphics, float visible) {
        float appear = step(visible, 0.0f);
        float time = Util.getMillis() / 1000.0f;
        float breathe = 1.0f + (float) Math.sin(time * 0.5f) * 0.012f;
        float size = Math.min(height * 0.62f, width * 0.34f) * breathe * (1.04f - 0.04f * appear);
        Draw.sprite(graphics, BrandMark.GUI, width * 0.68f - size * 0.5f, height * 0.5f - size * 0.5f, size, size,
            alpha(WHITE, 16 * appear));
    }

    private void drawBrand(GuiGraphics graphics, float visible) {
        float x = columnX();
        float top = brandTop();
        float appear = step(visible, 0.02f);
        if (appear <= 0.001f) {
            return;
        }
        float pop = 1.0f + (float) Math.sin(Math.min(1.0f, appear) * Math.PI) * 0.14f;
        float size = 34.0f * pop;
        float centre = BRAND_HEIGHT * 0.5f - 1.0f;
        Draw.sprite(graphics, BrandMark.GUI, x + 17.0f - size * 0.5f, top + centre - size * 0.5f, size, size,
            alpha(WHITE, 255 * appear));
        if (appear < 0.999f) {
            Draw.radialGlow(graphics, x + 17.0f, top + centre, 34.0f * (0.6f + appear * 2.2f),
                alpha(cool(), 90 * (1.0f - appear)));
        }
        String full = branding.name().toUpperCase(Locale.ROOT);
        int space = full.indexOf(' ');
        String first = space < 0 ? full : full.substring(0, space);
        String rest = space < 0 ? "" : full.substring(space + 1);
        float textX = x + 34.0f + 12.0f;
        spaced(graphics, first, textX, top + 9.0f, 11.0f, 1.4f, alpha(WHITE, 250), step(visible, 0.08f));
        spaced(graphics, rest, textX, top + 23.0f, 11.0f, 1.4f, alpha(cool(), 250), step(visible, 0.13f));
    }

    private void drawSlogan(GuiGraphics graphics, float visible) {
        float x = columnX();
        float y = brandTop() + BRAND_HEIGHT + SLOGAN_GAP;
        spaced(graphics, SLOGAN_TOP, x, y, 12.5f, 0.0f, alpha(WHITE, 210), step(visible, 0.2f));
        float lean = step(visible, 0.26f);
        float baseline = y + 15.0f;
        graphics.pose().pushMatrix();
        graphics.pose().translate(0.0f, baseline);
        graphics.pose().mul(new Matrix3x2f(1.0f, 0.0f, -0.17f, 1.0f, 0.0f, 0.0f));
        graphics.pose().translate(0.0f, -baseline);
        spaced(graphics, SLOGAN_BOTTOM, x, y + 15.0f, 12.5f, 0.0f, alpha(cool(), 235), lean);
        graphics.pose().popMatrix();
    }

    /**
     * A line that rises into place behind its own top edge as {@code progress} goes from 0 to 1,
     * letters {@code tracking} apart.
     */
    private void spaced(GuiGraphics graphics, String line, float x, float top, float size, float tracking, int color,
                        float progress) {
        if (progress <= 0.001f || line.isEmpty()) {
            return;
        }
        float lineHeight = size * 1.35f;
        boolean settled = progress >= 0.999f;
        int shown = settled ? color : alpha(color, (color >>> 24) * Math.min(1.0f, progress * 1.6f));
        float y = settled ? top : top + (1.0f - progress) * lineHeight;
        if (!settled) {
            graphics.enableScissor(Math.round(x - 6.0f), Math.round(top - 2.0f), Math.round(x + width),
                Math.round(top + lineHeight));
        }
        if (tracking <= 0.0f) {
            Draw.text(graphics, FONT, size, line, x, y, shown);
        } else {
            float pen = x;
            for (int i = 0; i < line.length(); i++) {
                String glyph = line.substring(i, i + 1);
                Draw.text(graphics, FONT, size, glyph, pen, y, shown);
                pen += Fonts.width(FONT, size, glyph) + tracking;
            }
        }
        if (!settled) {
            graphics.disableScissor();
        }
    }

    /** The line icon of row {@code index} (a person, two people, a gear, a power sign) centred on {@code cx, cy}. */
    private static void rowIcon(GuiGraphics graphics, int index, float cx, float cy, float r, int color) {
        float w = 1.1f;
        switch (index) {
            case 0 -> {
                ring(graphics, cx, cy - r * 0.35f, r * 0.38f, 0, 360, w, color);
                ring(graphics, cx, cy + r * 0.95f, r * 0.75f, 180, 360, w, color);
            }
            case 1 -> {
                ring(graphics, cx - r * 0.3f, cy - r * 0.35f, r * 0.34f, 0, 360, w, color);
                ring(graphics, cx - r * 0.3f, cy + r * 0.95f, r * 0.62f, 180, 360, w, color);
                ring(graphics, cx + r * 0.5f, cy - r * 0.3f, r * 0.27f, 0, 360, w, color);
                ring(graphics, cx + r * 0.62f, cy + r * 0.85f, r * 0.45f, 230, 360, w, color);
            }
            case 2 -> {
                ring(graphics, cx, cy, r * 0.5f, 0, 360, w, color);
                for (int t = 0; t < 8; t++) {
                    double a = t * Math.PI / 4;
                    Draw.line(graphics, cx + (float) Math.cos(a) * r * 0.62f, cy + (float) Math.sin(a) * r * 0.62f,
                        cx + (float) Math.cos(a) * r * 0.92f, cy + (float) Math.sin(a) * r * 0.92f, w * 1.5f, color);
                }
            }
            default -> {
                ring(graphics, cx, cy + r * 0.1f, r * 0.75f, -60, 240, w, color);
                Draw.line(graphics, cx, cy - r * 0.95f, cx, cy - r * 0.05f, w, color);
            }
        }
    }

    /** An arc of a circle from {@code from} to {@code to} degrees (0 at the right, growing clockwise on screen). */
    private static void ring(GuiGraphics graphics, float cx, float cy, float r, float from, float to, float w, int color) {
        int steps = Math.max(6, Math.round((to - from) / 18));
        double step = Math.toRadians((to - from) / steps);
        double a = Math.toRadians(from);
        float px = cx + (float) Math.cos(a) * r;
        float py = cy + (float) Math.sin(a) * r;
        for (int i = 1; i <= steps; i++) {
            double b = a + step * i;
            float nx = cx + (float) Math.cos(b) * r;
            float ny = cy + (float) Math.sin(b) * r;
            Draw.line(graphics, px, py, nx, ny, w, color);
            px = nx;
            py = ny;
        }
    }

    private void drawRows(GuiGraphics graphics, int mouseX, int mouseY, double seconds, float visible) {
        float x = columnX();
        float w = columnWidth();
        for (int i = 0; i < ROWS; i++) {
            float y = rowY(i);
            float appear = step(visible, 0.24f + i * 0.045f);
            boolean hovered = !closing && mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + ROW_HEIGHT;
            hovers[i].step(hovered ? 1.0 : 0.0, seconds);
            if (appear <= 0.001f) {
                continue;
            }
            float hover = hovers[i].get();
            float rowX = x - ((1.0f - appear) * 34.0f - hover * 6.0f);
            Draw.roundRect(graphics, rowX, y, w, ROW_HEIGHT, 7.0f, alpha(0x0E0F14, (150 + hover * 60) * appear));
            Draw.outline(graphics, rowX, y, w, ROW_HEIGHT, 7.0f, 1.0f,
                alpha(Argb.mix(0xFF000000 | WHITE, 0xFF000000 | cool(), hover), (20 + hover * 75) * appear));
            if (hover > 0.01f) {
                Draw.roundRect(graphics, rowX + 2.0f, y + 4.0f, 1.6f, ROW_HEIGHT - 8.0f, 0.8f,
                    alpha(cool(), 235 * hover * appear));
            }
            if (appear < 0.995f) {
                // A band of light runs across the row as it comes in.
                float across = appear * (w + 50.0f) - 25.0f;
                Draw.radialGlow(graphics, rowX + across, y + ROW_HEIGHT * 0.5f, 22.0f,
                    alpha(cool(), 90 * (1.0f - appear)));
            }
            // The row's icon at 17 from its left, as the reference draws its glyphs (radius 6.2), the label at 30.
            rowIcon(graphics, i, rowX + 17.0f, y + ROW_HEIGHT * 0.5f, 5.4f,
                alpha(Argb.mix(0xFFB9BFCC, 0xFFFFFFFF, hover) & 0xFFFFFF, (205 + hover * 50) * appear));
            int label = alpha(Argb.mix(0xFFD7DCE6, 0xFFFFFFFF, hover) & 0xFFFFFF, (215 + hover * 40) * appear);
            Draw.text(graphics, FONT, 9.0f, labels[i], rowX + 30.0f, y + (ROW_HEIGHT - 9.0f) * 0.5f, label);
        }
    }

    private Identifier skinTexture() {
        if (skin == null) {
            try {
                GameProfile profile = new GameProfile(minecraft.getUser().getProfileId(), minecraft.getUser().getName());
                skin = minecraft.getSkinManager().createLookup(profile, false).get().body().texturePath();
            } catch (RuntimeException e) {
                skin = DefaultPlayerSkin.getDefaultTexture();
            }
        }
        return skin;
    }

    private void drawCard(GuiGraphics graphics, float visible) {
        float appear = step(visible, 0.42f);
        if (appear <= 0.001f) {
            return;
        }
        float x = columnX();
        float y = cardY();
        Draw.roundRect(graphics, x, y, CARD_HEIGHT, CARD_HEIGHT, 6.0f, alpha(WHITE, 18 * appear));
        Draw.outline(graphics, x, y, CARD_HEIGHT, CARD_HEIGHT, 6.0f, 1.0f, alpha(WHITE, 28 * appear));
        Draw.face(graphics, skinTexture(), x + 4.0f, y + 4.0f, CARD_HEIGHT - 8.0f, 2.0f, alpha(WHITE, 255 * appear));
        String name = minecraft.getUser().getName();
        Draw.text(graphics, FONT, 8.4f, name, x + CARD_HEIGHT + 9.0f, y + 3.0f, alpha(WHITE, 240 * appear));
        Draw.text(graphics, FONT, 6.2f, version + "  ·  " + TODAY.format(LocalDate.now()), x + CARD_HEIGHT + 9.0f,
            y + 13.5f, alpha(WHITE, 105 * appear));
    }

    // ---- input ----

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (closing || event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }
        float x = columnX();
        float w = columnWidth();
        Runnable[] actions = {
            () -> minecraft.setScreen(new SelectWorldScreen(this)),
            () -> minecraft.setScreen(new JoinMultiplayerScreen(this)),
            () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)),
            () -> minecraft.stop()};
        for (int i = 0; i < ROWS; i++) {
            float y = rowY(i);
            if (event.x() >= x && event.x() <= x + w && event.y() >= y && event.y() <= y + ROW_HEIGHT) {
                leaveThrough(actions[i]);
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
