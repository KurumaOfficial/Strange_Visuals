package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionfc;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

public final class BlinkModule extends ClientModule {
    private static final float OUTLINE_WIDTH = 1.5F;
    private static final float HEAD_SIZE = 0.5F;
    @NotNull private static final HashMap<UUID, Vec3d> lastPositions;
    @NotNull private static final SliderSetting myLifetime;
    private static final float BODY_DEPTH = 0.25F;
    private static final long SNAPSHOT_DELAY_MS = 500L;
    @NotNull private static final BooleanSetting dashedOutline;
    @NotNull private static final ColorSetting color;
    private static float dashOffset;
    private static final double MIN_MOVE_DISTANCE = 0.3;
    private static final float DASH_ANIMATION_SPEED = 1.2F;
    private static final float LIMB_WIDTH = 0.25F;
    @NotNull private static final BooleanSetting useClientColor;
    private static final float DASH_GAP = 0.025F;
    private static final int MAX_SNAPSHOTS = 5;
    @NotNull private static final BooleanSetting fill;
    private static final float ARM_HEIGHT = 0.7F;
    private static final int BUFFER_SIZE = 1048576;
    @NotNull public static final BlinkModule INSTANCE;
    private static final float BODY_WIDTH = 0.5F;
    private static final float LEG_HEIGHT = 0.75F;
    private static final float BODY_HEIGHT = 0.7F;
    private static final float THICKNESS_SCALE = 0.005F;
    @Nullable private static ClientWorld trackedWorld;

    @NotNull
    private static final LinkedHashMap<UUID, List<BlinkModuleBlinkSnapshot>> playerSnapshots;

    private static final float MIN_THICKNESS = 0.002F;
    private static long lastFrameTime;
    private static final float MIN_SEGMENT_LENGTH = 0.001F;
    private static final float DASH_LENGTH = 0.05F;
    private static final float DASH_WRAP = 1.0F;

    private final boolean shouldCreateSnapshot(PlayerEntity var1) {
        if (var1.isAlive() && !var1.isRemoved() && !var1.isInvisible() && !var1.isSpectator()) {
            GameOptions var10000 = MinecraftAccess.getMc().options;
            Intrinsics.checkNotNullExpressionValue(var10000, "options");
            return !EntityUtils.getPerspective(var10000).isFirstPerson();
        } else {
            return false;
        }
    }

    private final void clearState(ClientWorld var1) {
        playerSnapshots.clear();
        lastPositions.clear();
        trackedWorld = var1;
        dashOffset = 0.0F;
        lastFrameTime = System.nanoTime();
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        if (this.isEnabled()) {
            ClientWorld var10000 = MinecraftAccess.getMc().world;
            if (var10000 != null) {
                ClientWorld var2 = var10000;
                if (MinecraftAccess.getMc().player != null) {
                    if (!playerSnapshots.isEmpty()) {
                        if (trackedWorld != var2) {
                            this.clearState(var2);
                        } else {
                            this.updateDashOffset();
                            long var3 = System.currentTimeMillis();
                            GameOptions var27 = MinecraftAccess.getMc().options;
                            Intrinsics.checkNotNullExpressionValue(var27, "options");
                            if (!EntityUtils.getPerspective(var27).isFirstPerson()) {
                                GameRenderer var28 = MinecraftAccess.getMc().gameRenderer;
                                Intrinsics.checkNotNullExpressionValue(var28, "gameRenderer");
                                Vec3d var5 = EntityUtils.getPos(EntityUtils.getCamera(var28));
                                var var6 =
                                        (BufferAllocator & AutoCloseable)
                                                (new BufferAllocator(1048576));
                                Throwable var7 = null;

                                try {
                                    BufferAllocator var8 = (BufferAllocator) var6;
                                    boolean var9 = false;
                                    Immediate var29 = VertexConsumerProvider.immediate(var8);
                                    Intrinsics.checkNotNullExpressionValue(var29, "immediate(...)");
                                    Immediate var10 = var29;
                                    VertexConsumer var30 =
                                            var10.getBuffer(RainRenderLayers.getHitBoxQuad(true));
                                    Intrinsics.checkNotNullExpressionValue(var30, "getBuffer(...)");
                                    VertexConsumer var11 = var30;

                                    for (Object var31 : playerSnapshots.values()) {
                                        Intrinsics.checkNotNullExpressionValue(var31, "next(...)");
                                        List<BlinkModuleBlinkSnapshot> var13 =
                                                (List<BlinkModuleBlinkSnapshot>) var31;
                                        long var14 = INSTANCE.snapshotLifetime();

                                        for (BlinkModuleBlinkSnapshot var17 : var13) {
                                            float var18 = var17.alpha(var14, var3);
                                            if (!(var18 <= 0.0F)) {
                                                Color var19 =
                                                        RenderColors.INSTANCE.setAlpha(
                                                                INSTANCE.resolveBlinkColor(),
                                                                var18);
                                                INSTANCE.renderPlayerSnapshot(
                                                        var1, var11, var17, var19, var5);
                                            }
                                        }
                                    }

                                    Immediate var25 = var10;
                                    boolean var26 = false;
                                    var25.draw();
                                    Unit var24 = Unit.INSTANCE;
                                } catch (Throwable var22) {
                                    var7 = var22;
                                    throw var22;
                                } finally {
                                    AutoCloseableKt.closeFinally(var6, var7);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void renderPart(
            MatrixStack var1,
            VertexConsumer var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            Color var10) {
        var1.push();
        var1.translate(var3, var4, var5);
        if (var9 != 0.0F) {
            var1.multiply((Quaternionfc) RotationAxis.POSITIVE_X.rotation(var9));
        }

        this.renderCenteredPrism(var1, var2, var6, var7, var8, var10);
        var1.pop();
    }

    private static final boolean color$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        var client = MinecraftAccess.getMc();
        if (trackedWorld != client.world) this.clearState(client.world);
        if (client.world == null || client.player == null) return;
        long now = System.currentTimeMillis();
        this.pruneExpiredSnapshots(now);
        PlayerEntity player = client.player;
        if (!this.shouldCreateSnapshot(player)) {
            lastPositions.remove(player.getUuid());
            return;
        }
        UUID uuid = player.getUuid();
        Vec3d position = player.getEntityPos();
        Vec3d previous = lastPositions.get(uuid);
        if (previous == null) {
            lastPositions.put(uuid, position);
            return;
        }
        if (previous.squaredDistanceTo(position) < MIN_MOVE_DISTANCE * MIN_MOVE_DISTANCE) return;
        List<BlinkModuleBlinkSnapshot> snapshots =
                playerSnapshots.computeIfAbsent(uuid, ignored -> new java.util.ArrayList<>());
        if (!snapshots.isEmpty()
                && now - snapshots.get(snapshots.size() - 1).getCreatedAt() < SNAPSHOT_DELAY_MS)
            return;
        snapshots.add(BlinkModuleBlinkSnapshot.Companion.from(player, previous, now));
        while (snapshots.size() > MAX_SNAPSHOTS) snapshots.remove(0);
        lastPositions.put(uuid, position);
    }

    private final void renderCenteredPrism(
            MatrixStack var1, VertexConsumer var2, float var3, float var4, float var5, Color var6) {
        float var7 = var3 * 0.5F;
        float var8 = var5 * 0.5F;
        this.renderPrism(var1, var2, -var7, -var4, -var8, var7, 0.0F, var8, var6);
    }

    private final void emitLine(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        float var10 = Math.abs(var6 - var3);
        float var11 = Math.abs(var7 - var4);
        float var12 = Math.abs(var8 - var5);
        if (!(var10 <= 0.001F) || !(var11 <= 0.001F) || !(var12 <= 0.001F)) {
            float var13 = Math.max(0.0075F, 0.002F);
            this.emitSolidBox(
                    var1,
                    var2,
                    Math.min(var3, var6) - (var10 <= 0.001F ? var13 : 0.0F),
                    Math.min(var4, var7) - (var11 <= 0.001F ? var13 : 0.0F),
                    Math.min(var5, var8) - (var12 <= 0.001F ? var13 : 0.0F),
                    Math.max(var3, var6) + (var10 <= 0.001F ? var13 : 0.0F),
                    Math.max(var4, var7) + (var11 <= 0.001F ? var13 : 0.0F),
                    Math.max(var5, var8) + (var12 <= 0.001F ? var13 : 0.0F),
                    var9);
        }
    }

    private static final boolean pruneExpiredSnapshots$lambda$0(
            long var0, long var2, BlinkModuleBlinkSnapshot var4) {
        Intrinsics.checkNotNullParameter(var4, "it");
        return var0 - var4.getCreatedAt() > var2;
    }

    private final long snapshotLifetime() {
        return (long) (((Number) myLifetime.getValue()).floatValue() * 1000.0F);
    }

    private final void renderHead(
            MatrixStack var1, VertexConsumer var2, float var3, float var4, Color var5) {
        var1.push();
        var1.translate(0.0F, 1.95F, 0.0F);
        var1.multiply((Quaternionfc) RotationAxis.POSITIVE_Y.rotationDegrees(var3));
        var1.multiply((Quaternionfc) RotationAxis.POSITIVE_X.rotationDegrees(var4));
        this.renderCenteredPrism(var1, var2, 0.5F, 0.5F, 0.5F, var5);
        var1.pop();
    }

    public void onDisable() {
        clearState$default(this, null, 1, null);
    }

    private final void emitSolidBox(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        this.emitQuad(
                var1, var2, var3, var4, var5, var6, var4, var5, var6, var7, var5, var3, var7, var5,
                var9);
        this.emitQuad(
                var1, var2, var3, var4, var8, var6, var4, var8, var6, var7, var8, var3, var7, var8,
                var9);
        this.emitQuad(
                var1, var2, var3, var4, var5, var3, var4, var8, var3, var7, var8, var3, var7, var5,
                var9);
        this.emitQuad(
                var1, var2, var6, var4, var5, var6, var4, var8, var6, var7, var8, var6, var7, var5,
                var9);
        this.emitQuad(
                var1, var2, var3, var4, var5, var6, var4, var5, var6, var4, var8, var3, var4, var8,
                var9);
        this.emitQuad(
                var1, var2, var3, var7, var5, var6, var7, var5, var6, var7, var8, var3, var7, var8,
                var9);
    }

    private final void emitOutline(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        this.emitLine(var1, var2, var3, var4, var5, var6, var4, var5, var9);
        this.emitLine(var1, var2, var6, var4, var5, var6, var4, var8, var9);
        this.emitLine(var1, var2, var6, var4, var8, var3, var4, var8, var9);
        this.emitLine(var1, var2, var3, var4, var8, var3, var4, var5, var9);
        this.emitLine(var1, var2, var3, var7, var5, var6, var7, var5, var9);
        this.emitLine(var1, var2, var6, var7, var5, var6, var7, var8, var9);
        this.emitLine(var1, var2, var6, var7, var8, var3, var7, var8, var9);
        this.emitLine(var1, var2, var3, var7, var8, var3, var7, var5, var9);
        this.emitLine(var1, var2, var3, var4, var5, var3, var7, var5, var9);
        this.emitLine(var1, var2, var6, var4, var5, var6, var7, var5, var9);
        this.emitLine(var1, var2, var3, var4, var8, var3, var7, var8, var9);
        this.emitLine(var1, var2, var6, var4, var8, var6, var7, var8, var9);
    }

    private final void emitDashedOutline(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        this.emitDashedLine(var1, var2, var3, var4, var5, var6, var4, var5, var9);
        this.emitDashedLine(var1, var2, var6, var4, var5, var6, var4, var8, var9);
        this.emitDashedLine(var1, var2, var6, var4, var8, var3, var4, var8, var9);
        this.emitDashedLine(var1, var2, var3, var4, var8, var3, var4, var5, var9);
        this.emitDashedLine(var1, var2, var3, var7, var5, var6, var7, var5, var9);
        this.emitDashedLine(var1, var2, var6, var7, var5, var6, var7, var8, var9);
        this.emitDashedLine(var1, var2, var6, var7, var8, var3, var7, var8, var9);
        this.emitDashedLine(var1, var2, var3, var7, var8, var3, var7, var5, var9);
        this.emitDashedLine(var1, var2, var3, var4, var5, var3, var7, var5, var9);
        this.emitDashedLine(var1, var2, var6, var4, var5, var6, var7, var5, var9);
        this.emitDashedLine(var1, var2, var3, var4, var8, var3, var7, var8, var9);
        this.emitDashedLine(var1, var2, var6, var4, var8, var6, var7, var8, var9);
    }

    private final void renderPlayerSnapshot(
            Render3DEvent var1,
            VertexConsumer var2,
            BlinkModuleBlinkSnapshot var3,
            Color var4,
            Vec3d var5) {
        float var6 = var3.getLimbPos();
        float var7 = var3.getLimbSpeed();
        float var8 = (float) Math.sin(var6 * 0.6662F + (float) Math.PI) * 2.0F * var7 * 0.5F;
        float var9 = (float) Math.sin(var6 * 0.6662F) * 2.0F * var7 * 0.5F;
        float var10 = (float) Math.sin(var6 * 0.6662F) * 1.4F * var7;
        float var11 = (float) Math.sin(var6 * 0.6662F + (float) Math.PI) * 1.4F * var7;
        float var12 = -(var3.getHeadYaw() - var3.getBodyYaw());
        var1.getMatrices().push();
        var1.getMatrices()
                .translate(
                        var3.getPosition().x - var5.x,
                        var3.getPosition().y - var5.y,
                        var3.getPosition().z - var5.z);
        var1.getMatrices()
                .multiply(
                        (Quaternionfc)
                                RotationAxis.POSITIVE_Y.rotationDegrees(
                                        180.0F - var3.getBodyYaw()));
        if (var3.getGliding()) {
            var1.getMatrices().translate(0.0F, 1.0F, 0.0F);
            var1.getMatrices()
                    .multiply(
                            (Quaternionfc)
                                    RotationAxis.POSITIVE_X.rotationDegrees(
                                            -90.0F + var3.getPitch()));
            var1.getMatrices().translate(0.0F, -1.0F, 0.0F);
        }

        this.renderHead(var1.getMatrices(), var2, var12, var3.getPitch(), var4);
        this.renderPart(var1.getMatrices(), var2, 0.0F, 1.45F, 0.0F, 0.5F, 0.7F, 0.25F, 0.0F, var4);
        this.renderPart(
                var1.getMatrices(), var2, -0.375F, 1.45F, 0.0F, 0.25F, 0.7F, 0.25F, var8, var4);
        this.renderPart(
                var1.getMatrices(), var2, 0.375F, 1.45F, 0.0F, 0.25F, 0.7F, 0.25F, var9, var4);
        this.renderPart(
                var1.getMatrices(), var2, -0.125F, 0.75F, 0.0F, 0.25F, 0.75F, 0.25F, var10, var4);
        this.renderPart(
                var1.getMatrices(), var2, 0.125F, 0.75F, 0.0F, 0.25F, 0.75F, 0.25F, var11, var4);
        var1.getMatrices().pop();
    }

    private static final boolean pruneExpiredSnapshots$lambda$1(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    private final void emitQuad(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10,
            float var11,
            float var12,
            float var13,
            float var14,
            Color var15) {
        var1.vertex(var2, var3, var4, var5)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var6, var7, var8)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var9, var10, var11)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
        var1.vertex(var2, var12, var13, var14)
                .color(var15.getRed(), var15.getGreen(), var15.getBlue(), var15.getAlpha());
    }

    public void onEnable() {
        clearState$default(this, null, 1, null);
    }

    private final Color resolveBlinkColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) color.getValue();
    }

    private BlinkModule() {
        super("Blink", ModuleCategories.getRENDER(), "Визуальные слепки игрока", "BlinkModule");
    }

    private final void pruneExpiredSnapshots(long var1) {
        Iterator var3 = playerSnapshots.entrySet().iterator();

        while (var3.hasNext()) {
            Object var10000 = var3.next();
            Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
            java.util.Map.Entry var4 = (java.util.Map.Entry) var10000;
            long var5 = this.snapshotLifetime();
            Function1<BlinkModuleBlinkSnapshot, Boolean> rain$expired =
                    rain$snapshot ->
                            BlinkModule.pruneExpiredSnapshots$lambda$0(var1, var5, rain$snapshot);
            ((List) var4.getValue())
                    .removeIf(
                            rain$snapshot ->
                                    BlinkModule.pruneExpiredSnapshots$lambda$1(
                                            rain$expired, rain$snapshot));
            if (((List) var4.getValue()).isEmpty()) {
                var3.remove();
            }
        }
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    private final void updateDashOffset() {
        long var1 = System.nanoTime();
        float var3 = (float) RangesKt.coerceAtLeast(var1 - lastFrameTime, 0L) / 1.0E9F;
        lastFrameTime = var1;
        if ((Boolean) dashedOutline.getValue()) {
            dashOffset += var3 * 1.2F;
            if (dashOffset > 1.0F) {
                dashOffset %= 1.0F;
            }
        }
    }

    private final void renderPrism(
            MatrixStack var1,
            VertexConsumer var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        float var10 = Math.min(var3, var6);
        float var11 = Math.min(var4, var7);
        float var12 = Math.min(var5, var8);
        float var13 = Math.max(var3, var6);
        float var14 = Math.max(var4, var7);
        float var15 = Math.max(var5, var8);
        Entry var10000 = var1.peek();
        Intrinsics.checkNotNullExpressionValue(var10000, "last(...)");
        Entry var16 = var10000;
        if ((Boolean) fill.getValue()) {
            int var17 = RangesKt.coerceAtLeast(var9.getAlpha() / 4, var9.getAlpha() > 0 ? 1 : 0);
            this.emitSolidBox(
                    var2,
                    var16,
                    var10,
                    var11,
                    var12,
                    var13,
                    var14,
                    var15,
                    new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var17));
        }

        if ((Boolean) dashedOutline.getValue()) {
            this.emitDashedOutline(var2, var16, var10, var11, var12, var13, var14, var15, var9);
        } else {
            this.emitOutline(var2, var16, var10, var11, var12, var13, var14, var15, var9);
        }
    }

    private final void emitDashedLine(
            VertexConsumer var1,
            Entry var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            Color var9) {
        float var10 = var6 - var3;
        float var11 = var7 - var4;
        float var12 = var8 - var5;
        float var13 = (float) Math.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
        if (!(var13 <= 0.001F)) {
            float var14 = 0.075F;
            float var15 = 0.05F / var13;
            float var16 = var14 / var13;
            float var17 = dashOffset * var14;
            if (var17 > var14) {
                var17 %= var14;
            }

            for (float var18 = -(var17 / var13); var18 < 1.0F; var18 += var16) {
                float var19 = RangesKt.coerceAtLeast(var18, 0.0F);
                float var20 = RangesKt.coerceAtMost(var18 + var15, 1.0F);
                if (var20 > var19) {
                    this.emitLine(
                            var1,
                            var2,
                            var3 + var10 * var19,
                            var4 + var11 * var19,
                            var5 + var12 * var19,
                            var3 + var10 * var20,
                            var4 + var11 * var20,
                            var5 + var12 * var20,
                            var9);
                }
            }
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ void clearState$default(
            BlinkModule blinkModule, ClientWorld clientWorld, int n, Object object) {
        if ((n & 1) != 0) {
            clientWorld = MinecraftAccess.getMc().world;
        }
        blinkModule.clearState(clientWorld);
    }

    public static /* synthetic */ String lamda$onUpdate$1_398857f8() {
        return "event";
    }

    static {
        INSTANCE = new BlinkModule();
        BlinkModule var10000 = INSTANCE;
        String var10001 = "Цвет";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        useClientColor =
                BlinkModule.INSTANCE
                        .booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(BlinkModule::useClientColor$lambda$0);
        color = var10000.color(var10001, var10002, "color").setVisible(BlinkModule::color$lambda$0);
        fill = BlinkModule.INSTANCE.booleanSetting("Заполнить", false, "fill");
        dashedOutline = BlinkModule.INSTANCE.booleanSetting("Пунктир", false, "dashedOutline");
        myLifetime =
                BlinkModule.INSTANCE.slider("Время жизни", 1.5F, 1.0F, 5.0F, 0.1F, "myLifetime");
        playerSnapshots = new LinkedHashMap();
        lastPositions = new HashMap();
        lastFrameTime = System.nanoTime();
    }
}
