package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TargetHudView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.HudBlur;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import dev.kuruma.render.TargetHudParticles;
import dev.kuruma.render.hud.CachedFormat;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's TargetHud in its two styles. Default: a 100x36 panel with a face, the name, a
 * thin health line with the value riding on it and the equipment in a strip above. Round: a 120x46
 * panel with a large face, the name, "HP: n" and a thick health bar. Both pop in and out with the
 * chosen easing, a ring fills beside them while the target uses an item, and particles burst from
 * the face or the health bar when the target is hit.
 */
final class TargetHudRenderer implements HudRenderer<TargetHudView> {
    /** The health texts of the layouts, formatted only when the health changes (P-10). */
    private static final CachedFormat HEALTH_SHORT = new CachedFormat(Locale.ROOT, "%.1f", text -> text.replace(".0", ""));
    private static final CachedFormat HEALTH_LABELLED = new CachedFormat(Locale.ROOT, "%.1f", text -> "HP: " + text.replace(".0", ""));
    private static final CachedFormat HEALTH_COMMA = new CachedFormat(Locale.ROOT, "%.1f", text -> "HP / " + text.replace('.', ','));
    private static final CachedFormat HEALTH_US = new CachedFormat(Locale.US, "%.1f");

    /** The gold of absorption hearts. */
    private static final int ABSORPTION = 0xFFFFC93C;

    private static final float BAR_UNITS = 61;
    private static final float S = Style7Card.SCALE;
    private static final float STYLE7_MARGIN = Style7Card.MARGIN;
    private static final float STYLE7_HEAD = 27.0f * S;
    private static final float STYLE7_WIDTH = 115.0f * S;
    private static final float STYLE7_HEIGHT = STYLE7_HEAD + STYLE7_MARGIN * 1.5f;

    private final ClientTheme theme;
    private final TargetHudParticles particles = new TargetHudParticles();
    private float shown;
    private boolean forwards;
    private long lastFrame;
    private float useShown;
    private float barFrom;
    private float barTo = -1;
    private long barSince;
    private int hits = -1;

    /** Which card the layout draws: the shared ones, or a style's own. */
    enum Card { SHARED, STYLE6, STYLE7 }

    private static final float STYLE6_WIDTH = 130;
    private static final float STYLE6_HEIGHT = 42;

    /** Style 7's card ({@code TargetHUDModule}) instead of the reference's, in the style 7 layout. */
    private final boolean style7;
    private final boolean style6;
    private final Style7Tones tones = new Style7Tones();
    private final Style6Card style6Card;
    /** The health bar's eased fraction before the shared cards' 2-unit floor. */
    private float barFraction;

    private final Style6Unit unit;

    TargetHudRenderer(ClientTheme theme, Card card, Style6Unit unit) {
        this.theme = theme;
        this.unit = unit;
        this.style7 = card == Card.STYLE7;
        this.style6 = card == Card.STYLE6;
        this.style6Card = new Style6Card(theme);
    }

    private float width(TargetHudView view) {
        return style7 ? STYLE7_WIDTH : style6 ? STYLE6_WIDTH : view.style() == TargetHudView.Style.ROUND ? 120 : 100;
    }

    private float height(TargetHudView view) {
        return style7 ? STYLE7_HEIGHT : style6 ? STYLE6_HEIGHT : view.style() == TargetHudView.Style.ROUND ? 46 : 36;
    }

    @Override
    public void measure(TargetHudView view, HudBox box) {
        float width = width(view) * view.scale();
        float height = height(view) * view.scale();
        box.size(width, height);
        if (view.worldAnchored()) {
            // Style 6 measures in its unit; the world point is in GUI units.
            float factor = style6 ? unit.factor() : 1;
            float x = view.worldCenterX() / factor;
            float y = view.worldCenterY(height * factor) / factor;
            if (!Float.isNaN(x) && !Float.isNaN(y)) {
                box.pin(x - width / 2, y - height / 2);
            }
        }
    }


    /** The health bar's length in the reference's 61 units, easing to a new value over 150 ms. */
    private float bar(TargetHudView view, long now) {
        float target = view.maxHealth() <= 0 ? 0 : view.health() / view.maxHealth() * BAR_UNITS;
        float current = barTo < 0 ? target : barFrom + (barTo - barFrom) * TargetHudView.Easing.DECELERATE.apply(Math.min(1, (now - barSince) / 150f));
        if (barTo < 0) {
            barFrom = barTo = target;
        } else if (Math.abs(barTo - target) > 0.1f) {
            barFrom = current;
            barTo = target;
            barSince = now;
        }
        barFraction = Math.clamp(current / BAR_UNITS, 0, 1);
        return target > 0 ? Math.clamp(current, 2, BAR_UNITS) : current;
    }

    @Override
    public void draw(GuiGraphics graphics, TargetHudView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        long nanos = System.nanoTime();
        float frameMillis = lastFrame == 0 ? 0 : (nanos - lastFrame) / 1_000_000f;
        lastFrame = nanos;
        forwards = view.showing();
        float step = frameMillis / Math.max(1, view.animationMillis());
        shown = forwards ? Math.min(1, shown + step) : Math.max(0, shown - step);
        useShown = view.usingItem() ? Math.min(1, useShown + frameMillis / 200) : Math.max(0, useShown - frameMillis / 200);

        float width = width(view);
        float height = height(view);
        float bar = bar(view, now);
        if (hits < 0) {
            hits = view.hits();
        } else if (hits != view.hits()) {
            hits = view.hits();
            if (view.particles()) {
                burst(view, bar);
            }
        }

        float centerX = box.x() + box.width() / 2;
        float centerY = box.y() + box.height() / 2;
        float eased = view.easing().apply(shown);
        boolean scales = view.motion() != TargetHudView.Motion.FADE;
        boolean fades = view.motion() != TargetHudView.Motion.SCALE;
        float alpha = (fades ? eased : 1) * box.opacity();
        if (eased > 0.01f && alpha > 0.01f) {
            float scale = view.scale() * (scales ? eased : 1);
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-width / 2, -height / 2);
            if (view.showUseProgress()) {
                usingItem(graphics, view, height, alpha);
            }
            if (style7) {
                style7(graphics, view, bar / BAR_UNITS, alpha);
            } else if (style6) {
                style6(graphics, view, alpha);
            } else if (view.style() == TargetHudView.Style.ROUND) {
                round(graphics, view, width, height, bar, alpha);
            } else {
                standard(graphics, view, width, height, bar, alpha);
            }
            graphics.pose().popMatrix();
        }
        if (!particles.isEmpty()) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(view.scale(), view.scale());
            graphics.pose().translate(-width / 2, -height / 2);
            particles.draw(graphics, view, theme);
            graphics.pose().popMatrix();
        }
    }

    private void burst(TargetHudView view, float bar) {
        boolean round = view.style() == TargetHudView.Style.ROUND;
        float x;
        float y;
        if (style7) {
            float left = STYLE7_HEIGHT + STYLE7_MARGIN * 0.9f;
            float barWidth = STYLE7_WIDTH - STYLE7_HEIGHT - STYLE7_MARGIN * 1.8f;
            boolean atBar = view.spawnAt() == TargetHudView.SpawnAt.HP_BAR;
            x = atBar ? left + barWidth * bar / BAR_UNITS : STYLE7_MARGIN / 1.2f + STYLE7_HEAD / 2;
            y = atBar ? STYLE7_MARGIN * 0.9f + 7.0f * S + STYLE7_MARGIN * 0.6f : STYLE7_HEIGHT / 2;
        } else if (view.spawnAt() == TargetHudView.SpawnAt.HP_BAR) {
            x = round ? 48 + bar * 68 / BAR_UNITS : 34 + bar;
            y = round ? 36.5f : 28;
        } else {
            x = round ? 23 : 15;
            y = round ? 23 : 18;
        }
        particles.burst(view, theme, x, y);
    }

    /** The accent at the four corner phases of the reference's {@code roundClientColor}. */
    private void accentBar(GuiGraphics graphics, float x, float y, float width, float height, float radius, float alpha) {
        Draw.gradientRect(graphics, x, y, width, height, radius,
            Argb.fade(Style1Palette.accent(theme, 0), alpha), Argb.fade(Style1Palette.accent(theme, 90), alpha),
            Argb.fade(Style1Palette.accent(theme, 180), alpha), Argb.fade(Style1Palette.accent(theme, 270), alpha));
    }

    private void accentGlow(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                            float softness, float alpha) {
        float pixel = (float) (1.0 / Minecraft.getInstance().getWindow().getGuiScale());
        float glow = 0.2f * alpha;
        Draw.shape(graphics, x, y, width, height, radius, radius, radius, radius, Math.min(8, softness * pixel), 0,
            Argb.fade(Style1Palette.accent(theme, 0), glow), Argb.fade(Style1Palette.accent(theme, 90), glow),
            Argb.fade(Style1Palette.accent(theme, 180), glow), Argb.fade(Style1Palette.accent(theme, 270), glow));
    }

    private static String healthText(float health) {
        return HEALTH_SHORT.of(health);
    }

    private static float hurtScale(int hurtTime) {
        return hurtTime > 0 ? (float) (1 - 0.075 * Math.sin(hurtTime / 10.0 * Math.PI)) : 1;
    }

    /** White with green and blue divided by {@code 1 + hurt / 4}: the face reddens when hit. */
    private static int hurtTint(int hurtTime, float alpha) {
        float divisor = 1 + hurtTime / 4f;
        int gb = Math.min(255, Math.round(255 / divisor));
        return Argb.fade(0xFFFF0000 | gb << 8 | gb, alpha);
    }

    private static void face(GuiGraphics graphics, TargetHudView view, float x, float y, float size, float radius,
                             float alpha) {
        float scale = hurtScale(view.hurtTime());
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + size / 2, y + size / 2);
        graphics.pose().scale(scale, scale);
        if (view.skin() != null) {
            Draw.roundRect(graphics, -size / 2, -size / 2, size, size, radius, Argb.fade(Style1Palette.rect(1), alpha));
            Draw.face(graphics, view.skin(), -size / 2, -size / 2, size, radius, hurtTint(view.hurtTime(), alpha));
        }
        graphics.pose().popMatrix();
    }

    private static void name(GuiGraphics graphics, String name, float x, float y, float width, float height,
                             float textX, float textY, float alpha) {
        boolean clip = HudKit.boldWidth(18, name) > 60;
        if (clip) {
            graphics.enableScissor((int) x, (int) y, (int) (x + width - 1), (int) (y + height));
        }
        HudKit.boldText(graphics, 18, name, textX, clip ? textY + 1 : textY, Argb.fade(Style1Palette.text(1), alpha));
        if (clip) {
            graphics.disableScissor();
        }
    }

    private void standard(GuiGraphics graphics, TargetHudView view, float width, float height, float bar, float alpha) {
        HudKit.panel(graphics, 0, 0, width, height, 3, 3, 3, 3, Style1Palette.rect(view.backAlpha()), alpha);
        boolean clip = HudKit.boldWidth(18, view.name()) > 60;
        name(graphics, view.name(), 0, 0, width, height, 34, clip ? 7 : 8, alpha);
        Draw.roundRect(graphics, 34, 27, BAR_UNITS, 2, 0.75f, Argb.fade(0xFF060712, alpha));
        accentGlow(graphics, 34, 27, bar, 2, 1, 4, alpha);
        accentBar(graphics, 34, 27, bar, 2, 0.75f, alpha);
        absorption(graphics, view, 34, 27, bar, 2, 0.75f, alpha);
        String hp = healthText(view.health());
        float textWidth = HudKit.boldWidth(14, hp);
        HudKit.boldText(graphics, 14, hp, Math.clamp(34 + bar - textWidth / 2, 34, 95 - textWidth), 21,
            Argb.fade(Style1Palette.text(1), alpha));
        face(graphics, view, 5, 5.5f, 25, 3, alpha);
        if (view.showEquipment()) {
            equipment(graphics, view.equipment(), width, alpha, view.backAlpha());
        }
    }

    private static void equipment(GuiGraphics graphics, List<ItemStack> items, float width, float alpha, float backAlpha) {
        if (items.isEmpty()) {
            return;
        }
        float x = width / 2 - items.size() * 5.5f;
        float y = -13;
        HudKit.panel(graphics, x, y, items.size() * 11, 11, 2.5f, 2.5f, 2.5f, 2.5f, Style1Palette.rect(backAlpha), alpha);
        for (int i = 0; i < items.size(); i++) {
            HudKit.item(graphics, items.get(i), x + 0.5f + i * 11, y + 0.5f, 0.5f, true);
        }
    }

    /**
     * Style 6's target card ({@code TargetHudComponent}): a panel 130 by 42, radius 8, from
     * (13, 13, 17) at the top to (17, 17, 23); the face 22 across at (7, 6), radius 4, on a frame
     * half a unit wider from (23, 23, 30) to (18, 18, 24), reddened by the hurt time; beside it at
     * 34 the name (medium 8, white, faded out over its last 12 units when too long) and under it
     * "HP / 20,0" (regular 6.5), the two centred on the face; the bar 116 by 3.5 at 6.5 from the
     * bottom, radius 2, over a track from (14, 14, 18) to (16, 16, 22) and a shadow 1 lower from
     * (19, 19, 25) to (19, 19, 26), filled from (115, 83, 255) to (70, 46, 174) with a glow of
     * (76, 46, 212, 52) 5 wide. In another design the card takes that design's colours.
     */
    private void style6(GuiGraphics graphics, TargetHudView view, float alpha) {
        Style6Card card = style6Card;
        card.use(1);
        boolean nativeLook = dev.kuruma.render.SurfaceLook.resolve(theme.hudDesign(),
            dev.kuruma.render.SurfaceLook.STYLE6) == dev.kuruma.render.SurfaceLook.STYLE6;
        float back = alpha * Math.min(1, view.backAlpha() * 2);
        // With the blur under it the panel lets it show through (ADR-0382); the fade at the name's end follows.
        if (view.style6Blur() && HudBlur.panel(graphics, 0, 0, STYLE6_WIDTH, STYLE6_HEIGHT, 8, back)) {
            back *= HudBlur.FILL;
        }
        Draw.gradientRect(graphics, 0, 0, STYLE6_WIDTH, STYLE6_HEIGHT, 8, Argb.fade(card.top, back),
            Argb.fade(card.top, back), Argb.fade(card.bottom, back), Argb.fade(card.bottom, back));
        float headX = 7;
        float headY = 6;
        float head = 22;
        int frameTop = nativeLook ? 0xFF17171E : card.badgeTop;
        int frameBottom = nativeLook ? 0xFF121218 : card.badgeBottom;
        Draw.gradientRect(graphics, headX - 0.5f, headY - 0.5f, head + 1, head + 1, 4, Argb.fade(frameTop, alpha),
            Argb.fade(frameTop, alpha), Argb.fade(frameBottom, alpha), Argb.fade(frameBottom, alpha));
        if (view.skin() != null) {
            Draw.face(graphics, view.skin(), headX, headY, head, 4, Argb.fade(0xFFFFFFFF, alpha), true);
            if (view.hurtTime() > 0) {
                float hurt = view.hurtTime() / 10f * 0.5f * alpha;
                Draw.roundRect(graphics, headX, headY, head, head, 4, (int) (hurt * 155) << 24 | 0xFF0000);
            }
        } else {
            Draw.roundRect(graphics, headX, headY, head, head, 4, Argb.fade(card.bottom, alpha));
        }
        String hp = HEALTH_COMMA.of(view.health());
        float nameLine = dev.kuruma.render.Fonts.lineHeight(card.medium, 8);
        float hpLine = dev.kuruma.render.Fonts.lineHeight(card.regular, 6.5f);
        float textTop = headY + head / 2 - (nameLine + 2 + hpLine) / 2;
        float textX = headX + head + 5;
        float room = STYLE6_WIDTH - 7 - textX;
        float nameWidth = dev.kuruma.render.Fonts.width(card.medium, 8, view.name());
        int white = Argb.fade(nativeLook ? 0xFFFFFFFF : card.title, alpha);
        if (nameWidth > room) {
            graphics.enableScissor((int) Math.floor(textX), (int) Math.floor(textTop - 1),
                (int) Math.ceil(textX + room), (int) Math.ceil(textTop + nameLine + 1));
            Draw.text(graphics, card.medium, 8, view.name(), textX, textTop, white);
            graphics.disableScissor();
            int under = Argb.mix(card.top, card.bottom, Math.clamp(textTop / STYLE6_HEIGHT, 0, 1));
            Draw.gradientRect(graphics, textX + room - 12, textTop - 1, 12, 10, 0, Argb.fade(under & 0xFFFFFF, back),
                Argb.fade(under, back), Argb.fade(under, back), Argb.fade(under & 0xFFFFFF, back));
        } else {
            Draw.text(graphics, card.medium, 8, view.name(), textX, textTop, white);
        }
        Draw.text(graphics, card.regular, 6.5f, hp, textX, textTop + nameLine + 2, Argb.fade(card.text, alpha));
        float barX = headX;
        float barWidth = STYLE6_WIDTH - 14;
        float barHeight = 3.5f;
        float barY = STYLE6_HEIGHT - 6 - barHeight;
        int shadowTop = nativeLook ? 0xFF131319 : Argb.mix(card.top, 0xFFFFFFFF, 0.02f);
        int shadowBottom = nativeLook ? 0xFF13131A : Argb.mix(card.bottom, 0xFFFFFFFF, 0.02f);
        Draw.gradientRect(graphics, barX + 1, barY + 1, barWidth - 0.5f, barHeight - 0.5f, 2, Argb.fade(shadowTop, alpha),
            Argb.fade(shadowTop, alpha), Argb.fade(shadowBottom, alpha), Argb.fade(shadowBottom, alpha));
        int trackTop = nativeLook ? 0xFF0E0E12 : Argb.mix(card.top, 0xFF000000, 0.1f);
        int trackBottom = nativeLook ? 0xFF101016 : card.top;
        Draw.gradientRect(graphics, barX, barY, barWidth, barHeight, 2, Argb.fade(trackTop, alpha),
            Argb.fade(trackTop, alpha), Argb.fade(trackBottom, alpha), Argb.fade(trackBottom, alpha));
        float filled = barWidth * barFraction;
        if (filled > 1) {
            int accent = card.accentTop;
            int accentBottom = nativeLook ? 0xFF462EAE : Argb.mix(accent, 0xFF000000, 0.39f);
            int glow = nativeLook ? 0x344C2ED4 : 0x34000000 | Argb.mix(accent, accentBottom, 0.6f) & 0xFFFFFF;
            Draw.glow(graphics, barX, barY, filled, barHeight, 2, 5, Argb.fade(glow, alpha), Argb.fade(glow, alpha),
                Argb.fade(glow, alpha), Argb.fade(glow, alpha));
            Draw.gradientRect(graphics, barX, barY, filled, barHeight, 2, Argb.fade(accent, alpha),
                Argb.fade(accent, alpha), Argb.fade(accentBottom, alpha), Argb.fade(accentBottom, alpha));
            absorption(graphics, view, barX, barY, filled, barHeight, 2, alpha);
        }
        if (view.showEquipment()) {
            equipment(graphics, view.equipment(), STYLE6_WIDTH, alpha, view.backAlpha());
        }
    }

    /**
     * Style 7's target card at its HUD size (120 %): a panel 138 by 43.2 of style 7's colour, radius 10.8,
     * with a side band of the header colour holding the face 32.4 across (radius 6.48, hat over it);
     * beside it the name (8.4), the health with "hp" in the value colour at the right, the bar 3.6
     * high (the header at 35 % under the title colour, gold absorption at its end as the shared cards
     * show it) and the equipment 12 across, centred under the bar. The round look (the shared
     * {@code style} setting, which style 7's reference does not have) keeps the sizes and rounds every
     * part fully: the card and the band to half the card's height, the face to a circle, the bar to
     * half its height.
     */
    private void style7(GuiGraphics graphics, TargetHudView view, float fraction, float alpha) {
        dev.kuruma.render.SurfaceLook look = dev.kuruma.render.SurfaceLook.resolve(theme.hudDesign(),
            dev.kuruma.render.SurfaceLook.STYLE7);
        tones.update(look, theme);
        boolean round = view.style() == TargetHudView.Style.ROUND;
        float m = STYLE7_MARGIN;
        float side = STYLE7_HEIGHT;
        float radius = round ? side * 0.5f : side * 0.25f;
        float inset = m * 0.9f;
        float barHeight = 3.0f * S;
        float left = side + inset;
        float room = STYLE7_WIDTH - side - inset * 2.0f;
        float text = 7.0f * S;
        float unit = text * 0.7f;
        float nameY = inset;
        float barY = nameY + text + m * 0.6f;
        int panel = Style7Tones.withAlpha(tones.panel, (tones.panel >>> 24) / 255.0f * alpha * view.backAlpha() * 2.0f);
        tones.panelGlow(graphics, 0, 0, STYLE7_WIDTH, STYLE7_HEIGHT, radius, S,
            (panel >>> 24) / 255f, look.glowLevel(theme));
        Style7Look.hudBlurred(graphics, 0, 0, STYLE7_WIDTH, STYLE7_HEIGHT, radius, panel);
        Style7Look.blurred(graphics, 0, 0, side, STYLE7_HEIGHT, radius, 0, 0, radius,
            Style7Tones.withAlpha(tones.header, (tones.header >>> 24) / 255.0f * alpha), 0, 0, true);
        float head = STYLE7_HEAD;
        float headX = m / 1.2f;
        float headY = (STYLE7_HEIGHT - head) / 2.0f;
        if (view.skin() != null) {
            float scale = hurtScale(view.hurtTime());
            graphics.pose().pushMatrix();
            graphics.pose().translate(headX + head / 2, headY + head / 2).scale(scale, scale);
            Draw.face(graphics, view.skin(), -head / 2, -head / 2, head, round ? head * 0.5f : head * 0.2f,
                hurtTint(view.hurtTime(), alpha));
            graphics.pose().popMatrix();
        } else {
            Style7Look.centeredText(graphics, Style7Font.MEDIUM, "?", headX + head / 2, headY, head * 0.65f,
                Style7Tones.withAlpha(tones.title, alpha));
        }
        float barRadius = round ? barHeight * 0.5f : barHeight * 0.2f;
        Style7Look.hudBlurred(graphics, left, barY, room, barHeight, barRadius,
            Style7Tones.withAlpha(tones.header, 0.35f * alpha));
        float length = room * Math.clamp(fraction, 0, 1);
        Style7Look.hudBlurred(graphics, left, barY, length, barHeight, barRadius,
            Style7Tones.withAlpha(tones.title, (tones.title >>> 24) / 255.0f * alpha));
        absorption(graphics, view, left, barY, length, barHeight, barRadius, alpha);
        String hp = HEALTH_US.of(view.health());
        float hpWidth = Style7Look.width(Style7Font.MEDIUM, hp, text);
        float unitWidth = Style7Look.width(Style7Font.REGULAR, "hp", unit);
        float block = hpWidth + 1.0f * S + unitWidth;
        float hpX = left + room - block - 1.0f * S;
        float nameRoom = Math.max(room - block - m * 0.5f, 0);
        Style7Look.pushClip(graphics, left, 0, nameRoom, STYLE7_HEIGHT);
        Style7Look.text(graphics, Style7Font.MEDIUM, view.name(), left, nameY, text, Style7Tones.withAlpha(tones.title, alpha));
        Style7Look.popClip();
        Style7Look.text(graphics, Style7Font.REGULAR, hp, hpX + 1.0f * S, nameY, text, Style7Tones.withAlpha(tones.title, alpha));
        Style7Look.text(graphics, Style7Font.REGULAR, "hp", hpX + hpWidth + 1.0f * S, nameY + (text - unit), unit,
            Style7Tones.withAlpha(tones.value, alpha));
        // Style 7's six slots, empty ones included: hands, then armour from the head down.
        List<ItemStack> items = List.of(view.hand(0), view.hand(1), view.armor(0), view.armor(1), view.armor(2),
            view.armor(3));
        float item = 10.0f * S;
        float gap = 1.0f * S;
        float itemsWidth = items.size() * item + Math.max(items.size() - 1, 0) * gap;
        float itemX = left + Math.max(room - itemsWidth, 0) * 0.5f;
        float itemY = barY + barHeight + m * 0.45f;
        for (int i = 0; i < items.size() && view.showEquipment(); i++) {
            float x = itemX + i * (item + gap);
            if (items.get(i).isEmpty()) {
                Style7Look.centeredText(graphics, Style7Font.ICON, "i", x + item * 0.5f, itemY + (item - item * 0.7f) / 2,
                    item * 0.7f, Style7Tones.withAlpha(tones.value, alpha));
                continue;
            }
            graphics.pose().pushMatrix();
            graphics.pose().translate(x, itemY).scale(item / 16.0f, item / 16.0f);
            graphics.renderItem(items.get(i), 0, 0);
            graphics.pose().popMatrix();
        }
    }

    private void round(GuiGraphics graphics, TargetHudView view, float width, float height, float bar, float alpha) {
        HudKit.panel(graphics, 0, 0, width, height, 7, 7, 7, 7, Style1Palette.rect(view.backAlpha()), alpha);
        boolean clip = HudKit.boldWidth(18, view.name()) > 60;
        name(graphics, view.name(), 0, 0, width, height, 48, clip ? 8 : 7, alpha);
        float length = bar * 68 / BAR_UNITS;
        Draw.roundRect(graphics, 48, 32, 68, 9, 1.5f, Argb.fade(Style1Palette.mainGui(), alpha));
        accentGlow(graphics, 47, 31, length + 2, 11, 2, 10, alpha);
        accentBar(graphics, 48, 32, length, 9, 2, alpha);
        absorption(graphics, view, 48, 32, length, 9, 2, alpha);
        HudKit.boldText(graphics, 16, HEALTH_LABELLED.of(view.health()), 48, 20.5f, Argb.fade(Style1Palette.text(1), alpha));
        face(graphics, view, 3, 3, 40, 6, alpha);
    }

    /**
     * The absorption part of the health bar, in gold at its far end - the reference only folded it into
     * the length; style 2 shows it apart, so this style does too (ADR-0026).
     */
    private static void absorption(GuiGraphics graphics, TargetHudView view, float x, float y, float length,
                                   float height, float radius, float alpha) {
        float health = view.health();
        if (view.absorption() <= 0 || health <= 0 || length <= 0) {
            return;
        }
        float part = length * Math.min(1, view.absorption() / health);
        Draw.roundRect(graphics, x + length - part, y, part, height, radius, Argb.fade(ABSORPTION, alpha * 0.9f));
    }

    /** A ring filling beside the panel while the target uses an item, the item inside it. */
    private void usingItem(GuiGraphics graphics, TargetHudView view, float height, float alpha) {
        ItemStack item = view.usedItem();
        if (useShown <= 0 || item.isEmpty()) {
            return;
        }
        float eased = TargetHudView.Easing.DECELERATE.apply(useShown);
        float size = 24;
        float x = -(size + 5) * eased;
        float y = 6;
        float fade = alpha * eased;
        graphics.enableScissor(-50, 0, 0, (int) height);
        HudKit.panel(graphics, x, y, size, size, 12, 12, 12, 12, Style1Palette.rect(0.7f), fade);
        long now = System.currentTimeMillis();
        HudKit.arc(graphics, x + size / 2, y + size / 2, 9.6f, 12, view.useProgress(),
            Argb.fade(HudKit.fade(Style1Palette.accent(theme), now, 0), fade), Argb.fade(HudKit.fade(Style1Palette.accent(theme), now, 200), fade));
        HudKit.item(graphics, item, x + 3, y + 3, 1, false);
        graphics.disableScissor();
    }

}
