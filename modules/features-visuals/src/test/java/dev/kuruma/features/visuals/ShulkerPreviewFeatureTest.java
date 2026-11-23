package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.visuals.ShulkerPreviewFeature.PreviewMode;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.lwjgl.glfw.GLFW;

final class ShulkerPreviewFeatureTest {

    @BeforeAll
    static void loadItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void hoversByDefaultAndRequiresLocallyAvailableShulkerContents() {
        var feature = new ShulkerPreviewFeature();
        assertEquals(PreviewMode.ALWAYS, mode(feature).value());
        assertFalse(feature.setting("previewkey").orElseThrow().isVisible());
        assertTrue(feature.replacesTooltip(new ItemStack(Items.SHULKER_BOX)));

        var shulker = filledShulker();
        assertTrue(feature.replacesTooltip(shulker));
        feature.render(null, shulker, 0, 0);
        assertEquals(27, feature.items().size());
        assertTrue(feature.items().getFirst().isEmpty());
        assertTrue(feature.items().get(1).is(Items.DIAMOND));
        assertEquals(3, feature.items().get(1).getCount());

        shulker.set(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        assertTrue(feature.replacesTooltip(shulker));
        shulker.remove(DataComponents.CONTAINER);
        assertFalse(feature.replacesTooltip(shulker));

        var chest = new ItemStack(Items.CHEST);
        chest.set(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        assertFalse(feature.replacesTooltip(chest));
        assertFalse(feature.replacesTooltip(ItemStack.EMPTY));
    }

    @Test
    void holdModeChecksOnlyTheAssignedBindingAndLeavesGroundHighlightingAvailable() {
        var heldCode = new AtomicInteger(KeyBindSetting.UNBOUND);
        var feature = new ShulkerPreviewFeature(key -> key.get() == heldCode.get());
        var key = (KeyBindSetting) feature.setting("previewkey").orElseThrow();
        var shulker = filledShulker();
        mode(feature).set(PreviewMode.HOLD);
        assertTrue(key.isVisible());
        assertEquals(KeyBindSetting.UNBOUND, key.get());
        assertFalse(feature.replacesTooltip(shulker));

        key.set(GLFW.GLFW_KEY_G);
        feature.render(null, shulker, 0, 0);
        assertTrue(feature.items().isEmpty());
        assertEquals(1.34f, feature.droppedScale(shulker, true));
        assertEquals(0xFF85FF9A, feature.droppedTint(shulker, true));

        heldCode.set(GLFW.GLFW_KEY_G);
        assertTrue(feature.replacesTooltip(shulker));
        assertFalse(feature.replacesTooltip(ItemStack.EMPTY));
        feature.render(null, shulker, 0, 0);
        assertTrue(feature.items().get(1).is(Items.DIAMOND));
        key.set(GLFW.GLFW_MOUSE_BUTTON_4);
        assertFalse(feature.replacesTooltip(shulker));
        heldCode.set(GLFW.GLFW_MOUSE_BUTTON_4);
        assertTrue(feature.replacesTooltip(shulker));
        heldCode.set(KeyBindSetting.UNBOUND);
        assertFalse(feature.replacesTooltip(shulker));

        mode(feature).set(PreviewMode.ALWAYS);
        assertFalse(key.isVisible());
        assertEquals(GLFW.GLFW_MOUSE_BUTTON_4, key.get());
        assertTrue(feature.replacesTooltip(shulker));
    }

    private static ItemStack filledShulker() {
        var shulker = new ItemStack(Items.PURPLE_SHULKER_BOX);
        shulker.set(DataComponents.CONTAINER,
            ItemContainerContents.fromItems(List.of(ItemStack.EMPTY, new ItemStack(Items.DIAMOND, 3))));
        return shulker;
    }

    @SuppressWarnings("unchecked")
    private static Setting<PreviewMode> mode(ShulkerPreviewFeature feature) {
        return (Setting<PreviewMode>) feature.setting("previewmode").orElseThrow();
    }
}
