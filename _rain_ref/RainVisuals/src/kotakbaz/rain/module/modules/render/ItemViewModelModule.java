package kotakbaz.rain.module.modules.render;

import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.HeldItemRenderEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class ItemViewModelModule extends ClientModule {
    @NotNull private static final Matrix4f offsetTransform;
    private static long rightScaleUpdatedAt;
    @NotNull public static final ItemViewModelModule INSTANCE;
    private static float renderedRightScale;
    private static final float POSITION_PROBE_DISTANCE = 0.01F;
    @NotNull private static final SliderSetting rightY;
    @NotNull private static final BooleanSetting interactiveMovement;
    private static final double MIN_JACOBIAN_DETERMINANT = 1.0E-7;
    @NotNull private static final SliderSetting rightScale;
    @NotNull private static final SliderSetting leftY;
    @NotNull private static final ItemViewModelModuleRenderedHandBounds mainHandBounds;
    @NotNull private static final ItemViewModelModuleProjectedBounds yProbeProjection;
    @NotNull private static final SliderSetting leftX;
    private static final double HITBOX_PADDING_PIXELS = 6.0;
    @NotNull private static final Matrix4f renderedTransform;
    private static double dragGrabOffsetX;
    private static final double MINIMUM_HITBOX_SIZE_PIXELS = 22.0;
    @NotNull private static final Matrix4f remainderTransform;
    @NotNull private static final ItemViewModelModuleProjectedBounds currentProjection;
    private static long leftScaleUpdatedAt;
    @Nullable private static Hand draggingHand;
    @NotNull private static final SliderSetting leftZ;
    private static double dragGrabOffsetY;
    @NotNull private static final ItemViewModelModuleProjectedBounds xProbeProjection;
    @NotNull private static final SliderSetting rightZ;
    private static final long RENDERED_BOUNDS_MAX_AGE_NANOS = 250000000L;
    @NotNull private static final Matrix4f yProbeTransform;
    @NotNull private static final Matrix4f xProbeTransform;
    private static float renderedLeftScale;
    @NotNull private static final SliderSetting rightX;
    @NotNull private static final SliderSetting leftScale;
    @NotNull private static final Vector3f projectedExtent;
    private static float capturedTickProgress;
    @Nullable private static Hand capturedHand;
    @NotNull private static final ItemViewModelModuleRenderedHandBounds offHandBounds;

    public void onDisable() {
        this.resetInteraction();
    }

    public final boolean dragChatItem(double var1, double var3, int var5, int var6) {
        if (draggingHand == null) {
            return false;
        }

        Hand var7 = draggingHand;
        if (this.isEnabled() && (Boolean) interactiveMovement.getValue() && var5 > 0 && var6 > 0) {
            ItemViewModelModuleRenderedHandBounds var8 = this.renderedBounds(var7);
            if (!var8.isFresh()) {
                return true;
            }

            SliderSetting var9 = this.positionX(var7);
            SliderSetting var10 = this.positionY(var7);
            float var11 = ((Number) var9.getValue()).floatValue() - var8.getSettingX();
            float var12 = ((Number) var10.getValue()).floatValue() - var8.getSettingY();
            double var13 =
                    var8.getCenterX() + var8.getJacobianXX() * var11 + var8.getJacobianXY() * var12;
            double var15 =
                    var8.getCenterY() + var8.getJacobianYX() * var11 + var8.getJacobianYY() * var12;
            double var17 = var1 / var5 - dragGrabOffsetX;
            double var19 = var3 / var6 - dragGrabOffsetY;
            double var21 = var17 - var13;
            double var23 = var19 - var15;
            double var25 =
                    var8.getJacobianXX() * var8.getJacobianYY()
                            - var8.getJacobianXY() * var8.getJacobianYX();
            if (Math.abs(var25) <= Double.MAX_VALUE && !(Math.abs(var25) < 1.0E-7)) {
                double var27 =
                        (var21 * var8.getJacobianYY() - var8.getJacobianXY() * var23) / var25;
                double var29 =
                        (var8.getJacobianXX() * var23 - var21 * var8.getJacobianYX()) / var25;
                if (Math.abs(var27) <= Double.MAX_VALUE && Math.abs(var29) <= Double.MAX_VALUE) {
                    var9.setClamped(((Number) var9.getValue()).floatValue() + (float) var27);
                    var10.setClamped(((Number) var10.getValue()).floatValue() + (float) var29);
                    return true;
                } else {
                    return true;
                }
            } else {
                return true;
            }
        } else {
            this.endChatDrag();
            return false;
        }
    }

    private final ItemViewModelModuleHandHitbox handHitbox(Hand var1, int var2, int var3) {
        ItemViewModelModuleRenderedHandBounds var4 = this.renderedBounds(var1);
        if (!var4.isFresh()) {
            return null;
        }

        double var5 = var4.getMinX() * var2;
        double var7 = var4.getMinY() * var3;
        double var9 = var4.getMaxX() * var2;
        double var11 = var4.getMaxY() * var3;
        double var13 = (var5 + var9) * 0.5;
        double var15 = (var7 + var11) * 0.5;
        double var17 = Math.max((var9 - var5) * 0.5 + 6.0, 11.0);
        double var19 = Math.max((var11 - var7) * 0.5 + 6.0, 11.0);
        return new ItemViewModelModuleHandHitbox(
                var13 - var17, var15 - var19, var13 + var17, var15 + var19);
    }

    public void onEnable() {
        renderedRightScale = ((Number) rightScale.getValue()).floatValue();
        renderedLeftScale = ((Number) leftScale.getValue()).floatValue();
        rightScaleUpdatedAt = System.nanoTime();
        leftScaleUpdatedAt = rightScaleUpdatedAt;
        mainHandBounds.invalidate();
        offHandBounds.invalidate();
    }

    public final boolean beginChatDrag(double var1, double var3, int var5, int var6) {
        draggingHand = null;
        if (this.isEnabled() && (Boolean) interactiveMovement.getValue() && var5 > 0 && var6 > 0) {
            ItemViewModelModuleHandHitTarget var10000 = this.hoveredTarget(var1, var3, var5, var6);
            if (var10000 == null) {
                return false;
            }

            ItemViewModelModuleHandHitTarget var7 = var10000;
            draggingHand = var7.getHand();
            dragGrabOffsetX = var1 / var5 - var7.getHitbox().getCenterX() / var5;
            dragGrabOffsetY = var3 / var6 - var7.getHitbox().getCenterY() / var6;
            return true;
        } else {
            return false;
        }
    }

    public final boolean endChatDrag() {
        boolean var1 = draggingHand != null;
        draggingHand = null;
        dragGrabOffsetX = 0.0;
        dragGrabOffsetY = 0.0;
        return var1;
    }

    public final void captureHandOffsetBase(@NotNull Hand var1, @NotNull Entry var2) {
        Intrinsics.checkNotNullParameter(var1, "hand");
        Intrinsics.checkNotNullParameter(var2, "pose");
        if (this.isEnabled()
                && (Boolean) interactiveMovement.getValue()
                && MinecraftAccess.getMc().currentScreen instanceof ChatScreen) {
            ItemViewModelModuleRenderedHandBounds var3 = this.renderedBounds(var1);
            var3.getOffsetBasePose()
                    .set((Matrix4fc) RenderSystem.getModelViewMatrix())
                    .mul((Matrix4fc) var2.getPositionMatrix());
            var3.setOffsetBaseReady(true);
        }
    }

    private final SliderSetting positionY(Hand var1) {
        return var1 == Hand.MAIN_HAND ? rightY : leftY;
    }

    private static final Unit interactiveMovement$lambda$0(boolean var0) {
        INSTANCE.resetInteraction();
        return Unit.INSTANCE;
    }

    private final ItemViewModelModuleHandHitTarget hoveredTarget(
            double var1, double var3, int var5, int var6) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return null;
        }

        ClientPlayerEntity var7 = var10000;
        if (var5 > 0 && var6 > 0) {
            Hand[] var8 = new Hand[] {Hand.MAIN_HAND, Hand.OFF_HAND};
            Iterable var31 = (Iterable) CollectionsKt.listOf(var8);
            boolean var9 = false;
            Iterable var10 = var31;
            Collection var11 = (Collection) (new ArrayList());
            boolean var12 = false;
            Iterable var14 = var10;
            boolean var15 = false;

            for (Object var18 : var14) {
                Object var19 = var18;
                boolean var20 = false;
                Hand var21 = (Hand) var19;
                boolean var22 = false;
                ItemStack var23 =
                        var21 == Hand.MAIN_HAND ? var7.getMainHandStack() : var7.getOffHandStack();
                Intrinsics.checkNotNull(var23);
                ItemStack var24 = var23;
                ItemViewModelModuleHandHitTarget var44;
                if (var24.isEmpty()) {
                    var44 = null;
                } else {
                    ItemViewModelModuleHandHitbox var45 = INSTANCE.handHitbox(var21, var5, var6);
                    if (var45 == null) {
                        var44 = null;
                    } else {
                        ItemViewModelModuleHandHitbox var43 = var45;
                        if (!var43.contains(var1, var3)) {
                            var44 = null;
                        } else {
                            double var25 = (var1 - var43.getCenterX()) / var5;
                            double var27 = (var3 - var43.getCenterY()) / var6;
                            var44 =
                                    new ItemViewModelModuleHandHitTarget(
                                            var21, var43, var25 * var25 + var27 * var27);
                        }
                    }
                }

                if (var44 != null) {
                    ItemViewModelModuleHandHitTarget var29 = var44;
                    boolean var30 = false;
                    var11.add(var29);
                }
            }

            var var32 = (Iterable & List) var11;
            var9 = false;
            Iterator var34 = var32.iterator();
            Object var46;
            if (!var34.hasNext()) {
                var46 = null;
            } else {
                Object var35 = var34.next();
                if (!var34.hasNext()) {
                    var46 = var35;
                } else {
                    ItemViewModelModuleHandHitTarget var36 =
                            (ItemViewModelModuleHandHitTarget) var35;
                    boolean var38 = false;
                    double var37 = var36.getDistanceSquared();

                    do {
                        Object var39 = var34.next();
                        ItemViewModelModuleHandHitTarget var40 =
                                (ItemViewModelModuleHandHitTarget) var39;
                        boolean var42 = false;
                        double var41 = var40.getDistanceSquared();
                        if (Double.compare(var37, var41) > 0) {
                            var35 = var39;
                            var37 = var41;
                        }
                    } while (var34.hasNext());

                    var46 = var35;
                }
            }

            return (ItemViewModelModuleHandHitTarget) var46;
        } else {
            return null;
        }
    }

    private static final void captureRenderedBounds$lambda$0(
            Matrix4f var0, double var1, double var3, double var5, Vector3fc var7) {
        Intrinsics.checkNotNullParameter(var7, "extent");
        projectedExtent.set(var7).mulPosition((Matrix4fc) var0);
        currentProjection.include(projectedExtent, var1, var3, var5);
        projectedExtent.set(var7).mulPosition((Matrix4fc) xProbeTransform);
        xProbeProjection.include(projectedExtent, var1, var3, var5);
        projectedExtent.set(var7).mulPosition((Matrix4fc) yProbeTransform);
        yProbeProjection.include(projectedExtent, var1, var3, var5);
    }

    public final void beginItemBoundsCapture(@NotNull Hand var1, float var2) {
        Intrinsics.checkNotNullParameter(var1, "hand");
        if (this.isEnabled() && (Boolean) interactiveMovement.getValue()) {
            capturedHand = var1;
            capturedTickProgress = var2;
        } else {
            capturedHand = null;
        }
    }

    private final ItemViewModelModuleRenderedHandBounds renderedBounds(Hand var1) {
        return var1 == Hand.MAIN_HAND ? mainHandBounds : offHandBounds;
    }

    private final SliderSetting positionX(Hand var1) {
        return var1 == Hand.MAIN_HAND ? rightX : leftX;
    }

    private final float smoothScale(float var1, float var2, long var3, long var5) {
        if (var5 == 0L) {
            return var2;
        }

        double var7 = RangesKt.coerceIn((var3 - var5) / 1.0E9, 0.0, 0.05);
        float var9 = (float) (1.0 - Math.exp(-var7 * 18.0));
        float var10 = var1 + (var2 - var1) * var9;
        return Math.abs(var2 - var10) < 0.001F ? var2 : var10;
    }

    private ItemViewModelModule() {
        super(
                "ViewModel",
                ModuleCategories.getRENDER(),
                "Настраивает размер и положение предметов в руках",
                "ViewModelModule");
    }

    private final void resetInteraction() {
        this.endChatDrag();
        capturedHand = null;
        mainHandBounds.invalidate();
        offHandBounds.invalidate();
    }

    private final SliderSetting scale(Hand var1) {
        return var1 == Hand.MAIN_HAND ? rightScale : leftScale;
    }

    private final SliderSetting positionZ(Hand var1) {
        return var1 == Hand.MAIN_HAND ? rightZ : leftZ;
    }

    public final boolean scrollChatItem(double var1, double var3, double var5, int var7, int var8) {
        if (this.isEnabled() && (Boolean) interactiveMovement.getValue() && var5 != 0.0) {
            ItemViewModelModuleHandHitTarget var10000 = this.hoveredTarget(var1, var3, var7, var8);
            if (var10000 != null) {
                Hand var11 = var10000.getHand();
                if (var11 != null) {
                    Hand var9 = var11;
                    SliderSetting var10 = this.scale(var9);
                    var10.setClamped(
                            ((Number) var10.getValue()).floatValue()
                                    + (float) Math.signum(var5) * 0.05F);
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    @Subscribe
    public final void onHandOffset(@NotNull HeldItemRenderEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (var1.getHand() == Hand.MAIN_HAND) {
            var1.getMatrices()
                    .translate(
                            ((Number) rightX.getValue()).floatValue(),
                            ((Number) rightY.getValue()).floatValue(),
                            ((Number) rightZ.getValue()).floatValue());
        } else {
            var1.getMatrices()
                    .translate(
                            ((Number) leftX.getValue()).floatValue(),
                            ((Number) leftY.getValue()).floatValue(),
                            ((Number) leftZ.getValue()).floatValue());
        }
    }

    public final float animatedScale(@NotNull Hand var1) {
        Intrinsics.checkNotNullParameter(var1, "hand");
        if (!this.isEnabled()) {
            return 1.0F;
        }

        long var2 = System.nanoTime();
        float var10000;
        if (var1 == Hand.MAIN_HAND) {
            float var4 =
                    this.smoothScale(
                            renderedRightScale,
                            ((Number) rightScale.getValue()).floatValue(),
                            var2,
                            rightScaleUpdatedAt);
            renderedRightScale = var4;
            rightScaleUpdatedAt = var2;
            var10000 = var4;
        } else {
            float var5 =
                    this.smoothScale(
                            renderedLeftScale,
                            ((Number) leftScale.getValue()).floatValue(),
                            var2,
                            leftScaleUpdatedAt);
            renderedLeftScale = var5;
            leftScaleUpdatedAt = var2;
            var10000 = var5;
        }

        return var10000;
    }

    public final void endItemBoundsCapture(@NotNull Hand var1) {
        Intrinsics.checkNotNullParameter(var1, "hand");
        if (capturedHand == var1) {
            capturedHand = null;
        }
    }

    public final void captureRenderedBounds(@NotNull ItemRenderState var1, @NotNull Entry var2) {
        Intrinsics.checkNotNullParameter(var1, "state");
        Intrinsics.checkNotNullParameter(var2, "renderedPose");
        if (this.isEnabled()
                && (Boolean) interactiveMovement.getValue()
                && MinecraftAccess.getMc().currentScreen instanceof ChatScreen) {
            if (capturedHand != null) {
                Hand var3 = capturedHand;
                ItemViewModelModuleRenderedHandBounds var4 = this.renderedBounds(var3);
                if (var4.getOffsetBaseReady()) {
                    var4.setOffsetBaseReady(false);
                    int var5 = MinecraftAccess.getMc().getWindow().getScaledWidth();
                    int var6 = MinecraftAccess.getMc().getWindow().getScaledHeight();
                    if (var5 > 0 && var6 > 0) {
                        GameRenderer var10000 = MinecraftAccess.getMc().gameRenderer;
                        GameRenderer var10001 = MinecraftAccess.getMc().gameRenderer;
                        Intrinsics.checkNotNullExpressionValue(var10001, "gameRenderer");
                        double var7 =
                                var10000.getFov(
                                        EntityUtils.getCamera(var10001),
                                        capturedTickProgress,
                                        false);
                        double var9 = Math.tan(Math.toRadians(var7 * 0.5));
                        if (Math.abs(var9) <= Double.MAX_VALUE && !(var9 <= 0.0)) {
                            float var11 = ((Number) this.positionX(var3).getValue()).floatValue();
                            float var12 = ((Number) this.positionY(var3).getValue()).floatValue();
                            float var13 = ((Number) this.positionZ(var3).getValue()).floatValue();
                            Matrix4f var14 =
                                    renderedTransform
                                            .set(
                                                    (Matrix4fc)
                                                            (Object)
                                                                    RenderSystem
                                                                            .getModelViewMatrix())
                                            .mul((Matrix4fc) (Object) var2.getPositionMatrix());
                            offsetTransform
                                    .set((Matrix4fc) var4.getOffsetBasePose())
                                    .translate(var11, var12, var13);
                            if (!(Math.abs(offsetTransform.determinant()) < 1.0E-7F)) {
                                remainderTransform
                                        .set((Matrix4fc) offsetTransform)
                                        .invert()
                                        .mul((Matrix4fc) var14);
                                xProbeTransform
                                        .set((Matrix4fc) var4.getOffsetBasePose())
                                        .translate(var11 + 0.01F, var12, var13)
                                        .mul((Matrix4fc) remainderTransform);
                                yProbeTransform
                                        .set((Matrix4fc) var4.getOffsetBasePose())
                                        .translate(var11, var12 + 0.01F, var13)
                                        .mul((Matrix4fc) remainderTransform);
                                currentProjection.reset();
                                xProbeProjection.reset();
                                yProbeProjection.reset();
                                double var15 = var5 * 0.5;
                                double var17 = var6 * 0.5;
                                var1.load(
                                        recoveredMatrixExtent_1 ->
                                                ItemViewModelModule.captureRenderedBounds$lambda$0(
                                                        var14,
                                                        var15,
                                                        var17,
                                                        var9,
                                                        recoveredMatrixExtent_1));
                                if (currentProjection.isValid()
                                        && xProbeProjection.isValid()
                                        && yProbeProjection.isValid()) {
                                    double var19 = currentProjection.getCenterX();
                                    double var21 = currentProjection.getCenterY();
                                    double var23 =
                                            (xProbeProjection.getCenterX() - var19) / 0.01F / var5;
                                    double var25 =
                                            (xProbeProjection.getCenterY() - var21) / 0.01F / var6;
                                    double var27 =
                                            (yProbeProjection.getCenterX() - var19) / 0.01F / var5;
                                    double var29 =
                                            (yProbeProjection.getCenterY() - var21) / 0.01F / var6;
                                    if (Math.abs(var23) <= Double.MAX_VALUE
                                            && Math.abs(var25) <= Double.MAX_VALUE
                                            && Math.abs(var27) <= Double.MAX_VALUE
                                            && Math.abs(var29) <= Double.MAX_VALUE) {
                                        var4.update(
                                                currentProjection.getMinX() / var5,
                                                currentProjection.getMinY() / var6,
                                                currentProjection.getMaxX() / var5,
                                                currentProjection.getMaxY() / var6,
                                                var19 / var5,
                                                var21 / var6,
                                                var23,
                                                var27,
                                                var25,
                                                var29,
                                                var11,
                                                var12);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        INSTANCE = new ItemViewModelModule();
        interactiveMovement =
                INSTANCE.booleanSetting("Интерактивное перемещение", true, "interactiveMovement")
                        .onChange(ItemViewModelModule::interactiveMovement$lambda$0);
        rightX = INSTANCE.slider("Правый X", 0.0F, -2.0F, 2.0F, 0.001F, "rightX");
        rightY = INSTANCE.slider("Правый Y", 0.0F, -2.0F, 2.0F, 0.001F, "rightY");
        rightZ = INSTANCE.slider("Правый Z", 0.0F, -2.0F, 2.0F, 0.01F, "rightZ");
        rightScale =
                INSTANCE.slider("Размер правого предмета", 1.0F, 0.25F, 2.0F, 0.05F, "rightScale");
        leftX = INSTANCE.slider("Левый X", 0.0F, -2.0F, 2.0F, 0.001F, "leftX");
        leftY = INSTANCE.slider("Левый Y", 0.0F, -2.0F, 2.0F, 0.001F, "leftY");
        leftZ = INSTANCE.slider("Левый Z", 0.0F, -2.0F, 2.0F, 0.01F, "leftZ");
        leftScale =
                INSTANCE.slider("Размер левого предмета", 1.0F, 0.25F, 2.0F, 0.05F, "leftScale");
        renderedRightScale = 1.0F;
        renderedLeftScale = 1.0F;
        mainHandBounds = new ItemViewModelModuleRenderedHandBounds();
        offHandBounds = new ItemViewModelModuleRenderedHandBounds();
        offsetTransform = new Matrix4f();
        renderedTransform = new Matrix4f();
        remainderTransform = new Matrix4f();
        xProbeTransform = new Matrix4f();
        yProbeTransform = new Matrix4f();
        projectedExtent = new Vector3f();
        currentProjection = new ItemViewModelModuleProjectedBounds();
        xProbeProjection = new ItemViewModelModuleProjectedBounds();
        yProbeProjection = new ItemViewModelModuleProjectedBounds();
    }
}
