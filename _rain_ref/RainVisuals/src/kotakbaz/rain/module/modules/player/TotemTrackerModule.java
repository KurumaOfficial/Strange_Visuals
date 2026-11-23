package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.event.impl.TotemPopEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.NotifyModule;
import kotakbaz.rain.module.modules.hud.NotifyModuleMessageSegment;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;
import kotakbaz.rain.util.entity.HudTargetTracker;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.UUID;

public final class TotemTrackerModule extends ClientModule {
    @NotNull public static final TotemTrackerModule INSTANCE;
    @NotNull private static final Color regularColor;
    @NotNull private static final Color enchantedColor;
    @Nullable private static Boolean cachedTotemEnchanted;
    @Nullable private static UUID cachedTargetId;

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        HudTargetTracker.INSTANCE.update();
        if (var1.getEntity() instanceof PlayerEntity player && this.isUsableTarget(player))
            this.cacheTarget(player);
        else this.syncCachedTargetState();
    }

    private final void cacheTarget(PlayerEntity playerEntity) {
        block1:
        {
            if (!Intrinsics.areEqual(cachedTargetId, playerEntity.getUuid())) {
                cachedTargetId = playerEntity.getUuid();
                cachedTotemEnchanted = null;
            }
            ItemStack itemStack = this.heldTotem(playerEntity);
            if (itemStack == null) break block1;
            ItemStack itemStack2 = itemStack;
            boolean bl = false;
            cachedTotemEnchanted = itemStack2.hasGlint();
        }
    }

    @Override
    public void onDisable() {
        this.resetCache();
    }

    private final ItemStack heldTotem(PlayerEntity playerEntity) {
        if (EntityUtils.getMainHandStack(playerEntity).isOf(Items.TOTEM_OF_UNDYING)) {
            return EntityUtils.getMainHandStack(playerEntity);
        }
        if (EntityUtils.getOffHandStack(playerEntity).isOf(Items.TOTEM_OF_UNDYING)) {
            return EntityUtils.getOffHandStack(playerEntity);
        }
        return null;
    }

    @Override
    public void onEnable() {
        this.resetCache();
    }

    private final boolean isUsableTarget(PlayerEntity playerEntity) {
        return !Intrinsics.areEqual(playerEntity, MinecraftAccess.getMc().player)
                && !playerEntity.isRemoved()
                && playerEntity.isAlive()
                && !playerEntity.isInvisible()
                && !FakePlayerModule.INSTANCE.isFakePlayer(playerEntity);
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        HudTargetTracker.INSTANCE.update();
        this.syncCachedTargetState();
    }

    private final void syncCachedTargetState() {
        PlayerEntity playerEntity = this.activeTarget();
        if (playerEntity == null) {
            this.resetCache();
            return;
        }
        this.cacheTarget(playerEntity);
    }

    private TotemTrackerModule() {
        super(
                "TotemTracker",
                ModuleCategories.getPLAYER(),
                "Информация о сносе тотема противнику",
                "TotemTrackerModule");
    }

    @Subscribe
    public final void onTotemPop(@NotNull TotemPopEvent totemPopEvent) {
        boolean bl;
        Intrinsics.checkNotNullParameter(totemPopEvent, "event");
        HudTargetTracker.INSTANCE.update();
        this.syncCachedTargetState();
        PlayerEntity playerEntity = this.activeTarget();
        if (playerEntity == null) {
            return;
        }
        PlayerEntity playerEntity2 = playerEntity;
        PlayerEntity playerEntity3 = totemPopEvent.getPlayer();
        if (!Intrinsics.areEqual(playerEntity3.getUuid(), playerEntity2.getUuid())) {
            return;
        }
        Boolean bl2 = cachedTotemEnchanted;
        if (bl2 != null) {
            bl = bl2;
        } else {
            ItemStack itemStack = this.heldTotem(playerEntity3);
            Boolean bl3 = itemStack != null ? Boolean.valueOf(itemStack.hasGlint()) : null;
            bl = bl3 != null ? bl3 : false;
        }
        boolean bl4 = bl;
        NotifyModuleMessageSegment[] notifyModuleMessageSegmentArray =
                new NotifyModuleMessageSegment[] {
                    new NotifyModuleMessageSegment("Вы снесли ", null, false, 6, null),
                    new NotifyModuleMessageSegment(
                            bl4 ? "зачарованый" : "обычный",
                            bl4 ? enchantedColor : regularColor,
                            false,
                            4,
                            null),
                    new NotifyModuleMessageSegment(
                            " тотем игроку " + playerEntity3.getGameProfile().name() + "!",
                            null,
                            false,
                            6,
                            null)
                };
        NotifyModule.INSTANCE.showMessage(
                this, "q", CollectionsKt.listOf(notifyModuleMessageSegmentArray));
    }

    private final void resetCache() {
        cachedTargetId = null;
        cachedTotemEnchanted = null;
    }

    private final PlayerEntity activeTarget() {
        PlayerEntity playerEntity;
        PlayerEntity playerEntity2;
        PlayerEntity playerEntity3 = HudTargetTracker.INSTANCE.currentTarget();
        if (playerEntity3 == null) {
            return null;
        }
        PlayerEntity playerEntity4 = playerEntity2 = (playerEntity = playerEntity3);
        boolean bl = false;
        return this.isUsableTarget(playerEntity4) ? playerEntity2 : null;
    }

    public static /* synthetic */ String lamda$onAttack$1_5b5b9038() {
        return "event";
    }

    public static /* synthetic */ String lamda$onUpdate$1_33dcbbfa() {
        return "event";
    }

    static {
        INSTANCE = new TotemTrackerModule();
        enchantedColor = new Color(85, 255, 85);
        regularColor = new Color(255, 85, 85);
    }
}
