package dev.kuruma.features.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.SaturationView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;

/** Style 2's Saturation HUD: the player's saturation as food icons over the food bar. */
public final class SaturationFeature extends Feature implements SaturationView {

    private final BooleanSetting showNumber = settings().bool("shownumber", true);
    private final BooleanSetting showEmpty = settings().bool("showempty", true);
    private final ColorSetting color = settings().when(() -> showNumber.get()).color("color", 0xFFFFAA00);
    private float saturation;
    private boolean shown;
    private boolean overBars;
    private boolean hunger;
    private boolean lifted;
    private dev.kuruma.api.client.VanillaHud vanilla;
    private Overrides overrides;

    public SaturationFeature() {
        super("saturation", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        vanilla = services.require(dev.kuruma.api.client.VanillaHud.class);
        overrides = services.require(Overrides.class);
        services.require(Hud.class).show(HudElements.SATURATION, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.SATURATION);
        if (overrides != null) {
            overrides.clear(OverrideSlots.AIR_BUBBLES_LIFT);
        }
        lifted = false;
        overrides = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        shown = player != null && !player.isSpectator() && !player.getAbilities().instabuild;
        saturation = player == null ? 0 : player.getFoodData().getSaturationLevel();
        overBars = vanilla != null && vanilla.isHidden(dev.kuruma.api.client.VanillaHudElement.PLAYER_HEALTH);
        hunger = player != null && player.hasEffect(MobEffects.HUNGER);
        boolean lift = rowShown(shown, overBars, showEmpty.get(), saturation);
        if (overrides != null && lift != lifted) {
            lifted = lift;
            if (lift) {
                overrides.set(OverrideSlots.AIR_BUBBLES_LIFT, true);
            } else {
                overrides.clear(OverrideSlots.AIR_BUBBLES_LIFT);
            }
        }
    }

    /**
     * Whether the row of saturation icons is drawn over vanilla's food icons, where vanilla's air bubbles would
     * otherwise be: the player can starve, no layout's bars stand in for vanilla's, and there is something to draw.
     */
    static boolean rowShown(boolean shown, boolean overBars, boolean showEmpty, float saturation) {
        return shown && !overBars && (showEmpty || Math.ceil(saturation) > 0);
    }

    @Override
    public boolean hunger() {
        return hunger;
    }

    @Override
    public float saturation() {
        return saturation;
    }

    @Override
    public boolean showNumber() {
        return showNumber.get();
    }

    @Override
    public int numberColor() {
        return color.get();
    }

    @Override
    public boolean overStatusBars() {
        return overBars;
    }

    @Override
    public boolean showEmpty() {
        return showEmpty.get();
    }

    @Override
    public boolean shown() {
        return shown;
    }
}
