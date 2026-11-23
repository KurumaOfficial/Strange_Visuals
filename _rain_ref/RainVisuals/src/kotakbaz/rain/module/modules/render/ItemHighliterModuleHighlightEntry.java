package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.Item;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ItemHighliterModuleHighlightEntry {
    @NotNull private final BooleanSetting toggle;
    @NotNull private final ColorSetting color;
    @NotNull private final Item item;

    @NotNull
    public final Item getItem() {
        return this.item;
    }

    @NotNull
    public final Item component1() {
        return this.item;
    }

    @NotNull
    public final ColorSetting getColor() {
        return this.color;
    }

    @NotNull
    public String toString() {
        return "" + this.item + this.toggle + this.color;
    }

    @NotNull
    public final BooleanSetting getToggle() {
        return this.toggle;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ItemHighliterModuleHighlightEntry var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.item, var2.item)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.toggle, var2.toggle)
                    ? false
                    : Intrinsics.areEqual(this.color, var2.color);
        }
    }

    @NotNull
    public final ItemHighliterModuleHighlightEntry copy(
            @NotNull Item var1, @NotNull BooleanSetting var2, @NotNull ColorSetting var3) {
        Intrinsics.checkNotNullParameter(var1, "item");
        Intrinsics.checkNotNullParameter(var2, "toggle");
        Intrinsics.checkNotNullParameter(var3, "color");
        return new ItemHighliterModuleHighlightEntry(var1, var2, var3);
    }

    public ItemHighliterModuleHighlightEntry(
            @NotNull Item var1, @NotNull BooleanSetting var2, @NotNull ColorSetting var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final BooleanSetting component2() {
        return this.toggle;
    }

    @NotNull
    public final ColorSetting component3() {
        return this.color;
    }

    public int hashCode() {
        int var1 = this.item.hashCode();
        var1 = var1 * 31 + this.toggle.hashCode();
        return var1 * 31 + this.color.hashCode();
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Item var1, @NotNull BooleanSetting var2, @NotNull ColorSetting var3) {

        Intrinsics.checkNotNullParameter(var1, "item");
        Intrinsics.checkNotNullParameter(var2, "toggle");
        Intrinsics.checkNotNullParameter(var3, "color");

        return null;
    }

    private ItemHighliterModuleHighlightEntry(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Item var1,
            @NotNull BooleanSetting var2,
            @NotNull ColorSetting var3) {
        super();
        this.item = var1;
        this.toggle = var2;
        this.color = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ItemHighliterModuleHighlightEntry copy$default(
            ItemHighliterModuleHighlightEntry itemHighliterModuleHighlightEntry,
            Item item,
            BooleanSetting booleanSetting,
            ColorSetting colorSetting,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            item = itemHighliterModuleHighlightEntry.item;
        }
        if ((n & 2) != 0) {
            booleanSetting = itemHighliterModuleHighlightEntry.toggle;
        }
        if ((n & 4) != 0) {
            colorSetting = itemHighliterModuleHighlightEntry.color;
        }
        return itemHighliterModuleHighlightEntry.copy(item, booleanSetting, colorSetting);
    }
}
