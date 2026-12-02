package dev.kuruma.features.client;

import dev.kuruma.api.client.HandItemFade;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.IntSetting;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Held Item Opacity (ADR-0238): draws the item in the first-person hand translucent, the totem of
 * undying by default so the view past it stays clear, or every item when asked. The item is
 * submitted by vanilla with its own model and light; only its alpha changes, so the order of the
 * hand layers and the sorting of the frame are untouched. The totem that pops up over the screen when one
 * is used has an opacity of its own, "popopacity" (ADR-0293), one hundred percent by default.
 */
public final class HeldItemFadeFeature extends Feature {

    private final IntSetting opacity = settings().integer("opacity", 50, 0, 100);
    private final BooleanSetting everyItem = settings().bool("allitems", false);
    private final IntSetting popOpacity = settings().integer("popopacity", 100, 0, 100);
    private final HandItemFade fade = this::opacityOf;
    private final HandItemFade popFade = this::popOpacityOf;
    private Overrides overrides;

    public HeldItemFadeFeature() {
        super("helditemfade", FeatureCategory.VISUALS);
    }

    /** The opacity the setting gives {@code stack}: the chosen share for the totem or any item, else one. */
    float opacityOf(ItemStack stack) {
        return everyItem.get() || stack.is(Items.TOTEM_OF_UNDYING) ? opacity.get() / 100.0f : 1.0f;
    }

    /**
     * The opacity of the totem that pops up over the screen (ADR-0293): the chosen share, or one by default,
     * which is how vanilla draws it. Only the totem of undying is faded; any other item the game pops up stays as it is.
     */
    float popOpacityOf(ItemStack stack) {
        return stack.is(Items.TOTEM_OF_UNDYING) ? popOpacity.get() / 100.0f : 1.0f;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.HAND_ITEM_FADE, fade);
        overrides.set(OverrideSlots.TOTEM_POP_FADE, popFade);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.HAND_ITEM_FADE);
            overrides.clear(OverrideSlots.TOTEM_POP_FADE);
            overrides = null;
        }
    }
}
