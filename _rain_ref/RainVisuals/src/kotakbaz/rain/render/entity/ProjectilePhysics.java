package kotakbaz.rain.render.entity;

import kotlin.enums.EnumEntries;

import org.jetbrains.annotations.NotNull;

public enum ProjectilePhysics {
    CROSSBOW_ARROW(3.15, 0.05, 0.99, 0.6, false),
    BOW_ARROW(3.0, 0.05, 0.99, 0.6, true),
    ENDER_PEARL(1.5, 0.03, 0.99, 0.8, true),
    TRIDENT(2.5, 0.05, 0.99, 0.99, true);

    private static final EnumEntries<ProjectilePhysics> $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final double airDrag;
    private final double speed;
    private final double waterDrag;
    private final double gravity;
    private final boolean inheritsShooterMovement;

    public final double getAirDrag() {
        return this.airDrag;
    }

    @NotNull
    public static EnumEntries<ProjectilePhysics> getEntries() {
        return $ENTRIES;
    }

    public final double getWaterDrag() {
        return this.waterDrag;
    }

    public final double getGravity() {
        return this.gravity;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final boolean getInheritsShooterMovement() {
        return this.inheritsShooterMovement;
    }

    ProjectilePhysics(double var3, double var5, double var7, double var9, boolean var11) {
        this.speed = var3;
        this.gravity = var5;
        this.airDrag = var7;
        this.waterDrag = var9;
        this.inheritsShooterMovement = var11;
    }
}
