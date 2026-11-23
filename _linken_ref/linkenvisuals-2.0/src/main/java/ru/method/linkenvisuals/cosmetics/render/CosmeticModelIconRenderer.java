package ru.method.linkenvisuals.cosmetics.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import ru.method.linkenvisuals.cosmetics.bedrock.BedrockBonePose;
import ru.method.linkenvisuals.cosmetics.bedrock.BedrockModel;
import ru.method.linkenvisuals.cosmetics.bedrock.BedrockModelRenderer;
import ru.method.linkenvisuals.cosmetics.model.CosmeticSlot;

public final class CosmeticModelIconRenderer {
    private static final int LIGHT = 0xF000F0;
    private static final float MORECOSMETICS_SIZE = 32f;

    private CosmeticModelIconRenderer() {
    }

    public static void render(
            DrawContext context,
            int x,
            int y,
            int size,
            BedrockModel model,
            CosmeticSlot slot,
            int tintArgb
    ) {
        if (model == null || model.isEmpty() || model.texture() == null || size <= 0) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) {
            return;
        }

        float centerX = x + size * 0.5f;
        // Крылья крупные и «вылезали» за верх ячейки — опускаем якорь ниже, чтобы они влезали.
        float centerY = y + size * 0.5f + (slot == CosmeticSlot.WINGS ? size * 0.24f : 0f);
        float scaleFactor = Math.max(0.75f, size / 46f);
        float previewSize = MORECOSMETICS_SIZE * scaleFactor;

        float rotX = slot == CosmeticSlot.WINGS ? 180f : 190f;
        float rotY = slot == CosmeticSlot.WINGS ? 6f : -4f;

        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(centerX, centerY, 100f);
        matrices.scale(-(previewSize + 10f), previewSize + 10f, previewSize + 10f);
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(135f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-135f + rotX));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rotY));
        matrices.scale(-0.5f, 0.5f, 0.5f);

        float previewScale = model.previewScale();
        if (slot == CosmeticSlot.WINGS) {
            previewScale = Math.max(previewScale * 1.85f, 0.7f);
        } else if (slot == CosmeticSlot.HAT || slot == CosmeticSlot.HEAD) {
            previewScale = Math.max(previewScale, 1.15f);
        }

        matrices.translate(-0.05f, model.previewY(), 0f);
        matrices.scale(previewScale, previewScale, previewScale);

        if (model.yaw() != 0f) {
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(model.yaw()));
        }
        if (model.pitch() != 0f) {
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(model.pitch()));
        }
        if (model.roll() != 0f) {
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(model.roll()));
        }

        matrices.translate(model.offsetX() * 0.0625f, model.offsetY() * 0.0625f, model.offsetZ() * 0.0625f);
        float modelScale = model.scale();
        matrices.scale(modelScale, modelScale, modelScale);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);

        VertexConsumerProvider.Immediate consumers = client.getBufferBuilders().getEntityVertexConsumers();
        BedrockBonePose bonePose = new BedrockBonePose();
        BedrockModelRenderer.render(model, matrices, consumers, LIGHT, tintArgb, bonePose);
        consumers.draw();

        matrices.pop();
        RenderSystem.disableDepthTest();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }
}
