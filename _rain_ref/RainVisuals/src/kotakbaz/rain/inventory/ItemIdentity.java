package kotakbaz.rain.inventory;

import kotakbaz.rain.compat.KotlinDefaults;

import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import net.minecraft.component.ComponentChanges;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.function.Predicate;

public final class ItemIdentity {
    @NotNull private static final Predicate<ComponentType<?>> forgetNonIdentity;
    @NotNull private static final String STAR_MARKER = "[★]";
    @NotNull private static final Set<ComponentType<?>> nonIdentityComponents;
    @NotNull public static final ItemIdentity INSTANCE;

    private ItemIdentity() {}

    public final boolean matches(@NotNull ItemStack var1, @NotNull ItemStack var2) {
        Intrinsics.checkNotNullParameter(var1, "actual");
        Intrinsics.checkNotNullParameter(var2, "expected");
        if (var1.isEmpty() || var2.isEmpty() || var1.getItem() != var2.getItem()) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.identityName(var1), this.identityName(var2))
                    ? false
                    : Intrinsics.areEqual(this.stableComponents(var1), this.stableComponents(var2));
        }
    }

    private final String identityName(ItemStack var1) {
        String var10000 = var1.getName().getString();
        Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
        return StringsKt.trim(
                        (CharSequence)
                                KotlinDefaults.replace$default(
                                        var10000, "[\u2605]", "", false, 4, null))
                .toString();
    }

    private final ComponentChanges stableComponents(ItemStack var1) {
        ComponentChanges var10000 = var1.getComponentChanges().withRemovedIf(forgetNonIdentity);
        Intrinsics.checkNotNullExpressionValue(var10000, "forget(...)");
        return var10000;
    }

    static {
        ComponentType[] var0 = new ComponentType[13];
        ComponentType var10002 = DataComponentTypes.CUSTOM_DATA;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.CUSTOM_DATA, "CUSTOM_DATA");
        var0[0] = var10002;
        var10002 = DataComponentTypes.DAMAGE;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.DAMAGE, "DAMAGE");
        var0[1] = var10002;
        var10002 = DataComponentTypes.REPAIR_COST;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.REPAIR_COST, "REPAIR_COST");
        var0[2] = var10002;
        var10002 = DataComponentTypes.CUSTOM_NAME;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.CUSTOM_NAME, "CUSTOM_NAME");
        var0[3] = var10002;
        var10002 = DataComponentTypes.ITEM_NAME;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.ITEM_NAME, "ITEM_NAME");
        var0[4] = var10002;
        var10002 = DataComponentTypes.LORE;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.LORE, "LORE");
        var0[5] = var10002;
        var10002 = DataComponentTypes.TOOLTIP_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(
                DataComponentTypes.TOOLTIP_DISPLAY, "TOOLTIP_DISPLAY");
        var0[6] = var10002;
        var10002 = DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE;
        Intrinsics.checkNotNullExpressionValue(
                DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, "ENCHANTMENT_GLINT_OVERRIDE");
        var0[7] = var10002;
        var10002 = DataComponentTypes.BUNDLE_CONTENTS;
        Intrinsics.checkNotNullExpressionValue(
                DataComponentTypes.BUNDLE_CONTENTS, "BUNDLE_CONTENTS");
        var0[8] = var10002;
        var10002 = DataComponentTypes.CONTAINER;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.CONTAINER, "CONTAINER");
        var0[9] = var10002;
        var10002 = DataComponentTypes.BLOCK_ENTITY_DATA;
        Intrinsics.checkNotNullExpressionValue(
                DataComponentTypes.BLOCK_ENTITY_DATA, "BLOCK_ENTITY_DATA");
        var0[10] = var10002;
        var10002 = DataComponentTypes.CHARGED_PROJECTILES;
        Intrinsics.checkNotNullExpressionValue(
                DataComponentTypes.CHARGED_PROJECTILES, "CHARGED_PROJECTILES");
        var0[11] = var10002;
        var10002 = DataComponentTypes.BEES;
        Intrinsics.checkNotNullExpressionValue(DataComponentTypes.BEES, "BEES");
        var0[12] = var10002;
        INSTANCE = new ItemIdentity();
        nonIdentityComponents = SetsKt.setOf(var0);
        forgetNonIdentity = nonIdentityComponents::contains;
    }
}
