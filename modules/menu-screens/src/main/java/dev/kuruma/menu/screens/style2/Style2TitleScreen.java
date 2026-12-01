package dev.kuruma.menu.screens.style2;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.BrandMark;
import dev.kuruma.render.Draw;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/**
 * Style 2's main menu (ADR-0232), laid out in GUI pixels as the reference: the client mark, the
 * client's name and a greeting with the player's name above a column of the game's own buttons
 * (singleplayer, multiplayer) with options and quit side by side two rows below them, the version at
 * the bottom left, the latest devlog entry in a card at the bottom right, and a gamepad button at the
 * bottom left that opens the games. Everything fades in over twenty frames. The keys 1/S, 2/M, 4/O
 * and 5/Q press the buttons.
 *
 * <p>Departures: the reference's account manager (its third button, key 3/A) is left out - accounts
 * are not carried over - and the games are not locked behind a promo code; the devlog does not
 * open its link.
 */
final class Style2TitleScreen extends Screen {

    static final String STYLE = "style2";
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int SMALL_WIDTH = 98;
    private static final int GAP = 4;
    private static final int PADDING = 6;
    private static final int MIN_MAIN_WIDTH = 108;
    private static final String[][] GREETINGS = {
        {"morning", "morning.soft", "morning.light"},
        {"afternoon", "afternoon.soft", "afternoon.bright"},
        {"evening", "evening.soft", "evening.warm"},
        {"night", "night.soft", "night.late"}
    };
    private static final int KEY_1 = 49;
    private static final int KEY_KP_1 = 321;

    private final StartScreenContext context;
    private final ClientTheme theme;
    private final LocalizationService lang;
    private final String brand;
    private final List<Button> buttons = new ArrayList<>();
    private final String version = SharedConstants.getCurrentVersion().name();
    private float alpha;
    private Card devlogCard = Card.NONE;
    private Card gamesCard = Card.NONE;

    Style2TitleScreen(StartScreenContext context) {
        super(Component.literal(context.services().require(ClientBranding.class).name()));
        this.context = context;
        this.theme = context.services().require(ClientTheme.class);
        this.lang = context.services().require(LocalizationService.class);
        this.brand = context.services().require(ClientBranding.class).name();
    }

    private String text(String key) {
        return lang.get("startscreen.style2." + key);
    }

    /** A clickable plate, in GUI pixels. */
    private record Card(float x, float y, float w, float h) {
        static final Card NONE = new Card(0, 0, 0, 0);

        boolean holds(double px, double py) {
            return Style2Kit.inside(px, py, x, y, w, h);
        }
    }

    /** The row of the first button; the header sits above it. */
    private int firstRow() {
        return Math.max(24, height / 2 - 2);
    }

    @Override
    protected void init() {
        alpha = 0.0f;
        buttons.clear();
        int wide = Mth.clamp(width - 2 * PADDING, MIN_MAIN_WIDTH, BUTTON_WIDTH);
        int narrow = Mth.clamp((wide - GAP) / 2, 48, SMALL_WIDTH);
        int left = Math.max(PADDING, width / 2 - wide / 2);
        int pitch = BUTTON_HEIGHT + GAP;
        int first = firstRow();
        add(left, first, wide, BUTTON_HEIGHT, "singleplayer", () -> minecraft.setScreen(new SelectWorldScreen(this)));
        add(left, first + pitch, wide, BUTTON_HEIGHT, "multiplayer",
            () -> minecraft.setScreen(new JoinMultiplayerScreen(this)));
        int last = first + 4 * pitch + 4;
        add(left, last, narrow, BUTTON_HEIGHT, "options",
            () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)));
        add(left + wide - narrow, last, narrow, BUTTON_HEIGHT, "exit", () -> minecraft.stop());
        setFocused(null);
    }

    private void add(int x, int y, int w, int h, String key, Runnable action) {
        Button button = Button.builder(Component.literal(text(key)), b -> action.run()).bounds(x, y, w, h).build();
        button.setAlpha(alpha);
        buttons.add(addRenderableWidget(button));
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
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        alpha = Math.min(1.0f, alpha + 0.05f);
        for (Button button : buttons) {
            button.setAlpha(alpha);
        }
        super.render(graphics, mouseX, mouseY, partialTick);
        header(graphics);
        Palette palette = Style2Kit.palette(theme);
        devlog(graphics, mouseX, mouseY, palette);
        games(graphics, mouseX, mouseY, palette);
    }

    private void header(GuiGraphics graphics) {
        int centre = width / 2;
        int first = firstRow();
        float mark = Mth.clamp(Math.min(width * 0.22f, height * 0.18f), 24.0f, 42.0f);
        float mid = height * 0.5f;
        float markY = Mth.clamp(mid - 98.0f, 18.0f, first - 58.0f);
        float nameY = Mth.clamp(mid - 48.0f, markY + mark + 8.0f, first - 24.0f);
        float hello = Mth.clamp(mid - 21.0f, nameY + 12.0f, first - 8.0f);
        Draw.sprite(graphics, BrandMark.GUI, centre - mark / 2.0f, markY, mark, mark, Style2Kit.at(0xFFFFFF, alpha));
        Style2Kit.centered(graphics, 12, brand, centre, nameY, Style2Kit.at(0xEBEEF5, alpha));
        Style2Kit.centered(graphics, 6, greeting() + ", " + name(), centre, hello, Style2Kit.at(0xA0A8B4, alpha));
        graphics.drawString(font, version, 4, Math.max(4, height - 12), Style2Kit.at(0xB8C0CC, alpha));
    }

    private String name() {
        String name = minecraft.getUser().getName();
        return name == null || name.isBlank() ? "Player" : name;
    }

    /** One of three greetings for the time of day, the same all day for the same player. */
    private String greeting() {
        int hour = LocalTime.now().getHour();
        String[] keys = GREETINGS[hour >= 5 && hour < 12 ? 0 : hour >= 12 && hour < 17 ? 1 : hour >= 17 && hour < 22 ? 2 : 3];
        int seed = (int) (LocalDate.now().toEpochDay() * 31L + name().toLowerCase(Locale.ROOT).hashCode());
        return text("greeting." + keys[Math.floorMod(seed, keys.length)]);
    }

    /** A translucent plate in the palette's colours, brighter under the pointer. */
    private void plate(GuiGraphics graphics, Card card, float radius, boolean hot, Palette palette) {
        int fill = Style2Kit.replace(palette.mainGui(), (int) (alpha * 140 * (hot ? 1.0f : 0.8f)));
        int edge = Style2Kit.replace(palette.guiRect(), (int) (alpha * (hot ? 120 : 60)));
        Style2Kit.panel(graphics, card.x(), card.y(), card.w(), card.h(), radius, 0.5f, fill, edge);
    }

    private void devlog(GuiGraphics graphics, int mouseX, int mouseY, Palette palette) {
        List<Style2Devlogs> entries = Style2Devlogs.read(lang);
        if (alpha < 0.5f || entries.isEmpty()) {
            return;
        }
        Style2Devlogs newest = entries.get(0);
        devlogCard = new Card(width - 168.0f, height - 58.0f, 160.0f, 50.0f);
        plate(graphics, devlogCard, 4.0f, devlogCard.holds(mouseX, mouseY), palette);
        float textX = devlogCard.x() + 6.0f;
        Style2Kit.text(graphics, 5, text("devlog") + " " + newest.date(), textX, devlogCard.y() + 6.0f,
            Style2Kit.replace(palette.text(), (int) (alpha * 180)));
        int shade = Style2Kit.replace(palette.text(), (int) (alpha * 120));
        for (int i = 0; i < newest.lines().size(); i++) {
            Style2Kit.text(graphics, 4, "\u2022 " + newest.lines().get(i), textX, devlogCard.y() + 18.0f + 9.0f * i, shade);
        }
    }

    private void games(GuiGraphics graphics, int mouseX, int mouseY, Palette palette) {
        if (alpha < 0.5f) {
            return;
        }
        gamesCard = new Card(8.0f, height - 32.0f, 60.0f, 24.0f);
        plate(graphics, gamesCard, 5.0f, gamesCard.holds(mouseX, mouseY), palette);
        gamepad(graphics, gamesCard.x() + gamesCard.w() / 2.0f, gamesCard.y() + gamesCard.h() / 2.0f + 1.0f,
            Style2Kit.replace(palette.text(), (int) (alpha * 200)));
    }

    /** The gamepad glyph: a body, two grips, a cross on the left and three buttons on the right, dark on the body. */
    private static void gamepad(GuiGraphics graphics, float cx, float cy, int color) {
        Draw.roundRect(graphics, cx - 6.0f, cy - 3.5f, 12.0f, 7.0f, 2.0f, color);
        Draw.roundRect(graphics, cx - 5.5f - 1.5f, cy - 2.5f, 3.0f, 5.0f, 1.5f, color);
        Draw.roundRect(graphics, cx + 5.5f - 1.5f, cy - 2.5f, 3.0f, 5.0f, 1.5f, color);
        // Punched out of the body in a dark shade; in the body's own colour they would not show at all.
        int dim = Style2Kit.replace(0x000000, (int) (((color >>> 24) & 0xFF) * 0.6f));
        Draw.roundRect(graphics, cx - 4.0f - 0.75f, cy - 2.0f, 1.5f, 4.0f, 0.5f, dim);
        Draw.roundRect(graphics, cx - 4.0f - 2.0f, cy - 0.75f, 4.0f, 1.5f, 0.5f, dim);
        float r = 1.2f;
        Draw.roundRect(graphics, cx + 3.0f - r, cy - 3.0f - r, r * 2.0f, r * 2.0f, r, dim);
        Draw.roundRect(graphics, cx + 5.0f - r, cy - r, r * 2.0f, r * 2.0f, r, dim);
        Draw.roundRect(graphics, cx + 3.0f - r, cy + r, r * 2.0f, r * 2.0f, r, dim);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            if (devlogCard.holds(event.x(), event.y())) {
                minecraft.setScreen(new Style2DevlogsScreen(context, this, brand));
                return true;
            }
            if (gamesCard.holds(event.x(), event.y())) {
                minecraft.setScreen(new Style2GamesScreen(context, this));
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int key = event.key();
        int index = switch (key) {
            case KEY_1, KEY_KP_1, 83 -> 0;
            case KEY_1 + 1, KEY_KP_1 + 1, 77 -> 1;
            case KEY_1 + 3, KEY_KP_1 + 3, 79 -> 2;
            case KEY_1 + 4, KEY_KP_1 + 4, 81 -> 3;
            default -> -1;
        };
        if (index >= 0 && index < buttons.size()) {
            Button button = buttons.get(index);
            if (button.active && button.visible) {
                setFocused(button);
                button.onPress(event);
            }
            return true;
        }
        if (key == 256) {
            return true;
        }
        return super.keyPressed(event);
    }
}
