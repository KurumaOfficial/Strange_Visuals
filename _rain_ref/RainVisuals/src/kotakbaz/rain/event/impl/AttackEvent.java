package kotakbaz.rain.event.impl;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.entity.Entity;

import org.jetbrains.annotations.NotNull;

public final class AttackEvent {
    @NotNull private final Entity entity;

    public AttackEvent(@NotNull Entity var1) {
        this(prepareConstructor1(var1), var1);
    }

    @NotNull
    public final Entity getEntity() {
        return this.entity;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull Entity var1) {

        Intrinsics.checkNotNullParameter(var1, "entity");

        return null;
    }

    private AttackEvent(ConstructorPrelude1 constructorPrelude, @NotNull Entity var1) {
        super();
        this.entity = var1;
    }
}
