package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Style 6 labels an arrow by its own name, else by the custom name of the item it was shot as. */
class ArrowNametagFeatureTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void namesComeFromTheArrowThenItsItem() {
        ItemStack plain = new ItemStack(Items.ARROW);
        ItemStack named = new ItemStack(Items.ARROW);
        named.set(DataComponents.CUSTOM_NAME, Component.literal("Gift"));
        assertNull(ArrowNametagFeature.name(null, plain));
        assertNull(ArrowNametagFeature.name(null, ItemStack.EMPTY));
        assertEquals("Gift", ArrowNametagFeature.name(null, named).getString());
        assertEquals("Own", ArrowNametagFeature.name(Component.literal("Own"), named).getString());
    }
}
