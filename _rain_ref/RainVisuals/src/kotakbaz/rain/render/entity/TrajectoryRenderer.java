package kotakbaz.rain.render.entity;

import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.modules.render.predicts.TrajectoryPrediction;
import kotakbaz.rain.render.layer.RainRenderLayers;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;

public final class TrajectoryRenderer {
    @NotNull public static final TrajectoryRenderer INSTANCE;
    @NotNull private static final Color hitColor;
    @NotNull private static final Color missColor;
    private static final int SPHERE_LONGITUDE_SEGMENTS = 24;
    private static final double END_FADE_MAX_DISTANCE = 4.5;
    private static final int SPHERE_LATITUDE_SEGMENTS = 12;
    private static final double MIN_SEGMENT_LENGTH_SQ = 1.0E-8;
    private static final int BUFFER_SIZE = 0x100000;
    private static final double END_FADE_SEGMENT_LENGTH = 0.1;
    private static final double END_FADE_PATH_PORTION = 0.3;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void render(
            @NotNull Render3DEvent render3DEvent,
            @NotNull Vec3d vec3d,
            @NotNull List<TrajectoryPrediction> list,
            float f,
            float f2,
            float f3) {
        Intrinsics.checkNotNullParameter(render3DEvent, "event");
        Intrinsics.checkNotNullParameter(vec3d, "cameraPos");
        Intrinsics.checkNotNullParameter(list, "predictions");
        if (list.isEmpty() || f3 <= 0.0f) {
            return;
        }
        float f4 = RangesKt.coerceIn(f3, 0.0f, 1.0f);
        AutoCloseable autoCloseable = new BufferAllocator(0x100000);
        Throwable throwable = null;
        try {
            Object object = (BufferAllocator) autoCloseable;
            boolean bl = false;
            VertexConsumerProvider.Immediate immediate =
                    VertexConsumerProvider.immediate((BufferAllocator) object);
            Intrinsics.checkNotNullExpressionValue(immediate, "immediate(...)");
            VertexConsumerProvider.Immediate immediate2 = immediate;
            RenderLayer renderLayer = RainRenderLayers.getHitBoxLine(f);
            RenderLayer renderLayer2 = RainRenderLayers.getHitBoxQuad(true);
            VertexConsumer vertexConsumer = immediate2.getBuffer(renderLayer2);
            Intrinsics.checkNotNullExpressionValue(vertexConsumer, "getBuffer(...)");
            VertexConsumer vertexConsumer2 = vertexConsumer;
            render3DEvent.getMatrices().push();
            render3DEvent.getMatrices().translate(-vec3d.x, -vec3d.y, -vec3d.z);
            MatrixStack.Entry entry = render3DEvent.getMatrices().peek();
            Intrinsics.checkNotNullExpressionValue(entry, "last(...)");
            MatrixStack.Entry entry2 = entry;
            Iterable<TrajectoryPrediction> predictions = list;
            boolean bl2 = false;
            Iterator<TrajectoryPrediction> iterator2 = predictions.iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();
                TrajectoryPrediction trajectoryPrediction = (TrajectoryPrediction) t;
                boolean bl3 = false;
                AutoCloseable autoCloseable2 = new BufferAllocator(0x100000);
                Throwable throwable2 = null;
                try {
                    VertexConsumer vertexConsumer3;
                    VertexConsumerProvider.Immediate immediate3;
                    Object object3 = (BufferAllocator) autoCloseable2;
                    boolean bl4 = false;
                    VertexConsumerProvider.Immediate pathImmediate =
                            VertexConsumerProvider.immediate((BufferAllocator) object3);
                    Intrinsics.checkNotNullExpressionValue(pathImmediate, "immediate(...)");
                    immediate3 = pathImmediate;
                    VertexConsumer pathConsumer = immediate3.getBuffer(renderLayer);
                    Intrinsics.checkNotNullExpressionValue(pathConsumer, "getBuffer(...)");
                    vertexConsumer3 = pathConsumer;
                    Color color = trajectoryPrediction.getHitsTarget() ? hitColor : missColor;
                    Color color2 =
                            new Color(
                                    color.getRed(),
                                    color.getGreen(),
                                    color.getBlue(),
                                    RangesKt.coerceIn(
                                            (int) ((float) color.getAlpha() * f4), 0, 255));
                    INSTANCE.drawPath(
                            vertexConsumer3, entry2, trajectoryPrediction.getPoints(), color2, f);
                    VertexConsumerProvider.Immediate immediate4 = immediate3;
                    Intrinsics.checkNotNull(renderLayer);
                    RenderLayer renderLayer3 = renderLayer;
                    boolean bl5 = false;
                    immediate4.draw(renderLayer3);
                    INSTANCE.drawSphere(
                            vertexConsumer2,
                            entry2,
                            trajectoryPrediction.getImpact().getPosition(),
                            f2,
                            color2,
                            f4);
                    object3 = Unit.INSTANCE;
                } catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                } finally {
                    AutoCloseableKt.closeFinally(autoCloseable2, throwable2);
                }
            }
            render3DEvent.getMatrices().pop();
            Object object2 = immediate2;
            Intrinsics.checkNotNull(renderLayer2);
            RenderLayer renderLayer4 = renderLayer2;
            boolean bl6 = false;
            ((VertexConsumerProvider.Immediate) object2).draw(renderLayer4);
            object = Unit.INSTANCE;
        } catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        } finally {
            AutoCloseableKt.closeFinally(autoCloseable, throwable);
        }
    }

    private final float endFadeAlpha(double d, double d2) {
        float f = (float) RangesKt.coerceIn(d / d2, 0.0, 1.0);
        return f * f * (3.0f - 2.0f * f);
    }

    private final void addLineVertex(
            VertexConsumer vertexConsumer,
            MatrixStack.Entry entry,
            Vec3d vec3d,
            Vec3d vec3d2,
            Color color,
            float f,
            float f2) {
        int n = RangesKt.coerceIn((int) ((float) color.getAlpha() * f2), 0, 255);
        vertexConsumer
                .vertex(entry, (float) vec3d.x, (float) vec3d.y, (float) vec3d.z)
                .color(color.getRed(), color.getGreen(), color.getBlue(), n)
                .normal(entry, (float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z)
                .lineWidth(f);
    }

    private final void drawPath(
            VertexConsumer vertexConsumer,
            MatrixStack.Entry entry,
            List<? extends Vec3d> list,
            Color color,
            float f) {
        int n = 0;
        int n2 = CollectionsKt.getLastIndex(list);
        double[] dArray = new double[n2];
        while (n < n2) {
            int n3 = n++;
            dArray[n3] = list.get(n3).distanceTo(list.get(n3 + 1));
        }
        double[] dArray2 = dArray;
        double d = ArraysKt.sum(dArray2);
        if (d <= 0.0) {
            return;
        }
        double d2 = RangesKt.coerceAtLeast(Math.min(4.5, d * 0.3), 0.001);
        double d3 = 0.0;
        int n4 = CollectionsKt.getLastIndex(list);
        for (int i = 0; i < n4; ++i) {
            Vec3d vec3d = list.get(i);
            Vec3d vec3d2 = list.get(i + 1);
            Vec3d vec3d3 = vec3d2.subtract(vec3d);
            Intrinsics.checkNotNullExpressionValue(vec3d3, "subtract(...)");
            double d4 = dArray2[i];
            if (d4 <= 0.0) continue;
            boolean bl = d - (d3 + d4) < d2;
            int n5 = bl ? RangesKt.coerceAtLeast((int) Math.ceil(d4 / 0.1), 1) : 1;
            for (int j = 0; j < n5; ++j) {
                double d5 = (double) j / (double) n5;
                double d6 = (double) (j + 1) / (double) n5;
                double d7 = d3 + d4 * d5;
                double d8 = d3 + d4 * d6;
                Vec3d vec3d4 = vec3d.add(vec3d3.multiply(d5));
                Intrinsics.checkNotNullExpressionValue(vec3d4, "add(...)");
                Vec3d vec3d5 = vec3d.add(vec3d3.multiply(d6));
                Intrinsics.checkNotNullExpressionValue(vec3d5, "add(...)");
                this.emitLine(
                        vertexConsumer,
                        entry,
                        vec3d4,
                        vec3d5,
                        color,
                        f,
                        this.endFadeAlpha(d - d7, d2),
                        this.endFadeAlpha(d - d8, d2));
            }
            d3 += d4;
        }
    }

    private final void emitLine(
            VertexConsumer vertexConsumer,
            MatrixStack.Entry entry,
            Vec3d vec3d,
            Vec3d vec3d2,
            Color color,
            float f,
            float f2,
            float f3) {
        Vec3d vec3d3 = vec3d2.subtract(vec3d);
        Intrinsics.checkNotNullExpressionValue(vec3d3, "subtract(...)");
        Vec3d vec3d4 = vec3d3;
        if (vec3d4.lengthSquared() <= 1.0E-8) {
            return;
        }
        Vec3d vec3d5 = vec3d4.normalize();
        Intrinsics.checkNotNullExpressionValue(vec3d5, "normalize(...)");
        Vec3d vec3d6 = vec3d5;
        this.addLineVertex(vertexConsumer, entry, vec3d, vec3d6, color, f, f2);
        this.addLineVertex(vertexConsumer, entry, vec3d2, vec3d6, color, f, f3);
    }

    private final void drawSphere(
            VertexConsumer vertexConsumer,
            MatrixStack.Entry entry,
            Vec3d vec3d,
            double d,
            Color color,
            float f) {
        for (int i = 0; i < 12; ++i) {
            double d2 = -1.5707963267948966 + Math.PI * (double) i / (double) 12;
            double d3 = -1.5707963267948966 + Math.PI * (double) (i + 1) / (double) 12;
            for (int j = 0; j < 24; ++j) {
                double d4 = Math.PI * 2 * (double) j / (double) 24;
                double d5 = Math.PI * 2 * (double) (j + 1) / (double) 24;
                this.addSphereVertex(
                        vertexConsumer, entry, this.spherePoint(vec3d, d, d2, d4), color, d2, f);
                this.addSphereVertex(
                        vertexConsumer, entry, this.spherePoint(vec3d, d, d2, d5), color, d2, f);
                this.addSphereVertex(
                        vertexConsumer, entry, this.spherePoint(vec3d, d, d3, d5), color, d3, f);
                this.addSphereVertex(
                        vertexConsumer, entry, this.spherePoint(vec3d, d, d3, d4), color, d3, f);
            }
        }
    }

    private final Vec3d spherePoint(Vec3d vec3d, double d, double d2, double d3) {
        double d4 = Math.cos(d2) * d;
        return new Vec3d(
                vec3d.x + d4 * Math.cos(d3),
                vec3d.y + Math.sin(d2) * d,
                vec3d.z + d4 * Math.sin(d3));
    }

    private final void addSphereVertex(
            VertexConsumer vertexConsumer,
            MatrixStack.Entry entry,
            Vec3d vec3d,
            Color color,
            double d,
            float f) {
        double d2 = 0.72 + 0.28 * ((Math.sin(d) + 1.0) * 0.5);
        Color color2 =
                new Color(
                        RangesKt.coerceIn((int) ((double) color.getRed() * d2), 0, 255),
                        RangesKt.coerceIn((int) ((double) color.getGreen() * d2), 0, 255),
                        RangesKt.coerceIn((int) ((double) color.getBlue() * d2), 0, 255),
                        RangesKt.coerceIn((int) (255.0f * f), 0, 255));
        vertexConsumer
                .vertex(entry, (float) vec3d.x, (float) vec3d.y, (float) vec3d.z)
                .color(color2.getRed(), color2.getGreen(), color2.getBlue(), color2.getAlpha());
    }

    private TrajectoryRenderer() {
        super();
    }

    static {
        INSTANCE = new TrajectoryRenderer();
        hitColor = new Color(70, 235, 105, 235);
        missColor = new Color(245, 70, 70, 235);
    }
}
