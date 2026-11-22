package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.features.visuals.ItemRadiusFeature.ItemKind;
import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class ItemRadiusFeatureTest {

    @BeforeAll
    static void loadItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void matchesTheReferenceItemAndDisplayedNameMarker() {
        assertFalse(ItemKind.DISORIENT.matches(ItemStack.EMPTY));
        var eye = new ItemStack(Items.ENDER_EYE);
        assertFalse(ItemKind.DISORIENT.matches(eye));
        eye.set(DataComponents.CUSTOM_NAME, Component.literal("Ярость"));
        assertTrue(ItemKind.DISORIENT.matches(eye));
        assertFalse(ItemKind.REVEAL.matches(eye));
        var plate = new ItemStack(Items.DRIED_KELP);
        plate.set(DataComponents.CUSTOM_NAME, Component.literal("пласт"));
        assertTrue(ItemKind.PLATE.matches(plate));
    }
}
