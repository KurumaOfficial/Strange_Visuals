package dev.kuruma.menu.screens.style7;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.Style7Anim;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

/**
 * Style 7's main menu (ADR-0213), laid out on its 1920 by 1080 design scaled to fit the window and
 * centred: the chosen background picture over the whole screen, the client's name and the game
 * version, a welcome line with the player's name, four glass buttons (singleplayer, multiplayer, the
 * mods folder, options), and along the bottom the button that steps to the next background, the
 * switch to vanilla's menu and the "slide to exit" track whose handle quits the game once it is let
 * go past nine tenths.
 *
 * <p>Departures: the reference's accounts page and button (an account manager), its three links to
 * its own channels and its own click sound are left out; "Mods" opens the mods folder, as the
 * client opens no other mod's screens.
 */
final class Style7TitleScreen extends Screen {

    static final String STYLE = "style7";
    private static final float SMOOTH = 0.6f;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int GLASS_BOTTOM = 0xFFBDBDBD;
    private static final int SHADOW = 0x8C000000;
    /** The four buttons: x, y, width, height on the design. */
    private static final float[][] BUTTONS = {{712, 532, 240, 61}, {974, 532, 240, 61}, {712, 609, 240, 61},
        {974, 609, 240, 61}};
    private static final String[] BUTTON_ICONS = {"6", "0", "7"};
    private static final float TRACK_X = 770;
    private static final float TRACK_TRAVEL = 320;
    private static final float BOTTOM_Y = 976;
    private static final float SQUARE = 60;

    private final StartScreenContext context;
    private final LocalizationService lang;
    private final ClientBranding branding;
    private final Style7Anim[] hovers = {new Style7Anim(), new Style7Anim(), new Style7Anim(), new Style7Anim()};
    private final Style7Anim exitHover = new Style7Anim();
    private final Style7Anim backgroundHover = new Style7Anim();
    private final Style7Anim vanillaHover = new Style7Anim();
    private final Style7ExitSlider slider = new Style7ExitSlider();
    private final long openedAt = Util.getMillis();
    private final String version = SharedConstants.getCurrentVersion().name();
    private final String[] labels = new String[4];
    private final float[] progress = new float[4];
    private String welcome = "";
    private String brandName = "";
    private String brandFirst = "";
    private String brandRest = "";
    private String slide = "";
    private String release = "";
    private int background;
    private GuiTexture picture;
    private float scale;
    private float left;
    private float top;

    Style7TitleScreen(StartScreenContext context) {
        super(Component.literal(context.services().require(ClientBranding.class).name()));
        this.context = context;
        this.lang = context.services().require(LocalizationService.class);
        this.branding = context.services().require(ClientBranding.class);
        background = Style7Backgrounds.index(context.background(STYLE, Style7Backgrounds.id(0)));
    }

    /** Reads the texts again: a new layout follows a change of language. */
    @Override
    protected void init() {
        labels[0] = text("singleplayer");
        labels[1] = text("multiplayer");
        labels[2] = text("mods");
        labels[3] = text("settings");
        welcome = text("welcome");
        slide = text("slide");
        release = text("release");
    }

    private String text(String key) {
        return lang.get("startscreen.style7." + key);
    }

    private void measure() {
        scale = Math.min(width / 1920.0f, height / 1080.0f);
        left = (width - 1920.0f * scale) * 0.5f;
        top = (height - 1080.0f * scale) * 0.5f;
    }

    private boolean over(double mouseX, double mouseY, float x, float y, float w, float h) {
        float x0 = left + x * scale;
        float y0 = top + y * scale;
        return mouseX >= x0 && mouseX <= x0 + w * scale && mouseY >= y0 && mouseY <= y0 + h * scale;
    }

    /** Style 7's entrance: 0.7 s of its emphasized deceleration, {@code delay} ms after the menu opened. */
    private float entrance(long delay) {
        float t = Math.clamp((float) (Util.getMillis() - openedAt - delay) / 700.0f, 0.0f, 1.0f);
        return Style7Anim.EMPHASIZED_DECELERATE.apply(t);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        measure();
        if (slider.update(Util.getMillis())) {
            minecraft.stop();
        }
        drawBackground(graphics);
        drawBranding(graphics);
        drawWelcome(graphics);
        drawButtons(graphics, mouseX, mouseY);
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
    }

    private void drawBackground(GuiGraphics graphics) {
        if (picture == null) {
            picture = Style7Backgrounds.texture(background);
        }
        float ratio = 1.7777778f;
        float w;
        float h;
        if ((float) width / height > ratio) {
            w = width;
            h = width / ratio;
        } else {
            w = height * ratio;
            h = height;
        }
        float x = (width - w) / 2.0f;
        float y = (height - h) / 2.0f;
        Draw.sprite(graphics, picture, x - 2.0f, y - 2.0f, w + 4.0f, h + 4.0f, WHITE);
    }

    private static int white(float alpha) {
        return Math.round(alpha) << 24 | 0xFFFFFF;
    }

    private void drawBranding(GuiGraphics graphics) {
        float name = entrance(40);
        float line = entrance(120);
        float middle = left + 960.0f * scale;
        float size = 20.0f * scale;
        float small = 14.0f * scale;
        String full = branding.name();
        if (!full.equals(brandName)) {
            // Split again only when the client's name changes: its first word bright, the rest dimmer.
            int space = full.indexOf(' ');
            brandName = full;
            brandFirst = space < 0 ? full : full.substring(0, space);
            brandRest = space < 0 ? "" : full.substring(space + 1);
        }
        String first = brandFirst;
        String rest = brandRest;
        float firstWidth = Style7Font.SEMI.width(first, size);
        float restWidth = Style7Font.SEMI.width(rest, size);
        float x = middle - (firstWidth + restWidth) * 0.5f;
        float y = top + 378.0f * scale + 9.0f * scale * (1.0f - name);
        Style7Look.text(graphics, Style7Font.SEMI, first, x, y, size, white(255 * name), SMOOTH);
        Style7Look.text(graphics, Style7Font.SEMI, rest, x + firstWidth, y, size, white(128 * name), SMOOTH);
        float versionWidth = Style7Font.MEDIUM.width(version, small);
        Style7Look.text(graphics, Style7Font.MEDIUM, version, middle - versionWidth * 0.5f,
            top + 401.0f * scale + 9.0f * scale * (1.0f - line), small, white(38 * line), SMOOTH);
    }

    private void drawWelcome(GuiGraphics graphics) {
        Style7Look.centeredText(graphics, Style7Font.ICON2, "a", left + 960.0f * scale, top + 460.0f * scale,
            20.0f * scale, white(64.0f), SMOOTH);
        float prefix = entrance(120);
        float name = entrance(220);
        float size = 16.0f * scale;
        float y = top + 487.0f * scale;
        String player = minecraft.getUser().getName();
        float prefixWidth = Style7Font.MEDIUM.width(welcome, size);
        float nameWidth = Style7Font.MEDIUM.width(player, size);
        float x = left + 960.0f * scale - (prefixWidth + nameWidth) * 0.5f;
        Style7Look.text(graphics, Style7Font.MEDIUM, welcome, x, y + 9.0f * scale * (1.0f - prefix), size,
            white(64 * prefix), SMOOTH);
        Style7Look.text(graphics, Style7Font.MEDIUM, player, x + prefixWidth, y + 9.0f * scale * (1.0f - name), size,
            white(191 * name), SMOOTH);
    }

    private float hover(Style7Anim anim, boolean over) {
        return anim.animate(over ? 1.0f : 0.0f, 220.0f, Style7Anim.STANDARD_DECELERATE);
    }

    private void drawButtons(GuiGraphics graphics, int mouseX, int mouseY) {
        for (int i = 0; i < BUTTONS.length; i++) {
            float[] b = BUTTONS[i];
            progress[i] = hover(hovers[i], over(mouseX, mouseY, b[0], b[1], b[2], b[3]));
        }
        float handleX = TRACK_X + TRACK_TRAVEL * slider.progress();
        float exit = hover(exitHover, over(mouseX, mouseY, handleX, BOTTOM_Y, SQUARE, SQUARE) || slider.held());
        float next = hover(backgroundHover, over(mouseX, mouseY, 44, BOTTOM_Y, SQUARE, SQUARE));
        float vanilla = hover(vanillaHover, over(mouseX, mouseY, 120, BOTTOM_Y, SQUARE, SQUARE));
        for (int i = 0; i < BUTTONS.length; i++) {
            float[] b = BUTTONS[i];
            glass(graphics, b[0], b[1], b[2], b[3], progress[i]);
        }
        glass(graphics, TRACK_X, BOTTOM_Y, 380, SQUARE, 0.0f);
        drawSliderFill(graphics);
        glass(graphics, handleX, BOTTOM_Y, SQUARE, SQUARE, exit);
        glass(graphics, 44, BOTTOM_Y, SQUARE, SQUARE, next);
        glass(graphics, 120, BOTTOM_Y, SQUARE, SQUARE, vanilla);
        for (int i = 0; i < BUTTONS.length; i++) {
            float[] b = BUTTONS[i];
            int content = content(progress[i]);
            Style7Look.text(graphics, Style7Font.MEDIUM, labels[i], left + (b[0] + 24.0f) * scale,
                top + (b[1] + (b[3] - 16.0f) * 0.46f) * scale, 16.0f * scale, content, SMOOTH);
            if (i < BUTTON_ICONS.length) {
                float iconSize = i == 2 ? 17.0f : 15.0f;
                float iconWidth = Style7Font.ICON2.width(BUTTON_ICONS[i], iconSize * scale);
                Style7Look.text(graphics, Style7Font.ICON2, BUTTON_ICONS[i],
                    left + (b[0] + b[2] - 24.0f) * scale - iconWidth, top + (b[1] + (b[3] - iconSize) * 0.5f) * scale,
                    iconSize * scale, content, SMOOTH);
            }
        }
        float gearWidth = Style7Font.ICON.width("f", 16.0f * scale);
        Style7Look.text(graphics, Style7Font.ICON, "f", left + 1190.0f * scale - gearWidth, top + 631.5f * scale,
            16.0f * scale, content(progress[3]), SMOOTH);
        centeredIcon(graphics, handleX, "9", 20.0f, -1.5f, exit);
        Style7Look.centeredText(graphics, Style7Font.ICON, "b", left + 73.8f * scale, top + 994.0f * scale,
            24.0f * scale, content(next), SMOOTH);
        centeredIcon(graphics, 120, "y", 20.0f, -0.7f, vanilla);
        drawSliderLabels(graphics);
    }

    private void centeredIcon(GuiGraphics graphics, float x, String icon, float size, float shift, float hover) {
        Style7Look.centeredText(graphics, Style7Font.ICON2, icon, left + (x + SQUARE * 0.5f + shift) * scale,
            top + (BOTTOM_Y + (SQUARE - size) * 0.5f) * scale, size * scale, content(hover), SMOOTH);
    }

    /** Style 7's button content: white turning black as it is hovered, from 38 to 191 alpha. */
    static int content(float hover) {
        int grey = Math.round(255.0f * (1.0f - hover));
        int alpha = Math.round(38.0f + 153.0f * hover);
        return alpha << 24 | grey << 16 | grey << 8 | grey;
    }

    /** A glass button on the design: its shadow, the blurred glass and its outline, which grows when hovered. */
    private void glass(GuiGraphics graphics, float x, float y, float w, float h, float hover) {
        float bx = left + x * scale;
        float by = top + y * scale;
        float bw = w * scale;
        float bh = h * scale;
        float radius = 22.0f * scale;
        float border = (1.0f + 1.0f * hover) * scale;
        int borderAlpha = Math.round(31.0f + 33.0f * hover);
        float outline = 6.0f * hover * scale;
        Style7Look.shadow(graphics, bx, by, bw, bh, radius, 55.0f * scale, SHADOW);
        Style7Look.glass(graphics, bx, by, bw, bh, radius, GLASS_BOTTOM, 0.03f + 0.97f * hover);
        Style7Look.bordered(graphics, bx - outline, by - outline, bw + outline * 2.0f, bh + outline * 2.0f,
            radius + outline, 0, border, borderAlpha << 24 | 0xFFFFFF);
    }

    private void drawSliderFill(GuiGraphics graphics) {
        float progress = slider.progress();
        if (progress <= 0.001f) {
            return;
        }
        float inset = 1.0f * scale;
        float w = (30.0f + TRACK_TRAVEL * progress) * scale - inset;
        int alpha = Math.round(38.0f * progress);
        Style7Look.down(graphics, left + TRACK_X * scale + inset, top + BOTTOM_Y * scale + inset, w,
            SQUARE * scale - inset * 2.0f, Math.min(21.0f * scale, w * 0.5f), alpha << 24 | 0xFFFFFF,
            alpha << 24 | 0xBDBDBD);
    }

    private void drawSliderLabels(GuiGraphics graphics) {
        float progress = slider.progress();
        float slideShown = Math.clamp(1.0f - progress / 0.7f, 0.0f, 1.0f);
        float releaseShown = Math.clamp((progress - 0.65f) / 0.25f, 0.0f, 1.0f);
        float x = left + 960.0f * scale;
        float y = top + 996.24f * scale;
        if (slideShown > 0.0f) {
            Style7Look.centeredText(graphics, Style7Font.MEDIUM, slide, x, y, 16.0f * scale, white(38 * slideShown),
                SMOOTH);
        }
        if (releaseShown > 0.0f) {
            Style7Look.centeredText(graphics, Style7Font.MEDIUM, release, x, y, 16.0f * scale,
                white(38 * releaseShown), SMOOTH);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }
        measure();
        double x = event.x();
        double y = event.y();
        if (over(x, y, 44, BOTTOM_Y, SQUARE, SQUARE)) {
            nextBackground();
            return true;
        }
        if (over(x, y, 120, BOTTOM_Y, SQUARE, SQUARE)) {
            context.useVanilla();
            return true;
        }
        if (over(x, y, TRACK_X + TRACK_TRAVEL * slider.progress(), BOTTOM_Y, SQUARE, SQUARE)) {
            slider.grab((float) x, left + (TRACK_X + TRACK_TRAVEL * slider.progress()) * scale);
            return true;
        }
        Runnable[] actions = {
            () -> minecraft.setScreen(new SelectWorldScreen(this)),
            () -> minecraft.setScreen(new JoinMultiplayerScreen(this)),
            () -> Util.getPlatform().openPath(minecraft.gameDirectory.toPath().resolve("mods")),
            () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options))};
        for (int i = 0; i < BUTTONS.length; i++) {
            float[] b = BUTTONS[i];
            if (over(x, y, b[0], b[1], b[2], b[3])) {
                actions[i].run();
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (event.button() == 0 && slider.held()) {
            measure();
            slider.drag((float) event.x(), left + TRACK_X * scale, TRACK_TRAVEL * scale);
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.button() == 0 && slider.held()) {
            slider.release(Util.getMillis());
            return true;
        }
        return super.mouseReleased(event);
    }

    private void nextBackground() {
        background = (background + 1) % Style7Backgrounds.COUNT;
        context.chooseBackground(STYLE, Style7Backgrounds.id(background));
        if (picture != null) {
            picture.close();
        }
        picture = null;
    }

    @Override
    public void removed() {
        if (picture != null) {
            picture.close();
            picture = null;
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
