package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.style.StyleService;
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

    private final EnumSetting<Durability> style6Durability = settings().when(this::style6Active)
        .enumValue("style6durability", Durability.class, Durability.BAR);
    private final BooleanSetting showDamage = settings().when(this::style7Active).bool("showdamage", true);
    private final BooleanSetting vertical = settings().bool("vertical", false);
    private final BooleanSetting background = settings().bool("background", true);
    private final HotBarFeature hotBar;
    private dev.kuruma.api.feature.FeatureCatalog catalog;
    private StyleService styles;

    public ArmorFeature(HotBarFeature hotBar) {
        super("armor", FeatureCategory.HUD);
        this.hotBar = hotBar;
    }

    @Override
    public boolean styledHotbar() {
        return catalog != null && catalog.isEnabled(hotBar.id());
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        styles = services.require(StyleService.class);
    }

    private boolean style6Active() {
        return styles != null && "style6".equals(styles.activeHudTheme());
    }

    private boolean style7Active() {
        return styles != null && "style7".equals(styles.activeHudTheme());
    }

    @Override
    public boolean showDamage() {
        return showDamage.get();
    }

    @Override
    public boolean vertical() {
        return vertical.get();
    }

    @Override
    public boolean background() {
        return background.get();
    }

    @Override
    public Durability style6Durability() {
        return style6Durability.value();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        catalog = services.require(dev.kuruma.api.feature.FeatureCatalog.class);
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
