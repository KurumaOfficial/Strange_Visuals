package ru.method.linkenvisuals.cosmetics.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import ru.method.linkenvisuals.cosmetics.bedrock.BedrockModel;
import ru.method.linkenvisuals.cosmetics.bedrock.CosmeticModelRepository;
import ru.method.linkenvisuals.cosmetics.model.CosmeticDefinition;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.cosmetics.model.CosmeticEffectType;
import ru.method.linkenvisuals.cosmetics.model.CosmeticSlot;
import ru.method.linkenvisuals.screen.cosmetics.CosmeticsReferenceSpec;
import ru.method.linkenvisuals.screen.cosmetics.CosmeticsTabIcons;
import ru.method.linkenvisuals.screen.cosmetics.CosmeticsTokens;
import ru.method.linkenvisuals.utils.render.ColorUtils;
import ru.method.linkenvisuals.utils.render.Render2D;

import java.awt.Color;

public final class CosmeticGuiRenderer {
    private static final int CAPE_TEXTURE_WIDTH = 64;
    private static final int CAPE_TEXTURE_HEIGHT = 32;

    private CosmeticGuiRenderer() {
    }

    public static void renderGridIcon(
            DrawContext context,
            int x,
            int y,
            int size,
            CosmeticDefinition definition,
            CosmeticSlot slot,
            int tintArgb
    ) {
        if (definition == null || definition.isNone()) {
            return;
        }

        if (slot != CosmeticSlot.HAT && slot != CosmeticSlot.WINGS && slot != CosmeticSlot.EFFECT) {
            tintArgb = (tintArgb & 0xFF000000) | 0x00FFFFFF;
        }

        if (slot == CosmeticSlot.CHARACTER) {
            ru.method.linkenvisuals.cosmetics.character.RudyCharacterIcon.render(context, x, y, size);
            return;
        }
        if (slot == CosmeticSlot.CAPE) {
            Identifier texture = resolveIconTexture(definition);
            if (texture != null) {
                renderCapeIcon(context, x, y, size, texture, tintArgb);
            }
            return;
        }

        // Эффекты рисуем программно (кольцо/сферы/комета) — без текстур, всегда чисто и тематически.
        if (slot == CosmeticSlot.EFFECT) {
            drawEffectIcon(context, x, y, size, definition.effectType());
            return;
        }

        if (definition.hasModel()) {
            BedrockModel model = CosmeticModelRepository.get(definition.modelAsset());
            if (model != null && !model.isEmpty()) {
                CosmeticModelIconRenderer.render(context, x, y, size, model, slot, tintArgb);
                return;
            }
        }

        Identifier texture = resolveIconTexture(definition);
        if (texture == null) {
            return;
        }
        renderFlatIcon(context, x, y, size, texture, tintArgb, 64, 64);
    }

    /** Иконка эффекта в карточке GUI — процедурная, как в HTML prototype. */
    public static void renderCosmeticsEffectCardIcon(DrawContext context, int x, int y, int size,
                                                     CosmeticEffectType type, boolean none, boolean selected) {
        MatrixStack ms = context.getMatrices();
        if (none || type == null) {
            CosmeticsTabIcons.drawNoneSlash(ms, x + size / 2f, y + size / 2f, size * 0.76f,
                    CosmeticsReferenceSpec.TEXT_MUTED);
            return;
        }
        Color col = selected ? Color.WHITE : CosmeticsReferenceSpec.TEXT_SECONDARY;
        drawEffectIcon(context, x, y, size, type, col);
    }

    /** @deprecated use {@link #renderCosmeticsEffectCardIcon(DrawContext, int, int, int, CosmeticEffectType, boolean, boolean)} */
    @Deprecated
    public static void renderCosmeticsEffectCardIcon(DrawContext context, int x, int y, int size,
                                                     CosmeticEffectType type, boolean none) {
        renderCosmeticsEffectCardIcon(context, x, y, size, type, none, false);
    }

    /** Программная иконка эффекта (нимб=кольцо, сферы=орбита с точками, шлейф=затухающая комета). */
    public static void drawEffectIcon(DrawContext context, int x, int y, int size, CosmeticEffectType type) {
        drawEffectIcon(context, x, y, size, type, ColorUtils.getPrimaryColor());
    }

    public static void drawEffectIcon(DrawContext context, int x, int y, int size, CosmeticEffectType type, Color col) {
        if (type == null) {
            return;
        }
        MatrixStack ms = context.getMatrices();
        float cx = x + size / 2f;
        float cy = y + size / 2f;
        float r = size * 0.30f;
        switch (type) {
            case HALO -> Render2D.drawRing(ms, cx, cy - size * 0.04f, r, Math.max(1.8f, size * 0.08f), col);
            case SPHERES -> {
                Render2D.drawRing(ms, cx, cy, r, Math.max(1.2f, size * 0.035f), CosmeticsTokens.alpha(col, 0.55f));
                float dot = size * 0.09f;
                for (int i = 0; i < 3; i++) {
                    double a = i * (Math.PI * 2.0 / 3.0) - Math.PI / 2.0;
                    Render2D.drawCircle(ms, cx + (float) Math.cos(a) * r, cy + (float) Math.sin(a) * r, dot, col);
                }
            }
            case TRAIL -> {
                for (int i = 0; i < 5; i++) {
                    float t = i / 4f;
                    float px = x + size * 0.24f + size * 0.52f * t;
                    float py = y + size * 0.30f + size * 0.42f * t;
                    Render2D.drawCircle(ms, px, py, Math.max(1f, size * 0.10f * (1f - t * 0.55f)),
                            ColorUtils.alpha(col, Math.round(255 * (1f - t * 0.5f))));
                }
            }
            default -> {
            }
        }
    }

    private static Identifier resolveIconTexture(CosmeticDefinition definition) {
        if (definition.previewTexture() != null) {
            return definition.previewTexture();
        }
        return definition.texture();
    }

    public static void renderFlatIcon(
            DrawContext context,
            int x,
            int y,
            int size,
            Identifier texture,
            int tintArgb,
            int textureWidth,
            int textureHeight
    ) {
        float inset = size * 0.12f;
        int drawSize = Math.max(1, Math.round(size - inset * 2f));
        int drawX = Math.round(x + (size - drawSize) * 0.5f);
        int drawY = Math.round(y + (size - drawSize) * 0.5f);
        applyTint(tintArgb);
        context.drawTexture(
                RenderLayer::getGuiTextured,
                texture,
                drawX,
                drawY,
                0f,
                0f,
                drawSize,
                drawSize,
                textureWidth,
                textureHeight
        );
        resetTint();
    }

    public static void renderCapeIcon(
            DrawContext context,
            int x,
            int y,
            int size,
            Identifier texture,
            int tintArgb
    ) {
        float centerX = x + size * 0.5f;
        float centerY = y + size * 0.56f;
        float capeHeight = size * 0.78f;
        float topWidth = size * 0.34f;
        float bottomWidth = size * 0.72f;

        MatrixStack matrices = context.getMatrices();
        applyTint(tintArgb);

        matrices.push();
        matrices.translate(centerX, centerY - capeHeight * 0.42f, 0f);
        float collarW = topWidth * 1.15f;
        float collarH = capeHeight * 0.14f;
        drawCapeUvRect(
                context,
                -collarW * 0.5f,
                0f,
                collarW,
                collarH,
                texture,
                1f,
                0f,
                10f,
                4f
        );
        matrices.pop();

        drawDrapedCapePanel(context, centerX - bottomWidth * 0.5f, centerY - capeHeight * 0.28f, bottomWidth * 0.5f, capeHeight, texture, true);
        drawDrapedCapePanel(context, centerX, centerY - capeHeight * 0.28f, bottomWidth * 0.5f, capeHeight, texture, false);

        resetTint();
    }

    private static void drawDrapedCapePanel(
            DrawContext context,
            float anchorX,
            float anchorY,
            float panelWidth,
            float panelHeight,
            Identifier texture,
            boolean left
    ) {
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(anchorX, anchorY, 0f);
        float tilt = left ? -11f : 11f;
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(tilt));

        float u = left ? 1f : 11f;
        drawCapeUvRect(context, 0f, 0f, panelWidth, panelHeight, texture, u, 1f, 10f, 16f);
        matrices.pop();
    }

    private static void drawCapeUvRect(
            DrawContext context,
            float x,
            float y,
            float width,
            float height,
            Identifier texture,
            float u,
            float v,
            float regionW,
            float regionH
    ) {
        context.drawTexture(
                RenderLayer::getGuiTextured,
                texture,
                Math.round(x),
                Math.round(y),
                u,
                v,
                Math.round(width),
                Math.round(height),
                Math.round(regionW),
                Math.round(regionH),
                CAPE_TEXTURE_WIDTH,
                CAPE_TEXTURE_HEIGHT
        );
    }

    public static int applyAlpha(int argb, float alpha) {
        int a = MathHelper.clamp(Math.round(((argb >> 24) & 0xFF) * alpha), 0, 255);
        return (a << 24) | (argb & 0x00FFFFFF);
    }

    private static void applyTint(int tintArgb) {
        Color tint = new Color(tintArgb, true);
        RenderSystem.setShaderColor(
                tint.getRed() / 255f,
                tint.getGreen() / 255f,
                tint.getBlue() / 255f,
                tint.getAlpha() / 255f
        );
    }

    private static void resetTint() {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }
}
