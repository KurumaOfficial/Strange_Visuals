package kotakbaz.rain.ui.inventory;

import kotakbaz.rain.ui.animation.AnimationUtil;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public final class InventoryPresetCard {
    @NotNull private final AnimationUtil deleteHoverAnimation;
    @NotNull private final AnimationUtil deleteRevealAnimation;
    @NotNull private final String name;
    @NotNull private final AnimationUtil selectionAnimation;
    @NotNull private final InventorySnapshot snapshot;
    @NotNull private final UUID id;

    @NotNull
    public final InventorySnapshot getSnapshot() {
        return this.snapshot;
    }

    @NotNull
    public final AnimationUtil getSelectionAnimation() {
        return this.selectionAnimation;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public InventoryPresetCard(@NotNull InventoryPreset inventoryPreset) {
        this(prepareConstructor1(inventoryPreset), inventoryPreset);
    }

    @NotNull
    public final AnimationUtil getDeleteRevealAnimation() {
        return this.deleteRevealAnimation;
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }

    @NotNull
    public final AnimationUtil getDeleteHoverAnimation() {
        return this.deleteHoverAnimation;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull InventoryPreset inventoryPreset) {

        Intrinsics.checkNotNullParameter(inventoryPreset, "preset");

        return null;
    }

    private InventoryPresetCard(
            ConstructorPrelude1 constructorPrelude, @NotNull InventoryPreset inventoryPreset) {
        super();
        this.id = inventoryPreset.getId();
        this.name = inventoryPreset.getName();
        this.snapshot = inventoryPreset.getSnapshot();
        this.selectionAnimation = new AnimationUtil(0.0f, 1, null);
        this.deleteRevealAnimation = new AnimationUtil(0.0f, 1, null);
        this.deleteHoverAnimation = new AnimationUtil(0.0f, 1, null);
    }
}
