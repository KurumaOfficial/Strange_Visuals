package dev.kuruma.features.hud.crosshair;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.GuiSolidBatchRenderState;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.PaletteColor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;

import java.util.Objects;

/**
 * Soup-compatible crosshair renderer.
 *
 * <p>Default Cross path emits eight quads in one solid batch: a black outline pass and a colored
 * inner pass with Soup's 4×1 arm geometry, attack indent and half-pixel offsets. Blob uses the SDF
 * fill/outline primitives; Ring uses the dedicated arc primitive.</p>
 */
final class CrosshairRenderer {
    private static final int OUTLINE_COLOR = 0xFF000000;
    private static final float CROSS_OUTLINE_PADDING = 1.0f;
    private static final float COLOR_SMOOTHING_BASE = 2.0f;
    private static final float MAX_SMOOTHING_STEP = 0.8f;

    private final CrosshairSettings settings;
    private final CrosshairState state;
    private final ThemeService theme;
    private final int[] palette = new int[4];

    CrosshairRenderer(CrosshairSettings settings, CrosshairState state, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void render(GuiGraphics graphics, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) {
            return;
        }

        float centerX = graphics.guiWidth() / 2.0f;
        float centerY = graphics.guiHeight() / 2.0f;
        state.ensurePosition(centerX, centerY);
        if (settings.dynamic()) {
            updateDynamicPosition(player, centerX, centerY);
            centerX = state.xAnim();
            centerY = state.yAnim();
        } else {
            state.xAnim(centerX);
            state.yAnim(centerY);
        }

        CrosshairStyle style = settings.style();
        float speed = style == CrosshairStyle.BLOB ? settings.colorAnimationSpeed() : COLOR_SMOOTHING_BASE;
        float target = minecraft.hitResult instanceof EntityHitResult ? 1.0f : 0.0f;
        float step = Math.min(MAX_SMOOTHING_STEP, speed * 0.05f);
        state.colorAnimation(state.colorAnimation() + (target - state.colorAnimation()) * step);

        int mainColor = mainColor(System.currentTimeMillis());
        int targetColor = HudPaint.replaceAlpha(settings.targetColor(), 255);
        int color = HudPaint.mix(mainColor, targetColor, state.colorAnimation());
        switch (style) {
            case CROSS -> renderCross(graphics, player, centerX, centerY, partialTick, color);
            case BLOB -> renderBlob(graphics, player, centerX, centerY, partialTick, color);
            case RING -> renderRing(graphics, player, centerX, centerY, partialTick, color);
        }
    }

    private void updateDynamicPosition(Player player, float centerX, float centerY) {
        float yawDelta = player.yHeadRotO - player.getYHeadRot();
        float pitchDelta = state.prevPitch() - player.getXRot();
        state.prevPitch(player.getXRot());

        float invert = settings.dynamicInvert() ? -1.0f : 1.0f;
        float speed = settings.dynamicSpeed() * 0.05f;
        float x = state.xAnim() + yawDelta * speed * invert;
        float y = state.yAnim() + pitchDelta * speed * invert;

        float offsetX = x - centerX;
        float offsetY = y - centerY;
        double distance = Math.sqrt(offsetX * offsetX + offsetY * offsetY);
        double attraction = Math.min(distance / Math.max(1.0f, settings.dynamicRange()), 1.0);
        float smoothing = (float) Math.min(
            MAX_SMOOTHING_STEP,
            settings.dynamicBackSpeed() * 0.1f * attraction
        );
        state.xAnim(x + (centerX - x) * smoothing);
        state.yAnim(y + (centerY - y) * smoothing);
    }

    private void renderCross(
        GuiGraphics graphics,
        Player player,
        float centerX,
        float centerY,
        float partialTick,
        int color
    ) {
        float width = settings.width();
        float height = settings.height();
        float attackStrength = Math.max(0.0f, Math.min(1.0f, player.getAttackStrengthScale(partialTick)));
        float cooldown = settings.attackIndent() - settings.attackIndent() * attackStrength;
        float indent = settings.indent() + cooldown;

        if (settings.invertColor()) {
            GuiSolidBatchRenderState.Builder batch = KurumaRender.invertedBatch(graphics, 4);
            if (batch == null) {
                return;
            }
            appendCrossPassInverted(batch, centerX, centerY, width, height, indent);
            KurumaRender.submitSolidBatch(graphics, batch);
            return;
        }

        GuiSolidBatchRenderState.Builder batch = KurumaRender.solidBatch(graphics, 8);
        if (batch == null) {
            return;
        }
        appendCrossPass(
            batch,
            centerX,
            centerY,
            width,
            height,
            indent,
            CROSS_OUTLINE_PADDING,
            OUTLINE_COLOR
        );
        appendCrossPass(batch, centerX, centerY, width, height, indent, 0.0f, color);
        KurumaRender.submitSolidBatch(graphics, batch);
    }

    private static void appendCrossPass(
        GuiSolidBatchRenderState.Builder batch,
        float x,
        float y,
        float width,
        float height,
        float indent,
        float padding,
        int color
    ) {
        float offset = height / 2.0f;
        batch.addRect(
            x - offset - padding / 2.0f,
            y - width - indent - padding / 2.0f,
            height + padding,
            width + padding,
            color
        );
        batch.addRect(
            x - offset - padding / 2.0f,
            y + indent - padding / 2.0f,
            height + padding,
            width + padding,
            color
        );
        batch.addRect(
            x - width - indent - padding / 2.0f,
            y - offset - padding / 2.0f,
            width + padding,
            height + padding,
            color
        );
        batch.addRect(
            x + indent - padding / 2.0f,
            y - offset - padding / 2.0f,
            width + padding,
            height + padding,
            color
        );
    }

    private static void appendCrossPassInverted(
        GuiSolidBatchRenderState.Builder batch,
        float x,
        float y,
        float width,
        float height,
        float indent
    ) {
        float offset = height / 2.0f;
        batch.addRect(x - offset, y - width - indent, height, width, 0xFFFFFFFF);
        batch.addRect(x - offset, y + indent, height, width, 0xFFFFFFFF);
        batch.addRect(x - width - indent, y - offset, width, height, 0xFFFFFFFF);
        batch.addRect(x + indent, y - offset, width, height, 0xFFFFFFFF);
    }

    private void renderBlob(
        GuiGraphics graphics,
        Player player,
        float centerX,
        float centerY,
        float partialTick,
        int color
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        float attackStrength = Math.max(0.0f, Math.min(1.0f, player.getAttackStrengthScale(partialTick)));
        float attackProgress = 1.0f - attackStrength;
        if (state.lastAttackProgress() > 0.9f
            && attackProgress < 0.1f
            && minecraft.hitResult instanceof EntityHitResult) {
            state.hitAnimation(1.0f);
        }
        state.lastAttackProgress(attackProgress);

        float hitStep = Math.min(MAX_SMOOTHING_STEP, settings.hitAnimationSpeed() * 0.05f);
        state.hitAnimation(state.hitAnimation() + (0.0f - state.hitAnimation()) * hitStep);

        float eased = ease(settings.animationType(), attackProgress);
        float baseSize = settings.blobSize();
        float animatedSize = baseSize + baseSize * settings.attackSizeMultiplier() * eased;
        float width = animatedSize * (1.0f + state.colorAnimation() * settings.entityWidthMultiplier());
        float height = baseSize * (1.0f - state.colorAnimation() * settings.entityHeightMultiplier());
        float rounded = baseSize / 2.0f
            * (1.0f - state.colorAnimation() * settings.entityHeightMultiplier());

        float hitMultiplier = 1.0f + state.hitAnimation() * settings.hitStretchMultiplier();
        width *= hitMultiplier;
        height /= hitMultiplier;

        float left = centerX - width / 2.0f;
        float top = centerY - height / 2.0f;
        float fillAlpha = settings.enableFill() ? eased * settings.fillMaxAlpha() : 0.0f;
        int radius = Math.max(0, Math.round(rounded));
        if (fillAlpha > 0.001f) {
            int fill = HudPaint.multiplyAlpha(color, fillAlpha);
            KurumaRender.gradientRoundedRect(
                graphics,
                left,
                top,
                width,
                height,
                radius,
                0.5f,
                fill,
                fill,
                fill,
                fill
            );
        }
        if (settings.outlineThickness() > 0.0f) {
            KurumaRender.outlineRoundedRect(
                graphics,
                left,
                top,
                width,
                height,
                radius,
                settings.outlineThickness() * 0.5f,
                color
            );
        }
    }

    private void renderRing(
        GuiGraphics graphics,
        Player player,
        float centerX,
        float centerY,
        float partialTick,
        int color
    ) {
        float size = settings.ringSize();
        float attackStrength = Math.max(
            0.0f,
            Math.min(1.0f, player.getAttackStrengthScale(partialTick))
        );
        float sweep = attackStrength * 360.0f;
        float guiScale = (float) Minecraft.getInstance().getWindow().getGuiScale();
        KurumaRender.arc(
            graphics,
            centerX - size / 2.0f,
            centerY - size / 2.0f,
            size,
            size,
            settings.ringRoundness() * guiScale,
            settings.ringThickness(),
            sweep,
            color,
            color
        );
    }

    private int mainColor(long nowMs) {
        if (settings.colorMode() == CrosshairColorMode.CUSTOM) {
            MultiColor colors = settings.gradientColors();
            int count = switch (settings.colorCount()) {
                case SOLO -> 1;
                case DUO -> 2;
                case TRIPLE -> 3;
                case QUARTET -> 4;
            };
            if (count <= 1) {
                return colors.color1();
            }
            if (settings.colorAnimation() == CrosshairColorAnimation.WAVE) {
                palette[0] = colors.color1();
                palette[1] = colors.color2();
                palette[2] = colors.color3();
                palette[3] = colors.color4();
                return PaletteColor.wave(palette, count, nowMs, 1.0f, 0);
            }
            return colors.color1();
        }
        return theme.primaryClientColor();
    }

    private static float ease(CrosshairAnimation animation, float progress) {
        float t = Math.max(0.0f, Math.min(1.0f, progress));
        return switch (animation) {
            case EASE_OUT, DECELERATE -> 1.0f - (1.0f - t) * (1.0f - t);
            case SPRING -> {
                float value = 1.0f - (float) Math.exp(-6.0f * t) * (float) Math.cos(10.0f * t);
                yield Math.max(0.0f, Math.min(1.2f, value));
            }
            case FAST -> (float) Math.sqrt(t);
            case SMOOTH -> t * t * (3.0f - 2.0f * t);
            case BALANCED -> t < 0.5f ? 2.0f * t * t : 1.0f - 2.0f * (1.0f - t) * (1.0f - t);
            case ELASTIC -> {
                if (t <= 0.0f || t >= 1.0f) {
                    yield t;
                }
                float c4 = (float) (2.0 * Math.PI / 3.0);
                yield (float) (Math.pow(2.0, -10.0 * t) * Math.sin((t * 10.0 - 0.75) * c4) + 1.0);
            }
            case BOUNCE -> bounce(t);
        };
    }

    private static float bounce(float t) {
        float n1 = 7.5625f;
        float d1 = 2.75f;
        if (t < 1.0f / d1) {
            return n1 * t * t;
        }
        if (t < 2.0f / d1) {
            float x = t - 1.5f / d1;
            return n1 * x * x + 0.75f;
        }
        if (t < 2.5f / d1) {
            float x = t - 2.25f / d1;
            return n1 * x * x + 0.9375f;
        }
        float x = t - 2.625f / d1;
        return n1 * x * x + 0.984375f;
    }
}
