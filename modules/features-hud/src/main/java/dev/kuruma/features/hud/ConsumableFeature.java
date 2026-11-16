package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.ConsumableView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** The reference's Consumable: how many of each chosen consumable the player carries. */
public final class ConsumableFeature extends Feature implements ConsumableView {

    /** The consumables on offer, in the reference's order. */
    public enum Kind {
        SNOWBALL(Items.SNOWBALL), EGG(Items.EGG), WIND_CHARGE(Items.WIND_CHARGE), GOLDEN_APPLE(Items.GOLDEN_APPLE),
        ENCHANTED_GOLDEN_APPLE(Items.ENCHANTED_GOLDEN_APPLE), ARROW(Items.ARROW), SPECTRAL_ARROW(Items.SPECTRAL_ARROW),
        TIPPED_ARROW(Items.TIPPED_ARROW), TOTEM(Items.TOTEM_OF_UNDYING), CHORUS_FRUIT(Items.CHORUS_FRUIT),
        ENDER_PEARL(Items.ENDER_PEARL), FIREWORK_ROCKET(Items.FIREWORK_ROCKET), EXPERIENCE_BOTTLE(Items.EXPERIENCE_BOTTLE);

        final Item item;

        Kind(Item item) {
            this.item = item;
        }
    }

    private final GroupSetting items = settings().group("items");
    private final MultiSelectSetting<Kind> kinds = settings().in(items).multiSelect("itemtypes", Kind.class,
        List.of(Kind.values()), List.of(Kind.GOLDEN_APPLE, Kind.ENCHANTED_GOLDEN_APPLE, Kind.TOTEM, Kind.ENDER_PEARL));
    private final GroupSetting display = settings().group("display");
    private final EnumSetting<Layout> layout = settings().in(display).enumValue("layout", Layout.class, Layout.LINE);
    private final BooleanSetting showCount = settings().in(display).bool("showcount", true);
    private final FloatSetting scale = settings().in(display).floating("scale", 1.0f, 0.5f, 2.0f);
    private final BooleanSetting background = settings().in(display).bool("showbackground", true);
    private final List<ItemStack> stacks = new ArrayList<>();

    public ConsumableFeature() {
        super("consumable", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.CONSUMABLE, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.CONSUMABLE);
        stacks.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        stacks.clear();
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        Inventory inventory = player.getInventory();
        for (Kind kind : kinds.value().selected()) {
            int count = 0;
            for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
                ItemStack stack = inventory.getItem(slot);
                if (!stack.isEmpty() && stack.getItem() == kind.item) {
                    count += stack.getCount();
                }
            }
            if (count > 0) {
                stacks.add(new ItemStack(kind.item, count));
            }
        }
    }

    @Override
    public Layout layout() {
        return layout.value();
    }

    @Override
    public boolean showCount() {
        return showCount.get();
    }

    @Override
    public float scale() {
        return scale.get();
    }

    @Override
    public boolean showBackground() {
        return background.get();
    }

    @Override
    public int size() {
        return stacks.size();
    }

    @Override
    public ItemStack stack(int index) {
        return stacks.get(index);
    }
}
