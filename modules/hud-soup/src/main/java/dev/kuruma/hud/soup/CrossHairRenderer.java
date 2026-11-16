package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.CrossHairView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's crosshair. Cross: four arms with a black rim (or inverting the scene), spreading
 * while the attack recharges. Blob: a rounded outline that grows as the attack recharges, widens
 * and flattens over an entity and stretches on a hit. Ring: an arc filling with the attack
 * strength. All of them blend to the target colour over an entity, and can lag behind the view
 * when it turns and drift back.
 */
final class CrossHairRenderer implements HudRenderer<CrossHairView> {

    private final ClientTheme theme;
    private long lastFrame;
    private float overEntity;
    private float hit;
    private float lastAttack = 1;
    private float x = Float.NaN;
    private float y = Float.NaN;
    private float lastYaw = Float.NaN;
    private float lastPitch;

    CrossHairRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(CrossHairView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        box.size(1, 1);
        box.pin(window.getGuiScaledWidth() / 2f, window.getGuiScaledHeight() / 2f);
    }

    static float curve(CrossHairView.Curve curve, float t) {
        double p = t;
        return (float) switch (curve) {
            case EASE_OUT -> 1 - Math.pow(1 - p, 3);
            case SPRING -> {
                double decay = Math.exp(-0.7 * 1.5 * p);
                yield 1 - (decay * Math.cos(1.5 * p * Math.PI * 2) * 0.1 + decay * (1 - p));
            }
            case DECELERATE -> p * (2 - p);
            case FAST -> 1 - (1 - p) * (1 - p);
            case SMOOTH -> p * p;
            case BALANCED -> p < 0.5 ? 2 * p * p : 1 - Math.pow(-2 * p + 2, 2) / 2;
            case ELASTIC -> p == 0 ? 0 : p == 1 ? 1
                : Math.pow(2, -10 * p) * Math.sin((p * 10 - 0.75) * (2 * Math.PI / 3)) + 1;
            case BOUNCE -> bounce(p);
        };
    }

    private static double bounce(double p) {
        double n1 = 7.5625;
        double d1 = 2.75;
        if (p < 1 / d1) {
            return n1 * p * p;
        } else if (p < 2 / d1) {
            p -= 1.5 / d1;
            return n1 * p * p + 0.75;
        } else if (p < 2.5 / d1) {
            p -= 2.25 / d1;
            return n1 * p * p + 0.9375;
        }
        p -= 2.625 / d1;
        return n1 * p * p + 0.984375;
    }

    /** The custom colours flowing: two swing back and forth, more cycle through in turn. */
    private static int wave(int[] colors, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        if (colors.length == 2) {
            int angle = (int) (now / 8 % 360);
            angle = angle >= 180 ? 360 - angle : angle;
            return HudKit.mix(colors[0], colors[1], angle / 180f);
        }
        float progress = (float) (now / 10 % (colors.length * 360L)) / 360f;
        int first = (int) Math.floor(progress) % colors.length;
        return HudKit.mix(colors[first], colors[(first + 1) % colors.length], progress - (float) Math.floor(progress));
    }

    /** The custom colours round the ring, {@code angle} degrees on. */
    private static int waveAt(int[] colors, int angle, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        float total = (angle + now / 10) % 360;
        float progress = total / (360f / colors.length);
        int first = (int) Math.floor(progress) % colors.length;
        return HudKit.mix(colors[first], colors[(first + 1) % colors.length], progress - (float) Math.floor(progress));
    }

    private int base(CrossHairView view, long now, int angle, boolean ring) {
        int[] colors = view.customColors();
        if (view.colorMode() == CrossHairView.ColorMode.CUSTOM && colors.length > 0) {
            if (view.colorFlow() == CrossHairView.ColorFlow.STATIC) {
                return colors[0];
            }
            return ring ? waveAt(colors, angle, now) : wave(colors, now);
        }
        return theme.accent();
    }

    @Override
    public void draw(GuiGraphics graphics, CrossHairView view, HudBox box) {
        long now = System.currentTimeMillis();
        long nanos = System.nanoTime();
        float frameTicks = lastFrame == 0 ? 1 : Math.min(20, (nanos - lastFrame) / 50_000_000f);
        float frames = frameTicks * 3;
        lastFrame = nanos;
        float speed = view.style() == CrossHairView.Style.BLOB ? view.colorSpeed() : 2;
        overEntity += ((view.onEntity() ? 1 : 0) - overEntity) * Math.min(1, frameTicks / speed);
        float alpha = box.opacity();

        float centerX = box.pinnedLeft();
        float centerY = box.pinnedY();
        if (view.dynamic()) {
            follow(view, centerX, centerY, frames);
            centerX = x;
            centerY = y;
        } else {
            x = centerX;
            y = centerY;
            lastYaw = Float.NaN;
        }
        float strength = view.attackStrength();
        int color = Argb.fade(HudKit.mix(base(view, now, 0, false), view.targetColor(), overEntity), alpha);
        switch (view.style()) {
            case CROSS -> cross(graphics, view, centerX, centerY, view.attackIndent() * (1 - strength), color, alpha);
            case BLOB -> blob(graphics, view, centerX, centerY, 1 - strength, frameTicks, color);
            case RING -> {
                float half = view.ringSize() / 2;
                float inner = Math.min(1, view.ringRoundness() * 2) * half;
                float outer = Math.min(1, view.ringRoundness() * 2 + view.ringThickness()) * half;
                int from = Argb.fade(HudKit.mix(base(view, now, 0, true), view.targetColor(), overEntity), alpha);
                int to = Argb.fade(HudKit.mix(base(view, now, 90, true), view.targetColor(), overEntity), alpha);
                HudKit.arc(graphics, centerX, centerY, inner, outer, strength, from, to);
            }
        }
    }

    /**
     * Moves the crosshair against the turn of the view and pulls it back harder the further it
     * has gone, at most {@code range} away. The reference stepped this once a frame; here the step
     * is scaled to a 60 frames per second frame so the feel does not change with the frame rate.
     */
    private void follow(CrossHairView view, float midX, float midY, float frames) {
        if (Float.isNaN(x) || Float.isNaN(lastYaw)) {
            x = midX;
            y = midY;
            lastYaw = view.yaw();
            lastPitch = view.pitch();
            return;
        }
        float yawDelta = lastYaw - view.yaw();
        float pitchDelta = lastPitch - view.pitch();
        lastYaw = view.yaw();
        lastPitch = view.pitch();
        float sign = view.dynamicInvert() ? -1 : 1;
        float speed = view.dynamicSpeed() * 0.05f;
        x += yawDelta * speed * sign;
        y += pitchDelta * speed * sign;
        float dx = x - midX;
        float dy = y - midY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        float pull = (float) Math.min(view.dynamicBackSpeed() * 0.1f * Math.min(distance / view.dynamicRange(), 1), 0.8f);
        float step = 1 - (float) Math.pow(1 - pull, Math.max(frames, 0.01f));
        x += (midX - x) * step;
        y += (midY - y) * step;
    }

    private static void cross(GuiGraphics graphics, CrossHairView view, float x, float y, float cooldown, int color,
                              float alpha) {
        float length = view.crossWidth();
        float thickness = view.crossHeight();
        float offset = thickness / 2;
        float indent = view.indent() + cooldown;
        if (view.invertColor()) {
            Draw.invertedRect(graphics, x - offset, y - length - indent, thickness, length);
            Draw.invertedRect(graphics, x - offset, y + indent, thickness, length);
            Draw.invertedRect(graphics, x - length - indent, y - offset, length, thickness);
            Draw.invertedRect(graphics, x + indent, y - offset, length, thickness);
            return;
        }
        arms(graphics, x, y, length, thickness, 1, indent, offset, Argb.fade(0xFF000000, alpha));
        arms(graphics, x, y, length, thickness, 0, indent, offset, color);
    }

    private static void arms(GuiGraphics graphics, float x, float y, float length, float thickness, float padding,
                             float indent, float offset, int color) {
        float half = padding / 2;
        Draw.rect(graphics, x - offset - half, y - length - indent - half, thickness + padding, length + padding, color);
        Draw.rect(graphics, x - offset - half, y + indent - half, thickness + padding, length + padding, color);
        Draw.rect(graphics, x - length - indent - half, y - offset - half, length + padding, thickness + padding, color);
        Draw.rect(graphics, x + indent - half, y - offset - half, length + padding, thickness + padding, color);
    }

    private void blob(GuiGraphics graphics, CrossHairView view, float x, float y, float attack, float frameTicks, int color) {
        if (lastAttack > 0.9f && attack < 0.1f && view.onEntity()) {
            hit = 1;
        }
        lastAttack = attack;
        hit += (0 - hit) * Math.min(1, frameTicks / view.hitSpeed());
        float eased = curve(view.curve(), attack);
        float size = view.blobSize();
        float grown = size + size * view.attackSizeMultiplier() * eased;
        float width = grown * (1 + overEntity * view.entityWidthMultiplier());
        float height = size * (1 - overEntity * view.entityHeightMultiplier());
        float radius = size / 2 * (1 - overEntity * view.entityHeightMultiplier());
        float stretch = 1 + hit * view.hitStretchMultiplier();
        width *= stretch;
        height /= stretch;
        int fill = view.fill() ? color & 0x00FFFFFF | Math.round(Math.clamp(eased * view.fillMaxAlpha(), 0, 1) * (color >>> 24)) << 24
            : 0;
        Draw.bordered(graphics, x - width / 2, y - height / 2, width, height, radius, view.outlineThickness(), 0, fill, color);
    }
}
