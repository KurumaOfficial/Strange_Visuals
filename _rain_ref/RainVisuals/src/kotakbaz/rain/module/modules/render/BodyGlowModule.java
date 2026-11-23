package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.avatar.AvatarPreviewRenderer;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.awt.Color;

public final class BodyGlowModule extends ClientModule {
    @NotNull private static final ColorSetting glowColor;
    private static final double MAX_DISTANCE_SQUARED = 9216.0;
    private static final double DEPTH_OFFSET = 0.012;
    @NotNull private static final Identifier glowTexture;
    @NotNull public static final BodyGlowModule INSTANCE;
    private static final float INNER_ALPHA = 0.28F;
    private static final float OUTER_ALPHA = 0.42F;
    @NotNull private static final BooleanSetting showOtherPlayers;

    public final void submitAura(
            int var1,
            @NotNull LivingEntityRenderState var2,
            @NotNull MatrixStack var3,
            @NotNull OrderedRenderCommandQueue var4,
            @NotNull CameraRenderState var5) {
        Intrinsics.checkNotNullParameter(var2, "state");
        Intrinsics.checkNotNullParameter(var3, "matrices");
        Intrinsics.checkNotNullParameter(var4, "collector");
        Intrinsics.checkNotNullParameter(var5, "cameraState");
        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 != null) {
            Entity var24 = var10000.getEntityById(var1);
            if (var24 != null) {
                Entity var6 = var24;
                if (!this.shouldRender(var6)) {
                    return;
                }

                float var7 = RangesKt.coerceAtLeast(var2.width, 0.45F);
                float var8 = RangesKt.coerceAtLeast(var2.height, 1.2F);
                float var9 = var8 * 0.46F;
                float var10 = Math.max(1.55F, var7 * 2.65F);
                float var11 = Math.max(2.55F, var8 * 1.42F);
                float var12 = var10 * 0.76F;
                float var13 = var11 * 0.78F;
                Vector3f var14 = new Vector3f(1.0F, 0.0F, 0.0F);
                Vector3f var15 = new Vector3f(0.0F, 1.0F, 0.0F);
                var5.orientation.transform(var14);
                var5.orientation.transform(var15);
                Vec3d var16 = new Vec3d(var2.x, var2.y + var9, var2.z);
                Vec3d var25 = var16.subtract(var5.pos);
                Intrinsics.checkNotNullExpressionValue(var25, "subtract(...)");
                Vec3d var17 = var25;
                Vec3d var19 =
                        var17.lengthSquared() > 1.0E-6
                                ? var17.normalize().multiply(0.012)
                                : Vec3d.ZERO;
                Intrinsics.checkNotNull(var19);
                Vec3d var18 = var19;
                Color var23 = (Color) glowColor.getValue();
                float var20 = this.glowPulse();
                float var21 = var23.getAlpha() / 255.0F;
                RenderLayer var22 = RainRenderLayers.getTrailSprite(glowTexture);
                var3.push();
                var3.translate(var18.x, var18.y, var18.z);
                var4.submitCustom(
                        var3,
                        var22,
                        (OrderedRenderCommandQueue.Custom)
                                ((rain$pose, rain$buffer) ->
                                        BodyGlowModule.submitAura$lambda$0(
                                                var14,
                                                var15,
                                                var9,
                                                var10,
                                                var11,
                                                var23,
                                                var21,
                                                var20,
                                                var12,
                                                var13,
                                                rain$pose,
                                                rain$buffer)));
                var3.pop();
                return;
            }
        }
    }

    private static final void submitAura$lambda$0(
            Vector3f var0,
            Vector3f var1,
            float var2,
            float var3,
            float var4,
            Color var5,
            float var6,
            float var7,
            float var8,
            float var9,
            Entry var10,
            VertexConsumer var11) {
        Intrinsics.checkNotNullParameter(var10, "pose");
        Intrinsics.checkNotNullParameter(var11, "buffer");
        INSTANCE.emitLayer(var11, var10, var0, var1, var2, var3, var4, var5, var6 * 0.42F * var7);
        INSTANCE.emitLayer(var11, var10, var0, var1, var2, var8, var9, var5, var6 * 0.28F * var7);
    }

    private final void emitLayer(
            VertexConsumer var1,
            Entry var2,
            Vector3f var3,
            Vector3f var4,
            float var5,
            float var6,
            float var7,
            Color var8,
            float var9) {
        float var10 = var6 * 0.5F;
        float var11 = var7 * 0.5F;
        int var12 = RangesKt.coerceIn((int) (var9 * 255.0F), 0, 255);
        this.emitVertex(var1, var2, var3, var4, var5, -var10, -var11, 0.0F, 1.0F, var8, var12);
        this.emitVertex(var1, var2, var3, var4, var5, var10, -var11, 1.0F, 1.0F, var8, var12);
        this.emitVertex(var1, var2, var3, var4, var5, var10, var11, 1.0F, 0.0F, var8, var12);
        this.emitVertex(var1, var2, var3, var4, var5, -var10, var11, 0.0F, 0.0F, var8, var12);
    }

    public final boolean shouldRender(@Nullable Entity var1) {
        if (!this.isEnabled() || AvatarPreviewRenderer.isRenderingPreview()) {
            return false;
        }

        if (((Color) glowColor.getValue()).getAlpha() <= 0) {
            return false;
        }

        PlayerEntity var10000 = var1 instanceof PlayerEntity ? (PlayerEntity) var1 : null;
        if ((var1 instanceof PlayerEntity ? (PlayerEntity) var1 : null) == null) {
            return false;
        }

        PlayerEntity var2 = var10000;
        ClientPlayerEntity var4 = MinecraftAccess.getMc().player;
        if (var4 == null) {
            return false;
        }

        ClientPlayerEntity var3 = var4;
        if (var2.isAlive() && !var2.isInvisible() && !var2.isSpectator()) {
            GameRenderer var10001 = MinecraftAccess.getMc().gameRenderer;
            Intrinsics.checkNotNullExpressionValue(var10001, "gameRenderer");
            if (var2.squaredDistanceTo(EntityUtils.getPos(EntityUtils.getCamera(var10001)))
                    > 9216.0) {
                return false;
            } else {
                return var2 == var3
                        ? !MinecraftAccess.getMc().options.getPerspective().isFirstPerson()
                        : (Boolean) showOtherPlayers.getValue();
            }
        } else {
            return false;
        }
    }

    private BodyGlowModule() {
        super(
                "BodyGlow",
                ModuleCategories.getRENDER(),
                "Мягкая световая аура вокруг модели игрока",
                "BodyGlowModule");
    }

    private final void emitVertex(
            VertexConsumer var1,
            Entry var2,
            Vector3f var3,
            Vector3f var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            Color var10,
            int var11) {
        float var12 = var3.x * var6 + var4.x * var7;
        float var13 = var5 + var3.y * var6 + var4.y * var7;
        float var14 = var3.z * var6 + var4.z * var7;
        var1.vertex(var2, var12, var13, var14)
                .texture(var8, var9)
                .color(var10.getRed(), var10.getGreen(), var10.getBlue(), var11);
    }

    private final float glowPulse() {
        float var1 = ((float) Math.sin(System.nanoTime() * 1.8E-9) + 1.0F) * 0.5F;
        return 0.88F + var1 * 0.12F;
    }

    static {
        Identifier var10000 = Identifier.of("rain", "textures/world/particles/glow.png");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        INSTANCE = new BodyGlowModule();
        glowTexture = var10000;
        glowColor =
                BodyGlowModule.INSTANCE.color("Цвет", new Color(255, 232, 96, 210), "glowColor");
        showOtherPlayers =
                INSTANCE.booleanSetting("Отображать на других игроках", false, "showOtherPlayers");
    }
}
