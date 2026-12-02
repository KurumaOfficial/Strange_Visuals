package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class HeldItemFadeFeatureTest {

    @BeforeAll
    static void bootstrapItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static IntSetting opacity(HeldItemFadeFeature feature) {
        return (IntSetting) feature.setting("opacity").orElseThrow();
    }

    @Test
    void onlyTheTotemIsFadedByDefaultAndByTheChosenShare() {
        HeldItemFadeFeature feature = new HeldItemFadeFeature();
        ItemStack totem = new ItemStack(Items.TOTEM_OF_UNDYING);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        assertEquals(0.5f, feature.opacityOf(totem));
        assertEquals(1.0f, feature.opacityOf(sword));
        opacity(feature).set(0);
        assertEquals(0.0f, feature.opacityOf(totem));
        opacity(feature).set(100);
        assertEquals(1.0f, feature.opacityOf(totem));
        opacity(feature).set(37);
        assertEquals(0.37f, feature.opacityOf(totem), 1e-6f);
    }

    @Test
    void theAllItemsOptionFadesEveryItem() {
        HeldItemFadeFeature feature = new HeldItemFadeFeature();
        ((BooleanSetting) feature.setting("allitems").orElseThrow()).set(true);
        opacity(feature).set(20);
        assertEquals(0.2f, feature.opacityOf(new ItemStack(Items.DIAMOND_SWORD)), 1e-6f);
        assertEquals(0.2f, feature.opacityOf(new ItemStack(Items.TOTEM_OF_UNDYING)), 1e-6f);
    }

    @Test
    void theSettingRangeIsZeroToOneHundredPercent() {
        IntSetting opacity = opacity(new HeldItemFadeFeature());
        assertEquals(0, opacity.min());
        assertEquals(100, opacity.max());
    }

    @Test
    void theSlotIsSetOnEnableAndClearedOnDisable() {
        HeldItemFadeFeature feature = new HeldItemFadeFeature();
        FakeOverrides overrides = new FakeOverrides();
        TestServices services = new TestServices();
        services.put(Overrides.class, overrides);
        feature.onEnable(services);
        assertNotNull(overrides.get(OverrideSlots.HAND_ITEM_FADE));
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.HAND_ITEM_FADE));
    }

    @Test
    void thePopUpTotemIsUntouchedByDefaultAndFadedByTheChosenShare() {
        HeldItemFadeFeature feature = new HeldItemFadeFeature();
        ItemStack totem = new ItemStack(Items.TOTEM_OF_UNDYING);
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        IntSetting pop = (IntSetting) feature.setting("popopacity").orElseThrow();
        assertEquals(100, pop.get());
        assertEquals(1.0f, feature.popOpacityOf(totem));
        pop.set(35);
        assertEquals(0.35f, feature.popOpacityOf(totem), 1e-6f);
        assertEquals(1.0f, feature.popOpacityOf(sword));
        pop.set(0);
        assertEquals(0.0f, feature.popOpacityOf(totem));
        assertEquals(0, pop.min());
        assertEquals(100, pop.max());
    }

    @Test
    void thePopUpSlotIsSetOnEnableAndClearedOnDisableAndTheHandIsIndependentOfIt() {
        HeldItemFadeFeature feature = new HeldItemFadeFeature();
        FakeOverrides overrides = new FakeOverrides();
        TestServices services = new TestServices();
        services.put(Overrides.class, overrides);
        feature.onEnable(services);
        assertNotNull(overrides.get(OverrideSlots.TOTEM_POP_FADE));
        ((IntSetting) feature.setting("popopacity").orElseThrow()).set(10);
        assertEquals(0.1f, overrides.get(OverrideSlots.TOTEM_POP_FADE).opacity(new ItemStack(Items.TOTEM_OF_UNDYING)), 1e-6f);
        assertEquals(0.5f, overrides.get(OverrideSlots.HAND_ITEM_FADE).opacity(new ItemStack(Items.TOTEM_OF_UNDYING)), 1e-6f);
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.TOTEM_POP_FADE));
        assertNull(overrides.get(OverrideSlots.HAND_ITEM_FADE));
    }
}
