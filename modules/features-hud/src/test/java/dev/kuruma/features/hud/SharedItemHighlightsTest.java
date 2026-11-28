package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlot;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.api.hud.ItemHighlightView;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** One palette for every slot: the hot bar publishes it, the Inventory card and containers read it. */
final class SharedItemHighlightsTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theHotBarSharesItsHighlightsOnlyWhileItIsOn() {
        var services = new Services();
        var hotBar = new HotBarFeature();
        var inventory = new InventoryFeature(null);
        inventory.onEnable(services);
        assertSame(ItemHighlightView.NONE, inventory.highlights());

        hotBar.onEnable(services);
        assertSame(hotBar, services.overrides.get(OverrideSlots.ITEM_HIGHLIGHTS));
        assertSame(hotBar, inventory.highlights());
        assertFalse(inventory.highlights().highlightItems());
        ((BooleanSetting) hotBar.setting("highlightitems").orElseThrow()).set(true);
        ((BooleanSetting) hotBar.setting("highlightharmfulpotions").orElseThrow()).set(true);
        assertTrue(inventory.highlights().highlightItems());
        assertEquals(0xFF6464, inventory.highlights().harmfulPotionColor());

        hotBar.onDisable(services);
        assertNull(services.overrides.get(OverrideSlots.ITEM_HIGHLIGHTS));
        assertSame(ItemHighlightView.NONE, inventory.highlights());
        assertFalse(ItemHighlightView.NONE.highlightItems());
        assertEquals(-1, ItemHighlightView.NONE.harmfulPotionColor());
    }

    @Test
    void aProfileWithoutHighlightKeysTintsNothing() {
        var hotBar = new HotBarFeature();
        assertFalse(hotBar.highlightItems());
        assertEquals(-1, hotBar.beneficialPotionColor());
        assertEquals(-1, hotBar.harmfulPotionColor());
        assertEquals(-1L, hotBar.individualItemHighlight(new ItemStack(Items.ENDER_PEARL), 0));
    }

    private static final class Services implements ServiceRegistry {

        final MapOverrides overrides = new MapOverrides();
        private final Map<Class<?>, Object> services = new HashMap<>();

        Services() {
            services.put(Overrides.class, overrides);
            services.put(Hud.class, new Hud() {
                @Override
                public <V extends HudView> void show(HudElementType<V> type, V view) {
                }

                @Override
                public void hide(HudElementType<?> type) {
                }

                @Override
                public void showItemOverlay(ItemOverlayView view) {
                }

                @Override
                public void hideItemOverlay() {
                }
            });
            services.put(VanillaHud.class, new VanillaHud() {
                @Override
                public void hide(VanillaHudElement element) {
                }

                @Override
                public void show(VanillaHudElement element) {
                }

                @Override
                public boolean isHidden(VanillaHudElement element) {
                    return false;
                }
            });
        }

        @Override
        public <T> void register(Class<T> serviceType, T implementation) {
            services.put(serviceType, implementation);
        }

        @Override
        public <T> Optional<T> get(Class<T> serviceType) {
            return Optional.ofNullable(serviceType.cast(services.get(serviceType)));
        }

        @Override
        public <T> T require(Class<T> serviceType) {
            return get(serviceType).orElseThrow();
        }

        @Override
        public boolean isRegistered(Class<?> serviceType) {
            return services.containsKey(serviceType);
        }

        @Override
        public boolean isFrozen() {
            return false;
        }

        @Override
        public void freeze() {
        }
    }

    private static final class MapOverrides implements Overrides {

        private final Map<OverrideSlot<?>, Object> values = new HashMap<>();

        @Override
        public <T> void set(OverrideSlot<T> slot, T value) {
            values.put(slot, value);
        }

        @Override
        public void clear(OverrideSlot<?> slot) {
            values.remove(slot);
        }

        @Override
        public <T> T get(OverrideSlot<T> slot) {
            return slot.type().cast(values.get(slot));
        }
    }
}
