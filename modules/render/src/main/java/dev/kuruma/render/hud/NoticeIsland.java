package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.client.Notifications.Notice;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.Style5HudPanel;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The notifications element of every HUD layout: the layout's own stack, or, when the user chose
 * the island look, style 5's dynamic island (ADR-0186) in the layout's design.
 *
 * <p>The island is a pill 19 units high, 1 unit under the top edge, centred. Idle it shows the
 * player's face and shown name; the newest notice takes their place with a status dot that pops
 * and changes colour, and its text swaps only the part that changed; while a boss bar says the
 * player is in PvP a red dot carries the bar's digits. The pill's width follows its content with a
 * frame-rate independent ease. Left of it is the clock, right of it the connection icon, both black
 * or white by the scene behind them, read back from the GPU four times a second.
 */
public final class NoticeIsland implements HudRenderer<NotificationsView> {

    static final float HEIGHT = 19;
    static final float PADDING = 2.3f;
    static final float TOP = 1;
    private static final float TEXT = 8;
    /** The reference's rounded bold face; each design maps it to its own. */
    private static final FontFamily FACE = FontFamily.INTER_BOLD;
    private static final float TIMER_TEXT = 7;
    private static final float ICON = 8;
    private static final float SIDE = PADDING * 2.1f;
    private static final int ENABLED = 0xFF00FF00;
    private static final int DISABLED = 0xFFFF0000;
    /** The reference's colour of a low durability warning, (255, 211, 82). */
    private static final int WARNING = 0xFFFFD352;
    private static final int PVP = 0xFFFF0000;
    private static final long SAMPLE_MILLIS = 250;
    private static final GuiTexture CONNECTED =
        GuiTexture.classpath("/assets/kuruma/textures/hud/island/connected.png").mipmapped();
    private static final GuiTexture OFFLINE =
        GuiTexture.classpath("/assets/kuruma/textures/hud/island/offline.png").mipmapped();

    private final ClientTheme theme;
    private final SurfaceLook nativeLook;
    private final HudRenderer<NotificationsView> stack;
    private final IslandFade noticeFade = new IslandFade(300);
    private final IslandFade contentPop = new IslandFade(300);
    private final IslandFade pvpFade = new IslandFade(900);
    private final IslandFade connectionFade = new IslandFade(900);
    private final IslandFade sideTone = new IslandFade(520);
    private final SwapText noticeText = new SwapText(220);
    private final ScenePicker picker = new ScenePicker();
    private boolean island;
    private Notice shown;
    private Notice lastSeen;
    private int statusFrom = ENABLED;
    private int statusTo = ENABLED;
    private float width;
    private float textArea;
    private long lastFrame;
    private float frameSeconds = 1 / 60f;
    private long lastSample = Long.MIN_VALUE / 2;
    private float luminance = 0.5f;
    private boolean preferWhite = true;
    private Mode mode = Mode.IDLE;

    private enum Mode { IDLE, NOTICE, PVP }

    /**
     * @param nativeLook the layout's own design, used when the theme keeps it
     * @param stack      the layout's renderer for the stack look
     */
    public NoticeIsland(ClientTheme theme, SurfaceLook nativeLook, HudRenderer<NotificationsView> stack) {
        this.theme = theme;
        this.nativeLook = nativeLook;
        this.stack = stack;
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        island = view.look() == NotificationsView.Look.ISLAND;
        if (!island) {
            stack.measure(view, box);
            return;
        }
        long now = System.currentTimeMillis();
        frameSeconds = frameSeconds(System.nanoTime());
        view.refresh(now);
        Notice newest = view.size() > 0 ? view.notice(0) : null;
        boolean active = newest != null && now <= newest.expiresAt();
        noticeFade.set(active, now);
        if (active) {
            shown = newest;
        }
        float appear = noticeFade.value(now);
        boolean showNotice = shown != null && appear > 0.01f;
        if (showNotice && shown != lastSeen) {
            lastSeen = shown;
            noticeChanged(shown, now);
        }
        boolean pvp = !active && view.inPvp();
        pvpFade.set(view.inPvp(), now);
        connectionFade.set(view.connected(), now);
        mode = showNotice ? Mode.NOTICE : pvp ? Mode.PVP : Mode.IDLE;

        SurfaceLook design = design();
        float textWidth = switch (mode) {
            case NOTICE -> noticeWidth(design, now);
            case PVP -> design.width(FACE, TEXT, view.pvpText());
            case IDLE -> design.width(FACE, TEXT, view.playerName());
        };
        float end = endPadding(mode != Mode.IDLE);
        float target = HEIGHT + textWidth + PADDING + end;
        width = follow(width, target, frameSeconds);
        textArea = Math.max(0, Math.min(textWidth, width - HEIGHT - PADDING - end));
        if (!active && appear <= 0.01f) {
            shown = null;
            lastSeen = null;
            noticeText.reset();
        }
        float screen = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.size(width, HEIGHT);
        box.pin(screen / 2 - width / 2, TOP);
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        if (!island) {
            stack.draw(graphics, view, box);
            return;
        }
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        SurfaceLook design = design();
        Palette palette = design.paletteFor(theme);
        panel(graphics, design, palette, x, y, width, HEIGHT, opacity);
        int text = Argb.fade(palette.text(), opacity);
        float textY = y + (HEIGHT - TEXT) / 2;
        float textX = x + HEIGHT;
        switch (mode) {
            case NOTICE -> dot(graphics, x, y, opacity, now);
            case PVP -> pvp(graphics, design, view, x, y, palette.text(), opacity, now);
            case IDLE -> face(graphics, design, x, y, opacity);
        }
        // The text stops where the pill's width, still catching up, ends.
        graphics.enableScissor((int) Math.floor(textX), (int) Math.floor(y), (int) Math.ceil(textX + textArea),
            (int) Math.ceil(y + HEIGHT));
        switch (mode) {
            case NOTICE -> notice(graphics, design, textX, textY, palette.text(), opacity, now);
            case PVP -> design.text(graphics, FACE, TEXT, view.pvpText(), textX, textY, text);
            case IDLE -> design.text(graphics, FACE, TEXT, view.playerName(), textX, textY, text);
        }
        graphics.disableScissor();
        sides(graphics, design, view, x, y, opacity, now);
    }

    private SurfaceLook design() {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), nativeLook);
        return look == null ? SurfaceLook.STYLE1 : look;
    }

    private float frameSeconds(long nanos) {
        if (lastFrame == 0) {
            lastFrame = nanos;
            return 1 / 60f;
        }
        float seconds = (nanos - lastFrame) / 1e9f;
        lastFrame = nanos;
        return Math.clamp(seconds, 0, 0.1f);
    }

    /** The space after the text: wider beside a status dot, as the reference. */
    static float endPadding(boolean status) {
        return PADDING * (status ? 3.3f : 1.35f);
    }

    /**
     * The width after one frame of {@code seconds}: from 0.6 of the target when it starts, then a
     * share of the distance that is the larger of 0.08 and {@code 1 - e^(-7.5 s)}.
     */
    static float follow(float width, float target, float seconds) {
        if (width <= 0.01f) {
            return Math.max(1, target * 0.6f);
        }
        float share = (float) (1 - Math.exp(-7.5 * Math.clamp(seconds, 0, 1)));
        share = Math.clamp(Math.max(0.08f, share), 0, 1);
        return width + (target - width) * share;
    }

    private void noticeChanged(Notice notice, long now) {
        int status = status(notice);
        String line = line(notice);
        boolean changed = !line.equals(noticeText.current()) || status != statusTo;
        noticeText.set(line, now);
        if (changed) {
            statusFrom = Argb.mix(statusFrom, statusTo, contentPop.value(now));
            statusTo = status;
            contentPop.restart(now);
        }
    }

    /** The colour of a notice's dot: green on, red off, amber for a warning, green for the rest. */
    static int status(Notice notice) {
        Notifications.Presentation detail = notice.presentation();
        if (detail == null) {
            return ENABLED;
        }
        return switch (detail.kind()) {
            case ENABLED, EFFECT -> ENABLED;
            case DISABLED -> DISABLED;
            case WARNING -> WARNING;
        };
    }

    /**
     * A notice's line: for a switch, the feature's name and its state in lower case, as the
     * reference's "Name enabled"; otherwise the complete message.
     */
    static String line(Notice notice) {
        Notifications.Presentation detail = notice.presentation();
        if (detail != null && (detail.kind() == Notifications.Kind.ENABLED || detail.kind() == Notifications.Kind.DISABLED)) {
            String state = detail.detail().getString();
            if (!state.isEmpty()) {
                state = Character.toLowerCase(state.charAt(0)) + state.substring(1);
            }
            return detail.title().getString() + " " + state;
        }
        return notice.text().getString();
    }

    private float noticeWidth(SurfaceLook design, long now) {
        float current = design.width(FACE, TEXT, noticeText.current());
        if (!noticeText.swapping(now)) {
            return current;
        }
        return Math.max(current, design.width(FACE, TEXT, noticeText.previous()));
    }

    /** The status dot: it pops by 0.18 of its size and blends to the new colour over 300 ms. */
    private void dot(GuiGraphics graphics, float x, float y, float opacity, long now) {
        float alpha = noticeFade.value(now) * opacity;
        float t = contentPop.value(now);
        float base = HEIGHT - PADDING * 2;
        float diameter = base * (1 + (float) Math.sin(Math.PI * t) * 0.18f);
        float centerX = x + PADDING + base / 2;
        float centerY = y + HEIGHT / 2;
        int status = Argb.fade(Argb.mix(statusFrom, statusTo, t), alpha);
        Draw.roundRect(graphics, centerX - diameter / 2, centerY - diameter / 2, diameter, diameter, diameter / 2, status);
    }

    private void notice(GuiGraphics graphics, SurfaceLook design, float textX, float textY, int text, float opacity,
                        long now) {
        float alpha = noticeFade.value(now) * opacity;
        int color = Argb.fade(text, alpha);
        if (!noticeText.swapping(now)) {
            design.text(graphics, FACE, TEXT, noticeText.current(), textX, textY, color);
            return;
        }
        float p = noticeText.progress(now);
        float shift = Fonts.lineHeight(design.font(FACE), TEXT) * 0.55f;
        float prefix = design.width(FACE, TEXT, noticeText.prefix());
        float newMiddle = design.width(FACE, TEXT, noticeText.newMiddle());
        float oldMiddle = design.width(FACE, TEXT, noticeText.oldMiddle());
        float middle = textX + prefix;
        design.text(graphics, FACE, TEXT, noticeText.prefix(), textX, textY, color);
        design.text(graphics, FACE, TEXT, noticeText.suffix(), middle + newMiddle, textY, color);
        design.text(graphics, FACE, TEXT, noticeText.oldMiddle(), middle + (newMiddle - oldMiddle) / 2,
            textY - shift * p, Argb.fade(color, 1 - p));
        design.text(graphics, FACE, TEXT, noticeText.newMiddle(), middle, textY + shift * (1 - p), Argb.fade(color, p));
    }

    private void pvp(GuiGraphics graphics, SurfaceLook design, NotificationsView view, float x, float y, int text,
                     float opacity, long now) {
        float alpha = pvpFade.value(now) * opacity;
        float diameter = HEIGHT - PADDING * 2;
        float dotY = y + (HEIGHT - diameter) / 2;
        Draw.roundRect(graphics, x + PADDING, dotY, diameter, diameter, diameter / 2, Argb.fade(PVP, alpha));
        CharSequence timer = view.pvpTimer().isEmpty() ? "30" : view.pvpTimer();
        float timerWidth = design.width(FACE, TIMER_TEXT, timer);
        design.text(graphics, FACE, TIMER_TEXT, timer, x + PADDING + diameter / 2 - timerWidth / 2,
            y + (HEIGHT - TIMER_TEXT) / 2, Argb.fade(text, alpha));
    }

    private void face(GuiGraphics graphics, SurfaceLook design, float x, float y, float opacity) {
        float diameter = HEIGHT - PADDING * 2;
        float top = y + (HEIGHT - diameter) / 2;
        var player = Minecraft.getInstance().player;
        if (player != null) {
            Draw.face(graphics, player.getSkin().body().texturePath(), x + PADDING, top, diameter, diameter / 2.5f,
                Argb.fade(0xFFFFFFFF, opacity));
        } else {
            Draw.roundRect(graphics, x + PADDING, top, diameter, diameter, diameter / 2,
                Argb.fade(design.accent(theme), opacity * 170 / 255f));
        }
    }

    /** The clock on the left and the connection on the right, black or white by the scene behind. */
    private void sides(GuiGraphics graphics, SurfaceLook design, NotificationsView view, float x, float y,
                       float opacity, long now) {
        CharSequence clock = view.clock();
        float clockWidth = design.width(FACE, TEXT, clock);
        var window = Minecraft.getInstance().getWindow();
        float screenWidth = window.getGuiScaledWidth();
        float screenHeight = window.getGuiScaledHeight();
        if (now - lastSample > SAMPLE_MILLIS) {
            lastSample = now;
            float sampleY = Math.clamp(y + HEIGHT / 2 - 6, 0, screenHeight);
            picker.request(Math.clamp(x + width + SIDE + 6 + ICON / 2, 0, screenWidth), sampleY,
                Math.clamp(x - SIDE - clockWidth / 2 - 6, 0, screenWidth), sampleY, now);
        }
        picker.answered();
        float target = (ScenePicker.luminance(picker.color(0)) + ScenePicker.luminance(picker.color(1))) * 0.5f;
        luminance = smooth(luminance, Math.clamp(target, 0, 1), frameSeconds);
        preferWhite = prefersWhite(preferWhite, luminance);
        sideTone.set(preferWhite, now);
        int gray = tone(sideTone.value(now));
        int side = 0xFF000000 | gray << 16 | gray << 8 | gray;
        design.text(graphics, FACE, TEXT, clock, x - SIDE - clockWidth, y + (HEIGHT - TEXT) / 2, Argb.fade(side, opacity));
        float iconX = x + width + SIDE;
        float iconY = y + (HEIGHT - ICON) / 2;
        float good = connectionFade.value(now);
        Draw.sprite(graphics, CONNECTED, iconX, iconY, ICON, ICON, Argb.fade(side, good * opacity));
        Draw.sprite(graphics, OFFLINE, iconX, iconY, ICON, ICON, Argb.fade(side, (1 - good) * opacity));
    }

    /** The luminance after a frame: towards the target at 7.5 per second. */
    static float smooth(float current, float target, float seconds) {
        float share = (float) (1 - Math.exp(-7.5 * Math.clamp(seconds, 0, 1)));
        return current + (target - current) * share;
    }

    /** White text until the scene is brighter than 0.58, black until it is darker than 0.42. */
    static boolean prefersWhite(boolean white, float luminance) {
        if (white) {
            return !(luminance > 0.58f);
        }
        return luminance < 0.42f;
    }

    /** The grey of the side text for the tone's progress towards white, snapped at both ends. */
    static int tone(float towardsWhite) {
        float mix = towardsWhite > 0.99f ? 1 : towardsWhite < 0.01f ? 0 : towardsWhite;
        return Math.clamp(Math.round(255 * mix), 0, 255);
    }

    /** The pill in the design: style 5's HUD panel, style 7's blurred box, or the design's panel. */
    private void panel(GuiGraphics graphics, SurfaceLook design, Palette palette, float x, float y, float width,
                       float height, float opacity) {
        float radius = height / 2;
        int fill = palette.rect();
        if (design == SurfaceLook.STYLE5) {
            Style5HudPanel.panel(graphics, theme.style5HudVariant(), x, y, width, height, radius, radius, radius, radius,
                fill & 0xFFFFFF, design.accent(theme) & 0xFFFFFF, opacity);
        } else if (design == SurfaceLook.STYLE7) {
            Style7Look.blurred(graphics, x, y, width, height, radius, radius, radius, radius, Argb.fade(fill, opacity), 0,
                0, true);
        } else if (design == SurfaceLook.STYLE1) {
            Draw.frosted(graphics, x, y, width, height, radius, Argb.fade(fill, opacity));
            Draw.bordered(graphics, x, y, width, height, radius, radius, radius, radius, 2, 1, 0, 0, 0, 0,
                Argb.fade(palette.outline(), opacity));
        } else {
            design.panel(graphics, x, y, width, height, radius, Argb.fade(fill, opacity), Argb.fade(palette.outline(), opacity));
        }
    }

}
