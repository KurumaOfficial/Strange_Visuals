package dev.kuruma.features.hud;

import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureContext;
import dev.kuruma.api.feature.FeatureProvider;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.hud.NotificationService;
import dev.kuruma.api.hud.VanillaHudService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.render.FireOverlayService;
import dev.kuruma.api.render.ItemOverlayService;
import dev.kuruma.api.social.ClientUserService;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.api.world.CooldownFeedService;
import dev.kuruma.api.world.ServerTpsService;
import dev.kuruma.features.hud.armor.ArmorFeature;
import dev.kuruma.features.hud.bossbars.BossBarsFeature;
import dev.kuruma.features.hud.consumable.ConsumableFeature;
import dev.kuruma.features.hud.cooldowns.CoolDownsFeature;
import dev.kuruma.features.hud.crosshair.CrosshairFeature;
import dev.kuruma.features.hud.gps.GpsFeature;
import dev.kuruma.features.hud.hotbar.HotBarFeature;
import dev.kuruma.features.hud.hotkeys.HotKeysFeature;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.features.hud.icons.IconsFeature;
import dev.kuruma.features.hud.inventory.InventoryFeature;
import dev.kuruma.features.hud.itemoverlay.ItemOverlayFeature;
import dev.kuruma.features.hud.moduleslist.ModulesListFeature;
import dev.kuruma.features.hud.nofire.NoFireFeature;
import dev.kuruma.features.hud.notifications.NotificationsFeature;
import dev.kuruma.features.hud.playerinfo.PlayerInfoFeature;
import dev.kuruma.features.hud.potions.PotionsFeature;
import dev.kuruma.features.hud.scoreboard.ScoreBoardFeature;
import dev.kuruma.features.hud.tablist.TabListFeature;
import dev.kuruma.features.hud.targethud.TargetHudFeature;
import dev.kuruma.features.hud.trinket.TrinketFeature;
import dev.kuruma.features.hud.watermark.WatermarkFeature;

/**
 * Feature provider for the HUD feature module.
 */
public final class HudFeatureProvider implements FeatureProvider {
    @Override
    public void registerFeatures(FeatureContext context) {
        FeatureCatalog catalog = context.service(FeatureCatalog.class);
        FeatureBindings bindings = context.service(FeatureBindings.class);
        HudRenderService hud = context.service(HudRenderService.class);
        HudPositionService positions = context.service(HudPositionService.class);
        VanillaHudService vanillaHud = context.service(VanillaHudService.class);
        ThemeService theme = context.service(ThemeService.class);
        LocalizationService localization = context.service(LocalizationService.class);
        FriendService friends = context.service(FriendService.class);
        ClientUserService clientUsers = context.service(ClientUserService.class);
        ServerTpsService serverTps = context.service(ServerTpsService.class);
        FireOverlayService fire = context.service(FireOverlayService.class);
        IconStyle iconStyle = new IconStyle();
        CooldownFeedService cooldownFeed = context.service(CooldownFeedService.class);
        context.features().register(new IconsFeature(iconStyle));
        NotificationsFeature notifications = new NotificationsFeature(
            catalog,
            hud,
            positions,
            theme,
            localization,
            iconStyle
        );
        context.features().register(notifications);
        context.services().register(NotificationService.class, notifications);
        context.features().register(
            new HotKeysFeature(catalog, bindings, hud, positions, theme, localization, iconStyle)
        );
        context.features().register(new TrinketFeature(theme));
        context.features().register(new TabListFeature(friends, clientUsers, theme));
        context.features().register(new ArmorFeature(catalog, hud, theme));
        context.features().register(new WatermarkFeature(hud, positions, theme, iconStyle));
        context.features().register(new HotBarFeature(hud, vanillaHud, theme));
        context.features().register(new CrosshairFeature(hud, vanillaHud, theme));
        context.features().register(
            new ModulesListFeature(catalog, hud, positions, theme, localization)
        );
        context.features().register(new TargetHudFeature(hud, positions, theme));
        context.features().register(
            new PotionsFeature(hud, positions, theme, localization, iconStyle)
        );
        context.features().register(
            new InventoryFeature(hud, positions, theme, localization, iconStyle)
        );
        context.features().register(new ScoreBoardFeature(hud, positions, vanillaHud, theme));
        context.features().register(new PlayerInfoFeature(hud, theme, serverTps, iconStyle));
        context.features().register(new BossBarsFeature(hud, vanillaHud, theme));
        context.features().register(new NoFireFeature(fire));
        context.features().register(new ConsumableFeature(hud, positions, theme));
        context.features().register(
            new CoolDownsFeature(
                hud,
                positions,
                theme,
                iconStyle,
                localization,
                cooldownFeed
            )
        );
        ItemOverlayFeature itemOverlay = new ItemOverlayFeature(theme);
        context.features().register(itemOverlay);
        context.services().register(ItemOverlayService.class, itemOverlay.bridge());
        context.features().register(new GpsFeature(hud, theme, localization));
    }
}
