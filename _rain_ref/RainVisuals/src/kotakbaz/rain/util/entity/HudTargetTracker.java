package kotakbaz.rain.util.entity;

import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HudTargetTracker {
    @NotNull public static final HudTargetTracker INSTANCE;
    private static final long HOLD_MILLIS = 3000L;
    private static final long LIVE_TARGET_MILLIS = 100L;
    @Nullable private static PlayerEntity currentTarget;
    private static long lastSeenAt;

    @Nullable
    public final PlayerEntity currentTarget() {
        if (currentTarget == null) {
            return null;
        } else {
            PlayerEntity var1 = currentTarget;
            if (!this.isUsableTarget(var1)) {
                return null;
            } else {
                return System.currentTimeMillis() - lastSeenAt > 3000L ? null : var1;
            }
        }
    }

    public final void update() {
        PlayerEntity var1 = this.hoveredPlayer();
        long var2 = System.currentTimeMillis();
        if (var1 != null) {
            currentTarget = var1;
            lastSeenAt = var2;
        } else {
            boolean var10000;
            if (currentTarget != null) {
                PlayerEntity var4 = currentTarget;
                boolean var5 = false;
                var10000 = this.isUsableTarget(var4);
            } else {
                var10000 = false;
            }

            if (!var10000 && var2 - lastSeenAt > 3000L) {
                currentTarget = null;
            }
        }
    }

    public final void track(@NotNull PlayerEntity var1) {
        Intrinsics.checkNotNullParameter(var1, "player");
        if (this.isUsableTarget(var1)) {
            currentTarget = var1;
            lastSeenAt = System.currentTimeMillis();
        }
    }

    @Nullable
    public final PlayerEntity hoveredTarget() {
        return this.hoveredPlayer();
    }

    @Nullable
    public final PlayerEntity liveTarget() {
        if (currentTarget == null) {
            return null;
        } else {
            PlayerEntity var1 = currentTarget;
            if (!this.isUsableTarget(var1)) {
                return null;
            } else {
                return System.currentTimeMillis() - lastSeenAt > 100L ? null : var1;
            }
        }
    }

    private HudTargetTracker() {}

    private final PlayerEntity hoveredPlayer() {
        HitResult var3 = MinecraftAccess.getMc().crosshairTarget;
        EntityHitResult var10000 = var3 instanceof EntityHitResult ? (EntityHitResult) var3 : null;
        if ((var3 instanceof EntityHitResult ? (EntityHitResult) var3 : null) == null) {
            return null;
        }

        EntityHitResult var1 = var10000;
        Entity var4 = var1.getEntity();
        PlayerEntity var8 = var4 instanceof PlayerEntity ? (PlayerEntity) var4 : null;
        if ((var4 instanceof PlayerEntity ? (PlayerEntity) var4 : null) == null) {
            return null;
        }

        PlayerEntity var2 = var8;
        if (Intrinsics.areEqual(var2, MinecraftAccess.getMc().player)) {
            return null;
        }

        PlayerEntity var6 = var2;
        PlayerEntity var7 = var6;
        boolean var5 = false;
        return this.isUsableTarget(var7) ? var6 : null;
    }

    private final boolean isUsableTarget(PlayerEntity var1) {
        return !var1.isRemoved() && var1.isAlive();
    }

    static {
        INSTANCE = new HudTargetTracker();
    }
}
