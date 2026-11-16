package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TargetHudView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.TargetHudParticles;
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

    /** The gold of absorption hearts. */
    private static final int ABSORPTION = 0xFFFFC93C;

    private static final float BAR_UNITS = 61;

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

    TargetHudRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static float width(TargetHudView view) {
        return view.style() == TargetHudView.Style.ROUND ? 120 : 100;
    }

    private static float height(TargetHudView view) {
        return view.style() == TargetHudView.Style.ROUND ? 46 : 36;
    }

    @Override
    public void measure(TargetHudView view, HudBox box) {
        float width = width(view) * view.scale();
        float height = height(view) * view.scale();
        box.size(width, height);
        if (view.worldAnchored()) {
            float x = view.worldCenterX();
            float y = view.worldCenterY(height);
            if (!Float.isNaN(x) && !Float.isNaN(y)) {
                box.pin(x - width / 2, y - height / 2);
            }
        }
    }

    private static float ease(TargetHudView.Easing easing, float t) {
        return switch (easing) {
            case LINEAR -> t;
            case EASE_IN_OUT -> t < 0.5f ? 2 * t * t : 1 - (-2 * t + 2) * (-2 * t + 2) / 2;
            case DECELERATE -> 1 - (1 - t) * (1 - t);
        };
    }

    /** The health bar's length in the reference's 61 units, easing to a new value over 150 ms. */
    private float bar(TargetHudView view, long now) {
        float target = view.maxHealth() <= 0 ? 0 : view.health() / view.maxHealth() * BAR_UNITS;
        float current = barTo < 0 ? target : barFrom + (barTo - barFrom) * ease(TargetHudView.Easing.DECELERATE,
            Math.min(1, (now - barSince) / 150f));
        if (barTo < 0) {
            barFrom = barTo = target;
        } else if (Math.abs(barTo - target) > 0.1f) {
            barFrom = current;
            barTo = target;
            barSince = now;
        }
        return target > 0 ? Math.clamp(current, 2, BAR_UNITS) : current;
    }

    @Override
    public void draw(GuiGraphics graphics, TargetHudView view, HudBox box) {
        SoupPalette.use(theme.palette());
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
        float eased = ease(view.easing(), shown);
        boolean scales = view.motion() != TargetHudView.Motion.FADE;
        boolean fades = view.motion() != TargetHudView.Motion.SCALE;
        float alpha = (fades ? eased : 1) * box.opacity();
        if (eased > 0.01f && alpha > 0.01f) {
            float scale = view.scale() * (scales ? eased : 1);
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-width / 2, -height / 2);
            usingItem(graphics, view, height, alpha);
            if (view.style() == TargetHudView.Style.ROUND) {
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
        if (view.spawnAt() == TargetHudView.SpawnAt.HP_BAR) {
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
            Argb.fade(theme.accent(0), alpha), Argb.fade(theme.accent(90), alpha),
            Argb.fade(theme.accent(180), alpha), Argb.fade(theme.accent(270), alpha));
    }

    private void accentGlow(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                            float softness, float alpha) {
        float pixel = (float) (1.0 / Minecraft.getInstance().getWindow().getGuiScale());
        float glow = 0.2f * alpha;
        Draw.shape(graphics, x, y, width, height, radius, radius, radius, radius, Math.min(8, softness * pixel), 0,
            Argb.fade(theme.accent(0), glow), Argb.fade(theme.accent(90), glow),
            Argb.fade(theme.accent(180), glow), Argb.fade(theme.accent(270), glow));
    }

    private static String healthText(float health) {
        return String.format(Locale.ROOT, "%.1f", health).replace(".0", "");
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
            Draw.roundRect(graphics, -size / 2, -size / 2, size, size, radius, Argb.fade(SoupPalette.rect(1), alpha));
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
        HudKit.boldText(graphics, 18, name, textX, clip ? textY + 1 : textY, Argb.fade(SoupPalette.text(1), alpha));
        if (clip) {
            graphics.disableScissor();
        }
    }

    private void standard(GuiGraphics graphics, TargetHudView view, float width, float height, float bar, float alpha) {
        HudKit.panel(graphics, 0, 0, width, height, 3, 3, 3, 3, SoupPalette.rect(view.backAlpha()), alpha);
        boolean clip = HudKit.boldWidth(18, view.name()) > 60;
        name(graphics, view.name(), 0, 0, width, height, 34, clip ? 7 : 8, alpha);
        Draw.roundRect(graphics, 34, 27, BAR_UNITS, 2, 0.75f, Argb.fade(0xFF060712, alpha));
        accentGlow(graphics, 34, 27, bar, 2, 1, 4, alpha);
        accentBar(graphics, 34, 27, bar, 2, 0.75f, alpha);
        absorption(graphics, view, 34, 27, bar, 2, 0.75f, alpha);
        String hp = healthText(view.health());
        float textWidth = HudKit.boldWidth(14, hp);
        HudKit.boldText(graphics, 14, hp, Math.clamp(34 + bar - textWidth / 2, 34, 95 - textWidth), 21,
            Argb.fade(SoupPalette.text(1), alpha));
        face(graphics, view, 5, 5.5f, 25, 3, alpha);
        equipment(graphics, view.equipment(), width, alpha, view.backAlpha());
    }

    private static void equipment(GuiGraphics graphics, List<ItemStack> items, float width, float alpha, float backAlpha) {
        if (items.isEmpty()) {
            return;
        }
        float x = width / 2 - items.size() * 5.5f;
        float y = -13;
        HudKit.panel(graphics, x, y, items.size() * 11, 11, 2.5f, 2.5f, 2.5f, 2.5f, SoupPalette.rect(backAlpha), alpha);
        for (int i = 0; i < items.size(); i++) {
            HudKit.item(graphics, items.get(i), x + 0.5f + i * 11, y + 0.5f, 0.5f, true);
        }
    }

    private void round(GuiGraphics graphics, TargetHudView view, float width, float height, float bar, float alpha) {
        HudKit.panel(graphics, 0, 0, width, height, 7, 7, 7, 7, SoupPalette.rect(view.backAlpha()), alpha);
        boolean clip = HudKit.boldWidth(18, view.name()) > 60;
        name(graphics, view.name(), 0, 0, width, height, 48, clip ? 8 : 7, alpha);
        float length = bar * 68 / BAR_UNITS;
        Draw.roundRect(graphics, 48, 32, 68, 9, 1.5f, Argb.fade(SoupPalette.mainGui(), alpha));
        accentGlow(graphics, 47, 31, length + 2, 11, 2, 10, alpha);
        accentBar(graphics, 48, 32, length, 9, 2, alpha);
        absorption(graphics, view, 48, 32, length, 9, 2, alpha);
        HudKit.boldText(graphics, 16, "HP: " + healthText(view.health()), 48, 20.5f, Argb.fade(SoupPalette.text(1), alpha));
        face(graphics, view, 3, 3, 40, 6, alpha);
    }

    /**
     * The absorption part of the health bar, in gold at its far end - the reference only folded it into
     * the length; Strange shows it apart, so this style does too (ADR-0026).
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
        float eased = ease(TargetHudView.Easing.DECELERATE, useShown);
        float size = 24;
        float x = -(size + 5) * eased;
        float y = 6;
        float fade = alpha * eased;
        graphics.enableScissor(-50, 0, 0, (int) height);
        HudKit.panel(graphics, x, y, size, size, 12, 12, 12, 12, SoupPalette.rect(0.7f), fade);
        long now = System.currentTimeMillis();
        HudKit.arc(graphics, x + size / 2, y + size / 2, 9.6f, 12, view.useProgress(),
            Argb.fade(HudKit.fade(theme.accent(), now, 0), fade), Argb.fade(HudKit.fade(theme.accent(), now, 200), fade));
        HudKit.item(graphics, item, x + 3, y + 3, 1, false);
        graphics.disableScissor();
    }

}
