package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.CrossHairView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's crosshair. Cross: four arms with a black rim (or inverting the scene), spreading
 * while the attack recharges. Blob: a rounded outline that grows as the attack recharges, widens
 * and flattens over an entity and stretches on a hit. Ring: an arc filling with the attack
 * strength. All of them blend to the target colour over an entity, and can lag behind the view
 * when it turns and drift back. Style 2's shapes are drawn by {@link Style2CrossHair}, the
 * sixth style's cross by {@link PlainCrossHair}.
 *
 * <p>The crosshair's look is its own setting (its style and shape), not the HUD style's: every HUD
 * style registers this renderer with its theme, so every crosshair setting works in every style
 * (ADR-0026); the HUD style only lends the accent.
 */
public final class CrossHairRenderer implements HudRenderer<CrossHairView> {

    private final ClientTheme theme;
    private final Style2CrossHair style2 = new Style2CrossHair();
    private long lastFrame;
    private float overEntity;
    private float hit;
    private float lastAttack = 1;
    private float x = Float.NaN;
    private float y = Float.NaN;
    private float lastYaw = Float.NaN;
    private float lastPitch;

    public CrossHairRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(CrossHairView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        box.size(1, 1);
        box.pin(window.getGuiScaledWidth() / 2f, window.getGuiScaledHeight() / 2f);
    }

    static float curve(CrossHairView.Curve curve, float t) {
        return (float) dev.kuruma.api.anim.Easing.valueOf(curve.name()).apply(t);
    }

    private static int wave(int[] colors, long now) {
        return dev.kuruma.api.anim.ColorCycles.wave(colors, now);
    }


    /** The custom colours round the ring, {@code angle} degrees on. */
    private static int waveAt(int[] colors, int angle, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        float total = (angle + now / 10) % 360;
        float progress = total / (360f / colors.length);
        int first = (int) Math.floor(progress) % colors.length;
        return Argb.mixFloor(colors[first], colors[(first + 1) % colors.length], progress - (float) Math.floor(progress));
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
        if (view.style() == CrossHairView.Style.STYLE6) {
            var window = Minecraft.getInstance().getWindow();
            // The centre of the framebuffer, exactly, in GUI units.
            float scale = (float) window.getGuiScale();
            PlainCrossHair.draw(graphics, view, window.getWidth() / 2.0f / scale, window.getHeight() / 2.0f / scale, 2.0f / scale);
            HitMarkerOverlay.draw(graphics, view, window.getGuiScaledWidth() / 2.0f, window.getGuiScaledHeight() / 2.0f,
                System.currentTimeMillis());
            return;
        }
        if (view.style().style2()) {
            var window = Minecraft.getInstance().getWindow();
            style2.draw(graphics, view, window.getGuiScaledWidth() / 2.0f, window.getGuiScaledHeight() / 2.0f);
            HitMarkerOverlay.draw(graphics, view, window.getGuiScaledWidth() / 2.0f, window.getGuiScaledHeight() / 2.0f,
                System.currentTimeMillis());
            return;
        }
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
        int color = Argb.fade(Argb.mixFloor(base(view, now, 0, false), view.targetColor(), overEntity), alpha);
        switch (view.style()) {
            case CROSS -> cross(graphics, view, centerX, centerY, view.attackIndent() * (1 - strength), color, alpha);
            case BLOB -> blob(graphics, view, centerX, centerY, 1 - strength, frameTicks, color);
            case RING -> {
                float half = view.ringSize() / 2;
                float inner = Math.min(1, view.ringRoundness() * 2) * half;
                float outer = Math.min(1, view.ringRoundness() * 2 + view.ringThickness()) * half;
                int from = Argb.fade(Argb.mixFloor(base(view, now, 0, true), view.targetColor(), overEntity), alpha);
                int to = Argb.fade(Argb.mixFloor(base(view, now, 90, true), view.targetColor(), overEntity), alpha);
                Draw.progressArc(graphics, centerX, centerY, inner, outer, strength, from, to);
            }
        }
        var screen = Minecraft.getInstance().getWindow();
        HitMarkerOverlay.draw(graphics, view, screen.getGuiScaledWidth() / 2.0f, screen.getGuiScaledHeight() / 2.0f, now);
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
