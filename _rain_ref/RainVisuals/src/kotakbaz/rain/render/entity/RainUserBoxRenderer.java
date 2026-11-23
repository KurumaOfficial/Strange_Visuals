package kotakbaz.rain.render.entity;

import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.List;

public final class RainUserBoxRenderer {
    private static final int BUFFER_SIZE = 0x100000;
    @NotNull public static final RainUserBoxRenderer INSTANCE;

    public static /* synthetic */ void render$default(
            RainUserBoxRenderer rainUserBoxRenderer,
            Render3DEvent render3DEvent,
            Iterable iterable,
            Color color,
            Color color2,
            float f,
            boolean bl,
            float f2,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            color = null;
        }
        if ((n & 8) != 0) {
            color2 = null;
        }
        if ((n & 0x10) != 0) {
            f = 1.0f;
        }
        if ((n & 0x20) != 0) {
            bl = false;
        }
        if ((n & 0x40) != 0) {
            f2 = 0.18f;
        }
        rainUserBoxRenderer.render(render3DEvent, iterable, color, color2, f, bl, f2);
    }

    private static final void render$lambda$0$drawBoxes(
            List<? extends Box> list,
            Vec3d vec3d,
            Color color,
            Color color2,
            Render3DEvent render3DEvent,
            VertexConsumer vertexConsumer,
            boolean bl,
            float f,
            float f2,
            VertexConsumer vertexConsumer2) {
        Iterable iterable = list;
        boolean bl2 = false;
        for (Object t : iterable) {
            Color color3;
            Box box;
            boolean bl3;
            Color color4;
            Color color5;
            Box box2 = (Box) t;
            boolean bl4 = false;
            Intrinsics.checkNotNullExpressionValue(
                    box = box2.offset(-vec3d.x, -vec3d.y, -vec3d.z), "move(...)");
            Color color6 = color;
            if (color6 != null) {
                color4 = color5 = color6;
                bl3 = false;
                color6 = color4.getAlpha() > 0 ? color5 : null;
                if (color6 != null) {
                    color4 = color6;
                    bl3 = false;
                    BoxRenderer.draw$default(
                            BoxRenderer.INSTANCE,
                            render3DEvent,
                            vertexConsumer,
                            null,
                            box,
                            color4,
                            true,
                            false,
                            false,
                            0.0f,
                            0.0f,
                            1.0f,
                            4,
                            null);
                }
            }
            if ((color3 = color2) == null) continue;
            color4 = color5 = color3;
            bl3 = false;
            color3 = color4.getAlpha() > 0 ? color5 : null;
            if (color3 == null) continue;
            color4 = color3;
            bl3 = false;
            BoxRenderer.draw$default(
                    BoxRenderer.INSTANCE,
                    render3DEvent,
                    vertexConsumer,
                    vertexConsumer2,
                    box,
                    color4,
                    false,
                    !bl,
                    bl,
                    f,
                    f2,
                    0.0f,
                    1024,
                    null);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void render(
            @NotNull Render3DEvent render3DEvent,
            @NotNull Iterable<? extends Box> iterable,
            @Nullable Color color,
            @Nullable Color color2,
            float f,
            boolean bl,
            float f2) {
        Intrinsics.checkNotNullParameter(render3DEvent, "event");
        Intrinsics.checkNotNullParameter(iterable, "boxes");
        List<? extends Box> list = CollectionsKt.toList(iterable);
        if (list.isEmpty()) {
            return;
        }
        Color color3 = color;
        if ((color3 != null ? color3.getAlpha() : 0) <= 0) {
            Color color4 = color2;
            if ((color4 != null ? color4.getAlpha() : 0) <= 0) {
                return;
            }
        }
        GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNullExpressionValue(gameRenderer, "gameRenderer");
        Vec3d vec3d = EntityUtils.getPos(EntityUtils.getCamera(gameRenderer));
        AutoCloseable autoCloseable = new BufferAllocator(0x100000);
        Throwable throwable = null;
        try {
            Object object = (BufferAllocator) autoCloseable;
            boolean bl2 = false;
            VertexConsumerProvider.Immediate immediate =
                    VertexConsumerProvider.immediate((BufferAllocator) object);
            Intrinsics.checkNotNullExpressionValue(immediate, "immediate(...)");
            VertexConsumerProvider.Immediate immediate2 = immediate;
            VertexConsumer vertexConsumer =
                    immediate2.getBuffer(RainRenderLayers.getHitBoxQuad(true));
            Intrinsics.checkNotNullExpressionValue(vertexConsumer, "getBuffer(...)");
            VertexConsumer vertexConsumer2 = vertexConsumer;
            if (color2 != null && color2.getAlpha() > 0 && !bl) {
                AutoCloseable autoCloseable2 = new BufferAllocator(0x100000);
                Throwable throwable2 = null;
                try {
                    Object object2 = (BufferAllocator) autoCloseable2;
                    boolean bl3 = false;
                    VertexConsumerProvider.Immediate immediate3 =
                            VertexConsumerProvider.immediate((BufferAllocator) object2);
                    Intrinsics.checkNotNullExpressionValue(immediate3, "immediate(...)");
                    VertexConsumerProvider.Immediate immediate4 = immediate3;
                    VertexConsumer vertexConsumer3 =
                            immediate4.getBuffer(RainRenderLayers.getHitBoxLine(f));
                    Intrinsics.checkNotNullExpressionValue(vertexConsumer3, "getBuffer(...)");
                    VertexConsumer vertexConsumer4 = vertexConsumer3;
                    RainUserBoxRenderer.render$lambda$0$drawBoxes(
                            list,
                            vec3d,
                            color,
                            color2,
                            render3DEvent,
                            vertexConsumer2,
                            bl,
                            f,
                            f2,
                            vertexConsumer4);
                    VertexConsumerProvider.Immediate immediate5 = immediate2;
                    boolean bl4 = false;
                    immediate5.draw();
                    immediate5 = immediate4;
                    bl4 = false;
                    immediate5.draw();
                    object2 = Unit.INSTANCE;
                } catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                } finally {
                    AutoCloseableKt.closeFinally(autoCloseable2, throwable2);
                }
            } else {
                RainUserBoxRenderer.render$lambda$0$drawBoxes(
                        list,
                        vec3d,
                        color,
                        color2,
                        render3DEvent,
                        vertexConsumer2,
                        bl,
                        f,
                        f2,
                        null);
                VertexConsumerProvider.Immediate immediate6 = immediate2;
                boolean bl5 = false;
                immediate6.draw();
            }
            object = Unit.INSTANCE;
        } catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        } finally {
            AutoCloseableKt.closeFinally(autoCloseable, throwable);
        }
    }

    private RainUserBoxRenderer() {
        super();
    }

    static {
        INSTANCE = new RainUserBoxRenderer();
    }
}
