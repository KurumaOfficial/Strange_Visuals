package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.JumpEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.ClientColorSetting;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class JumpCircleModule extends ClientModule {
    @NotNull private static final ClientColorSetting circleColor;
    @NotNull public static final JumpCircleModule INSTANCE;
    @NotNull private static final Identifier rainTexture;
    @NotNull private static final ModeSetting style;
    private static final int STYLE_RAIN = 1;
    @NotNull private static final SliderSetting lifeTime;
    @NotNull private static final SliderSetting size;
    private static final int STYLE_GLOWING = 0;
    @NotNull private static final SliderSetting spawnDuration;
    @NotNull private static final Identifier glowingTexture;
    @NotNull private static final SliderSetting dieDuration;
    private static final int BUFFER_SIZE = 262144;
    @NotNull private static final ArrayList<JumpCircleModuleCircle> circles;

    private final long spawnDurationMillis() {
        return (long)
                        RangesKt.coerceAtLeast(
                                (int) ((Number) spawnDuration.getValue()).floatValue(), 1)
                * 50L;
    }

    private final void renderCircle(
            JumpCircleModuleCircle jumpCircleModuleCircle,
            MatrixStack matrixStack,
            VertexConsumerProvider.Immediate immediate,
            RenderLayer renderLayer,
            double d,
            double d2,
            double d3) {
        VertexConsumer vertexConsumer;
        jumpCircleModuleCircle.updateAnimations();
        float f = jumpCircleModuleCircle.alpha();
        if (f <= 0.0f) {
            return;
        }
        float f2 = jumpCircleModuleCircle.scale();
        float f3 = jumpCircleModuleCircle.getSize() * f2;
        if (f3 <= 0.0f) {
            return;
        }
        float f4 = f3 * 0.5f;
        Color color = circleColor.getValue();
        int n = RangesKt.coerceIn((int) (f * (float) color.getAlpha()), 0, 255);
        int n2 = color.getRed();
        int n3 = color.getGreen();
        int n4 = color.getBlue();
        boolean bl = style.getSelectedIndex() == 1;
        float f5 = bl ? 1.0f : 0.0f;
        float f6 = bl ? 0.0f : 1.0f;
        matrixStack.push();
        matrixStack.translate(
                jumpCircleModuleCircle.getX() - d,
                jumpCircleModuleCircle.getY() - d2,
                jumpCircleModuleCircle.getZ() - d3);
        matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
        matrixStack.translate(-((double) f4), -((double) f4), 0.01);
        MatrixStack.Entry entry = matrixStack.peek();
        Intrinsics.checkNotNullExpressionValue(entry, "last(...)");
        MatrixStack.Entry entry2 = entry;
        VertexConsumer vertexConsumer2 = immediate.getBuffer(renderLayer);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer2, "getBuffer(...)");
        VertexConsumer vertexConsumer3 = vertexConsumer = vertexConsumer2;
        MatrixStack.Entry entry3 = entry2;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        boolean bl2 = false;
        VertexConsumer vertexConsumer4 = vertexConsumer3.vertex(entry3, f7, f8, f9);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer4, "addVertex(...)");
        vertexConsumer3 = vertexConsumer4;
        int n5 = n2;
        int n6 = n3;
        int n7 = n4;
        int n8 = n;
        bl2 = false;
        VertexConsumer vertexConsumer5 = vertexConsumer3.color(n5, n6, n7, n8);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer5, "setColor(...)");
        vertexConsumer3 = vertexConsumer5;
        float f10 = f5;
        float f11 = 1.0f;
        n7 = 0;
        Intrinsics.checkNotNullExpressionValue(vertexConsumer3.texture(f10, f11), "setUv(...)");
        vertexConsumer3 = vertexConsumer;
        MatrixStack.Entry entry4 = entry2;
        f11 = f3;
        float f12 = 0.0f;
        float f13 = 0.0f;
        bl2 = false;
        VertexConsumer vertexConsumer6 = vertexConsumer3.vertex(entry4, f11, f12, f13);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer6, "addVertex(...)");
        vertexConsumer3 = vertexConsumer6;
        int n9 = n2;
        int n10 = n3;
        int n11 = n4;
        int n12 = n;
        bl2 = false;
        VertexConsumer vertexConsumer7 = vertexConsumer3.color(n9, n10, n11, n12);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer7, "setColor(...)");
        vertexConsumer3 = vertexConsumer7;
        float f14 = f6;
        float f15 = 1.0f;
        n11 = 0;
        Intrinsics.checkNotNullExpressionValue(vertexConsumer3.texture(f14, f15), "setUv(...)");
        vertexConsumer3 = vertexConsumer;
        MatrixStack.Entry entry5 = entry2;
        f15 = f3;
        float f16 = f3;
        float f17 = 0.0f;
        bl2 = false;
        VertexConsumer vertexConsumer8 = vertexConsumer3.vertex(entry5, f15, f16, f17);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer8, "addVertex(...)");
        vertexConsumer3 = vertexConsumer8;
        int n13 = n2;
        int n14 = n3;
        int n15 = n4;
        int n16 = n;
        bl2 = false;
        VertexConsumer vertexConsumer9 = vertexConsumer3.color(n13, n14, n15, n16);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer9, "setColor(...)");
        vertexConsumer3 = vertexConsumer9;
        float f18 = f6;
        float f19 = 0.0f;
        n15 = 0;
        Intrinsics.checkNotNullExpressionValue(vertexConsumer3.texture(f18, f19), "setUv(...)");
        vertexConsumer3 = vertexConsumer;
        MatrixStack.Entry entry6 = entry2;
        f19 = 0.0f;
        float f20 = f3;
        float f21 = 0.0f;
        bl2 = false;
        VertexConsumer vertexConsumer10 = vertexConsumer3.vertex(entry6, f19, f20, f21);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer10, "addVertex(...)");
        vertexConsumer3 = vertexConsumer10;
        int n17 = n2;
        int n18 = n3;
        int n19 = n4;
        int n20 = n;
        bl2 = false;
        VertexConsumer vertexConsumer11 = vertexConsumer3.color(n17, n18, n19, n20);
        Intrinsics.checkNotNullExpressionValue(vertexConsumer11, "setColor(...)");
        vertexConsumer3 = vertexConsumer11;
        float f22 = f5;
        float f23 = 0.0f;
        n19 = 0;
        Intrinsics.checkNotNullExpressionValue(vertexConsumer3.texture(f22, f23), "setUv(...)");
        matrixStack.pop();
    }

    @Override
    public void onDisable() {
        circles.clear();
    }

    static {
        INSTANCE = new JumpCircleModule();
        circleColor =
                ClientModule.clientColor$default(
                        INSTANCE,
                        "Цвет",
                        new Color(255, 255, 255, 255),
                        null,
                        "circleColor",
                        4,
                        null);
        String[] stringArray = new String[2];
        stringArray[0] = "Сияющий";
        stringArray[1] = "Рэйн";
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "glow";
        stringArray[1] = "rain";
        style =
                ClientModule.mode$default(
                        INSTANCE,
                        "Стиль",
                        list,
                        0,
                        "style",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        size = INSTANCE.slider("Размер", 2.0f, 1.0f, 6.0f, 0.1f, "size");
        lifeTime = INSTANCE.slider("Время жизни", 5.0f, 1.0f, 20.0f, 1.0f, "lifeTime");
        spawnDuration =
                INSTANCE.slider("Длительность спавна", 5.0f, 1.0f, 20.0f, 1.0f, "spawnDuration");
        dieDuration = INSTANCE.slider("Длительность ухода", 5.0f, 1.0f, 20.0f, 1.0f, "dieDuration");
        circles = new ArrayList();
        Identifier identifier = Identifier.of("rain", "textures/world/jump_circle/glow.png");
        Intrinsics.checkNotNullExpressionValue(identifier, "fromNamespaceAndPath(...)");
        glowingTexture = identifier;
        Identifier identifier2 = Identifier.of("rain", "textures/world/jump_circle/rain.png");
        Intrinsics.checkNotNullExpressionValue(identifier2, "fromNamespaceAndPath(...)");
        rainTexture = identifier2;
    }

    private final void spawnCircle(double d, double d2, double d3) {
        circles.add(
                new JumpCircleModuleCircle(
                        d,
                        d2,
                        d3,
                        ((Number) size.getValue()).floatValue(),
                        this.lifeTimeMillis(),
                        this.spawnDurationMillis(),
                        this.dieDurationMillis()));
    }

    @Subscribe
    public final void onJump(@NotNull JumpEvent jumpEvent) {
        Intrinsics.checkNotNullParameter(jumpEvent, "event");
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity != null) {
            this.spawnCircle(
                    clientPlayerEntity.getX(),
                    clientPlayerEntity.getY() + 0.125,
                    clientPlayerEntity.getZ());
        }
    }

    private final Identifier selectedTexture() {
        return switch (style.getSelectedIndex()) {
            case 1 -> rainTexture;
            case 0 -> glowingTexture;
            default -> glowingTexture;
        };
    }

    private final long dieDurationMillis() {
        return (long)
                        RangesKt.coerceAtLeast(
                                (int) ((Number) dieDuration.getValue()).floatValue(), 1)
                * 50L;
    }

    @Subscribe
    public final void onPlayerUpdate(@NotNull PlayerUpdateEvent playerUpdateEvent) {
        Intrinsics.checkNotNullParameter(playerUpdateEvent, "event");
        if (circles.isEmpty()) {
            return;
        }
        CollectionsKt.removeAll((List) circles, (Function1) JumpCircleModuleUpdateAdapter.INSTANCE);
    }

    private final long lifeTimeMillis() {
        return (long) RangesKt.coerceAtLeast((int) ((Number) lifeTime.getValue()).floatValue(), 1)
                * 50L;
    }

    private JumpCircleModule() {
        super(
                "JumpCircle",
                ModuleCategories.getRENDER(),
                "Визуальные следы при прыжке",
                "JumpCircleModule");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkNotNullParameter(render3DEvent, "event");
        if (!this.isEnabled()) {
            return;
        }
        if (circles.isEmpty()) {
            return;
        }
        try (BufferAllocator bufferAllocator = new BufferAllocator(262144); ) {
            VertexConsumerProvider.Immediate immediate =
                    VertexConsumerProvider.immediate(bufferAllocator);
            Intrinsics.checkNotNullExpressionValue(immediate, "immediate(...)");
            VertexConsumerProvider.Immediate immediate2 = immediate;
            MatrixStack matrixStack = render3DEvent.getMatrices();
            GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(gameRenderer, "gameRenderer");
            Vec3d vec3d = EntityUtils.getPos(EntityUtils.getCamera(gameRenderer));
            RenderLayer renderLayer = RainRenderLayers.getJumpCircle(this.selectedTexture());
            Iterable<JumpCircleModuleCircle> circleValues = circles;
            boolean bl = false;
            Iterator iterator2 = circleValues.iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();
                JumpCircleModuleCircle jumpCircleModuleCircle = (JumpCircleModuleCircle) t;
                boolean bl2 = false;
                Intrinsics.checkNotNull(renderLayer);
                INSTANCE.renderCircle(
                        jumpCircleModuleCircle,
                        matrixStack,
                        immediate2,
                        renderLayer,
                        vec3d.x,
                        vec3d.y,
                        vec3d.z);
            }
            Object object = immediate2;
            bl = false;
            ((VertexConsumerProvider.Immediate) object).draw();
        }
    }
}
