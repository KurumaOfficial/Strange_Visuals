package dev.kuruma.hud.style4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** The armour plate starts on the side of the main hand, mirrored for the other (ADR-0333). */
final class ArmorStartTest {

    @BeforeAll
    static void boot() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private record Armor(boolean rightHanded) implements ArmorView {
        @Override public ItemStack stack(int index) { return ItemStack.EMPTY; }
        @Override public boolean styledHotbar() { return false; }
    }

    @Test
    void startsBesideTheHotbarOnTheSideOfTheMainHand() {
        var renderer = new ArmorRenderer(null);
        var right = new HudBox();
        right.size(137, 42);
        renderer.start(new Armor(true), right, 480, 270);
        var left = new HudBox();
        left.size(137, 42);
        renderer.start(new Armor(false), left, 480, 270);

        assertTrue(right.startsAt() && left.startsAt());
        assertTrue(right.startLeft() > 240 + 91, "clear of the hotbar's right edge");
        assertTrue(left.startLeft() + 137 < 240 - 91, "clear of its left edge");
        assertEquals(228, right.startTop(), "the plate's bottom is the screen's bottom");
    }
}
