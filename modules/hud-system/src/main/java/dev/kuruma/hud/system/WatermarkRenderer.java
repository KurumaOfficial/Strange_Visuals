package dev.kuruma.hud.system;

import dev.kuruma.render.Argb;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.WatermarkView;
import dev.kuruma.api.hud.WatermarkView.Part;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's watermark: a panel 26 high with the client's name and its sparkle, then each
 * chosen part after 5 units, all in white text of 13. A part switched on or off eases its share at
 * 15 a second (it slides in as it fades); the panel's width eases at 10 a second.
 *
 * <p>Every watermark setting works here, in System's way (ADR-0026): the logo and the name are
 * parts like the others; parts carry their icons when icons are shown; coloured separators are a
 * thin accent line between parts (System has no separators otherwise); the panel can be left out;
 * "split" gives each part a panel of its own, 5 apart. Parts are sized by their widest text, so the
 * panel does not jitter as numbers change.
 */
final class WatermarkRenderer implements HudRenderer<WatermarkView> {

    private static final float HEIGHT = 26;
    private static final float SIZE = 13;
    private static final float GAP = 5;
    private static final float ICON = 13;
    private static final float SPLIT_GAP = 5;
    private static final String NAME = "Kuruma";
    private static final GuiTexture LOGO = Look.icon("logo");
    private static final Part[] PARTS = {
        Part.ROLE, Part.USER, Part.FPS, Part.PING, Part.MEMORY, Part.CPU, Part.SERVER_IP, Part.TIME};

    private final Look look;
    private final float[] shown = new float[Part.values().length];
    private final GuiTexture[] icons = new GuiTexture[Part.values().length];
    private float width = -1;
    private long lastNanos;

    WatermarkRenderer(Look look) {
        this.look = look;
        icons[Part.ROLE.ordinal()] = Look.icon("role");
        icons[Part.USER.ordinal()] = Look.icon("user");
        icons[Part.FPS.ordinal()] = Look.icon("fps");
        icons[Part.PING.ordinal()] = Look.icon("ping");
        icons[Part.MEMORY.ordinal()] = Look.icon("memory");
        icons[Part.CPU.ordinal()] = Look.icon("cpu");
        icons[Part.SERVER_IP.ordinal()] = Look.icon("server");
        icons[Part.TIME.ordinal()] = Look.icon("clock");
    }

    private static boolean split(WatermarkView view) {
        return view.layout() == WatermarkView.Layout.SPLIT;
    }

    private static String name(WatermarkView view) {
        CharSequence text = view.text(Part.CLIENT_NAME);
        return text == null || text.isEmpty() ? NAME : text.toString();
    }

    /** The head: the name, then the sparkle 3 after it, as the reference; either may be hidden. */
    private static float head(WatermarkView view) {
        boolean logo = view.shows(Part.ICON);
        boolean name = view.shows(Part.CLIENT_NAME);
        if (!logo && !name) {
            return 0;
        }
        return (name ? Look.width(SIZE, name(view)) : 0) + (logo ? (name ? 3 : 0) + ICON : 0);
    }

    /** A part's full width without the gap before it: its icon and its widest text. */
    private float partWidth(WatermarkView view, Part part) {
        float icon = icons[part.ordinal()] != null && view.icons().visible() ? ICON + 3 : 0;
        return icon + Look.width(SIZE, view.widestText(part));
    }

    @Override
    public void measure(WatermarkView view, HudBox box) {
        long now = System.nanoTime();
        float seconds = lastNanos == 0 ? 1 : Math.min(1, (now - lastNanos) / 1e9f);
        lastNanos = now;
        float shares = 1 - (float) Math.exp(-seconds * 15);
        boolean split = split(view);
        float head = head(view);
        float target = split ? (head > 0 ? GAP + head + GAP : 0) : GAP + head;
        boolean any = head > 0;
        for (Part part : PARTS) {
            int index = part.ordinal();
            shown[index] += ((view.shows(part) ? 1 : 0) - shown[index]) * shares;
            if (shown[index] > 0.01f) {
                float step = split ? (any ? SPLIT_GAP : 0) + GAP + partWidth(view, part) + GAP : GAP + partWidth(view, part);
                target += step * shown[index];
                any = true;
            }
        }
        if (!split) {
            target += GAP;
        }
        float grow = 1 - (float) Math.exp(-seconds * 10);
        if (width < 0) {
            width = target;
        } else {
            width += (target - width) * grow;
            if (Math.abs(target - width) < 0.5f) {
                width = target;
            }
        }
        Look.size(box, width + 1, HEIGHT);
    }

    @Override
    public void draw(GuiGraphics graphics, WatermarkView view, HudBox box) {
        look.begin(graphics, box);
        boolean split = split(view);
        float head = head(view);
        long nowMillis = System.currentTimeMillis();
        if (view.background() && (!split || head > 0)) {
            look.panel(0, 0, split ? GAP + head + GAP : width + 1, HEIGHT, 8, 1);
        }
        float x = GAP;
        float y = 6.5f - 1;
        if (view.shows(Part.CLIENT_NAME)) {
            String name = name(view);
            look.text(SIZE, name, x, y, Look.WHITE, 1);
            x += Look.width(SIZE, name);
        }
        if (view.shows(Part.ICON)) {
            x += view.shows(Part.CLIENT_NAME) ? 3 : 0;
            look.icon(LOGO, x, y + 0.5f, ICON, Look.WHITE, 1);
            x += ICON;
        }
        if (split) {
            x = head > 0 ? GAP + head + GAP : 0;
        }
        boolean any = head > 0;
        for (Part part : PARTS) {
            float share = shown[part.ordinal()];
            if (share < 0.01f) {
                continue;
            }
            float partWidth = partWidth(view, part);
            float partX;
            if (split) {
                float panelX = x + (any ? SPLIT_GAP * share : 0);
                if (view.background()) {
                    look.panel(panelX, 0, GAP + partWidth + GAP, HEIGHT, 8, share);
                }
                partX = panelX + GAP;
                x += ((any ? SPLIT_GAP : 0) + GAP + partWidth + GAP) * share;
            } else {
                if (any && view.coloredSeparators()) {
                    int accent = view.separatorGradient()
                        ? dev.kuruma.api.anim.ColorCycles.accentFade(look.theme.accent(), 8, nowMillis)
                        : look.theme.accent();
                    look.fill(x + GAP / 2 - 0.5f, 7, 1, HEIGHT - 14, 0.5f, Argb.fade(accent | 0xFF000000, share));
                }
                partX = x + GAP * share;
                x += (GAP + partWidth) * share;
            }
            GuiTexture icon = icons[part.ordinal()];
            if (icon != null && view.icons().visible()) {
                look.icon(icon, partX, y + 0.5f, ICON, look.iconColor(view.icons(), Look.WHITE, nowMillis), share);
                partX += ICON + 3;
            }
            look.text(SIZE, view.text(part), partX, y, Look.WHITE, share);
            any = true;
        }
        look.end();
    }
}
