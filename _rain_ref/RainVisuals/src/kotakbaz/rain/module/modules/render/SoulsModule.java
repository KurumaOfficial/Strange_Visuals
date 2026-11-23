package kotakbaz.rain.module.modules.render;

import com.mojang.authlib.GameProfile;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.EntitySubmitEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.TotemPopEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.state.AlphaOverride;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;

public final class SoulsModule extends ClientModule {
    private static final float RISE_HEIGHT = 1.8f;
    private static long lastHitAt;
    private static final long DURATION_MS = 1600L;
    @NotNull public static final SoulsModule INSTANCE;
    @NotNull private static final BooleanSetting onTotem;
    private static final int LIGHT = 0xF000F0;
    @NotNull private static final BooleanSetting onDeath;
    @Nullable private static PlayerEntity lastTarget;
    private static final float FADE_OUT_START = 0.62f;
    @NotNull private static final ArrayList<SoulsModuleSoul> souls;
    @NotNull private static final String HIDE_TEAM = "rain_soul_hidden";
    private static final float FADE_OUT_END = 0.94f;
    private static final float SPIN_DEGREES = 180.0f;
    private static final long LAST_HIT_WINDOW_MS = 3000L;
    private static final float GHOST_ALPHA_START = 0.65f;

    private final float easeOutCubic(float f) {
        float f2 = 1.0f - f;
        return 1.0f - f2 * f2 * f2;
    }

    @Override
    public void onDisable() {
        souls.clear();
        lastTarget = null;
        this.clearHideTeam();
        super.onDisable();
    }

    private final void syncPreviousRenderState(
            OtherClientPlayerEntity otherClientPlayerEntity,
            double d,
            double d2,
            double d3,
            float f) {
        otherClientPlayerEntity.lastX = d;
        otherClientPlayerEntity.lastY = d2;
        otherClientPlayerEntity.lastZ = d3;
        otherClientPlayerEntity.lastRenderX = d;
        otherClientPlayerEntity.lastRenderY = d2;
        otherClientPlayerEntity.lastRenderZ = d3;
        otherClientPlayerEntity.lastYaw = f;
        otherClientPlayerEntity.lastPitch = 0.0f;
        otherClientPlayerEntity.lastBodyYaw = f;
        otherClientPlayerEntity.lastHeadYaw = f;
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent playerUpdateEvent) {
        boolean bl;
        Intrinsics.checkNotNullParameter(playerUpdateEvent, "event");
        long l = System.currentTimeMillis();
        java.util.ArrayList recoveredPredicateReceiver_1 = souls;
        kotlin.jvm.functions.Function1<
                        kotakbaz.rain.module.modules.render.SoulsModuleSoul, java.lang.Boolean>
                recoveredPredicateFunction_1 =
                        recoveredPredicateArgument_1 ->
                                SoulsModule.onUpdate$lambda$0(l, recoveredPredicateArgument_1);
        recoveredPredicateReceiver_1.removeIf(
                arg_0 -> SoulsModule.onUpdate$lambda$1(recoveredPredicateFunction_1, arg_0));
        if (!((Boolean) onDeath.getValue()).booleanValue()
                || MinecraftAccess.getMc().player == null
                || MinecraftAccess.getMc().world == null) {
            return;
        }
        PlayerEntity playerEntity = lastTarget;
        if (playerEntity == null) {
            return;
        }
        PlayerEntity playerEntity2 = playerEntity;
        boolean bl2 = bl = !playerEntity2.isAlive() || playerEntity2.getHealth() <= 0.0f;
        if (bl && l - lastHitAt <= 3000L) {
            this.spawnSoul(playerEntity2);
            lastTarget = null;
        } else if (bl) {
            lastTarget = null;
        }
    }

    private static final void onEntitySubmit$lambda$0(
            EntityRenderManager entityRenderManager,
            EntityRenderState entityRenderState,
            EntitySubmitEvent entitySubmitEvent,
            Vec3d vec3d) {
        entityRenderManager.render(
                entityRenderState,
                entitySubmitEvent.getCameraState(),
                entityRenderState.x - vec3d.x,
                entityRenderState.y - vec3d.y,
                entityRenderState.z - vec3d.z,
                entitySubmitEvent.getMatrices(),
                entitySubmitEvent.getCollector());
    }

    private final void applyInitialGhostRotation(
            OtherClientPlayerEntity otherClientPlayerEntity, float f, float f2) {
        EntityUtils.setYaw(otherClientPlayerEntity, f);
        EntityUtils.setPitch(otherClientPlayerEntity, f2);
        EntityUtils.setHeadYaw(otherClientPlayerEntity, f);
        EntityUtils.setBodyYaw(otherClientPlayerEntity, f);
    }

    private final float smootherStep(float f) {
        return f * f * f * (f * (f * 6.0f - 15.0f) + 10.0f);
    }

    @Subscribe
    public final void onTotemPop(@NotNull TotemPopEvent totemPopEvent) {
        Intrinsics.checkNotNullParameter(totemPopEvent, "event");
        if (!((Boolean) onTotem.getValue()).booleanValue()
                || MinecraftAccess.getMc().world == null
                || MinecraftAccess.getMc().player == null) {
            return;
        }
        PlayerEntity playerEntity = totemPopEvent.getPlayer();
        if (Intrinsics.areEqual(playerEntity, MinecraftAccess.getMc().player)) {
            return;
        }
        this.spawnSoul(playerEntity);
    }

    private final void spawnSoul(PlayerEntity playerEntity) {
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            return;
        }
        ClientWorld clientWorld2 = clientWorld;
        long l = System.currentTimeMillis();
        GameProfile gameProfile = this.createGhostProfile(playerEntity, "rain_soul_" + l);
        OtherClientPlayerEntity otherClientPlayerEntity =
                new OtherClientPlayerEntity(clientWorld2, gameProfile);
        Vec3d vec3d =
                new Vec3d(playerEntity.getX(), playerEntity.getY() + 0.1, playerEntity.getZ());
        float f = EntityUtils.getYaw(playerEntity);
        float f2 = EntityUtils.getPitch(playerEntity);
        otherClientPlayerEntity.copyPositionAndRotation(playerEntity);
        this.applyInitialGhostRotation(otherClientPlayerEntity, f, f2);
        otherClientPlayerEntity.setVelocity(Vec3d.ZERO);
        otherClientPlayerEntity.setCustomName(null);
        otherClientPlayerEntity.setCustomNameVisible(false);
        otherClientPlayerEntity.setInvisible(false);
        String string = gameProfile.name();
        Intrinsics.checkNotNullExpressionValue(string, "name(...)");
        this.hideNameTag(string);
        souls.add(new SoulsModuleSoul(vec3d, l, otherClientPlayerEntity, f));
    }

    private final void hideNameTag(String string) {
        Object object;
        Object object2 = MinecraftAccess.getMc().world;
        if (object2 == null || (object2 = ((ClientWorld) object2).getScoreboard()) == null) {
            return;
        }
        Object object3 = object = object2;
        String string2 = HIDE_TEAM;
        boolean bl = false;
        Team team = ((Scoreboard) object3).getTeam(string2);
        if (team == null) {
            object3 = object;
            string2 = HIDE_TEAM;
            bl = false;
            Team team2 = ((Scoreboard) object3).addTeam(string2);
            team = team2;
            Intrinsics.checkNotNullExpressionValue(team2, "addPlayerTeam(...)");
        }
        Team team3 = team;
        Object object4 = team3;
        object3 = AbstractTeam.VisibilityRule.NEVER;
        boolean bl2 = false;
        ((Team) object4).setNameTagVisibilityRule((AbstractTeam.VisibilityRule) object3);
        object4 = object;
        object3 = string;
        Team team4 = team3;
        bl = false;
        ((Scoreboard) object4).addScoreHolderToTeam((String) object3, team4);
    }

    private final void clearHideTeam() {
        Object object;
        Object object2 = MinecraftAccess.getMc().world;
        if (object2 == null || (object2 = ((ClientWorld) object2).getScoreboard()) == null) {
            return;
        }
        Object object3 = object = object2;
        String string = HIDE_TEAM;
        boolean bl = false;
        Team team = ((Scoreboard) object3).getTeam(string);
        if (team == null) {
            return;
        }
        Team team2 = team;
        Object object4 = object;
        object3 = team2;
        boolean bl2 = false;
        ((Scoreboard) object4).removeTeam((Team) object3);
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkNotNullParameter(attackEvent, "event");
        if (!((Boolean) onDeath.getValue()).booleanValue()) {
            return;
        }
        Entity entity = attackEvent.getEntity();
        PlayerEntity playerEntity = entity instanceof PlayerEntity ? (PlayerEntity) entity : null;
        if (playerEntity == null) {
            return;
        }
        PlayerEntity playerEntity2 = playerEntity;
        if (Intrinsics.areEqual(playerEntity2, MinecraftAccess.getMc().player)) {
            return;
        }
        lastTarget = playerEntity2;
        lastHitAt = System.currentTimeMillis();
    }

    private final GameProfile createGhostProfile(PlayerEntity playerEntity, String string) {
        if (playerEntity instanceof AbstractClientPlayerEntity) {
            GameProfile gameProfile;
            GameProfile gameProfile2 = ((AbstractClientPlayerEntity) playerEntity).getGameProfile();
            Intrinsics.checkNotNullExpressionValue(gameProfile2, "getGameProfile(...)");
            GameProfile gameProfile3 = gameProfile2;
            GameProfile gameProfile4 = gameProfile = new GameProfile(gameProfile3.id(), string);
            boolean bl = false;
            SoulsModule soulsModule = INSTANCE;
            try {
                Object object = soulsModule;
                boolean bl2 = false;
                object =
                        InlineResult.constructor_impl(
                                gameProfile4.properties().putAll(gameProfile3.properties()));
            } catch (Throwable throwable) {
                Object object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            return gameProfile;
        }
        return new GameProfile(playerEntity.getUuid(), string);
    }

    private static final boolean onUpdate$lambda$1(Function1 function1, Object object) {
        return (Boolean) function1.invoke(object);
    }

    private final void updateGhostForRender(
            OtherClientPlayerEntity otherClientPlayerEntity,
            double d,
            double d2,
            double d3,
            float f) {
        Vec3d vec3d = new Vec3d(d, d2, d3);
        otherClientPlayerEntity.setPosition(vec3d);
        Entity entity = otherClientPlayerEntity;
        double d4 = d;
        double d5 = d2;
        double d6 = d3;
        boolean bl = false;
        entity.setPosition(d4, d5, d6);
        entity = otherClientPlayerEntity;
        d4 = d;
        d5 = d2;
        d6 = d3;
        float f2 = f;
        float f3 = 0.0f;
        boolean bl2 = false;
        entity.refreshPositionAndAngles(d4, d5, d6, f2, f3);
        entity = otherClientPlayerEntity;
        Vec3d vec3d2 = vec3d;
        float f4 = f;
        float f5 = 0.0f;
        boolean bl3 = false;
        entity.setLastPositionAndAngles(vec3d2, f4, f5);
        this.syncPreviousRenderState(otherClientPlayerEntity, d, d2, d3, f);
        EntityUtils.setYaw(otherClientPlayerEntity, f);
        EntityUtils.setPitch(otherClientPlayerEntity, 0.0f);
        EntityUtils.setHeadYaw(otherClientPlayerEntity, f);
        EntityUtils.setBodyYaw(otherClientPlayerEntity, f);
        otherClientPlayerEntity.setVelocity(Vec3d.ZERO);
        otherClientPlayerEntity.age = 0;
        otherClientPlayerEntity.hurtTime = 0;
        otherClientPlayerEntity.deathTime = 0;
        otherClientPlayerEntity.setMovementSpeed(0.0f);
        otherClientPlayerEntity.limbAnimator.reset();
        otherClientPlayerEntity.fallDistance = 0.0;
        otherClientPlayerEntity.setOnGround(true);
        otherClientPlayerEntity.setPose(EntityPose.STANDING);
        entity = otherClientPlayerEntity;
        boolean bl4 = true;
        boolean bl5 = false;
        entity.setSneaking(bl4);
        otherClientPlayerEntity.setSprinting(false);
        otherClientPlayerEntity.setSwimming(false);
        otherClientPlayerEntity.setInvisible(false);
        otherClientPlayerEntity.setCustomName(null);
        otherClientPlayerEntity.setCustomNameVisible(false);
    }

    @Subscribe
    public final void onEntitySubmit(@NotNull EntitySubmitEvent entitySubmitEvent) {
        Intrinsics.checkNotNullParameter(entitySubmitEvent, "event");
        if (MinecraftAccess.getMc().player == null
                || MinecraftAccess.getMc().world == null
                || souls.isEmpty()) {
            return;
        }
        EntityRenderManager entityRenderManager =
                MinecraftAccess.getMc().getEntityRenderDispatcher();
        Intrinsics.checkNotNullExpressionValue(
                entityRenderManager, "getEntityRenderDispatcher(...)");
        EntityRenderManager entityRenderManager2 = entityRenderManager;
        Vec3d vec3d = entitySubmitEvent.getCameraState().pos;
        Intrinsics.checkNotNullExpressionValue(vec3d, "pos");
        Vec3d vec3d2 = vec3d;
        long l = System.currentTimeMillis();
        Iterator<SoulsModuleSoul> iterator2 = souls.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator<SoulsModuleSoul> iterator3 = iterator2;
        while (iterator3.hasNext()) {
            EntityRenderState entityRenderState;
            SoulsModuleSoul soulsModuleSoul;
            java.lang.Object recoveredCheckedResult_1 = (java.lang.Object) iterator3.next();
            Intrinsics.checkNotNullExpressionValue(recoveredCheckedResult_1, "next(...)");
            soulsModuleSoul = (SoulsModuleSoul) recoveredCheckedResult_1;
            float f =
                    RangesKt.coerceIn(
                            (float) (l - soulsModuleSoul.getStartAt()) / (float) 1600L, 0.0f, 1.0f);
            if (f >= 1.0f) {
                iterator3.remove();
                continue;
            }
            float f2 = this.easeOutCubic(f);
            float f3 = this.soulAlpha(f);
            if (f3 <= 0.001f) continue;
            double d = soulsModuleSoul.getStartPos().x;
            double d2 = soulsModuleSoul.getStartPos().y + (double) (f2 * 1.8f);
            double d3 = soulsModuleSoul.getStartPos().z;
            float f4 = soulsModuleSoul.getBaseYaw() + 180.0f * f2;
            this.updateGhostForRender(soulsModuleSoul.getGhost(), d, d2, d3, f4);
            net.minecraft.client.render.entity.state.EntityRenderState recoveredCheckedResult_2 =
                    entityRenderManager2.getAndUpdateRenderState(
                            (Entity) (Object) soulsModuleSoul.getGhost(),
                            entitySubmitEvent.getPartialTicks());
            Intrinsics.checkNotNullExpressionValue(recoveredCheckedResult_2, "extractEntity(...)");
            entityRenderState = recoveredCheckedResult_2;
            this.prepareSoulRenderState(entityRenderState);
            AlphaOverride.withAlpha(
                    f3,
                    () ->
                            SoulsModule.onEntitySubmit$lambda$0(
                                    entityRenderManager2,
                                    entityRenderState,
                                    entitySubmitEvent,
                                    vec3d2));
        }
    }

    private SoulsModule() {
        super("Souls", ModuleCategories.getRENDER(), "Вылет души игрока", "SoulsModule");
    }

    private final float soulAlpha(float f) {
        float f2 = RangesKt.coerceIn((f - 0.62f) / 0.32f, 0.0f, 1.0f);
        return RangesKt.coerceIn(0.65f * (1.0f - this.smootherStep(f2)), 0.0f, 0.65f);
    }

    @Override
    public void onEnable() {
        souls.clear();
        lastTarget = null;
        this.clearHideTeam();
        super.onEnable();
    }

    private static final boolean onUpdate$lambda$0(long l, SoulsModuleSoul soulsModuleSoul) {
        Intrinsics.checkNotNullParameter(soulsModuleSoul, "it");
        return l - soulsModuleSoul.getStartAt() > 1800L;
    }

    private final void prepareSoulRenderState(EntityRenderState entityRenderState) {
        entityRenderState.light = 0xF000F0;
        entityRenderState.outlineColor = 0;
        entityRenderState.displayName = null;
        entityRenderState.nameLabelPos = null;
        entityRenderState.leashDatas = null;
        entityRenderState.shadowRadius = 0.0f;
        entityRenderState.shadowPieces.clear();
        entityRenderState.onFire = false;
        entityRenderState.invisible = true;
        if (entityRenderState instanceof LivingEntityRenderState) {
            ((LivingEntityRenderState) entityRenderState).invisibleToPlayer = false;
            ((LivingEntityRenderState) entityRenderState).hurt = false;
            ((LivingEntityRenderState) entityRenderState).deathTime = 0.0f;
        }
    }

    static {
        INSTANCE = new SoulsModule();
        onDeath = INSTANCE.booleanSetting("При смерти", true, "onDeath");
        onTotem = INSTANCE.booleanSetting("При прожиме тотема", true, "onTotem");
        souls = new ArrayList();
    }
}
