package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** The reference's Armor: the worn armour beside the hotbar. */
public final class ArmorFeature extends Feature implements ArmorView {

    private static final EquipmentSlot[] SLOTS = {
        EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD
    };

    public ArmorFeature() {
        super("armor", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.ARMOR, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.ARMOR);
    }

    @Override
    public ItemStack stack(int index) {
        Player player = Minecraft.getInstance().player;
        return player == null ? ItemStack.EMPTY : player.getItemBySlot(SLOTS[index]);
    }

    @Override
    public boolean rightHanded() {
        Player player = Minecraft.getInstance().player;
        return player == null || player.getMainArm() == HumanoidArm.RIGHT;
    }
}
