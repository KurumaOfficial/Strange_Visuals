package kotakbaz.rain.module.modules.player;

import com.mojang.authlib.GameProfile;

import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.TotemPopEvent;
import kotakbaz.rain.mixin.LivingEntityInvoker;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.TextSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public final class FakePlayerModule extends ClientModule {
    @NotNull public static final FakePlayerModule INSTANCE;
    @NotNull private static Vec3d lastPlayerPos;
    @NotNull private static final BooleanSetting copyInventory;
    @NotNull private static final TextSetting fakeName;
    private static final double CRYSTAL_EXPLOSION_POWER = 6.0;
    @NotNull private static final UUID PROFILE_UUID;
    private static final int FAKE_ENTITY_ID = -20481;
    @Nullable private static OtherClientPlayerEntity fakePlayer;
    private static final float LOW_COOLDOWN_DAMAGE = 1.0F;
    private static final int DEATH_DISABLE_TICKS = 10;
    @Nullable private static ClientWorld fakeWorld;
    private static final double TELEPORT_DISABLE_DISTANCE_SQUARED = 144.0;
    private static int deathTime;
    private static final float TOTEM_HEALTH = 10.0F;
    @Nullable private static ClientWorld lastPlayerWorld;
    private static final double TELEPORT_DISABLE_DISTANCE = 12.0;

    private final String configuredName() {
        String var1 = StringsKt.trim((String & CharSequence) fakeName.getValue()).toString();
        String var2 = var1;
        boolean var3 = false;
        String var10000 = ((CharSequence) var2).length() > 0 ? var1 : null;
        if (var10000 == null) {
            var10000 = "Rain";
        }

        return var10000;
    }

    private final void applyBuffs(OtherClientPlayerEntity var1) {
        var1.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 9999, 2));
        var1.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 9999, 4));
        var1.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 9999, 1));
    }

    private final double lerpBox(double var1, double var3, int var5, int var6) {
        if (var6 <= 1) {
            return (var1 + var3) * 0.5;
        }

        double var7 = (double) var5 / (var6 - 1);
        return var1 + (var3 - var1) * var7;
    }

    private final float calculateMeleeDamage(
            ClientPlayerEntity var1, OtherClientPlayerEntity var2, float var3) {
        float var4 = (float) var1.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
        var4 *= 0.2F + var3 * var3 * 0.8F;
        if (this.shouldPlayCriticalSound(var1)) {
            var4 *= 1.5F;
        }

        return RangesKt.coerceAtLeast(var4, 0.0F);
    }

    private final double calculateExposure(Vec3d var1, OtherClientPlayerEntity var2) {
        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 == null) {
            return 0.0;
        }

        ClientWorld var3 = var10000;
        Box var13 = var2.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(var13, "getBoundingBox(...)");
        Box var4 = var13;
        byte var5 = 3;
        int var6 = 0;
        int var7 = 0;

        for (int var8 = 0; var8 < var5; var8++) {
            for (int var9 = 0; var9 < var5; var9++) {
                for (int var10 = 0; var10 < var5; var10++) {
                    Vec3d var11 =
                            new Vec3d(
                                    this.lerpBox(var4.minX, var4.maxX, var8, var5),
                                    this.lerpBox(var4.minY, var4.maxY, var9, var5),
                                    this.lerpBox(var4.minZ, var4.maxZ, var10, var5));
                    BlockHitResult var14 =
                            var3.raycast(
                                    new RaycastContext(
                                            var11,
                                            var1,
                                            ShapeType.COLLIDER,
                                            FluidHandling.NONE,
                                            (Entity) var2));
                    Intrinsics.checkNotNullExpressionValue(var14, "clip(...)");
                    BlockHitResult var12 = var14;
                    if (var12.getType() == Type.MISS) {
                        var6++;
                    }

                    var7++;
                }
            }
        }

        return var7 == 0 ? 0.0 : (double) var6 / var7;
    }

    private final void removeFakePlayer() {
        if (fakePlayer != null) {
            OtherClientPlayerEntity var1 = fakePlayer;
            ClientWorld var2 = fakeWorld;
            if (var2 != null) {
                var2.removeEntity(var1.getId(), RemovalReason.DISCARDED);
            }

            var1.remove(RemovalReason.DISCARDED);
            fakePlayer = null;
            fakeWorld = null;
        }
    }

    private FakePlayerModule() {
        super(
                "FakePlayer",
                ModuleCategories.getPLAYER(),
                "Создание вашей визуальной копии",
                "FakePlayerModule");
    }

    public void onDisable() {
        this.removeFakePlayer();
        deathTime = 0;
        lastPlayerWorld = null;
        Vec3d var10000 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "ZERO");
        lastPlayerPos = var10000;
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        var client = MinecraftAccess.getMc();
        if (client.player == null || client.world == null || !client.player.isAlive()) {
            this.removeFakePlayer();
            lastPlayerPos = null;
            lastPlayerWorld = null;
            deathTime = 0;
            return;
        }
        Vec3d pos = client.player.getEntityPos();
        if ((lastPlayerWorld != null && lastPlayerWorld != client.world)
                || (lastPlayerPos != null
                        && lastPlayerPos.squaredDistanceTo(pos)
                                > TELEPORT_DISABLE_DISTANCE_SQUARED)) {
            this.setEnabled(false);
            return;
        }
        lastPlayerWorld = client.world;
        lastPlayerPos = pos;
        if (fakePlayer == null || fakeWorld != client.world || fakePlayer.isRemoved())
            this.spawnFakePlayer();
        if (fakePlayer != null && !fakePlayer.isAlive()) {
            if (++deathTime >= DEATH_DISABLE_TICKS) this.setEnabled(false);
        } else deathTime = 0;
    }

    private final boolean shouldPlayCriticalSound(ClientPlayerEntity var1) {
        if (var1.fallDistance > 0.0
                && !var1.isOnGround()
                && !EntityUtils.isClimbing((LivingEntity) var1)
                && !var1.isTouchingWater()
                && !var1.hasVehicle()
                && !var1.isSprinting()) {
            LivingEntity var2 = (LivingEntity) var1;
            RegistryEntry var10000 = StatusEffects.BLINDNESS;
            Intrinsics.checkNotNullExpressionValue(StatusEffects.BLINDNESS, "BLINDNESS");
            RegistryEntry var3 = var10000;
            boolean var4 = false;
            if (!var2.hasStatusEffect(var3)) {
                return true;
            }
        }

        return false;
    }

    private final float estimateExplosionDamage(Vec3d var1, OtherClientPlayerEntity var2) {
        if (MinecraftAccess.getMc().world == null) {
            return 0.0F;
        }

        double var4 = 12.0;
        double var6 = var1.distanceTo(EntityUtils.getPos((Entity) var2));
        if (var6 > var4) {
            return 0.0F;
        }

        double var8 = this.calculateExposure(var1, var2);
        if (var8 <= 0.0) {
            return 0.0F;
        }

        double var10 = RangesKt.coerceAtLeast(1.0 - var6 / var4, 0.0) * var8;
        float var12 = (float) ((var10 * var10 + var10) / 2.0 * 7.0 * var4 + 1.0);
        return RangesKt.coerceAtLeast(var12, 0.0F);
    }

    private final SoundEvent attackSound(ClientPlayerEntity var1, float var2) {
        SoundEvent var10000;
        if (this.shouldPlayCriticalSound(var1)) {
            var10000 = SoundEvents.ENTITY_PLAYER_ATTACK_CRIT;
            Intrinsics.checkNotNullExpressionValue(
                    SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, "PLAYER_ATTACK_CRIT");
        } else if (var1.isSprinting() && var2 >= 0.9F) {
            var10000 = SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK;
            Intrinsics.checkNotNullExpressionValue(
                    SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK, "PLAYER_ATTACK_KNOCKBACK");
        } else if (var2 >= 0.9F) {
            var10000 = SoundEvents.ENTITY_PLAYER_ATTACK_STRONG;
            Intrinsics.checkNotNullExpressionValue(
                    SoundEvents.ENTITY_PLAYER_ATTACK_STRONG, "PLAYER_ATTACK_STRONG");
        } else {
            var10000 = SoundEvents.ENTITY_PLAYER_ATTACK_WEAK;
            Intrinsics.checkNotNullExpressionValue(
                    SoundEvents.ENTITY_PLAYER_ATTACK_WEAK, "PLAYER_ATTACK_WEAK");
        }

        return var10000;
    }

    public void onEnable() {
        Vec3d var1;
        label11:
        {
            lastPlayerWorld = MinecraftAccess.getMc().world;
            ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
            if (var10000 != null) {
                var1 = EntityUtils.getPos((Entity) var10000);
                if (var1 != null) {
                    break label11;
                }
            }

            var1 = Vec3d.ZERO;
            Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "ZERO");
        }

        lastPlayerPos = var1;
        this.spawnFakePlayer();
    }

    private final void applySimulatedDamage(
            OtherClientPlayerEntity var1, float var2, DamageSource var3) {
        if (!(var2 <= 0.0F)) {
            float var4 = var1.getHealth() + var1.getAbsorptionAmount() - var2;
            this.applyLocalHurtFeedback(var1, var3);
            if (var4 > 0.0F) {
                var1.setHealth(var4);
            } else {
                if (var1.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                    var1.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
                    var1.setHealth(10.0F);
                    ClientWorld var10000 = MinecraftAccess.getMc().world;
                    if (var10000 != null) {
                        var10000.playSoundFromEntityClient(
                                (Entity) var1,
                                SoundEvents.ITEM_TOTEM_USE,
                                SoundCategory.PLAYERS,
                                1.0F,
                                1.0F);
                    }

                    EventBus.INSTANCE.post(new TotemPopEvent((PlayerEntity) var1));
                } else {
                    var1.setHealth(0.0F);
                    var1.deathTime = 1;
                }
            }
        }
    }

    private final void spawnFakePlayer() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var1 = var10000;
            ClientWorld var7 = MinecraftAccess.getMc().world;
            if (var7 != null) {
                ClientWorld var2 = var7;
                this.removeFakePlayer();
                OtherClientPlayerEntity var3 =
                        new OtherClientPlayerEntity(
                                var2, new GameProfile(PROFILE_UUID, this.configuredName()));
                var3.setId(-20481);
                var3.copyPositionAndRotation((Entity) var1);
                EntityUtils.setYaw((Entity) var3, EntityUtils.getYaw((Entity) var1));
                EntityUtils.setPitch((Entity) var3, EntityUtils.getPitch((Entity) var1));
                EntityUtils.setHeadYaw(
                        (LivingEntity) var3, EntityUtils.getHeadYaw((LivingEntity) var1));
                EntityUtils.setBodyYaw(
                        (LivingEntity) var3, EntityUtils.getBodyYaw((LivingEntity) var1));
                var3.setVelocity(Vec3d.ZERO);
                var3.setOnGround(var1.isOnGround());
                var3.setPose(var1.getPose());
                LivingEntity var4 = (LivingEntity) var3;
                boolean var5 = var1.isSneaking();
                boolean var6 = false;
                var4.setSneaking(var5);
                var3.setSprinting(var1.isSprinting());
                var3.setSwimming(var1.isSwimming());
                var3.setInvisible(false);
                var3.setHealth(var3.getMaxHealth());
                var3.hurtTime = 0;
                var3.deathTime = 0;
                if ((Boolean) copyInventory.getValue()) {
                    this.copyInventory(var3, var1);
                }

                var3.setStackInHand(
                        Hand.OFF_HAND, new ItemStack((ItemConvertible) Items.TOTEM_OF_UNDYING));
                var2.addEntity((Entity) var3);
                this.applyBuffs(var3);
                fakeWorld = var2;
                fakePlayer = var3;
                deathTime = 0;
            }
        }
    }

    private final void playAttackFeedback(ClientWorld var1, ClientPlayerEntity var2, float var3) {
        SoundEvent var4 = this.attackSound(var2, var3);
        var1.playSoundFromEntityClient((Entity) var2, var4, SoundCategory.PLAYERS, 1.0F, 1.0F);
    }

    private final void copyInventory(OtherClientPlayerEntity var1, ClientPlayerEntity var2) {
        var1.setStackInHand(Hand.MAIN_HAND, var2.getMainHandStack().copy());
        var1.setStackInHand(Hand.OFF_HAND, var2.getOffHandStack().copy());
        var1.getInventory().setStack(36, var2.getInventory().getStack(36).copy());
        var1.getInventory().setStack(37, var2.getInventory().getStack(37).copy());
        var1.getInventory().setStack(38, var2.getInventory().getStack(38).copy());
        var1.getInventory().setStack(39, var2.getInventory().getStack(39).copy());
    }

    private final void applyLocalHurtFeedback(OtherClientPlayerEntity var1, DamageSource var2) {
        var1.hurtTime = 10;
        ClientPlayerEntity var10001 = MinecraftAccess.getMc().player;
        var1.animateDamage(
                var10001 != null
                        ? EntityUtils.getYaw((Entity) var10001)
                        : EntityUtils.getYaw((Entity) var1));
        Intrinsics.checkNotNull(
                var1,
                "null cannot be cast to non-null type kotakbaz.rain.mixin.LivingEntityInvoker");
        ((LivingEntityInvoker) var1).rain$playHurtSound(var2);
    }

    public final boolean isFakePlayer(@Nullable Entity var1) {
        if (fakePlayer == null) {
            return false;
        }

        OtherClientPlayerEntity var2 = fakePlayer;
        return var1 != null && var1.getId() == var2.getId();
    }

    public final void handleExplosion(@NotNull ExplosionS2CPacket var1) {
        Intrinsics.checkNotNullParameter(var1, "packet");
        if (this.isEnabled()) {
            if (fakePlayer != null) {
                OtherClientPlayerEntity var2 = fakePlayer;
                ClientWorld var10000 = MinecraftAccess.getMc().world;
                if (var10000 != null) {
                    ClientWorld var3 = var10000;
                    if (var2.hurtTime == 0) {
                        Vec3d var10001 = var1.center();
                        Intrinsics.checkNotNullExpressionValue(var10001, "center(...)");
                        float var4 = this.estimateExplosionDamage(var10001, var2);
                        if (!(var4 <= 0.0F)) {
                            DamageSource var10003 = var3.getDamageSources().generic();
                            Intrinsics.checkNotNullExpressionValue(var10003, "generic(...)");
                            this.applySimulatedDamage(var2, var4, var10003);
                        }
                    }
                }
            }
        }
    }

    public final boolean handleAttack(@NotNull Entity var1) {
        Intrinsics.checkNotNullParameter(var1, "target");
        if (!this.isEnabled()) {
            return false;
        }

        if (fakePlayer == null) {
            return false;
        }

        OtherClientPlayerEntity var2 = fakePlayer;
        if (var1.getId() != var2.getId()) {
            return false;
        }

        if (var2.hurtTime != 0) {
            return true;
        }

        ClientWorld var10000 = MinecraftAccess.getMc().world;
        if (var10000 == null) {
            return true;
        }

        ClientWorld var3 = var10000;
        ClientPlayerEntity var8 = MinecraftAccess.getMc().player;
        if (var8 == null) {
            return true;
        }

        ClientPlayerEntity var4 = var8;
        float var5 = var4.getAttackCooldownProgress(0.5F);
        this.playAttackFeedback(var3, var4, var5);
        DamageSource var9 = var4.getDamageSources().playerAttack((PlayerEntity) var4);
        Intrinsics.checkNotNullExpressionValue(var9, "playerAttack(...)");
        DamageSource var6 = var9;
        float var7 = var5 >= 0.85F ? this.calculateMeleeDamage(var4, var2, var5) : 1.0F;
        this.applySimulatedDamage(var2, var7, var6);
        var4.resetTicksSince();
        EventBus.INSTANCE.post(new AttackEvent((Entity) var2));
        return true;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$onUpdate$1_3d1637ff() {
        return "event";
    }

    static {
        UUID var10000 = UUID.fromString("66123666-6666-6666-6666-666666666600");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromString(...)");
        INSTANCE = new FakePlayerModule();
        PROFILE_UUID = var10000;
        Vec3d var0 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(Vec3d.ZERO, "ZERO");
        copyInventory = INSTANCE.booleanSetting("Копия инвентаря", false, "copyInventory");
        fakeName = INSTANCE.text("Никнейм", "Бровик", 32, "fakeName");
        lastPlayerPos = var0;
    }
}
