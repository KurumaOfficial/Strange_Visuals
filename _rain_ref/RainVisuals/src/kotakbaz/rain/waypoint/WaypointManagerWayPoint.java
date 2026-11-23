package kotakbaz.rain.waypoint;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WaypointManagerWayPoint {
    private int cachedDistanceValue;
    @NotNull private final String name;
    private final int z;
    private final boolean event;
    @NotNull private final String hudIcon;
    private final int y;
    @NotNull private String cachedDistanceText;
    private final int x;

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int component4() {
        return this.y;
    }

    public final void setCachedDistanceText(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.cachedDistanceText = var1;
    }

    public final int component3() {
        return this.x;
    }

    @NotNull
    public final String getHudIcon() {
        return this.hudIcon;
    }

    @NotNull
    public final String getCachedDistanceText() {
        return this.cachedDistanceText;
    }

    public final int getY() {
        return this.y;
    }

    public final boolean getEvent() {
        return this.event;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.event);
        var1 = var1 * 31 + Integer.hashCode(this.x);
        var1 = var1 * 31 + Integer.hashCode(this.y);
        return var1 * 31 + Integer.hashCode(this.z);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public String toString() {
        return this.name + this.event + this.x + this.y + this.z;
    }

    public final int getCachedDistanceValue() {
        return this.cachedDistanceValue;
    }

    @NotNull
    public final WaypointManagerWayPoint copy(
            @NotNull String var1, boolean var2, int var3, int var4, int var5) {
        Intrinsics.checkNotNullParameter(var1, "name");
        return new WaypointManagerWayPoint(var1, var2, var3, var4, var5);
    }

    public final int getZ() {
        return this.z;
    }

    public final int component5() {
        return this.z;
    }

    public final int getX() {
        return this.x;
    }

    public final void setCachedDistanceValue(int var1) {
        this.cachedDistanceValue = var1;
    }

    public WaypointManagerWayPoint(
            @NotNull String var1, boolean var2, int var3, int var4, int var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    public final boolean component2() {
        return this.event;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof WaypointManagerWayPoint var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (this.event != var2.event) {
            return false;
        } else if (this.x != var2.x) {
            return false;
        } else {
            return this.y != var2.y ? false : this.z == var2.z;
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, boolean var2, int var3, int var4, int var5) {

        Intrinsics.checkNotNullParameter(var1, "name");

        return null;
    }

    private WaypointManagerWayPoint(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            boolean var2,
            int var3,
            int var4,
            int var5) {
        super();
        this.name = var1;
        this.event = var2;
        this.x = var3;
        this.y = var4;
        this.z = var5;
        this.hudIcon = this.event ? "f" : "g";
        this.cachedDistanceValue = Integer.MIN_VALUE;
        this.cachedDistanceText = "";
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ WaypointManagerWayPoint copy$default(
            WaypointManagerWayPoint waypointManagerWayPoint,
            String string,
            boolean bl,
            int n,
            int n2,
            int n3,
            int n4,
            Object object) {
        if ((n4 & 1) != 0) {
            string = waypointManagerWayPoint.name;
        }
        if ((n4 & 2) != 0) {
            bl = waypointManagerWayPoint.event;
        }
        if ((n4 & 4) != 0) {
            n = waypointManagerWayPoint.x;
        }
        if ((n4 & 8) != 0) {
            n2 = waypointManagerWayPoint.y;
        }
        if ((n4 & 0x10) != 0) {
            n3 = waypointManagerWayPoint.z;
        }
        return waypointManagerWayPoint.copy(string, bl, n, n2, n3);
    }
}
