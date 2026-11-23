package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.entity.RainUserBoxRenderer;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.List;

public final class BlockOverlayModule extends ClientModule {
    @NotNull public static final BlockOverlayModule INSTANCE;
    @Nullable private static Box currentBox;
    @NotNull private static final ColorSetting overlayColor;
    private static final float MOVE_SPEED = 13.0f;
    private static float alpha;
    @NotNull private static final String MODE_DASHED = "Пунктир";
    @NotNull private static final String MODE_OUTLINE = "Обводка";
    @NotNull private static final SliderSetting lineWidth;
    private static final double BOX_EXPANSION = 0.002;
    @NotNull private static final ModeSetting outlineMode;
    private static long lastFrameNanos;
    @Nullable private static ClientWorld trackedWorld;
    @NotNull private static final BooleanSetting outline;
    @NotNull private static final BooleanSetting fill;
    @NotNull private static final SliderSetting fillOpacity;
    private static final float FADE_SPEED = 10.0f;
    @NotNull private static final BooleanSetting smoothMovement;

    private final float smoothingFactor(float f, float f2) {
        return RangesKt.coerceIn((float) (1.0 - Math.exp(-f * f2)), 0.0f, 1.0f);
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkNotNullParameter(render3DEvent, "event");
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            return;
        }
        ClientWorld clientWorld2 = clientWorld;
        if (trackedWorld != clientWorld2) {
            this.resetState(clientWorld2);
        }
        float f = this.frameDeltaSeconds();
        Box box = this.targetedBlockBox(clientWorld2);
        this.updatePosition(box, f);
        float f2 =
                box != null
                                && ((Boolean) fill.getValue() != false
                                        || (Boolean) outline.getValue() != false)
                        ? 1.0f
                        : 0.0f;
        alpha = this.approach(alpha, f2, 10.0f, f);
        Box box2 = currentBox;
        if (box2 == null || alpha <= 0.003f) {
            if (box == null) {
                currentBox = null;
            }
            return;
        }
        Color color = (Color) overlayColor.getValue();
        float f3 = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        int n = RangesKt.coerceIn(MathKt.roundToInt((float) color.getAlpha() * f3), 0, 255);
        int n2 =
                RangesKt.coerceIn(
                        MathKt.roundToInt(
                                255.0f
                                        * (((Number) fillOpacity.getValue()).floatValue() / 100.0f)
                                        * f3),
                        0,
                        255);
        RainUserBoxRenderer.render$default(
                RainUserBoxRenderer.INSTANCE,
                render3DEvent,
                CollectionsKt.listOf(box2),
                (Boolean) fill.getValue() != false
                        ? new Color(color.getRed(), color.getGreen(), color.getBlue(), n2)
                        : null,
                (Boolean) outline.getValue() != false
                        ? new Color(color.getRed(), color.getGreen(), color.getBlue(), n)
                        : null,
                ((Number) lineWidth.getValue()).floatValue(),
                Intrinsics.areEqual(outlineMode.getValue(), MODE_DASHED),
                0.0f,
                64,
                null);
    }

    private final float frameDeltaSeconds() {
        long l = System.nanoTime();
        if (lastFrameNanos == 0L) {
            lastFrameNanos = l;
            return 0.016666668f;
        }
        float f =
                (float)
                        RangesKt.coerceAtMost(
                                (double) RangesKt.coerceAtLeast(l - lastFrameNanos, 0L) / 1.0E9,
                                0.1);
        lastFrameNanos = l;
        return f;
    }

    private static final boolean fillOpacity$lambda$0() {
        return (Boolean) fill.getValue();
    }

    public final boolean shouldReplaceVanillaOutline() {
        return this.isEnabled();
    }

    private static final boolean outlineMode$lambda$0() {
        return (Boolean) outline.getValue();
    }

    private final Box targetedBlockBox(ClientWorld clientWorld) {
        Box box;
        Object object = MinecraftAccess.getMc().crosshairTarget;
        BlockHitResult blockHitResult =
                object instanceof BlockHitResult ? (BlockHitResult) object : null;
        if (blockHitResult == null) {
            return null;
        }
        BlockHitResult blockHitResult2 = blockHitResult;
        if (blockHitResult2.getType() != HitResult.Type.BLOCK
                || blockHitResult2.isAgainstWorldBorder()) {
            return null;
        }
        BlockPos blockPos = blockHitResult2.getBlockPos();
        Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
        BlockPos blockPos2 = blockPos;
        BlockState blockState = clientWorld.getBlockState(blockPos2);
        Intrinsics.checkNotNullExpressionValue(blockState, "getBlockState(...)");
        object = blockState;
        if (((AbstractBlock.AbstractBlockState) object).isAir()) {
            return null;
        }
        VoxelShape voxelShape =
                ((AbstractBlock.AbstractBlockState) object).getOutlineShape(clientWorld, blockPos2);
        Intrinsics.checkNotNullExpressionValue(voxelShape, "getShape(...)");
        VoxelShape voxelShape2 = voxelShape;
        if (voxelShape2.isEmpty()) {
            box = new Box(blockPos2);
        } else {
            Box box2 =
                    voxelShape2
                            .getBoundingBox()
                            .offset(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
            Intrinsics.checkNotNull(box2);
            box = box2;
        }
        Box box3 = box;
        return box3.expand(0.002);
    }

    @Override
    public void onDisable() {
        this.resetState(null);
    }

    private final void updatePosition(Box box, float f) {
        if (box == null) {
            return;
        }
        Box box2 = currentBox;
        if (box2 == null || !((Boolean) smoothMovement.getValue()).booleanValue()) {
            currentBox = box;
            return;
        }
        float f2 = this.smoothingFactor(13.0f, f);
        currentBox =
                new Box(
                        this.lerp(box2.minX, box.minX, f2),
                        this.lerp(box2.minY, box.minY, f2),
                        this.lerp(box2.minZ, box.minZ, f2),
                        this.lerp(box2.maxX, box.maxX, f2),
                        this.lerp(box2.maxY, box.maxY, f2),
                        this.lerp(box2.maxZ, box.maxZ, f2));
    }

    @Override
    public void onEnable() {
        this.resetState(MinecraftAccess.getMc().world);
    }

    private final double lerp(double d, double d2, float f) {
        return d + (d2 - d) * (double) f;
    }

    private BlockOverlayModule() {
        super(
                "BlockOverlay",
                ModuleCategories.getRENDER(),
                "Настраиваемая обводка на блоки",
                "BlockOverlayModule");
    }

    private final float approach(float f, float f2, float f3, float f4) {
        float f5 = this.smoothingFactor(f3, f4);
        return f + (f2 - f) * f5;
    }

    private final void resetState(ClientWorld clientWorld) {
        trackedWorld = clientWorld;
        currentBox = null;
        alpha = 0.0f;
        lastFrameNanos = 0L;
    }

    static {
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        INSTANCE = new BlockOverlayModule();
        overlayColor = INSTANCE.color("Цвет", color, "overlayColor");
        lineWidth = INSTANCE.slider("Толщина обводки", 1.5f, 1.0f, 5.0f, 0.1f, "lineWidth");
        fill = INSTANCE.booleanSetting("Заполнение блока", false, "fill");
        fillOpacity =
                INSTANCE.slider("Прозрачность заполнения", 25.0f, 10.0f, 70.0f, 1.0f, "fillOpacity")
                        .setVisible(BlockOverlayModule::fillOpacity$lambda$0);
        outline = INSTANCE.booleanSetting("Обводка блока", true, "outline");
        String[] stringArray = new String[2];
        stringArray[0] = MODE_OUTLINE;
        stringArray[1] = MODE_DASHED;
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "outline";
        stringArray[1] = "dashed";
        outlineMode =
                ClientModule.mode$default(
                                INSTANCE,
                                "Режим обводки",
                                list,
                                0,
                                "outlineMode",
                                CollectionsKt.listOf(stringArray),
                                4,
                                null)
                        .setVisible(BlockOverlayModule::outlineMode$lambda$0);
        smoothMovement =
                INSTANCE.booleanSetting("Плавное перемещение оверлея", true, "smoothMovement");
    }
}
