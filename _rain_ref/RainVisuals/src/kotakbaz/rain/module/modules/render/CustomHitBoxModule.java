package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.DepthRender3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.entity.BoxRenderer;
import kotakbaz.rain.render.layer.RainRenderLayers;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public final class CustomHitBoxModule extends ClientModule {
    private static final float DAMAGE_TINT_STRENGTH = 0.78f;
    @Nullable private static BufferAllocator lineAllocator;
    @NotNull private static final BooleanSetting onlyPlayers;
    private static final int BUFFER_SIZE = 0x100000;
    private static final float DAMAGE_FADE_IN_SPEED = 14.0f;
    private static final float DAMAGE_FADE_OUT_SPEED = 11.0f;
    @NotNull private static final ColorSetting boxColor;
    @NotNull private static final BooleanSetting striped;

    @NotNull
    private static final HashMap<Integer, CustomHitBoxModuleDamageAnimation> damageAnimations;

    @Nullable private static BufferAllocator quadAllocator;
    @NotNull public static final CustomHitBoxModule INSTANCE;
    @NotNull private static final HashSet<Integer> activeEntityIds;
    @NotNull private static final BooleanSetting damageEffect;
    @NotNull private static final BooleanSetting useClientColor;
    @Nullable private static ClientWorld trackedWorld;
    @NotNull private static final SliderSetting lineWidth;
    @NotNull private static final SliderSetting stripedGap;
    @NotNull private static final BooleanSetting filled;
    @NotNull private static final BooleanSetting outlined;

    private final BufferAllocator obtainQuadAllocator() {
        BufferAllocator bufferAllocator = quadAllocator;
        if (bufferAllocator == null) {
            BufferAllocator bufferAllocator2;
            BufferAllocator bufferAllocator3 = bufferAllocator2 = new BufferAllocator(0x100000);
            boolean bl = false;
            quadAllocator = bufferAllocator3;
            bufferAllocator = bufferAllocator2;
        }
        return bufferAllocator;
    }

    private final boolean shouldRender(LivingEntity livingEntity) {
        if (!livingEntity.isAlive() || livingEntity.isRemoved() || livingEntity.isInvisible()) {
            return false;
        }
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (Intrinsics.areEqual(livingEntity, clientPlayerEntity)) {
            GameOptions gameOptions = MinecraftAccess.getMc().options;
            Intrinsics.checkNotNullExpressionValue(gameOptions, "options");
            return !EntityUtils.getPerspective(gameOptions).isFirstPerson();
        }
        if (((Boolean) onlyPlayers.getValue()).booleanValue()) {
            return livingEntity instanceof PlayerEntity
                    && !((PlayerEntity) livingEntity).isSpectator();
        }
        LivingEntity livingEntity2 = livingEntity;
        return livingEntity2 instanceof PlayerEntity
                ? !((PlayerEntity) livingEntity).isSpectator()
                : (livingEntity2 instanceof AnimalEntity
                        ? true
                        : livingEntity2 instanceof MobEntity);
    }

    private final void releaseBuffers() {
        BufferAllocator bufferAllocator = quadAllocator;
        if (bufferAllocator != null) {
            bufferAllocator.close();
        }
        quadAllocator = null;
        BufferAllocator bufferAllocator2 = lineAllocator;
        if (bufferAllocator2 != null) {
            bufferAllocator2.close();
        }
        lineAllocator = null;
    }

    private static final boolean stripedGap$lambda$0() {
        return (Boolean) striped.getValue();
    }

    private final void clearState(ClientWorld clientWorld) {
        damageAnimations.clear();
        activeEntityIds.clear();
        trackedWorld = clientWorld;
    }

    private final Color selectedColor() {
        return (Boolean) useClientColor.getValue() != false && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) boxColor.getValue();
    }

    private static final void onRender3D$renderBoxes(
            ClientWorld clientWorld,
            DepthRender3DEvent depthRender3DEvent,
            Vec3d vec3d,
            Color color,
            VertexConsumer vertexConsumer,
            VertexConsumer vertexConsumer2) {
        Iterable iterable;
        Iterable iterable2 =
                (Boolean) onlyPlayers.getValue() != false
                        ? (Iterable) clientWorld.getPlayers()
                        : clientWorld.getEntities();
        Intrinsics.checkNotNull(iterable2);
        iterable2 = iterable = iterable2;
        boolean bl = false;
        for (Object t : iterable2) {
            Box box;
            Box box2;
            Vec3d vec3d2;
            LivingEntity livingEntity;
            Entity entity = (Entity) t;
            boolean bl2 = false;
            LivingEntity livingEntity2 =
                    entity instanceof LivingEntity ? (LivingEntity) entity : null;
            if (livingEntity2 == null || !INSTANCE.shouldRender(livingEntity = livingEntity2))
                continue;
            ((Collection) activeEntityIds).add(livingEntity.getId());
            Intrinsics.checkNotNullExpressionValue(
                    vec3d2 = livingEntity.getLerpedPos(depthRender3DEvent.getPartialTicks()),
                    "getPosition(...)");
            Intrinsics.checkNotNullExpressionValue(
                    box2 = livingEntity.getBoundingBox(), "getBoundingBox(...)");
            double d = vec3d2.x - livingEntity.getX() - vec3d.x;
            double d2 = vec3d2.y - livingEntity.getY() - vec3d.y;
            double d3 = vec3d2.z - livingEntity.getZ() - vec3d.z;
            boolean bl3 = false;
            Intrinsics.checkNotNullExpressionValue(box = box2.offset(d, d2, d3), "move(...)");
            BoxRenderer.draw$default(
                    BoxRenderer.INSTANCE,
                    depthRender3DEvent,
                    vertexConsumer,
                    vertexConsumer2,
                    box,
                    INSTANCE.resolveRenderColor(livingEntity, color),
                    (Boolean) filled.getValue(),
                    (Boolean) outlined.getValue(),
                    (Boolean) striped.getValue(),
                    ((Number) lineWidth.getValue()).floatValue(),
                    ((Number) stripedGap.getValue()).floatValue(),
                    0.0f,
                    1024,
                    null);
        }
    }

    private static final Unit _init_$lambda$1(boolean bl) {
        if (bl && ((Boolean) outlined.getValue()).booleanValue()) {
            outlined.set(false);
        }
        return Unit.INSTANCE;
    }

    @Subscribe
    public final void onRender3D(@NotNull DepthRender3DEvent depthRender3DEvent) {
        Intrinsics.checkNotNullParameter(depthRender3DEvent, "event");
        if (!this.isEnabled()) {
            return;
        }
        if (!(((Boolean) filled.getValue()).booleanValue()
                || ((Boolean) outlined.getValue()).booleanValue()
                || ((Boolean) striped.getValue()).booleanValue())) {
            return;
        }
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            return;
        }
        ClientWorld clientWorld2 = clientWorld;
        if (trackedWorld != clientWorld2) {
            this.clearState(clientWorld2);
        }
        GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNullExpressionValue(gameRenderer, "gameRenderer");
        Vec3d vec3d = EntityUtils.getPos(EntityUtils.getCamera(gameRenderer));
        Color color = this.selectedColor();
        activeEntityIds.clear();
        BufferAllocator bufferAllocator = this.obtainQuadAllocator();
        bufferAllocator.clear();
        VertexConsumerProvider.Immediate immediate =
                VertexConsumerProvider.immediate(bufferAllocator);
        Intrinsics.checkNotNullExpressionValue(immediate, "immediate(...)");
        VertexConsumerProvider.Immediate immediate2 = immediate;
        VertexConsumer vertexConsumer = immediate2.getBuffer(RainRenderLayers.getHitBoxQuad(true));
        Intrinsics.checkNotNullExpressionValue(vertexConsumer, "getBuffer(...)");
        VertexConsumer vertexConsumer2 = vertexConsumer;
        if (((Boolean) outlined.getValue()).booleanValue()) {
            BufferAllocator bufferAllocator2 = this.obtainLineAllocator();
            bufferAllocator2.clear();
            VertexConsumerProvider.Immediate immediate3 =
                    VertexConsumerProvider.immediate(bufferAllocator2);
            Intrinsics.checkNotNullExpressionValue(immediate3, "immediate(...)");
            VertexConsumerProvider.Immediate immediate4 = immediate3;
            VertexConsumer vertexConsumer3 =
                    immediate4.getBuffer(
                            RainRenderLayers.getDepthSafeHitBoxLine(
                                    ((Number) lineWidth.getValue()).floatValue()));
            Intrinsics.checkNotNullExpressionValue(vertexConsumer3, "getBuffer(...)");
            VertexConsumer vertexConsumer4 = vertexConsumer3;
            CustomHitBoxModule.onRender3D$renderBoxes(
                    clientWorld2,
                    depthRender3DEvent,
                    vec3d,
                    color,
                    vertexConsumer2,
                    vertexConsumer4);
            VertexConsumerProvider.Immediate immediate5 = immediate2;
            boolean bl = false;
            immediate5.draw();
            immediate5 = immediate4;
            bl = false;
            immediate5.draw();
        } else {
            CustomHitBoxModule.onRender3D$renderBoxes(
                    clientWorld2, depthRender3DEvent, vec3d, color, vertexConsumer2, null);
            VertexConsumerProvider.Immediate immediate6 = immediate2;
            boolean bl = false;
            immediate6.draw();
        }
        damageAnimations.keySet().retainAll((Collection) activeEntityIds);
    }

    private static final Unit _init_$lambda$0(boolean bl) {
        if (bl && ((Boolean) striped.getValue()).booleanValue()) {
            striped.set(false);
        }
        return Unit.INSTANCE;
    }

    @Override
    public void onEnable() {
        CustomHitBoxModule.clearState$default(this, null, 1, null);
    }

    private final BufferAllocator obtainLineAllocator() {
        BufferAllocator bufferAllocator = lineAllocator;
        if (bufferAllocator == null) {
            BufferAllocator bufferAllocator2;
            BufferAllocator bufferAllocator3 = bufferAllocator2 = new BufferAllocator(0x100000);
            boolean bl = false;
            lineAllocator = bufferAllocator3;
            bufferAllocator = bufferAllocator2;
        }
        return bufferAllocator;
    }

    public static /* synthetic */ void clearState$default(
            CustomHitBoxModule customHitBoxModule, ClientWorld clientWorld, int n, Object object) {
        if ((n & 1) != 0) {
            clientWorld = MinecraftAccess.getMc().world;
        }
        customHitBoxModule.clearState(clientWorld);
    }

    private final float updateDamageAnimation(LivingEntity livingEntity) {
        Object object;
        long l = System.currentTimeMillis();
        Map map = damageAnimations;
        Integer n = livingEntity.getId();
        boolean bl = false;
        Object v = map.get(n);
        if (v == null) {
            boolean bl2 = false;
            CustomHitBoxModuleDamageAnimation customHitBoxModuleDamageAnimation =
                    new CustomHitBoxModuleDamageAnimation(0.0f, l, 1, null);
            map.put(n, customHitBoxModuleDamageAnimation);
            object = customHitBoxModuleDamageAnimation;
        } else {
            object = v;
        }
        CustomHitBoxModuleDamageAnimation customHitBoxModuleDamageAnimation =
                (CustomHitBoxModuleDamageAnimation) object;
        float f =
                (float)
                                RangesKt.coerceAtLeast(
                                        l - customHitBoxModuleDamageAnimation.getLastUpdateAt(), 0L)
                        / 1000.0f;
        customHitBoxModuleDamageAnimation.setLastUpdateAt(l);
        float f2 = livingEntity.hurtTime > 0 || livingEntity.deathTime > 0 ? 1.0f : 0.0f;
        float f3 = f2 > customHitBoxModuleDamageAnimation.getProgress() ? 14.0f : 11.0f;
        float f4 = RangesKt.coerceIn(f * f3, 0.0f, 1.0f);
        customHitBoxModuleDamageAnimation.setProgress(
                customHitBoxModuleDamageAnimation.getProgress()
                        + (f2 - customHitBoxModuleDamageAnimation.getProgress()) * f4);
        float f5 = RangesKt.coerceIn(customHitBoxModuleDamageAnimation.getProgress(), 0.0f, 1.0f);
        if (f5 <= 0.001f && f2 <= 0.0f) {
            damageAnimations.remove(livingEntity.getId());
            return 0.0f;
        }
        return f5;
    }

    private final Color resolveRenderColor(LivingEntity livingEntity, Color color) {
        if (!((Boolean) damageEffect.getValue()).booleanValue()) {
            return color;
        }
        float f = this.updateDamageAnimation(livingEntity) * 0.78f;
        if (f <= 0.0f) {
            return color;
        }
        Color color2 = new Color(255, 0, 0, color.getAlpha());
        return RenderColors.INSTANCE.interpolateColor(color, color2, f);
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    @Override
    public void onDisable() {
        this.clearState(null);
        this.releaseBuffers();
    }

    static {
        INSTANCE = new CustomHitBoxModule();
        useClientColor =
                INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(CustomHitBoxModule::useClientColor$lambda$0);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        boxColor =
                INSTANCE.color("Цвет", color, "boxColor")
                        .setVisible(CustomHitBoxModule::boxColor$lambda$0);
        onlyPlayers = INSTANCE.booleanSetting("Только игроки", true, "onlyPlayers");
        damageEffect = INSTANCE.booleanSetting("Эффект урона", false, "damageEffect");
        filled = INSTANCE.booleanSetting("Заполнить", false, "filled");
        outlined = INSTANCE.booleanSetting("Обводка", true, "outlined");
        striped = INSTANCE.booleanSetting("Пунктирная обводка", false, "striped");
        lineWidth =
                INSTANCE.slider("Толщина", 1.0f, 1.0f, 3.5f, 0.1f, "lineWidth")
                        .setVisible(CustomHitBoxModule::lineWidth$lambda$0);
        stripedGap =
                INSTANCE.slider("Разрыв", 0.2f, 0.1f, 0.35f, 0.01f, "stripedGap")
                        .setVisible(CustomHitBoxModule::stripedGap$lambda$0);
        damageAnimations = new HashMap();
        activeEntityIds = new HashSet();
        outlined.onChange(CustomHitBoxModule::_init_$lambda$0);
        striped.onChange(CustomHitBoxModule::_init_$lambda$1);
    }

    private static final boolean lineWidth$lambda$0() {
        return (Boolean) outlined.getValue() != false || (Boolean) striped.getValue() != false;
    }

    private CustomHitBoxModule() {
        super(
                "CustomHitBox",
                ModuleCategories.getRENDER(),
                "Настройка визуала хитбокса",
                "ModuleCustomHitBox");
    }

    private static final boolean boxColor$lambda$0() {
        return (Boolean) useClientColor.getValue() == false
                || !InterfaceModule.INSTANCE.isEnabled();
    }
}
