package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.ui.tooltip.ContainerTooltipData;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public final class ShulkerHelperModule extends ClientModule {
    @NotNull private static final BooleanSetting showContents;
    private static final int SHULKER_SLOTS = 27;
    @NotNull public static final ShulkerHelperModule INSTANCE;

    private ShulkerHelperModule() {
        super(
                "ShulkerHelper",
                ModuleCategories.getPLAYER(),
                "Разные настройки шалкера",
                "ShulkerPreviewModule");
    }

    public final boolean scheduleTooltip(
            @NotNull DrawContext var1, @NotNull ItemStack var2, int var3, int var4) {
        Intrinsics.checkNotNullParameter(var1, "graphics");
        Intrinsics.checkNotNullParameter(var2, "stack");
        if (this.isEnabled() && (Boolean) showContents.getValue() && this.isShulker(var2)) {
            MinecraftClient var10000 = MinecraftClient.getInstance();
            Intrinsics.checkNotNullExpressionValue(var10000, "getInstance(...)");
            MinecraftClient var5 = var10000;
            ItemStack var19 = var2.copy();
            Intrinsics.checkNotNullExpressionValue(var19, "copy(...)");
            ItemStack var6 = var19;
            var6.remove(DataComponentTypes.CONTAINER);
            Iterable var8 = (Iterable) this.contents(var2);
            boolean var9 = false;
            Iterable var10 = var8;
            Collection var11 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
            boolean var12 = false;

            for (Object var14 : var10) {
                ItemStack var15 = (ItemStack) var14;
                Collection var17 = var11;
                boolean var16 = false;
                var17.add(var15.copy());
            }

            List var18 = (List) var11;
            ContainerTooltipData var7 = new ContainerTooltipData(var18);
            var1.drawTooltip(
                    var5.textRenderer,
                    Screen.getTooltipFromItem(var5, var6),
                    Optional.of(var7),
                    var3,
                    var4,
                    (Identifier) var2.get(DataComponentTypes.TOOLTIP_STYLE));
            return true;
        } else {
            return false;
        }
    }

    private final boolean isShulker(ItemStack var1) {
        if (var1.isIn(ItemTags.SHULKER_BOXES)) {
            return true;
        }

        Item var3 = var1.getItem();
        BlockItem var10000 = var3 instanceof BlockItem ? (BlockItem) var3 : null;
        if ((var3 instanceof BlockItem ? (BlockItem) var3 : null) == null) {
            return false;
        }

        BlockItem var2 = var10000;
        return var2.getBlock() instanceof ShulkerBoxBlock;
    }

    private final DefaultedList<ItemStack> contents(ItemStack var1) {
        DefaultedList var10000 = DefaultedList.ofSize(27, ItemStack.EMPTY);
        Intrinsics.checkNotNullExpressionValue(var10000, "withSize(...)");
        DefaultedList var2 = var10000;
        ContainerComponent var3 = (ContainerComponent) var1.get(DataComponentTypes.CONTAINER);
        if (var3 != null) {
            var3.copyTo(var2);
        }

        return var2;
    }

    static {
        INSTANCE = new ShulkerHelperModule();
        showContents =
                ShulkerHelperModule.INSTANCE.booleanSetting(
                        "Предосмотр содержимого", true, "showContents");
    }
}
