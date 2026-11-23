package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.CancellableEvent;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.screen.slot.SlotActionType;

import org.jetbrains.annotations.NotNull;

public final class ClickSlotEvent extends CancellableEvent {
    private final int syncId;
    @NotNull private final SlotActionType slotActionType;
    private final int button;
    private final int slot;

    public final int getButton() {
        return this.button;
    }

    @NotNull
    public final SlotActionType getSlotActionType() {
        return this.slotActionType;
    }

    public ClickSlotEvent(@NotNull SlotActionType var1, int var2, int var3, int var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    public final int getSyncId() {
        return this.syncId;
    }

    public final int getSlot() {
        return this.slot;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull SlotActionType var1, int var2, int var3, int var4) {

        Intrinsics.checkNotNullParameter(var1, "slotActionType");

        return null;
    }

    private ClickSlotEvent(
            ConstructorPrelude1 constructorPrelude,
            @NotNull SlotActionType var1,
            int var2,
            int var3,
            int var4) {
        super();
        this.slotActionType = var1;
        this.slot = var2;
        this.button = var3;
        this.syncId = var4;
    }
}
