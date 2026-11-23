package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;

public final class BlinkModuleBlinkSnapshotCompanion {
    private BlinkModuleBlinkSnapshotCompanion() {}

    @NotNull
    public final BlinkModuleBlinkSnapshot from(
            @NotNull PlayerEntity var1, @NotNull Vec3d var2, long var3) {
        Intrinsics.checkNotNullParameter(var1, "player");
        Intrinsics.checkNotNullParameter(var2, "position");
        return new BlinkModuleBlinkSnapshot(
                var3,
                var2,
                EntityUtils.getPitch((Entity) var1),
                EntityUtils.getBodyYaw((LivingEntity) var1),
                EntityUtils.getHeadYaw((LivingEntity) var1),
                var1.limbAnimator.getAnimationProgress(),
                var1.limbAnimator.getSpeed(),
                var1.isGliding());
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ BlinkModuleBlinkSnapshotCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
