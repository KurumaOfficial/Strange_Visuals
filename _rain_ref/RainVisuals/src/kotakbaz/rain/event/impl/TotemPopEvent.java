package kotakbaz.rain.event.impl;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.player.PlayerEntity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TotemPopEvent {
    @NotNull private final PlayerEntity player;

    @NotNull
    public String toString() {
        return this.player + "";
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else {
            return !(var1 instanceof TotemPopEvent var2)
                    ? false
                    : Intrinsics.areEqual(this.player, var2.player);
        }
    }

    @NotNull
    public final TotemPopEvent copy(@NotNull PlayerEntity var1) {
        Intrinsics.checkNotNullParameter(var1, "player");
        return new TotemPopEvent(var1);
    }

    @NotNull
    public final PlayerEntity component1() {
        return this.player;
    }

    @NotNull
    public final PlayerEntity getPlayer() {
        return this.player;
    }

    public int hashCode() {
        return this.player.hashCode();
    }

    public TotemPopEvent(@NotNull PlayerEntity var1) {
        this(prepareConstructor1(var1), var1);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull PlayerEntity var1) {

        Intrinsics.checkNotNullParameter(var1, "player");

        return null;
    }

    private TotemPopEvent(ConstructorPrelude1 constructorPrelude, @NotNull PlayerEntity var1) {
        super();
        this.player = var1;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ TotemPopEvent copy$default(
            TotemPopEvent totemPopEvent, PlayerEntity playerEntity, int n, Object object) {
        if ((n & 1) != 0) {
            playerEntity = totemPopEvent.player;
        }
        return totemPopEvent.copy(playerEntity);
    }
}
