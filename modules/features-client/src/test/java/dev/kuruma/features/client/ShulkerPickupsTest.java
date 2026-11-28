package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ShulkerPickupsTest {

    private static final Object PLAYER = new Object();

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static ItemStack box(net.minecraft.world.item.Item box, ItemStack... contents) {
        ItemStack stack = new ItemStack(box);
        stack.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(List.of(contents)));
        return stack;
    }

    private static List<String> scan(ShulkerPickups pickups, SimpleContainer inventory, long now) {
        List<String> reported = new ArrayList<>();
        pickups.scan(PLAYER, inventory, now, (stack, count) -> reported.add(stack.getItem() + " " + count));
        return reported;
    }

    @Test
    void growthInsideACarriedBoxIsAPickupOnceTheSnapshotIsTaken() {
        ShulkerPickups pickups = new ShulkerPickups();
        SimpleContainer inventory = new SimpleContainer(4);
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 3)));
        assertTrue(scan(pickups, inventory, 0).isEmpty(), "the first scan only takes the snapshot");
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 5), new ItemStack(Items.EMERALD, 2)));
        assertEquals(List.of("minecraft:diamond 2", "minecraft:emerald 2"), scan(pickups, inventory, 50));
        assertTrue(scan(pickups, inventory, 100).isEmpty(), "nothing grew since");
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 1)));
        assertTrue(scan(pickups, inventory, 150).isEmpty(), "taking out is no pickup");
    }

    @Test
    void confirmedPickupsOfTheLastSecondAccountForTheGrowth() {
        ShulkerPickups pickups = new ShulkerPickups();
        SimpleContainer inventory = new SimpleContainer(2);
        inventory.setItem(0, box(Items.SHULKER_BOX));
        scan(pickups, inventory, 0);
        pickups.confirmed(new ItemStack(Items.DIAMOND, 64), 4, 1_000);
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 6)));
        assertEquals(List.of("minecraft:diamond 2"), scan(pickups, inventory, 1_500), "four were reported already");
        pickups.confirmed(new ItemStack(Items.DIAMOND), 3, 2_000);
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 9)));
        assertEquals(List.of("minecraft:diamond 3"), scan(pickups, inventory, 3_001), "a pickup older than a second accounts for nothing");
    }

    @Test
    void boxesAreGroupedByLookAndAGroupThatGainsOrLosesBoxesIsSkipped() {
        ShulkerPickups pickups = new ShulkerPickups();
        SimpleContainer inventory = new SimpleContainer(4);
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 1)));
        inventory.setItem(1, box(Items.RED_SHULKER_BOX, new ItemStack(Items.DIAMOND, 1)));
        scan(pickups, inventory, 0);
        inventory.setItem(2, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 7)));
        inventory.setItem(1, box(Items.RED_SHULKER_BOX, new ItemStack(Items.DIAMOND, 2)));
        assertEquals(List.of("minecraft:diamond 1"), scan(pickups, inventory, 50),
            "the plain boxes went from one to two and are skipped; the red one grew by one");
    }

    @Test
    void aNewOrMissingPlayerOnlyTakesTheSnapshot() {
        ShulkerPickups pickups = new ShulkerPickups();
        SimpleContainer inventory = new SimpleContainer(1);
        inventory.setItem(0, box(Items.SHULKER_BOX));
        scan(pickups, inventory, 0);
        inventory.setItem(0, box(Items.SHULKER_BOX, new ItemStack(Items.DIAMOND, 1)));
        List<String> reported = new ArrayList<>();
        pickups.scan(new Object(), inventory, 50, (stack, count) -> reported.add("x"));
        assertTrue(reported.isEmpty());
        pickups.scan(null, null, 100, (stack, count) -> reported.add("x"));
        assertTrue(reported.isEmpty());
        assertFalse(ShulkerPickups.isShulkerBox(new ItemStack(Items.CHEST)));
        assertTrue(ShulkerPickups.isShulkerBox(new ItemStack(Items.BLUE_SHULKER_BOX)));
    }
}
