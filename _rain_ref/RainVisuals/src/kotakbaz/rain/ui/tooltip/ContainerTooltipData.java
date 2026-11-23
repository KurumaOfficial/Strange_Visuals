package kotakbaz.rain.ui.tooltip;

import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;

import java.util.List;

public record ContainerTooltipData(List<ItemStack> items) implements TooltipData {
    public ContainerTooltipData(List<ItemStack> items) {
        items = List.copyOf(items);
        this.items = items;
    }
}
