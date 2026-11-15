package dev.kuruma.render;

import dev.kuruma.api.render.GuiRenderBridge;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import org.joml.Matrix3x2f;

/**
 * What a GUI theme draws with.
 *
 * <p>One canvas belongs to one screen and is reused every frame. A batch is opened by
 * {@link #begin} - which captures the pose and the scissor of the moment - filled with panels and
 * solids, and closed by {@link #flush}. Panels that share a pose and a scissor travel to the render
 * state as one element and reach the GPU as one draw; a theme that scrolls or clips closes the batch
 * first, so nothing is drawn with the wrong transform.</p>
 *
 * <p>The canvas does not allocate per primitive: quads go into the growable arrays of the batch
 * builder. It is client-thread and frame confined.</p>
 */
public final class GuiCanvas {

    private static final int PLACEHOLDER_COLOR = 0xFFFF00FF;
    private static final int INITIAL_PANEL_CAPACITY = 16;

    private final GuiRenderBridge bridge;
    private final Matrix3x2f pose = new Matrix3x2f();

    private GuiGraphics graphics;
    private ScreenRectangle scissor;
    private SdfPanelBatchRenderState.Builder panels;
    private boolean degraded;

    /**
     * Creates a canvas bound to the GUI render bridge.
     *
     * @param bridge bridge supplied by {@code hooks}
     */
    public GuiCanvas(GuiRenderBridge bridge) {
        this.bridge = Objects.requireNonNull(bridge, "bridge");
    }

    /** Opens a batch: captures the pose and the scissor of the frame, and drops nothing else. */
    public void begin(GuiGraphics graphics) {
        this.graphics = Objects.requireNonNull(graphics, "graphics");
        this.scissor = bridge.scissor(graphics);
        this.degraded = !KurumaRender.warmUp();
        if (degraded) {
            this.panels = null;
            return;
        }
        bridge.pose(graphics, pose);
        this.panels = new SdfPanelBatchRenderState.Builder(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            pose,
            scissor,
            INITIAL_PANEL_CAPACITY
        );
    }

    /** Hands everything drawn since {@link #begin} to the frame. */
    public void flush() {
        GuiGraphics frame = Objects.requireNonNull(
            graphics,
            "begin(GuiGraphics) must be called before flush()"
        );
        if (panels != null) {
            SdfPanelBatchRenderState state = panels.build();
            if (state != null) {
                bridge.submit(frame, state);
            }
        }
        panels = null;
    }

    /** A filled rounded rectangle without an outline. */
    public void panel(float x0, float y0, float x1, float y1, float radius, int argb) {
        panel(x0, y0, x1, y1, radius, SdfCorners.ALL, argb);
    }

    /**
     * A filled rectangle whose corners are rounded individually.
     *
     * @param corners a mask of {@link SdfCorners} bits; corners outside it stay square
     */
    public void panel(float x0, float y0, float x1, float y1, float radius, int corners, int argb) {
        if (x1 <= x0 || y1 <= y0) {
            return;
        }
        if (degraded || panels == null) {
            placeholder(x0, y0, x1, y1);
            return;
        }
        float clamped = SdfCorners.clampRadius(x1 - x0, y1 - y0, radius);
        panels.addFill(
            x0,
            y0,
            x1,
            y1,
            argb,
            Math.round(clamped),
            corners,
            SdfCorners.clampSoftness(1.0f)
        );
    }

    /**
     * A rounded outline of the given thickness, drawn in one batch with the fills around it.
     *
     * @param thickness in GUI pixels; values below {@link SdfCorners#MIN_RING_THICKNESS} are raised
     */
    public void panelOutline(float x0, float y0, float x1, float y1, float radius, float thickness, int argb) {
        if (x1 <= x0 || y1 <= y0) {
            return;
        }
        if (degraded || panels == null) {
            placeholder(x0, y0, x1, y1);
            return;
        }
        float clampedRadius = SdfCorners.clampRadius(x1 - x0, y1 - y0, radius);
        float clampedThickness = Math.max(thickness, SdfCorners.MIN_RING_THICKNESS);
        panels.addRing(
            x0,
            y0,
            x1,
            y1,
            argb,
            Math.round(clampedRadius),
            SdfCorners.ALL,
            clampedThickness
        );
    }

    /** A plain colour quad, for the places where a rounded corner would only cost a shader call. */
    public void solid(int x0, int y0, int x1, int y1, int argb) {
        if (x1 <= x0 || y1 <= y0) {
            return;
        }
        Objects.requireNonNull(graphics, "begin(GuiGraphics) must be called before solid()")
            .fill(RenderPipelines.GUI, x0, y0, x1, y1, argb);
    }

    /** What a broken pipeline draws instead of the real primitive: a colour nobody mistakes for design. */
    private void placeholder(float x0, float y0, float x1, float y1) {
        solid(Math.round(x0), Math.round(y0), Math.round(x1), Math.round(y1), PLACEHOLDER_COLOR);
    }
}
