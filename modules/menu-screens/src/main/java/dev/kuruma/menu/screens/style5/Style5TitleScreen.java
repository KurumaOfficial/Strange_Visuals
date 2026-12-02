package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.UnitScreen;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.Locale;
import net.minecraft.SharedConstants;
import net.minecraft.client.User;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;

/**
 * Style 5's main menu (ADR-0188), laid out on a design 1080 units high: the tower art covering the
 * screen and drifting against the pointer, darkened from the left; the client's name with an accent
 * dot at the top centre; a large clock with the date at the top right; on the left a greeting with
 * the player's name, the account row, and the buttons - multiplayer in the accent, singleplayer,
 * options, and quit, which asks to be clicked again within three seconds; a notice at the bottom
 * left. The content rises 22 units and the veil lifts over 450 ms when the menu opens.
 *
 * <p>The reference's opening greeting plays once per run, before the content rises (ADR-0280).
 *
 * <p>Departures: the music player, social links, account switch and
 * its own settings hub are left out (options open vanilla's), and the account row does not tell a
 * licensed account from an offline one (1.21.11 no longer says); its Golos, Unbounded and Plex Mono
 * faces are the client's Inter.
 */
final class Style5TitleScreen extends UnitScreen {

    private static final GuiTexture ART = GuiTexture.classpath("/assets/kuruma/textures/start/style5/background.png");
    private static final float ART_WIDTH = 1270;
    private static final float ART_HEIGHT = 999;
    private static final float LEFT = 56;
    private static final float COLUMN = 340;
    private static final float BUTTON = 50;
    private static final float GAP = 9;
    private static final float EXIT = 108;
    private static final long CONFIRM_MILLIS = 3_000;
    private static final long INTRO_MILLIS = 450;

    private final LocalizationService lang;
    private final ClientBranding branding;
    private final Style5Kit.Hover[] hovers = {new Style5Kit.Hover(), new Style5Kit.Hover(), new Style5Kit.Hover(),
        new Style5Kit.Hover()};
    private final Style5Kit.OneChar glyph = new Style5Kit.OneChar();
    private final String version = SharedConstants.getCurrentVersion().name();
    private long opened = System.currentTimeMillis();
    private float driftX;
    private float driftY;
    private long confirmUntil;
    private long clockSecond = -1;
    private String hours = "";
    private String minutes = "";
    private String weekday = "";
    private String date = "";
    private String label = "";
    private String greeting = "";
    private String welcomeBack = "";
    private String subtitle = "";
    private String account = "";
    private String[] buttons = new String[5];
    private String[] notice = new String[2];
    private String nick = "";
    private String initial = "";

    Style5TitleScreen(StartScreenContext context) {
        super(Component.literal(context.services().require(ClientBranding.class).name()), context, 1);
        lang = context.services().require(LocalizationService.class);
        branding = context.services().require(ClientBranding.class);
    }

    @Override
    protected float guiPerUnit(ClientTheme theme) {
        return height / Style5Kit.DESIGN_HEIGHT;
    }

    /** Reads the texts again: a new layout follows a change of language or account. */
    @Override
    protected void init() {
        User user = minecraft.getUser();
        nick = user.getName();
        initial = nick.isEmpty() ? "?" : nick.substring(0, 1).toUpperCase(Locale.ROOT);
        label = text("label");
        greeting = text("greeting");
        welcomeBack = lang.get("startscreen.style5.welcomeback").formatted(nick);
        subtitle = text("subtitle");
        account = text("account");
        buttons = new String[] {text("multiplayer"), text("singleplayer"), text("options"), text("quit"), text("confirm")};
        notice = new String[] {lang.get("startscreen.style5.notice").formatted(branding.name()),
            lang.get("startscreen.style5.build").formatted(version)};
        clockSecond = -1;
    }

    private String text(String key) {
        return lang.get("startscreen.style5." + key);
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
        beginUnits(graphics, mouseX, mouseY);
        long now = System.currentTimeMillis();
        art(graphics);
        if (Style5Welcome.active(now)) {
            // The greeting plays alone, the buttons wait for it: no region is placed.
            Style5Welcome.render(graphics, wide, high, now);
            opened = now;
            endUnits(graphics);
            super.render(graphics, mouseX, mouseY, partialTick);
            return;
        }
        float intro = 1 - (float) Math.pow(1 - Math.min(1, (now - opened) / (double) INTRO_MILLIS), 3);
        var pose = graphics.pose();
        pose.pushMatrix().translate(0, (1 - intro) * 22);
        logo(graphics);
        clock(graphics, now);
        welcome(graphics, now);
        float lineHeight = Fonts.lineHeight(FontFamily.INTER, 11) * 1.5f;
        for (int i = 0; i < notice.length; i++) {
            Draw.text(graphics, FontFamily.INTER, 11, notice[i], LEFT, high - 44 - lineHeight * (notice.length - i),
                Style5Kit.MUTED4);
        }
        pose.popMatrix();
        if (intro < 0.999f) {
            Draw.rect(graphics, 0, 0, wide, high, Argb.fade(0xC8060908, 1 - intro));
        }
        endUnits(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    /** The art covering the screen with room to drift up to 42 by 26 units against the pointer. */
    private void art(GuiGraphics graphics) {
        float towardsX = Math.clamp((pointerX - wide / 2) / (wide / 2), -1, 1);
        float towardsY = Math.clamp((pointerY - high / 2) / (high / 2), -1, 1);
        driftX += (towardsX - driftX) * 0.08f;
        driftY += (towardsY - driftY) * 0.08f;
        float cover = Math.max(wide / ART_WIDTH, high / ART_HEIGHT) * 1.07f;
        float w = ART_WIDTH * cover;
        float h = ART_HEIGHT * cover;
        float x = (wide - w) / 2 - driftX * Math.min((w - wide) / 2, 42);
        float y = (high - h) / 2 - driftY * Math.min((h - high) / 2, 26);
        Draw.sprite(graphics, ART, x, y, w, h, 0xFFFFFFFF);
        Draw.gradientRect(graphics, 0, 0, wide, high, 0, 0x80060908, 0x00060908, 0x00060908, 0x80060908);
    }

    /** The client's name in lower case with the accent dot, centred 44 from the top. */
    private void logo(GuiGraphics graphics) {
        String name = branding.name().toLowerCase(Locale.ROOT);
        float size = 23;
        float nameWidth = Fonts.width(FontFamily.INTER_BOLD, size, name);
        float x = wide / 2 - (nameWidth + Fonts.width(FontFamily.INTER_BOLD, size, ".")) / 2;
        Draw.text(graphics, FontFamily.INTER_BOLD, size, name, x, 44, Style5Kit.TEXT);
        Draw.text(graphics, FontFamily.INTER_BOLD, size, ".", x + nameWidth, 44, Style5Kit.ACCENT);
    }

    /** Hours and minutes 44 high with a colon of two dots, the date under them; 56 from the right. */
    private void clock(GuiGraphics graphics, long now) {
        if (now / 1000 != clockSecond) {
            clockSecond = now / 1000;
            LocalTime time = LocalTime.now();
            hours = two(time.getHour());
            minutes = two(time.getMinute());
            Locale locale = Locale.forLanguageTag(minecraft.options.languageCode.replace('_', '-'));
            LocalDate day = LocalDate.now();
            String week = day.getDayOfWeek().getDisplayName(TextStyle.SHORT, locale);
            weekday = week.isEmpty() ? "" : week.substring(0, 1).toUpperCase(locale) + week.substring(1) + ", ";
            date = day.getDayOfMonth() + " " + day.getMonth().getDisplayName(TextStyle.FULL, locale);
        }
        float size = 44;
        float gap = size * 0.15f;
        float dot = size * 0.10f;
        FontFamily face = FontFamily.INTER_MEDIUM;
        float right = wide - 56;
        float hoursWidth = Fonts.width(face, size, hours);
        float x = right - (hoursWidth + 2 * gap + dot + Fonts.width(face, size, minutes));
        Draw.text(graphics, face, size, hours, x, 38, Style5Kit.TEXT);
        float colon = x + hoursWidth + gap;
        Draw.roundRect(graphics, colon, 38 + size * 0.52f, dot, dot, dot / 2, Style5Kit.TEXT);
        Draw.roundRect(graphics, colon, 38 + size * 0.74f, dot, dot, dot / 2, Style5Kit.TEXT);
        Draw.text(graphics, face, size, minutes, colon + dot + gap, 38, Style5Kit.TEXT);
        float small = 12.5f;
        float spacing = 0.06f * small;
        float dateWidth = Fonts.width(FontFamily.INTER, small, date) + spacing * Math.max(0, date.length() - 1);
        float dayWidth = Fonts.width(FontFamily.INTER, small, weekday) + spacing * weekday.length();
        float dateY = 38 + size + 6;
        Style5Kit.spaced(graphics, FontFamily.INTER, small, weekday, right - dateWidth - dayWidth, dateY, Style5Kit.MUTED2,
            spacing, glyph);
        Style5Kit.spaced(graphics, FontFamily.INTER, small, date, right - dateWidth, dateY, Style5Kit.TEXT3, spacing, glyph);
    }

    private static String two(int value) {
        return value < 10 ? "0" + value : Integer.toString(value);
    }

    /** The greeting, the account row and the buttons, from 300 down at 56 from the left. */
    private void welcome(GuiGraphics graphics, long now) {
        float y = 300;
        Style5Kit.spaced(graphics, FontFamily.INTER_BOLD, 10, label, LEFT, y, Style5Kit.ACCENT, 3, glyph);
        y += Fonts.lineHeight(FontFamily.INTER_BOLD, 10) + 14;
        float big = 38;
        float line = big * 1.15f;
        Draw.text(graphics, FontFamily.INTER_BOLD, big, greeting, LEFT, y, Style5Kit.TEXT);
        Draw.text(graphics, FontFamily.INTER_BOLD, big, welcomeBack, LEFT, y + line, Style5Kit.TEXT);
        y += 2 * line + 8;
        Draw.text(graphics, FontFamily.INTER, 14, subtitle, LEFT, y, Style5Kit.MUTED2);
        y += Fonts.lineHeight(FontFamily.INTER, 14) + 28;
        float avatar = 38;
        Draw.shape(graphics, LEFT, y, avatar, avatar, avatar / 2, avatar / 2, avatar / 2, avatar / 2, 0, 0, 0xFF2A3830,
            0xFF2A3830, 0xFF101613, 0xFF101613);
        Draw.text(graphics, FontFamily.INTER_BOLD, 12, initial, LEFT + (avatar - Fonts.width(FontFamily.INTER_BOLD, 12, initial)) / 2,
            y + (avatar - Fonts.lineHeight(FontFamily.INTER_BOLD, 12)) / 2, Style5Kit.ACCENT);
        float textX = LEFT + avatar + 12;
        Draw.sprite(graphics, Style5Kit.PERSON, textX, y + 1, 9, 9, Style5Kit.MUTED2);
        Style5Kit.spaced(graphics, FontFamily.INTER, 10.5f, account, textX + 13, y + 1, Style5Kit.MUTED2, 0.84f, glyph);
        Draw.text(graphics, FontFamily.INTER_BOLD, 13, nick, textX, y + 18, Style5Kit.TEXT);
        y += avatar + 18;

        boolean confirming = now < confirmUntil;
        button(graphics, 0, LEFT, y, COLUMN, true, Style5Kit.PLAYERS, buttons[0], Style5Kit.INK, false, now,
            () -> minecraft.setScreen(new JoinMultiplayerScreen(this)));
        y += BUTTON + GAP;
        button(graphics, 1, LEFT, y, COLUMN, false, Style5Kit.PERSON, buttons[1], Style5Kit.TEXT2, false, now,
            () -> minecraft.setScreen(new SelectWorldScreen(this)));
        y += BUTTON + GAP;
        float options = COLUMN - EXIT - GAP;
        button(graphics, 2, LEFT, y, options, false, Style5Kit.GEAR, buttons[2], Style5Kit.TEXT2, false, now,
            () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)));
        button(graphics, 3, LEFT + options + GAP, y, EXIT, false, Style5Kit.POWER, confirming ? buttons[4] : buttons[3],
            confirming ? Style5Kit.DANGER : Style5Kit.TEXT4, true, now, this::quit);
    }

    private void button(GuiGraphics graphics, int index, float x, float y, float w, boolean primary, GuiTexture icon,
                        String text, int color, boolean exit, long now, Runnable action) {
        boolean over = over(x, y, w, BUTTON);
        if (over) {
            point();
        }
        Style5Kit.button(graphics, x, y, w, BUTTON, primary, icon, text, color, hovers[index].update(over, now), exit, exit);
        region(x, y, w, BUTTON, action);
    }

    /** The first click arms quitting for three seconds; the second quits. */
    private void quit() {
        long now = System.currentTimeMillis();
        if (now < confirmUntil) {
            minecraft.stop();
        } else {
            confirmUntil = now + CONFIRM_MILLIS;
        }
    }
}
