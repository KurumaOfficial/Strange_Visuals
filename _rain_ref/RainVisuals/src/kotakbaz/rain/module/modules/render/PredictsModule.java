package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.render.predicts.ProjectileLaunch;
import kotakbaz.rain.render.entity.ProjectilePhysics;
import kotakbaz.rain.render.entity.TrajectoryPredictor;
import kotakbaz.rain.render.entity.TrajectoryRenderer;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class PredictsModule extends ClientModule {
    @NotNull private static final BooleanSetting crossbow;
    @NotNull private static final BooleanSetting enderPearl;
    @NotNull private static final BooleanSetting trident;
    @NotNull private static Vec3d previousMovement;
    private static int lastMotionTick;
    private static final float TRIDENT_CHARGE_TICKS = 10.0f;
    @Nullable private static PlayerEntity trackedMotionPlayer;
    private static final float MARKER_SIZE = 0.25f;
    @NotNull private static Vec3d currentMovement;
    @NotNull private static final BooleanSetting bow;
    private static final float LINE_WIDTH = 2.0f;
    private static final float BOW_CHARGE_TICKS = 20.0f;
    private static final float MIN_BOW_POWER = 0.1f;
    private static final double CROSSHAIR_START_DISTANCE = 0.15;
    @NotNull public static final PredictsModule INSTANCE;
    private static final double BOW_MAX_SPEED = 3.0;

    private final Vec3d smoothShooterMovement(PlayerEntity playerEntity, float f) {
        int n;
        int n2;
        Vec3d vec3d;
        block5:
        {
            block4:
            {
                vec3d = this.sampleShooterMovement(playerEntity);
                n2 = playerEntity.age;
                n = n2 - lastMotionTick;
                if (trackedMotionPlayer != playerEntity || lastMotionTick < 0) break block4;
                if (0 <= n ? n < 2 : false) break block5;
            }
            trackedMotionPlayer = playerEntity;
            lastMotionTick = n2;
            previousMovement = vec3d;
            currentMovement = vec3d;
            return vec3d;
        }
        if (n == 1) {
            previousMovement = currentMovement;
            currentMovement = vec3d;
            lastMotionTick = n2;
        }
        double d = RangesKt.coerceIn(f, 0.0f, 1.0f);
        Vec3d vec3d2 = previousMovement.add(currentMovement.subtract(previousMovement).multiply(d));
        Intrinsics.checkNotNullExpressionValue(vec3d2, "add(...)");
        return vec3d2;
    }

    @Override
    public void onDisable() {
        this.resetMotionSmoothing();
    }

    private PredictsModule() {
        super(
                "Predicts",
                ModuleCategories.getRENDER(),
                "Отображение траектории предметов",
                "PredictsModule");
    }

    private final float bowPower(PlayerEntity playerEntity, float f) {
        float f2 = playerEntity.getItemUseTime(f) / 20.0f;
        return RangesKt.coerceIn((f2 * f2 + f2 * 2.0f) / 3.0f, 0.0f, 1.0f);
    }

    private final float previewAlpha(
            PlayerEntity playerEntity, PredictsModuleHeldWeapon predictsModuleHeldWeapon, float f) {
        float f2;
        switch (PredictsModuleSwitchTable.$EnumSwitchMapping$0[
                predictsModuleHeldWeapon.getProjectile().ordinal()]) {
            case 1:
                {
                    if (!playerEntity.isUsingItem()
                            || !playerEntity.getActiveItem().isOf(Items.TRIDENT)) {
                        return 0.0f;
                    }
                    float f3 =
                            RangesKt.coerceIn(playerEntity.getItemUseTime(f) / 10.0f, 0.0f, 1.0f);
                    f2 = f3 * f3 * (3.0f - 2.0f * f3);
                    break;
                }
            case 2:
                {
                    if (!playerEntity.isUsingItem()
                            || !playerEntity.getActiveItem().isOf(Items.BOW)) {
                        return 0.0f;
                    }
                    if (this.bowPower(playerEntity, f) >= 0.1f) {
                        f2 = 1.0f;
                        break;
                    }
                    f2 = 0.0f;
                    break;
                }
            default:
                {
                    f2 = 1.0f;
                }
        }
        return f2;
    }

    private final PredictsModuleHeldWeapon resolveWeapon(ItemStack itemStack) {
        return (Boolean) crossbow.getValue() != false && itemStack.isOf(Items.CROSSBOW)
                ? new PredictsModuleHeldWeapon(itemStack, ProjectilePhysics.CROSSBOW_ARROW)
                : ((Boolean) bow.getValue() != false && itemStack.isOf(Items.BOW)
                        ? new PredictsModuleHeldWeapon(itemStack, ProjectilePhysics.BOW_ARROW)
                        : ((Boolean) enderPearl.getValue() != false
                                        && itemStack.isOf(Items.ENDER_PEARL)
                                ? new PredictsModuleHeldWeapon(
                                        itemStack, ProjectilePhysics.ENDER_PEARL)
                                : ((Boolean) trident.getValue() != false
                                                && itemStack.isOf(Items.TRIDENT)
                                        ? new PredictsModuleHeldWeapon(
                                                itemStack, ProjectilePhysics.TRIDENT)
                                        : null)));
    }

    private final PredictsModuleHeldWeapon findHeldWeapon(PlayerEntity playerEntity) {
        PredictsModuleHeldWeapon predictsModuleHeldWeapon;
        if (playerEntity.isUsingItem()) {
            ItemStack itemStack = playerEntity.getActiveItem();
            Intrinsics.checkNotNullExpressionValue(itemStack, "getUseItem(...)");
            predictsModuleHeldWeapon = this.resolveWeapon(itemStack);
            if (predictsModuleHeldWeapon != null) {
                PredictsModuleHeldWeapon predictsModuleHeldWeapon2 = predictsModuleHeldWeapon;
                boolean bl = false;
                return predictsModuleHeldWeapon2;
            }
        }
        ItemStack itemStack = playerEntity.getMainHandStack();
        Intrinsics.checkNotNullExpressionValue(itemStack, "getMainHandItem(...)");
        PredictsModuleHeldWeapon predictsModuleHeldWeapon3 =
                predictsModuleHeldWeapon = this.resolveWeapon(itemStack);
        if (predictsModuleHeldWeapon3 != null) {
            return predictsModuleHeldWeapon3;
        }
        ItemStack itemStack2 = playerEntity.getOffHandStack();
        Intrinsics.checkNotNullExpressionValue(itemStack2, "getOffhandItem(...)");
        return this.resolveWeapon(itemStack2);
    }

    @Subscribe
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkNotNullParameter(render3DEvent, "event");
        if (!this.isEnabled()) {
            return;
        }
        GameOptions gameOptions = MinecraftAccess.getMc().options;
        Intrinsics.checkNotNullExpressionValue(gameOptions, "options");
        if (!EntityUtils.getPerspective(gameOptions).isFirstPerson()) {
            return;
        }
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            return;
        }
        ClientWorld clientWorld2 = clientWorld;
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        PredictsModuleHeldWeapon predictsModuleHeldWeapon =
                this.findHeldWeapon(clientPlayerEntity2);
        if (predictsModuleHeldWeapon == null) {
            return;
        }
        PredictsModuleHeldWeapon predictsModuleHeldWeapon2 = predictsModuleHeldWeapon;
        float f =
                this.previewAlpha(
                        clientPlayerEntity2,
                        predictsModuleHeldWeapon2,
                        render3DEvent.getPartialTicks());
        if (f <= 0.0f) {
            return;
        }
        Vec3d vec3d = MinecraftAccess.getMc().gameRenderer.getCamera().getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, "position(...)");
        Vec3d vec3d2 = vec3d;
        List<ProjectileLaunch> list =
                this.createLaunches(
                        clientPlayerEntity2,
                        predictsModuleHeldWeapon2,
                        vec3d2,
                        render3DEvent.getPartialTicks());
        if (list.isEmpty()) {
            return;
        }
        Iterable iterable = list;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        boolean bl2 = false;
        for (Object t : iterable2) {
            ProjectileLaunch projectileLaunch = (ProjectileLaunch) t;
            Collection collection2 = collection;
            boolean bl3 = false;
            collection2.add(
                    TrajectoryPredictor.INSTANCE.predict(
                            clientWorld2, clientPlayerEntity2, projectileLaunch));
        }
        List list2 = (List) collection;
        TrajectoryRenderer.INSTANCE.render(render3DEvent, vec3d2, list2, 2.0f, 0.25f, f);
    }

    private final void resetMotionSmoothing() {
        trackedMotionPlayer = null;
        lastMotionTick = -1;
        Vec3d vec3d = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(vec3d, "ZERO");
        previousMovement = vec3d;
        Vec3d vec3d2 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(vec3d2, "ZERO");
        currentMovement = vec3d2;
    }

    @Override
    public void onEnable() {
        this.resetMotionSmoothing();
    }

    private final List<ProjectileLaunch> createLaunches(
            PlayerEntity playerEntity,
            PredictsModuleHeldWeapon predictsModuleHeldWeapon,
            Vec3d vec3d,
            float f) {
        boolean bl;
        Vec3d vec3d2;
        Vec3d vec3d3;
        block11:
        {
            if (predictsModuleHeldWeapon.getProjectile() == ProjectilePhysics.TRIDENT
                    && EnchantmentHelper.getTridentSpinAttackStrength(
                                    predictsModuleHeldWeapon.getStack(), playerEntity)
                            > 0.0f) {
                return CollectionsKt.emptyList();
            }
            Vec3d vec3d4 = playerEntity.getRotationVec(f).normalize();
            Intrinsics.checkNotNullExpressionValue(vec3d4, "normalize(...)");
            vec3d3 = vec3d4;
            Vec3d vec3d5 = vec3d.add(vec3d3.multiply(0.15));
            Intrinsics.checkNotNullExpressionValue(vec3d5, "add(...)");
            vec3d2 = vec3d5;
            if (predictsModuleHeldWeapon.getProjectile() == ProjectilePhysics.TRIDENT
                    || predictsModuleHeldWeapon.getProjectile() == ProjectilePhysics.ENDER_PEARL) {
                return CollectionsKt.listOf(
                        new ProjectileLaunch(
                                vec3d2,
                                vec3d3,
                                predictsModuleHeldWeapon.getProjectile(),
                                0.0,
                                this.smoothShooterMovement(playerEntity, f),
                                8,
                                null));
            }
            if (predictsModuleHeldWeapon.getProjectile() == ProjectilePhysics.BOW_ARROW) {
                if (!playerEntity.isUsingItem() || !playerEntity.getActiveItem().isOf(Items.BOW)) {
                    return CollectionsKt.emptyList();
                }
                float f2 = this.bowPower(playerEntity, f);
                if (f2 < 0.1f) {
                    return CollectionsKt.emptyList();
                }
                return CollectionsKt.listOf(
                        new ProjectileLaunch(
                                vec3d2,
                                vec3d3,
                                predictsModuleHeldWeapon.getProjectile(),
                                3.0 * (double) f2,
                                this.smoothShooterMovement(playerEntity, f)));
            }
            if (!CrossbowItem.isCharged(predictsModuleHeldWeapon.getStack())) {
                return CollectionsKt.emptyList();
            }
            ChargedProjectilesComponent chargedProjectilesComponent =
                    predictsModuleHeldWeapon
                            .getStack()
                            .getOrDefault(
                                    DataComponentTypes.CHARGED_PROJECTILES,
                                    ChargedProjectilesComponent.DEFAULT);
            Intrinsics.checkNotNullExpressionValue(
                    chargedProjectilesComponent, "getOrDefault(...)");
            ChargedProjectilesComponent chargedProjectilesComponent2 = chargedProjectilesComponent;
            if (chargedProjectilesComponent2.contains(Items.FIREWORK_ROCKET)) {
                return CollectionsKt.emptyList();
            }
            List<ItemStack> list = chargedProjectilesComponent2.getProjectiles();
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            Iterable iterable = list;
            boolean bl2 = false;
            if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
                bl = true;
            } else {
                for (Object t : iterable) {
                    ItemStack itemStack = (ItemStack) t;
                    boolean bl3 = false;
                    if (!(!itemStack.isEmpty())) continue;
                    bl = false;
                    break block11;
                }
                bl = true;
            }
        }
        if (bl) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf(
                new ProjectileLaunch(
                        vec3d2,
                        vec3d3,
                        predictsModuleHeldWeapon.getProjectile(),
                        0.0,
                        null,
                        24,
                        null));
    }

    private final Vec3d sampleShooterMovement(PlayerEntity playerEntity) {
        Vec3d vec3d = playerEntity.getMovement();
        Intrinsics.checkNotNullExpressionValue(vec3d, "getKnownMovement(...)");
        Vec3d vec3d2 = vec3d;
        return new Vec3d(vec3d2.x, playerEntity.isOnGround() ? 0.0 : vec3d2.y, vec3d2.z);
    }

    static {
        INSTANCE = new PredictsModule();
        crossbow = INSTANCE.booleanSetting("Арбалет", true, "crossbow");
        bow = INSTANCE.booleanSetting("Лук", true, "bow");
        enderPearl = INSTANCE.booleanSetting("Эндер-перл", true, "enderPearl");
        trident = INSTANCE.booleanSetting("Трезубец", true, "trident");
        lastMotionTick = -1;
        Vec3d vec3d = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(vec3d, "ZERO");
        previousMovement = vec3d;
        Vec3d vec3d2 = Vec3d.ZERO;
        Intrinsics.checkNotNullExpressionValue(vec3d2, "ZERO");
        currentMovement = vec3d2;
    }
}
