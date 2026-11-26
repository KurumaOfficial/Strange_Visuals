package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.InventoryView;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.Test;

final class Style6InventoryRendererTest {

    @Test
    void measuresNineByThreeSlotsAndTheirPaddingWithoutDependingOnPaintFlags() {
        var renderer = new Style6InventoryRenderer(null);
        var box = new HudBox();
        renderer.measure(new Inventory(false, false, false, 1.0f), box);
        assertEquals(166.0f, box.width());
        assertEquals(58.0f, box.height());

        renderer.measure(new Inventory(false, true, true, 1.0f), box);
        assertEquals(166.0f, box.width());
        assertEquals(58.0f, box.height());
    }

    @Test
    void scaleAppliesToTheHeaderAndTheWholeMeasuredGrid() {
        var renderer = new Style6InventoryRenderer(null);
        var box = new HudBox();
        renderer.measure(new Inventory(true, true, false, 1.5f), box);
        assertEquals(249.0f, box.width());
        assertEquals(109.5f, box.height());
        assertTrue(box.growsLeft());
        assertTrue(box.fitsHorizontally());
    }

    private record Inventory(boolean showHeader, boolean style6Background, boolean style6SlotBackground,
                             float style6Scale) implements InventoryView {
        @Override public boolean darkenHeader() { return false; }
        @Override public HudIconStyle icons() { throw new UnsupportedOperationException(); }
        @Override public ItemStack stack(int index) { throw new UnsupportedOperationException(); }
    }
}
