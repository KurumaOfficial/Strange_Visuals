package dev.kuruma.features.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's HotBar: the hotbar, experience level, held item name and action bar drawn in
 * the client's style instead of vanilla's; in the Bars mode health, armour, food and air too.
 */
public final class HotBarFeature extends Feature implements HotBarView {

    private static final VanillaHudElement[] REPLACED = {
        VanillaHudElement.HOTBAR, VanillaHudElement.CONTEXTUAL_BAR,
        VanillaHudElement.SELECTED_ITEM_NAME, VanillaHudElement.OVERLAY_MESSAGE
    };

    private final EnumSetting<StatusMode> statusMode =
        settings().enumValue("statusbarsmode", StatusMode.class, StatusMode.DEFAULT);
    private final BooleanSetting showBinds = settings().bool("showbinds", false);
    private final BooleanSetting highlightItems = settings().bool("highlightitems", false);
    private final BooleanSetting glow = settings().when(this::bars).bool("barsglow", true);
    private final BooleanSetting text = settings().when(this::bars).bool("barstext", true);
    private final BooleanSetting experience = settings().when(this::bars).bool("experiencebar", false);
    private VanillaHud vanilla;
    private Overrides overrides;

    public HotBarFeature() {
        super("hotbar", FeatureCategory.HUD);
    }

    private boolean bars() {
        return statusMode.value() == StatusMode.BARS;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        vanilla = services.require(VanillaHud.class);
        overrides = services.require(Overrides.class);
        for (VanillaHudElement element : REPLACED) {
            vanilla.hide(element);
        }
        services.require(Hud.class).show(HudElements.HOT_BAR, this);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (bars()) {
            vanilla.hide(VanillaHudElement.PLAYER_HEALTH);
        } else {
            vanilla.show(VanillaHudElement.PLAYER_HEALTH);
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.HOT_BAR);
        for (VanillaHudElement element : REPLACED) {
            vanilla.show(element);
        }
        vanilla.show(VanillaHudElement.PLAYER_HEALTH);
        overrides = null;
    }

    private static LocalPlayer player() {
        return Minecraft.getInstance().player;
    }

    @Override
    public StatusMode statusMode() {
        return statusMode.value();
    }

    @Override
    public boolean showSlots() {
        var hidden = overrides == null ? null : overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        return hidden == null || !hidden.effects().contains(OverlayEffect.HOTBAR_SLOTS);
    }

    @Override
    public boolean showBinds() {
        return showBinds.get();
    }

    @Override
    public boolean highlightItems() {
        return highlightItems.get();
    }

    @Override
    public boolean barsGlow() {
        return glow.get();
    }

    @Override
    public boolean barsText() {
        return text.get();
    }

    @Override
    public boolean experienceBar() {
        return experience.get();
    }

    @Override
    public boolean hasContent() {
        return player() != null;
    }

    @Override
    public int selectedSlot() {
        return player() == null ? 0 : player().getInventory().getSelectedSlot();
    }

    @Override
    public ItemStack slot(int index) {
        return player() == null ? ItemStack.EMPTY : player().getInventory().getItem(index);
    }

    @Override
    public ItemStack offhand() {
        return player() == null ? ItemStack.EMPTY : player().getOffhandItem();
    }

    @Override
    public boolean rightHanded() {
        return player() == null || player().getMainArm() == HumanoidArm.RIGHT;
    }

    @Override
    public String bind(int index) {
        var keys = Minecraft.getInstance().options.keyHotbarSlots;
        if (index >= keys.length || keys[index].isUnbound()) {
            return "";
        }
        return keys[index].getTranslatedKeyMessage().getString();
    }

    @Override
    public boolean survival() {
        var mode = Minecraft.getInstance().gameMode;
        return mode != null && mode.hasExperience();
    }

    @Override
    public int experienceLevel() {
        return player() == null ? 0 : player().experienceLevel;
    }

    @Override
    public float experienceProgress() {
        return player() == null ? 0 : player().experienceProgress;
    }

    @Override
    public Component heldName() {
        var gui = Minecraft.getInstance().gui;
        return gui.toolHighlightTimer > 0 && !gui.lastToolHighlight.isEmpty() ? gui.lastToolHighlight.getHoverName() : null;
    }

    @Override
    public float heldNameAlpha() {
        return Math.min(1, Minecraft.getInstance().gui.toolHighlightTimer * 256.0f / 10.0f / 255.0f);
    }

    @Override
    public Component actionBar() {
        var gui = Minecraft.getInstance().gui;
        return gui.overlayMessageTime > 0 && gui.overlayMessageString != null
            && !gui.overlayMessageString.getString().isEmpty() ? gui.overlayMessageString : null;
    }

    @Override
    public float actionBarAlpha() {
        return Math.min(1, Minecraft.getInstance().gui.overlayMessageTime * 256.0f / 10.0f / 255.0f);
    }

    @Override
    public float health() {
        return player() == null ? 0 : player().getHealth();
    }

    @Override
    public float maxHealth() {
        return player() == null ? 20 : player().getMaxHealth();
    }

    @Override
    public float absorption() {
        return player() == null ? 0 : player().getAbsorptionAmount();
    }

    @Override
    public float maxAbsorption() {
        return player() == null ? 20 : player().getMaxAbsorption();
    }

    @Override
    public float armor() {
        return player() == null ? 0 : player().getArmorValue();
    }

    @Override
    public float food() {
        return player() == null ? 0 : player().getFoodData().getFoodLevel();
    }

    @Override
    public float saturation() {
        return player() == null ? 0 : player().getFoodData().getSaturationLevel();
    }

    @Override
    public float air() {
        return player() == null ? 0 : player().getAirSupply();
    }

    @Override
    public float maxAir() {
        return player() == null ? 300 : player().getMaxAirSupply();
    }
}
