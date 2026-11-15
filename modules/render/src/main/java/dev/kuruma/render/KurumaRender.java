package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.kuruma.api.render.GuiRenderBridge;
import dev.kuruma.render.text.GuiTextBatchRenderState;
import dev.kuruma.render.text.GuiTextRenderState;
import dev.kuruma.render.text.KurumaFont;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Objects;

/**
 * Entry points for Kuruma render primitives.
 *
 * <p>All methods are client-thread confined. The first draw warms up both GUI pipelines and reports
 * an explicit error if a shader cannot be compiled.</p>
 */
public final class KurumaRender {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");

    private static volatile GuiRenderBridge bridge;
    private static volatile boolean bridgeMissingLogged;
    private static volatile boolean textFailureLogged;
    private static volatile boolean spriteFailureLogged;
    private static volatile boolean panelBatchEnabled = true;
    private static volatile boolean textBatchEnabled = true;
    private static boolean warmedUp;
    private static boolean warmUpFailed;
    private static final Matrix3x2f POSE_SCRATCH = new Matrix3x2f();
    private static Matrix3x2f cachedPose;
    private static float cachedPoseM00;
    private static float cachedPoseM01;
    private static float cachedPoseM10;
    private static float cachedPoseM11;
    private static float cachedPoseM20;
    private static float cachedPoseM21;
    private static final List<RenderPipeline> WARM_UP_PIPELINES = List.of(
        Pipelines.GUI_SOLID,
        Pipelines.SDF_PANEL,
        Pipelines.GUI_TEXT,
        Pipelines.GUI_INVERT,
        Pipelines.SDF_ARC,
        Pipelines.GUI_TEXTURED_ADDITIVE,
        Pipelines.GUI_TEXTURED_SCREEN,
        Pipelines.PARTICLE_ADDITIVE,
        Pipelines.PARTICLE_ADDITIVE_OVERLAY,
        Pipelines.PARTICLE_SMOKE,
        Pipelines.TRAIL_RIBBON,
        Pipelines.TARGET_CIRCLE_BAND
    );

    private KurumaRender() {
    }

    /**
     * Installs the GUI render bridge supplied by {@code kuruma-hooks}.
     *
     * @param bridge bridge implementation
     */
    public static void installBridge(GuiRenderBridge bridge) {
        KurumaRender.bridge = Objects.requireNonNull(bridge, "bridge");
        LOGGER.info("Kuruma GUI render bridge installed");
    }

    /**
     * Starts a batch for many panel fills and rings sharing the current GUI pose.
     *
     * @param graphics current GUI graphics
     * @return batch builder, or {@code null} when the render bridge is unavailable
     */
    public static SdfPanelBatchRenderState.Builder panelBatch(GuiGraphics graphics) {
        return panelBatch(graphics, 4);
    }

    /**
     * Starts a batch with room for an expected number of panel quads.
     *
     * @param graphics      current GUI graphics
     * @param expectedQuads expected upper bound
     * @return batch builder, or {@code null} when the render bridge is unavailable
     */
    public static SdfPanelBatchRenderState.Builder panelBatch(
        GuiGraphics graphics,
        int expectedQuads
    ) {
        if (!warmUp()) {
            return null;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; panel batches are disabled");
            }
            return null;
        }
        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        return new SdfPanelBatchRenderState.Builder(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            pose,
            scissor,
            expectedQuads
        );
    }

    /**
     * Submits a panel batch when it contains at least one quad.
     *
     * @param graphics current GUI graphics
     * @param batch    batch builder, or {@code null}
     */
    public static void submitPanelBatch(
        GuiGraphics graphics,
        SdfPanelBatchRenderState.Builder batch
    ) {
        if (batch == null || batch.isEmpty()) {
            return;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge != null) {
            currentBridge.submit(graphics, batch.build());
        }
    }

    /**
     * Enables or disables multi-quad panel batching for A/B profiling.
     *
     * @param enabled {@code true} to merge panel quads into one state
     */
    public static void setPanelBatchEnabled(boolean enabled) {
        panelBatchEnabled = enabled;
    }

    /**
     * Returns whether multi-quad panel batching is enabled.
     *
     * @return {@code true} when panels are submitted as one merged state
     */
    public static boolean panelBatchEnabled() {
        return panelBatchEnabled;
    }

    /**
     * Enables or disables multi-string text batching for A/B profiling.
     *
     * @param enabled {@code true} to merge strings of one font into one state
     */
    public static void setTextBatchEnabled(boolean enabled) {
        textBatchEnabled = enabled;
    }

    /**
     * Returns whether multi-string text batching is enabled.
     *
     * @return {@code true} when strings are submitted as one merged state
     */
    public static boolean textBatchEnabled() {
        return textBatchEnabled;
    }

    /**
     * Starts a batch for several strings of one font.
     *
     * @param graphics current GUI graphics
     * @param size     Soup-compatible font size
     * @param family   font family
     * @return batch builder, or {@code null} when the render bridge is unavailable
     */
    public static GuiTextBatchRenderState.Builder textBatch(
        GuiGraphics graphics,
        int size,
        KurumaFontFamily family
    ) {
        return textBatch(graphics, size, family, 4);
    }

    /**
     * Starts a text batch with room for an expected number of strings.
     *
     * @param graphics        current GUI graphics
     * @param size            Soup-compatible font size
     * @param family          font family
     * @param expectedStrings expected upper bound
     * @return batch builder, or {@code null} when the render bridge is unavailable
     */
    public static GuiTextBatchRenderState.Builder textBatch(
        GuiGraphics graphics,
        int size,
        KurumaFontFamily family,
        int expectedStrings
    ) {
        if (!warmUp()) {
            return null;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; text batches are disabled");
            }
            return null;
        }
        KurumaFont font = KurumaFonts.get(size, family);
        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        return new GuiTextBatchRenderState.Builder(
            Pipelines.GUI_TEXT,
            font.textureSetup(),
            pose,
            scissor,
            font,
            expectedStrings
        );
    }

    /**
     * Submits a text batch when it contains at least one string.
     *
     * @param graphics current GUI graphics
     * @param batch    batch builder, or {@code null}
     */
    public static void submitTextBatch(
        GuiGraphics graphics,
        GuiTextBatchRenderState.Builder batch
    ) {
        if (batch == null || batch.isEmpty()) {
            return;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge != null) {
            currentBridge.submit(graphics, batch.build());
        }
    }

    /**
     * Draws a solid ARGB rectangle through the Kuruma GUI pipeline.
     *
     * @param graphics target GUI graphics
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param width    width in GUI pixels
     * @param height   height in GUI pixels
     * @param argb     ARGB color
     * @return {@code true} when the rectangle was submitted
     */
    public static boolean fill(
        GuiGraphics graphics,
        int x,
        int y,
        int width,
        int height,
        int argb
    ) {
        if (width <= 0 || height <= 0) {
            return false;
        }
        if (!warmUp()) {
            return false;
        }
        graphics.fill(Pipelines.GUI_SOLID, x, y, x + width, y + height, argb);
        return true;
    }

    /**
     * Draws an SDF rounded rectangle through the Kuruma GUI pipeline.
     *
     * @param graphics target GUI graphics
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param width    width in GUI pixels
     * @param height   height in GUI pixels
     * @param radius   corner radius in GUI pixels
     * @param softness edge softness in GUI pixels
     * @param argb     ARGB color
     * @return {@code true} when the rectangle was submitted
     */
    public static boolean roundedRect(
        GuiGraphics graphics,
        int x,
        int y,
        int width,
        int height,
        int radius,
        float softness,
        int argb
    ) {
        if (width <= 0 || height <= 0) {
            return false;
        }
        if (width > Short.MAX_VALUE || height > Short.MAX_VALUE) {
            LOGGER.error("Kuruma rounded rectangle is too large: {}x{}", width, height);
            return false;
        }
        if (!warmUp()) {
            return false;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; rounded rectangles are disabled");
            }
            return false;
        }

        int clampedRadius = Math.max(0, Math.min(radius, Math.min(width, height) / 2));
        float clampedSoftness = Math.max(0.5f, Math.min(softness, 8.0f));
        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        SdfRectangleRenderState state = new SdfRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            pose,
            x,
            y,
            x + width,
            y + height,
            argb,
            clampedRadius,
            SdfCorners.ALL,
            clampedSoftness,
            scissor
        );
        currentBridge.submit(graphics, state);
        return true;
    }

    /**
     * Draws a four-corner gradient SDF rounded rectangle through the Kuruma GUI pipeline.
     *
     * <p>This is the only primitive needed for HSV pickers, HUD gradients and any other surface
     * whose color cannot be expressed as a single ARGB value. All four colors are carried in the
     * vertex stream, so the draw remains batched with the rest of the SDF geometry.</p>
     *
     * @param graphics    target GUI graphics
     * @param x           left edge in GUI coordinates
     * @param y           top edge in GUI coordinates
     * @param width       width in GUI pixels
     * @param height      height in GUI pixels
     * @param radius      corner radius in GUI pixels
     * @param softness    edge softness in GUI pixels
     * @param topLeft     top-left ARGB color
     * @param topRight    top-right ARGB color
     * @param bottomLeft  bottom-left ARGB color
     * @param bottomRight bottom-right ARGB color
     * @return {@code true} when the rectangle was submitted
     */
    public static boolean gradientRoundedRect(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float softness,
        int topLeft,
        int topRight,
        int bottomLeft,
        int bottomRight
    ) {
        return gradientRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            softness,
            SdfCorners.ALL,
            topLeft,
            topRight,
            bottomLeft,
            bottomRight
        );
    }

    /**
     * Draws a four-corner gradient SDF rectangle with a subset of rounded corners.
     *
     * <p>{@code cornerMask} uses the {@link SdfCorners} bits. Split panel headers use top-only or
     * bottom-only masks to avoid the double-rounded seam of two uniformly rounded rectangles.</p>
     *
     * @param graphics    target GUI graphics
     * @param x           left edge in GUI coordinates
     * @param y           top edge in GUI coordinates
     * @param width       width in GUI pixels
     * @param height      height in GUI pixels
     * @param radius      corner radius in GUI pixels
     * @param softness    edge softness in GUI pixels
     * @param cornerMask  rounded-corner bit mask
     * @param topLeft     top-left ARGB color
     * @param topRight    top-right ARGB color
     * @param bottomLeft  bottom-left ARGB color
     * @param bottomRight bottom-right ARGB color
     * @return {@code true} when the rectangle was submitted
     */
    public static boolean gradientRoundedRectCorners(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float softness,
        int cornerMask,
        int topLeft,
        int topRight,
        int bottomLeft,
        int bottomRight
    ) {
        if (width <= 0.0f || height <= 0.0f) {
            return false;
        }
        if (width > Short.MAX_VALUE || height > Short.MAX_VALUE) {
            LOGGER.error("Kuruma gradient rectangle is too large: {}x{}", width, height);
            return false;
        }
        if (!warmUp()) {
            return false;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; gradient rectangles are disabled");
            }
            return false;
        }

        int clampedRadius = Math.max(0, Math.min(radius, (int) (Math.min(width, height) / 2.0f)));
        float clampedSoftness = Math.max(0.5f, Math.min(softness, 8.0f));
        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        SdfGradientRectangleRenderState state = new SdfGradientRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            pose,
            x,
            y,
            x + width,
            y + height,
            topLeft,
            topRight,
            bottomLeft,
            bottomRight,
            clampedRadius,
            cornerMask,
            clampedSoftness,
            scissor
        );
        currentBridge.submit(graphics, state);
        return true;
    }

    /**
     * Draws a rounded outline ring through the Kuruma GUI pipeline.
     *
     * <p>The interior is left untouched, so a translucent panel drawn underneath keeps its alpha.
     * This is the Soup-compatible panel border primitive.</p>
     *
     * @param graphics  target GUI graphics
     * @param x         left edge in GUI coordinates
     * @param y         top edge in GUI coordinates
     * @param width     width in GUI pixels
     * @param height    height in GUI pixels
     * @param radius    corner radius in GUI pixels
     * @param thickness border thickness in GUI pixels
     * @param argb      ARGB outline color
     * @return {@code true} when the outline was submitted
     */
    public static boolean outlineRoundedRect(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float thickness,
        int argb
    ) {
        return outlineRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            thickness,
            SdfCorners.ALL,
            argb
        );
    }

    /**
     * Draws a rounded outline ring with a subset of rounded corners.
     *
     * @param graphics    target GUI graphics
     * @param x           left edge in GUI coordinates
     * @param y           top edge in GUI coordinates
     * @param width       width in GUI pixels
     * @param height      height in GUI pixels
     * @param radius      corner radius in GUI pixels
     * @param thickness   border thickness in GUI pixels
     * @param cornerMask  rounded-corner bit mask
     * @param argb        ARGB outline color
     * @return {@code true} when the outline was submitted
     */
    public static boolean outlineRoundedRectCorners(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float thickness,
        int cornerMask,
        int argb
    ) {
        if (width <= 0.0f || height <= 0.0f) {
            return false;
        }
        if (width > Short.MAX_VALUE || height > Short.MAX_VALUE) {
            LOGGER.error("Kuruma rounded outline is too large: {}x{}", width, height);
            return false;
        }
        if (!warmUp()) {
            return false;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; rounded outlines are disabled");
            }
            return false;
        }

        int clampedRadius = Math.max(0, Math.min(radius, (int) (Math.min(width, height) / 2.0f)));
        float clampedThickness = Math.max(0.5f, Math.min(thickness, 16.0f));
        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        SdfOutlineRectangleRenderState state = new SdfOutlineRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            pose,
            x,
            y,
            x + width,
            y + height,
            argb,
            clampedRadius,
            cornerMask,
            clampedThickness,
            scissor
        );
        currentBridge.submit(graphics, state);
        return true;
    }

    /**
     * Draws an SDF arc segment through the Kuruma GUI pipeline.
     *
     * <p>Used by Soup's Ring crosshair progress and the TargetHud item-use progress ring. The
     * primitive is square; the smaller dimension is used when a non-square rectangle is supplied.
     * The two colors are mixed by angle like Soup's {@code core/arc} shader.</p>
     *
     * @param graphics           target GUI graphics
     * @param x                  left edge in GUI coordinates
     * @param y                  top edge in GUI coordinates
     * @param width              square width in GUI pixels
     * @param height             square height in GUI pixels
     * @param radiusFraction     inner radius as a fraction of half-size
     * @param thicknessFraction  ring thickness as a fraction of half-size
     * @param endDegrees         arc sweep in degrees from 0
     * @param color              first ARGB color
     * @param color2             second ARGB color
     * @return {@code true} when the arc was submitted
     */
    public static boolean arc(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        float radiusFraction,
        float thicknessFraction,
        float endDegrees,
        int color,
        int color2
    ) {
        if (width <= 0.0f || height <= 0.0f || thicknessFraction <= 0.0f) {
            return false;
        }
        if (endDegrees <= 0.0f) {
            return false;
        }
        if (width > Short.MAX_VALUE || height > Short.MAX_VALUE) {
            LOGGER.error("Kuruma arc is too large: {}x{}", width, height);
            return false;
        }
        if (!warmUp()) {
            return false;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; arcs are disabled");
            }
            return false;
        }

        float size = Math.min(width, height);
        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        SdfArcRenderState state = new SdfArcRenderState(
            Pipelines.SDF_ARC,
            TextureSetup.noTexture(),
            pose,
            x,
            y,
            x + size,
            y + size,
            color,
            color2,
            radiusFraction,
            thicknessFraction,
            endDegrees,
            scissor
        );
        currentBridge.submit(graphics, state);
        return true;
    }

    /**
     * Draws a straight line as a thin solid quad.
     *
     * <p>Used by TargetHud Network2D links and Cube/Pyramid wireframes. The quad is positioned at
     * the line midpoint and rotated into place, so it participates in the same GUI batching as
     * {@link #solidQuad}.</p>
     *
     * @param graphics  target GUI graphics
     * @param x1        first endpoint X
     * @param y1        first endpoint Y
     * @param x2        second endpoint X
     * @param y2        second endpoint Y
     * @param thickness line thickness in GUI pixels
     * @param argb      ARGB color
     * @return {@code true} when the line was submitted
     */
    public static boolean line(
        GuiGraphics graphics,
        float x1,
        float y1,
        float x2,
        float y2,
        float thickness,
        int argb
    ) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if (length < 0.01f || thickness <= 0.0f) {
            return false;
        }
        float midX = (x1 + x2) * 0.5f;
        float midY = (y1 + y2) * 0.5f;
        float angle = (float) Math.atan2(dy, dx);
        if (graphics == null) {
            return false;
        }
        graphics.pose().pushMatrix();
        try {
            graphics.pose().translate(midX, midY);
            graphics.pose().rotate(angle);
            return solidQuad(graphics, -length * 0.5f, -thickness * 0.5f, length, thickness, argb);
        } finally {
            graphics.pose().popMatrix();
        }
    }

    /**
     * Draws a solid ARGB rectangle with float geometry.
     *
     * <p>This is the exact primitive for 0.5-pixel HUD lines such as the Soup crosshair arms;
     * {@link #fill} remains the integer-compatible convenience path.</p>
     *
     * @param graphics target GUI graphics
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param width    width in GUI pixels
     * @param height   height in GUI pixels
     * @param argb     ARGB color
     * @return {@code true} when the quad was submitted
     */
    public static boolean solidQuad(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int argb
    ) {
        return submitSolidQuad(graphics, Pipelines.GUI_SOLID, x, y, width, height, argb);
    }

    /**
     * Draws a solid ARGB rectangle with the invert blend.
     *
     * <p>Used by the Soup crosshair invert mode; the blend is Blaze3D's
     * {@link com.mojang.blaze3d.pipeline.BlendFunction#INVERT}.</p>
     *
     * @param graphics target GUI graphics
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param width    width in GUI pixels
     * @param height   height in GUI pixels
     * @param argb     ARGB color
     * @return {@code true} when the quad was submitted
     */
    public static boolean invertedQuad(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int argb
    ) {
        return submitSolidQuad(graphics, Pipelines.GUI_INVERT, x, y, width, height, argb);
    }

    /**
     * Starts a batch of solid quads sharing the current GUI pose and scissor.
     *
     * <p>The crosshair outline and inner passes used to submit eight separate
     * {@link GuiSolidRenderState}s per frame. One batch keeps the exact quad order, colors and
     * vertex winding while inserting a single element into the GUI render tree.</p>
     *
     * @param graphics      current GUI graphics
     * @param expectedQuads expected upper bound
     * @return batch builder, or {@code null} when the render bridge is unavailable
     */
    public static GuiSolidBatchRenderState.Builder solidBatch(
        GuiGraphics graphics,
        int expectedQuads
    ) {
        return solidBatch(graphics, Pipelines.GUI_SOLID, expectedQuads);
    }

    /**
     * Starts a batch of solid quads using the invert blend.
     *
     * @param graphics      current GUI graphics
     * @param expectedQuads expected upper bound
     * @return batch builder, or {@code null} when the render bridge is unavailable
     */
    public static GuiSolidBatchRenderState.Builder invertedBatch(
        GuiGraphics graphics,
        int expectedQuads
    ) {
        return solidBatch(graphics, Pipelines.GUI_INVERT, expectedQuads);
    }

    private static GuiSolidBatchRenderState.Builder solidBatch(
        GuiGraphics graphics,
        RenderPipeline pipeline,
        int expectedQuads
    ) {
        if (!warmUp()) {
            return null;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; solid batches are disabled");
            }
            return null;
        }

        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        return new GuiSolidBatchRenderState.Builder(
            pipeline,
            TextureSetup.noTexture(),
            pose,
            scissor,
            expectedQuads
        );
    }

    /**
     * Submits a solid batch when it contains at least one quad.
     *
     * @param graphics current GUI graphics
     * @param batch    batch builder, or {@code null}
     */
    public static void submitSolidBatch(
        GuiGraphics graphics,
        GuiSolidBatchRenderState.Builder batch
    ) {
        if (batch == null || batch.isEmpty()) {
            return;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge != null) {
            currentBridge.submit(graphics, batch.build());
        }
    }

    private static boolean submitSolidQuad(
        GuiGraphics graphics,
        com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
        float x,
        float y,
        float width,
        float height,
        int argb
    ) {
        if (width <= 0.0f || height <= 0.0f) {
            return false;
        }
        if (!warmUp()) {
            return false;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; solid quads are disabled");
            }
            return false;
        }

        Matrix3x2f pose = copyPose(graphics);
        ScreenRectangle scissor = currentBridge.scissor(graphics);
        GuiSolidRenderState state = new GuiSolidRenderState(
            pipeline,
            TextureSetup.noTexture(),
            pose,
            x,
            y,
            x + width,
            y + height,
            argb,
            scissor
        );
        currentBridge.submit(graphics, state);
        return true;
    }

    /**
     * Draws a string with the default bold Inter atlas.
     *
     * <p>All glyphs of the string are submitted as one batched GUI render state.</p>
     *
     * @param graphics target GUI graphics
     * @param text     text to draw
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param argb     ARGB color
     * @param size     Soup-compatible font size
     * @return {@code true} when the text was submitted
     */
    public static boolean text(
        GuiGraphics graphics,
        String text,
        int x,
        int y,
        int argb,
        int size
    ) {
        return text(graphics, text, x, y, argb, size, KurumaFontFamily.INTER_BOLD);
    }

    /**
     * Draws a string with a specific Kuruma font family.
     *
     * @param graphics target GUI graphics
     * @param text     text to draw
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param argb     ARGB color
     * @param size     Soup-compatible font size
     * @param family   font family
     * @return {@code true} when the text was submitted
     */
    public static boolean text(
        GuiGraphics graphics,
        String text,
        int x,
        int y,
        int argb,
        int size,
        KurumaFontFamily family
    ) {
        if (graphics == null || text == null || text.isEmpty()) {
            return false;
        }
        if (!warmUp()) {
            return false;
        }

        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; text rendering is disabled");
            }
            return false;
        }

        try {
            KurumaFont font = KurumaFonts.get(size, family);
            Matrix3x2f pose = copyPose(graphics);
            ScreenRectangle scissor = currentBridge.scissor(graphics);
            GuiTextRenderState state = new GuiTextRenderState(
                Pipelines.GUI_TEXT,
                font.textureSetup(),
                pose,
                x,
                y,
                argb,
                text,
                font,
                scissor
            );
            currentBridge.submit(graphics, state);
            return true;
        } catch (RuntimeException exception) {
            if (!textFailureLogged) {
                textFailureLogged = true;
                LOGGER.error("Kuruma text rendering failed; text is disabled", exception);
            }
            return false;
        }
    }

    /**
     * Draws one textured quad through the GUI text pipeline.
     *
     * @param graphics target GUI graphics
     * @param texture  texture loaded from the class path
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param width    width in GUI pixels
     * @param height   height in GUI pixels
     * @param argb     ARGB tint
     * @return {@code true} when the quad was submitted
     */
    public static boolean sprite(
        GuiGraphics graphics,
        KurumaTexture texture,
        int x,
        int y,
        int width,
        int height,
        int argb
    ) {
        if (graphics == null || texture == null || width <= 0 || height <= 0) {
            return false;
        }
        if (!warmUp()) {
            return false;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; sprite rendering is disabled");
            }
            return false;
        }
        try {
            GuiSpriteRenderState state = new GuiSpriteRenderState(
                Pipelines.GUI_TEXT,
                texture.textureSetup(),
                copyPose(graphics),
                x,
                y,
                width,
                height,
                argb,
                currentBridge.scissor(graphics)
            );
            currentBridge.submit(graphics, state);
            return true;
        } catch (RuntimeException exception) {
            if (!spriteFailureLogged) {
                spriteFailureLogged = true;
                LOGGER.error("Kuruma sprite rendering failed; sprites are disabled", exception);
            }
            return false;
        }
    }

    /**
     * Submits a prebuilt GUI render state.
     *
     * @param graphics target GUI graphics
     * @param state    render state
     * @return {@code true} when submitted
     */
    public static boolean submit(GuiGraphics graphics, net.minecraft.client.gui.render.state.GuiElementRenderState state) {
        if (graphics == null || state == null) {
            return false;
        }
        GuiRenderBridge currentBridge = bridge;
        if (currentBridge == null) {
            if (!bridgeMissingLogged) {
                bridgeMissingLogged = true;
                LOGGER.error("Kuruma GUI render bridge is not installed; custom GUI rendering is disabled");
            }
            return false;
        }
        currentBridge.submit(graphics, state);
        return true;
    }

    /**
     * Returns a copy of the current GUI pose, reusing the previous copy while every component is
     * unchanged.
     *
     * <p>Submitted render states retain the returned matrix until the frame is drawn. A changed
     * pose allocates a fresh matrix instead of mutating the cached one, so already-submitted states
     * keep their original transform.</p>
     *
     * @param graphics current GUI graphics
     * @return pose copy safe to retain in a render state
     */
    private static Matrix3x2f copyPose(GuiGraphics graphics) {
        GuiRenderBridge currentBridge = Objects.requireNonNull(bridge, "bridge");
        currentBridge.pose(graphics, POSE_SCRATCH);
        if (cachedPose != null
            && cachedPoseM00 == POSE_SCRATCH.m00()
            && cachedPoseM01 == POSE_SCRATCH.m01()
            && cachedPoseM10 == POSE_SCRATCH.m10()
            && cachedPoseM11 == POSE_SCRATCH.m11()
            && cachedPoseM20 == POSE_SCRATCH.m20()
            && cachedPoseM21 == POSE_SCRATCH.m21()) {
            return cachedPose;
        }
        Matrix3x2f copy = new Matrix3x2f(POSE_SCRATCH);
        cachedPose = copy;
        cachedPoseM00 = POSE_SCRATCH.m00();
        cachedPoseM01 = POSE_SCRATCH.m01();
        cachedPoseM10 = POSE_SCRATCH.m10();
        cachedPoseM11 = POSE_SCRATCH.m11();
        cachedPoseM20 = POSE_SCRATCH.m20();
        cachedPoseM21 = POSE_SCRATCH.m21();
        return copy;
    }

    /**
     * Compiles the GUI pipelines once.
     *
     * @return {@code true} when both pipelines are ready for drawing
     */
    public static boolean warmUp() {
        if (warmedUp) {
            return true;
        }
        if (warmUpFailed) {
            return false;
        }

        GpuDevice device = RenderSystem.getDevice();
        if (device == null) {
            warmUpFailed = true;
            LOGGER.error("Cannot warm up Kuruma render pipelines: GPU device is not available");
            return false;
        }

        try {
            // A custom pipeline is not part of the static registry, so the device has no shader
            // source for it unless one is supplied; without this every Kuruma pipeline fails.
            ShaderSource shaders = new KurumaShaderSource();
            for (RenderPipeline pipeline : WARM_UP_PIPELINES) {
                CompiledRenderPipeline compiled = device.precompilePipeline(pipeline, shaders);
                if (!compiled.isValid()) {
                    warmUpFailed = true;
                    LOGGER.error(
                        "Kuruma pipeline {} failed to compile",
                        pipeline.getLocation()
                    );
                    return false;
                }
            }
            warmedUp = true;
            LOGGER.info(
                "Kuruma render pipelines warmed up: {}",
                String.join(
                    ", ",
                    WARM_UP_PIPELINES.stream()
                        .map(pipeline -> pipeline.getLocation().toString())
                        .toList()
                )
            );
            return true;
        } catch (RuntimeException exception) {
            warmUpFailed = true;
            LOGGER.error("Kuruma render pipeline warm-up failed", exception);
            return false;
        }
    }
}
