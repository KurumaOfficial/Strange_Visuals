package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.TotemBarView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Style 6's Totem Bar: the totems of undying in the inventory and the off hand, counted on the
 * tick, raised over the air bubbles, a ridden animal's hearts and the saturation icons as the
 * reference raises it. Not shown in creative or spectator mode.
 */
public final class TotemBarFeature extends Feature implements TotemBarView {

    /** One row of vanilla status icons. */
    private static final int ROW = 10;

    /** How the sixth layout draws its icons. */
    public enum Icon { DRAWN, PICTURE }

    private final SaturationFeature saturation;
    private final EnumSetting<Icon> icon = settings().enumValue("icon", Icon.class, Icon.DRAWN);
    private FeatureCatalog catalog;
    private int count;
    private int held;
    private int raise;

    public TotemBarFeature(SaturationFeature saturation) {
        super("totembar", FeatureCategory.HUD);
        this.saturation = saturation;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        services.require(Hud.class).show(HudElements.TOTEM_BAR, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.TOTEM_BAR);
        count = 0;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || player.isSpectator() || player.isCreative()) {
            count = 0;
            return;
        }
        int total = 0;
        for (ItemStack stack : player.getInventory().getNonEquipmentItems()) {
            if (stack.is(Items.TOTEM_OF_UNDYING)) {
                total += stack.getCount();
            }
        }
        int inHands = 0;
        if (player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
            total += player.getOffhandItem().getCount();
            inHands++;
        }
        if (player.getMainHandItem().is(Items.TOTEM_OF_UNDYING)) {
            inHands++;
        }
        count = total;
        held = inHands;
        raise = raise(player);
    }

    private int raise(LocalPlayer player) {
        int up = 0;
        if (player.isUnderWater() || player.getAirSupply() < player.getMaxAirSupply()) {
            up += ROW;
        }
        Entity vehicle = player.getVehicle();
        if (vehicle instanceof LivingEntity mount && mount.getMaxHealth() > 20) {
            up += Mth.ceil((mount.getMaxHealth() - 20) / 20) * ROW;
        }
        if (!(vehicle instanceof LivingEntity) && catalog != null && catalog.isEnabled(saturation.id())
            && Mth.floor(player.getFoodData().getSaturationLevel()) > 0) {
            up += ROW;
        }
        return up;
    }

    @Override
    public int count() {
        return count;
    }

    @Override
    public int held() {
        return held;
    }

    @Override
    public int raise() {
        return raise;
    }

    @Override
    public boolean picture() {
        return icon.value() == Icon.PICTURE;
    }
}
