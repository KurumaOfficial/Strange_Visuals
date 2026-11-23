package ru.method.linkenvisuals.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.lwjgl.opengl.GL11;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.modules.api.Module;
import ru.method.linkenvisuals.modules.impl.render.BlockOverlay;

import java.awt.Color;
import java.util.List;

public final class BlockOverlayRenderHooks {

    private static boolean registered = false;
    // Точка отсчёта анимации: монотонное время от загрузки, чтобы шейдерный time рос непрерывно
    // (без % 4000 — иначе на границе цикла он резко сбрасывался в 0 и анимация «прыгала»).
    // nanoTime, а не currentTimeMillis: у последнего на Windows грубое разрешение (~15 мс) → дёрганность.
    private static final long ANIM_EPOCH_NANOS = System.nanoTime();

    private BlockOverlayRenderHooks() {}

    public static void register() {
        if (registered) return;
        registered = true;

        WorldRenderEvents.BLOCK_OUTLINE.register(BlockOverlayRenderHooks::onBlockOutline);
    }

    private static boolean onBlockOutline(WorldRenderContext worldRenderContext, WorldRenderContext.BlockOutlineContext blockOutlineContext) {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        if (instance == null || instance.isPanic()) return true;

        BlockOverlay module = instance.getModuleManager() == null ? null : instance.getModuleManager().getModule(BlockOverlay.class);
        if (module == null || !module.isToggled() || Module.fullNullCheck()) return true;

        if (worldRenderContext.world() == null) return true;
        VertexConsumerProvider consumers = worldRenderContext.consumers();
        if (consumers == null) return true;
        MatrixStack matrices = worldRenderContext.matrixStack();
        if (matrices == null) return true;

        BlockPos pos = blockOutlineContext.blockPos();
        BlockState state = blockOutlineContext.blockState();
        if (pos == null || state == null) return true;

        ShapeContext shapeContext = blockOutlineContext.entity() != null ? ShapeContext.of(blockOutlineContext.entity()) : ShapeContext.absent();
        VoxelShape shape = state.getOutlineShape(worldRenderContext.world(), pos, shapeContext);
        if (shape == null) {
            shape = VoxelShapes.fullCube();
        }
        List<Box> boxes = shape.getBoundingBoxes();
        if (boxes.isEmpty()) return true;
        if (boxes.size() > 1) {
            Box merged = shape.getBoundingBox();
            boxes = List.of(merged);
        }

        double cameraX = blockOutlineContext.cameraX();
        double cameraY = blockOutlineContext.cameraY();
        double cameraZ = blockOutlineContext.cameraZ();

        float expand = 0f;

        boolean wasBlendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean wasCullEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        boolean wasDepthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);

        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);

        int fillAlpha = clampAlpha(module.fillAlpha.getValue());
        int outlineAlpha = clampAlpha(module.outlineAlpha.getValue());
        // Непрерывно растущее время (та же скорость: 1 единица за 4 секунды × speed), без сброса на цикле.
        // Деление в double — точное даже на длинной сессии; nanoTime даёт плавность без ступенек.
        float animation = (float) ((System.nanoTime() - ANIM_EPOCH_NANOS) / 4_000_000_000.0) * module.shaderSpeed.getValue();
        BlockOverlay.FillMode fillMode = module.fillMode.getValue();

        if (module.useShader.getValue() && BlockOverlayShaderRenderer.canRender(fillMode) && Math.max(fillAlpha, outlineAlpha) > 0) {
            int shaderAlpha = Math.max(fillAlpha, Math.round(outlineAlpha * 0.72f));
            for (Box local : boxes) {
                Box worldBox = local.offset(pos).expand(0.003).offset(-cameraX, -cameraY, -cameraZ);
                renderStyledFill(matrices, consumers, worldBox, shaderAlpha, animation, fillMode, true);
            }
        } else if (module.fill.getValue() && fillAlpha > 0) {
            for (Box local : boxes) {
                Box worldBox = local.offset(pos).expand(expand).offset(-cameraX, -cameraY, -cameraZ);
                renderStyledFill(matrices, consumers, worldBox, fillAlpha, animation, fillMode, false);
            }
        }

        if (outlineAlpha > 0) {
            for (Box local : boxes) {
                Box worldBox = local.offset(pos).expand(expand).offset(-cameraX, -cameraY, -cameraZ);
                renderOutline(matrices, consumers, worldBox, outlineAlpha, animation, fillMode);
            }
        }

        if (wasCullEnabled) {
            RenderSystem.enableCull();
        }

        if (!wasBlendEnabled) {
            RenderSystem.disableBlend();
        }

        if (wasDepthEnabled) {
            RenderSystem.enableDepthTest();
        } else {
            RenderSystem.disableDepthTest();
        }

        return false;
    }

    private static void renderStyledFill(
            MatrixStack matrices,
            VertexConsumerProvider consumers,
            Box worldBox,
            int alpha,
            float animation,
            BlockOverlay.FillMode fillMode,
            boolean allowShader
    ) {
        FillPalette palette = FillPalette.of(fillMode);
        if (allowShader && BlockOverlayShaderRenderer.canRender(fillMode)) {
            Color color = palette.sample(animation + (float) ((worldBox.minX + worldBox.minY + worldBox.minZ) * 0.05f));
            BlockOverlayShaderRenderer.render(matrices, worldBox, alpha, animation, fillMode, color);
            return;
        }
        if (fillMode == BlockOverlay.FillMode.Cosmos) {
            float phase = animation + (float) ((worldBox.minX + worldBox.minY + worldBox.minZ) * 0.04f);
            Color base = palette.sample(phase);
            int baseAlpha = Math.max(10, Math.round(alpha * 0.7f));
            drawFilledBox(
                    matrices,
                    consumers,
                    worldBox,
                    new Color(base.getRed(), base.getGreen(), base.getBlue(), baseAlpha)
            );

            for (int glowLayer = 0; glowLayer < 3; glowLayer++) {
                double glowExpand = 0.0018 * (glowLayer + 1);
                float glowFactor = 1.0f - glowLayer / 3.0f;
                int glowAlpha = Math.round(alpha * (palette.glowMinAlpha + palette.glowAlphaRange * glowFactor));
                drawFilledBox(
                        matrices,
                        consumers,
                        worldBox.expand(glowExpand),
                        new Color(base.getRed(), base.getGreen(), base.getBlue(), glowAlpha)
                );
            }
            return;
        }

        double height = Math.max(0.001, worldBox.maxY - worldBox.minY);
        int segments = Math.max(4, Math.min(8, (int) Math.ceil(height * 6.0)));

        for (int i = 0; i < segments; i++) {
            float progress = i / (float) segments;
            double segmentMinY = MathHelper.lerp(progress, worldBox.minY, worldBox.maxY);
            double segmentMaxY = MathHelper.lerp((i + 1f) / segments, worldBox.minY, worldBox.maxY);
            Color color = palette.sample(animation + progress * 0.45f + (float) ((worldBox.minX + worldBox.minZ) * 0.035f));
            int segmentAlpha = Math.max(10, Math.round(alpha * (palette.baseMinAlpha + palette.baseAlphaRange * (1.0f - progress))));
            drawFilledBox(
                    matrices,
                    consumers,
                    new Box(worldBox.minX, segmentMinY, worldBox.minZ, worldBox.maxX, segmentMaxY, worldBox.maxZ),
                    new Color(color.getRed(), color.getGreen(), color.getBlue(), segmentAlpha)
            );
        }

        for (int glowLayer = 0; glowLayer < 3; glowLayer++) {
            double glowExpand = 0.0018 * (glowLayer + 1);
            float glowFactor = 1.0f - glowLayer / 3.0f;
            Color color = palette.sample(animation + 0.16f * glowLayer + (float) (worldBox.minY * 0.05f));
            int glowAlpha = Math.round(alpha * (palette.glowMinAlpha + palette.glowAlphaRange * glowFactor));
            drawFilledBox(
                    matrices,
                    consumers,
                    worldBox.expand(glowExpand),
                    new Color(color.getRed(), color.getGreen(), color.getBlue(), glowAlpha)
            );
        }
    }

    private static void renderOutline(
            MatrixStack matrices,
            VertexConsumerProvider consumers,
            Box worldBox,
            int alpha,
            float animation,
            BlockOverlay.FillMode fillMode
    ) {
        FillPalette palette = FillPalette.of(fillMode);
        Color base = palette.sample(animation + (float) ((worldBox.minX + worldBox.minZ) * 0.05f));
        Color glow = ColorUtils.mix(base, Color.WHITE, 0.35f);

        for (int i = 0; i < 2; i++) {
            float strength = 1.0f - (i * 0.45f);
            int glowAlpha = Math.max(8, Math.round(alpha * (0.24f * strength)));
            Box expanded = worldBox.expand(0.0012 * (i + 1));
            VertexRendering.drawBox(
                    matrices,
                    consumers.getBuffer(RenderLayer.getLines()),
                    expanded,
                    glow.getRed() / 255.0f,
                    glow.getGreen() / 255.0f,
                    glow.getBlue() / 255.0f,
                    glowAlpha / 255.0f
            );
        }

        Color outline = new Color(base.getRed(), base.getGreen(), base.getBlue(), alpha);
        VertexRendering.drawBox(
                matrices,
                consumers.getBuffer(RenderLayer.getLines()),
                worldBox,
                outline.getRed() / 255.0f,
                outline.getGreen() / 255.0f,
                outline.getBlue() / 255.0f,
                outline.getAlpha() / 255.0f
        );
    }

    private static void drawFilledBox(MatrixStack matrices, VertexConsumerProvider consumers, Box box, Color color) {
        VertexRendering.drawFilledBox(
                matrices,
                consumers.getBuffer(RenderLayer.getDebugFilledBox()),
                box.minX,
                box.minY,
                box.minZ,
                box.maxX,
                box.maxY,
                box.maxZ,
                color.getRed() / 255.0f,
                color.getGreen() / 255.0f,
                color.getBlue() / 255.0f,
                color.getAlpha() / 255.0f
        );
    }

    private static int clampAlpha(float value) {
        if (value <= 0f) return 0;
        if (value >= 255f) return 255;
        return Math.round(value);
    }

    private static final class FillPalette {
        private final Color a;
        private final Color b;
        private final Color c;
        private final float baseMinAlpha;
        private final float baseAlphaRange;
        private final float glowMinAlpha;
        private final float glowAlphaRange;

        private FillPalette(Color a, Color b, Color c, float baseMinAlpha, float baseAlphaRange, float glowMinAlpha, float glowAlphaRange) {
            this.a = a;
            this.b = b;
            this.c = c;
            this.baseMinAlpha = baseMinAlpha;
            this.baseAlphaRange = baseAlphaRange;
            this.glowMinAlpha = glowMinAlpha;
            this.glowAlphaRange = glowAlphaRange;
        }

        private Color sample(float t) {
            float wrapped = t - (float) Math.floor(t);
            if (wrapped < 0.5f) {
                return ColorUtils.mix(a, b, wrapped * 2.0f);
            }
            return ColorUtils.mix(b, c, (wrapped - 0.5f) * 2.0f);
        }

        private static FillPalette of(BlockOverlay.FillMode mode) {
            if (mode == BlockOverlay.FillMode.Plasma) {
                return new FillPalette(
                        new Color(55, 42, 180),
                        new Color(224, 54, 255),
                        new Color(54, 220, 255),
                        0.24f,
                        0.56f,
                        0.12f,
                        0.09f
                );
            }
            if (mode == BlockOverlay.FillMode.Cosmos) {
                return new FillPalette(
                        new Color(34, 52, 128),
                        new Color(86, 114, 224),
                        new Color(176, 210, 255),
                        0.20f,
                        0.52f,
                        0.10f,
                        0.08f
                );
            }
            if (mode == BlockOverlay.FillMode.Cobweb) {
                return new FillPalette(
                        new Color(210, 222, 232),
                        new Color(255, 255, 255),
                        new Color(128, 150, 170),
                        0.18f,
                        0.45f,
                        0.08f,
                        0.06f
                );
            }
            if (mode == BlockOverlay.FillMode.Fireworks) {
                return new FillPalette(
                        new Color(255, 72, 80),
                        new Color(255, 220, 72),
                        new Color(72, 172, 255),
                        0.26f,
                        0.58f,
                        0.14f,
                        0.12f
                );
            }
            if (mode == BlockOverlay.FillMode.Galaxy) {
                return new FillPalette(
                        new Color(24, 16, 72),
                        new Color(106, 64, 220),
                        new Color(255, 166, 232),
                        0.22f,
                        0.54f,
                        0.12f,
                        0.10f
                );
            }
            if (mode == BlockOverlay.FillMode.Nebula) {
                return new FillPalette(
                        new Color(34, 8, 76),
                        new Color(186, 44, 206),
                        new Color(72, 186, 255),
                        0.22f,
                        0.56f,
                        0.12f,
                        0.10f
                );
            }
            if (mode == BlockOverlay.FillMode.Starfield) {
                return new FillPalette(
                        new Color(8, 16, 44),
                        new Color(44, 92, 164),
                        new Color(235, 246, 255),
                        0.18f,
                        0.48f,
                        0.10f,
                        0.10f
                );
            }
            if (mode == BlockOverlay.FillMode.Stars) {
                return new FillPalette(
                        new Color(36, 30, 72),
                        new Color(255, 210, 92),
                        new Color(255, 255, 220),
                        0.20f,
                        0.52f,
                        0.12f,
                        0.10f
                );
            }
            return new FillPalette(
                    ColorUtils.getGlobalColor(0.05f),
                    ColorUtils.getGlobalColor(0.45f),
                    ColorUtils.getGlobalColor(0.85f),
                    0.22f,
                    0.55f,
                    0.12f,
                    0.07f
            );
        }
    }
}
