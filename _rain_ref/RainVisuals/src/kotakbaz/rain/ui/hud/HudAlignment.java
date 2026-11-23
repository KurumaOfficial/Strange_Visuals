package kotakbaz.rain.ui.hud;

import kotakbaz.rain.config.DraggableConfigStore;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BasicRectRenderer;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.screen.ChatScreen;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.Collection;

public final class HudAlignment {
    @NotNull private static final AnimationUtil freeAnimation;
    private static boolean free;
    @Nullable private static Float guideX;
    @Nullable private static DraggableElement active;
    @Nullable private static Float guideY;
    @NotNull public static final HudAlignment INSTANCE;
    @NotNull private static final AnimationUtil alpha;
    private static final float SNAP = 5.0f;
    @NotNull private static final Vector4f keyPanelRound;

    private final void clearGuides() {
        guideX = null;
        guideY = null;
    }

    @NotNull
    public final HudAlignmentPos snap(
            @NotNull DraggableElement draggableElement, float f, float f2) {
        Intrinsics.checkNotNullParameter(draggableElement, "drag");
        active = draggableElement;
        free = this.altDown();
        if (free || draggableElement.getWidth() <= 0.0f || draggableElement.getHeight() <= 0.0f) {
            HudAlignmentPos hudAlignmentPos;
            HudAlignmentPos hudAlignmentPos2 = hudAlignmentPos = new HudAlignmentPos(f, f2);
            boolean bl = false;
            INSTANCE.clearGuides();
            return hudAlignmentPos;
        }
        HudAlignmentAxis hudAlignmentAxis = this.snapAxis(f, draggableElement.getWidth(), true);
        HudAlignmentAxis hudAlignmentAxis2 = this.snapAxis(f2, draggableElement.getHeight(), false);
        guideX = hudAlignmentAxis.getGuide();
        guideY = hudAlignmentAxis2.getGuide();
        return new HudAlignmentPos(hudAlignmentAxis.getPos(), hudAlignmentAxis2.getPos());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void hint(float f, float f2, float f3) {
        String string = "Зажмите для свободного перемещения";
        String string2 = "Свободное перемещение";
        Easings easings = Easings.INSTANCE;
        float f4 =
                RangesKt.coerceIn(
                        freeAnimation.animate(
                                free ? 1.0f : 0.0f,
                                160.0f,
                                new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        float f5 = HudStyle.INSTANCE.rowTextSize();
        float f6 = HudStyle.INSTANCE.margin();
        float f7 = f6 * 1.15f;
        float f8 = HudStyle.INSTANCE.scaled(28.0f);
        float f9 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string, f5, 0.0f, 4, null);
        float f10 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string2, f5, 0.0f, 4, null);
        float f11 = f9 + (f10 - f9) * f4;
        float f12 = f8 + f11 + f7 * 2.0f;
        float f13 = HudStyle.INSTANCE.headerTextSize() + f6 * 2.2f;
        float f14 = HudStyle.INSTANCE.scaled(6.0f);
        float f15 = f / 2.0f - f12 / 2.0f;
        float f16 = RangesKt.coerceAtLeast(f2 - f13 - HudStyle.INSTANCE.scaled(52.0f), f6);
        float f17 =
                f16
                        + (f13
                                        - FontRegistry.INSTANCE
                                                        .getGS_MEDIUM()
                                                        .getMetrics()
                                                        .getLineHeight()
                                                * f5)
                                * 0.5f;
        float f18 = f15 + f8 + (f12 - f8) * 0.5f;
        HudStyle.INSTANCE.drawGlow(f15, f16, f12, f13, f14, f3);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f3))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f14)
                .draw(f15, f16, f12, f13);
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.HUD_RECT)
                        .color(
                                RenderColors.INSTANCE.setAlpha(
                                        HudStyle.INSTANCE.getHEADER_COLOR(),
                                        ((float) HudStyle.INSTANCE.getHEADER_COLOR().getAlpha()
                                                                / 255.0f
                                                        + f4 * 0.08f)
                                                * f3))
                        .mix(HudStyle.INSTANCE.getBLUR_MIX());
        Vector4f vector4f = keyPanelRound.set(f14, 0.0f, f14, 0.0f);
        Intrinsics.checkNotNullExpressionValue(vector4f, "set(...)");
        blurredRectRenderer.round(vector4f).draw(f15, f16, f8, f13);
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT),
                "ALT",
                f15 + f8 * 0.5f,
                f17,
                f5,
                RenderColors.INSTANCE.setAlpha(
                        HudStyle.INSTANCE.getTITLE_COLOR(), (0.72f + f4 * 0.28f) * f3),
                0.0f,
                32,
                null);
        ScissorState.INSTANCE.start(f15 + f8, f16, f12 - f8, f13);
        try {
            if (f4 < 0.999f) {
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE
                                .getGS_MEDIUM()
                                .priority(ClientRenderPipeline.HUD_TEXT),
                        string,
                        f18,
                        f17,
                        f5,
                        RenderColors.INSTANCE.setAlpha(
                                HudStyle.INSTANCE.getTITLE_COLOR(), (1.0f - f4) * f3),
                        0.0f,
                        32,
                        null);
            }
            if (f4 > 0.001f) {
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE
                                .getGS_MEDIUM()
                                .priority(ClientRenderPipeline.HUD_TEXT),
                        string2,
                        f18,
                        f17,
                        f5,
                        RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f4 * f3),
                        0.0f,
                        32,
                        null);
            }
        } finally {
            ScissorState.INSTANCE.end();
        }
    }

    private HudAlignment() {
        super();
    }

    private final void line(float f, float f2, float f3, float f4, float f5) {
        BasicRectRenderer basicRectRenderer =
                Renderers.INSTANCE.getBASIC_RECT().priority(ClientRenderPipeline.HUD_RECT);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        basicRectRenderer
                .color(RenderColors.INSTANCE.setAlpha(color, 0.55f * f5))
                .round(0.0f)
                .draw(f, f2, f3, f4);
    }

    private final HudAlignmentAxis snapAxis(float f, float f2, boolean bl) {
        int n =
                bl
                        ? MinecraftAccess.getMc().getWindow().getScaledWidth()
                        : MinecraftAccess.getMc().getWindow().getScaledHeight();
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 5.0f;
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        Ref.ObjectRef<Float> objectRef = new Ref.ObjectRef<Float>();
        HudAlignment.snapAxis$test(f, f2, floatRef, floatRef2, objectRef, (float) n / 2.0f);
        Collection<DraggableElement> collection =
                DraggableConfigStore.INSTANCE.getDraggables().values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable iterable = collection;
        boolean bl2 = false;
        for (Object t : iterable) {
            DraggableElement draggableElement = (DraggableElement) t;
            boolean bl3 = false;
            if (draggableElement == active
                    || !draggableElement.getModule().isEnabled()
                    || draggableElement.getWidth() <= 0.0f
                    || draggableElement.getHeight() <= 0.0f) continue;
            float f3 = bl ? draggableElement.getX() : draggableElement.getY();
            float f4 = bl ? draggableElement.getWidth() : draggableElement.getHeight();
            HudAlignment.snapAxis$test(f, f2, floatRef, floatRef2, objectRef, f3);
            HudAlignment.snapAxis$test(f, f2, floatRef, floatRef2, objectRef, f3 + f4 / 2.0f);
            HudAlignment.snapAxis$test(f, f2, floatRef, floatRef2, objectRef, f3 + f4);
        }
        return new HudAlignmentAxis(f + floatRef2.element, (Float) objectRef.element);
    }

    private static final void snapAxis$test(
            float f,
            float f2,
            Ref.FloatRef floatRef,
            Ref.FloatRef floatRef2,
            Ref.ObjectRef<Float> objectRef,
            float f3) {
        HudAlignment.snapAxis$test$anchor(f3, floatRef, floatRef2, objectRef, f);
        HudAlignment.snapAxis$test$anchor(f3, floatRef, floatRef2, objectRef, f + f2 / 2.0f);
        HudAlignment.snapAxis$test$anchor(f3, floatRef, floatRef2, objectRef, f + f2);
    }

    public final void render() {
        DraggableElement draggableElement;
        if (MinecraftAccess.getMc().currentScreen instanceof ChatScreen) {
            Object v1;
            block8:
            {
                Collection<DraggableElement> collection =
                        DraggableConfigStore.INSTANCE.getDraggables().values();
                Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
                Iterable iterable = collection;
                boolean bl = false;
                for (Object t : iterable) {
                    DraggableElement draggableElement2 = (DraggableElement) t;
                    boolean bl2 = false;
                    if (!(draggableElement2.isDragging()
                            && draggableElement2.getModule().isEnabled())) continue;
                    v1 = t;
                    break block8;
                }
                v1 = null;
            }
            draggableElement = (DraggableElement) v1;
        } else {
            draggableElement = null;
        }
        DraggableElement draggableElement3 = draggableElement;
        Easings easings = Easings.INSTANCE;
        float f =
                alpha.animate(
                        draggableElement3 != null ? 1.0f : 0.0f,
                        120.0f,
                        new StandardDecelerateEasingAdapter(easings));
        if (f <= 0.01f) {
            return;
        }
        float f2 = MinecraftAccess.getMc().getWindow().getScaledWidth();
        float f3 = MinecraftAccess.getMc().getWindow().getScaledHeight();
        if (!free) {
            boolean bl;
            Float f4 = guideX;
            if (f4 != null) {
                float f5 = ((Number) f4).floatValue();
                bl = false;
                INSTANCE.line(f5, 0.0f, 1.0f, f3, f);
            }
            Float f6 = guideY;
            if (f6 != null) {
                float f7 = ((Number) f6).floatValue();
                bl = false;
                INSTANCE.line(0.0f, f7, f2, 1.0f, f);
            }
        }
        this.hint(f2, f3, f);
        if (draggableElement3 == null) {
            active = null;
        }
    }

    private static final void snapAxis$test$anchor(
            float f,
            Ref.FloatRef floatRef,
            Ref.FloatRef floatRef2,
            Ref.ObjectRef<Float> objectRef,
            float f2) {
        float f3 = Math.abs(f2 - f);
        if (f3 < floatRef.element) {
            floatRef.element = f3;
            floatRef2.element = f - f2;
            objectRef.element = Float.valueOf(f);
        }
    }

    static {
        INSTANCE = new HudAlignment();
        alpha = new AnimationUtil(0.0f, 1, null);
        freeAnimation = new AnimationUtil(0.0f, 1, null);
        keyPanelRound = new Vector4f();
    }

    private final boolean altDown() {
        long l = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(l, 342) == 1 || GLFW.glfwGetKey(l, 346) == 1;
    }
}
