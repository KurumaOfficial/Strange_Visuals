package dev.kuruma.features.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.InventoryView;
import dev.kuruma.api.hud.ItemHighlightView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.style.StyleService;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's Inventory: the main inventory's 27 slots in a panel, tinted with the hot bar's
 * item highlights (ADR-0160).
 */
public final class InventoryFeature extends Feature implements InventoryView {

    /** The main inventory starts after the nine hotbar slots. */
    private static final int FIRST_SLOT = 9;

    private final HeaderSettings header = new HeaderSettings(settings());
    private final GroupSetting style6 = settings().when(this::style6Active).group("style6");
    private final BooleanSetting style6Background = settings().in(style6).when(this::style6Active)
        .bool("style6background", true);
    private final BooleanSetting style6SlotBackground = settings().in(style6).when(this::style6Active)
        .bool("style6slotbackground", false);
    private final FloatSetting style6Scale = settings().in(style6).when(this::style6Active)
        .steppedFloat("style6scale", 1.0f, 0.8f, 2.0f, 0.1f);
    private final HudIconStyle icons;
    private StyleService styles;
    private LocalizationService lang;
    private Overrides overrides;

    public InventoryFeature(HudIconStyle icons) {
        super("inventory", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        styles = services.require(StyleService.class);
        lang = services.require(LocalizationService.class);
    }

    private boolean style6Active() {
        return styles != null && "style6".equals(styles.activeHudTheme());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        services.require(Hud.class).show(HudElements.INVENTORY, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.INVENTORY);
    }

    @Override
    public boolean showHeader() {
        return header.show.get();
    }

    @Override
    public boolean darkenHeader() {
        return header.darken.get();
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public String title() {
        return lang == null ? InventoryView.super.title() : lang.get(nameKey());
    }

    @Override
    public boolean style6Background() {
        return style6Background.get();
    }

    @Override
    public boolean style6SlotBackground() {
        return style6SlotBackground.get();
    }

    @Override
    public float style6Scale() {
        return style6Scale.get();
    }

    @Override
    public ItemHighlightView highlights() {
        ItemHighlightView highlights = overrides == null ? null : overrides.get(OverrideSlots.ITEM_HIGHLIGHTS);
        return highlights == null ? ItemHighlightView.NONE : highlights;
    }

    @Override
    public ItemStack stack(int index) {
        Player player = Minecraft.getInstance().player;
        return player == null ? ItemStack.EMPTY : player.getInventory().getItem(FIRST_SLOT + index);
    }
}
