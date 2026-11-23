package kotakbaz.rain.event.impl;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

import org.jetbrains.annotations.NotNull;

public final class UseItemEvent {
    @NotNull private final ActionResult actionResult;
    @NotNull private final Hand hand;
    @NotNull private final PlayerEntity player;

    @NotNull
    public final Hand getHand() {
        return this.hand;
    }

    @NotNull
    public final PlayerEntity getPlayer() {
        return this.player;
    }

    public UseItemEvent(
            @NotNull PlayerEntity var1, @NotNull Hand var2, @NotNull ActionResult var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final ActionResult getActionResult() {
        return this.actionResult;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull PlayerEntity var1, @NotNull Hand var2, @NotNull ActionResult var3) {

        Intrinsics.checkNotNullParameter(var1, "player");
        Intrinsics.checkNotNullParameter(var2, "hand");
        Intrinsics.checkNotNullParameter(var3, "actionResult");

        return null;
    }

    private UseItemEvent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull PlayerEntity var1,
            @NotNull Hand var2,
            @NotNull ActionResult var3) {
        super();
        this.player = var1;
        this.hand = var2;
        this.actionResult = var3;
    }
}
