package dev.kuruma.api.hud;

import java.util.List;

/**
 * The HUD element types the client knows, with style 1's default positions.
 *
 * <p>Features and styles refer to these constants; a new element type is added here together with
 * its view interface.
 */
public final class HudElements {

    /** The client watermark; style 1 places it at (10, 10). */
    public static final HudElementType<WatermarkView> WATERMARK =
        new HudElementType<>("watermark", WatermarkView.class, 10, 10);
    public static final HudElementType<PotionsView> POTIONS =
        new HudElementType<>("potions", PotionsView.class, 210, 10);
    /** Initial positions leave enough room for the tall style 8 capsules. */
    public static final List<HudElementType<PotionsView>> POTION_SLOTS = List.of(
        POTIONS.placedAs("potions_slot_1", 10, 40),
        POTIONS.placedAs("potions_slot_2", 122, 40),
        POTIONS.placedAs("potions_slot_3", 10, 102),
        POTIONS.placedAs("potions_slot_4", 122, 102));
    /**
     * Style 1 and its siblings pin it beside the hotbar and ignore the position; the others draw it where it
     * is placed, so it starts in the top row, left of the inventory card and right of the screen centre, instead of at
     * (0, 0) on the watermark (ADR-0288).
     */
    public static final HudElementType<ArmorView> ARMOR =
        new HudElementType<>("armor", ArmorView.class, 570, 10);
    /** Placed by its renderer at the top centre. */
    public static final HudElementType<BossBarsView> BOSS_BARS =
        new HudElementType<>("bossbars", BossBarsView.class, 0, 0);
    /** Centred horizontally by its renderer; moved up and down by the user. */
    public static final HudElementType<NotificationsView> NOTIFICATIONS =
        new HudElementType<>("notifications", NotificationsView.class, 0, 50);
    public static final HudElementType<HotKeysView> HOT_KEYS =
        new HudElementType<>("hotkeys", HotKeysView.class, 300, 10);
    public static final HudElementType<CooldownsView> COOLDOWNS =
        new HudElementType<>("cooldowns", CooldownsView.class, 120, 10);
    /** Right of the centre (480 +- 60), where the greeting, the lag notice and the boss bars are shown (ADR-0304). */
    public static final HudElementType<InventoryView> INVENTORY =
        new HudElementType<>("inventory", InventoryView.class, 660, 10);
    public static final HudElementType<ConsumableView> CONSUMABLE =
        new HudElementType<>("consumable", ConsumableView.class, 400, 200);
    /** Placed by its renderer at the bottom centre. */
    public static final HudElementType<HotBarView> HOT_BAR =
        new HudElementType<>("hotbar", HotBarView.class, 0, 0);
    /** A row of saturation icons over the food bar (style 2's Saturation HUD). */
    public static final HudElementType<SaturationView> SATURATION =
        new HudElementType<>("saturation", SaturationView.class, 0, 0);
    /** Starts 105 units in from the right edge. */
    public static final HudElementType<ModulesListView> MODULES_LIST =
        new HudElementType<>("moduleslist", ModulesListView.class, -105, 3);
    /**
     * The renderers of style 1 and its siblings keep it at the bottom and the user moves it sideways; the
     * others draw it where it is placed, so it starts below the watermark (10, 10) instead of on top of it.
     */
    public static final HudElementType<PlayerInfoView> PLAYER_INFO =
        new HudElementType<>("playerinfo", PlayerInfoView.class, 3, 42);
    public static final HudElementType<TargetHudView> TARGET_HUD =
        new HudElementType<>("targethud", TargetHudView.class, 10, 40);
    /** Pinned to the screen centre by its renderer. */
    public static final HudElementType<CrossHairView> CROSSHAIR =
        new HudElementType<>("crosshair", CrossHairView.class, 0, 0);
    public static final HudElementType<ScoreboardView> SCOREBOARD =
        new HudElementType<>("scoreboard", ScoreboardView.class, 10, 100);
    /**
     * Placed by its renderer where the user chose: above the hotbar, under the crosshair or at the
     * bottom right; it also tints the screen's edges.
     */
    public static final HudElementType<LowHpView> LOW_HP =
        new HudElementType<>("lowhp", LowHpView.class, 0, 0);
    /** Placed by its renderer under the crosshair or above the hotbar. */
    public static final HudElementType<HitCounterView> HIT_COUNTER =
        new HudElementType<>("hitcounter", HitCounterView.class, 0, 0);
    /** Placed by its renderer above the right of the hotbar. */
    public static final HudElementType<TotemBarView> TOTEM_BAR =
        new HudElementType<>("totembar", TotemBarView.class, 0, 0);
    /** The item in use in a filling circle; moved by the user. */
    public static final HudElementType<UseProgressView> USE_PROGRESS =
        new HudElementType<>("useprogress", UseProgressView.class, 10, 160);
    /** The movement keys, jump and the mouse buttons as they are held; moved by the user. */
    public static final HudElementType<KeystrokesView> KEYSTROKES =
        new HudElementType<>("keystrokes", KeystrokesView.class, 10, 200);
    /** The nearest primed TNT's fuse in sight and how many there are; moved by the user. */
    public static final HudElementType<InfoCardView> TNT_TIMER =
        new HudElementType<>("tnttimer", InfoCardView.class, 110, 200);
    /** The height fallen so far and what the landing would cost; moved by the user. */
    public static final HudElementType<InfoCardView> FALL_DAMAGE =
        new HudElementType<>("falldamage", InfoCardView.class, 110, 235);
    /** What the computer plays: title, artist, time and cover art (ADR-0461); moved by the user. */
    public static final HudElementType<InfoCardView> MUSIC =
        new HudElementType<>("music", InfoCardView.class, 110, 270);

    /** The player's face, name and role (ADR-0239). */
    public static final HudElementType<PlayerBadgeView> PLAYER_BADGE =
        new HudElementType<>("playerbadge", PlayerBadgeView.class, 10, 74);

    /** The facing in words and degrees; moved by the user. */
    public static final HudElementType<DirectionView> DIRECTION =
        new HudElementType<>("direction", DirectionView.class, 10, 310);
    /** Frames per second, ping and the like as a list; its right edge stays where the user left it. */
    public static final HudElementType<MetricsView> METRICS =
        new HudElementType<>("metrics", MetricsView.class, -110, 130);

    /** A line graph of the last readings of one number; its right edge stays where the user left it. */
    public static final HudElementType<GraphView> GRAPH =
        new HudElementType<>("graph", GraphView.class, -170, 200);
    /** Timers with a bar for a few of the player's own effects; moved by the user. */
    public static final HudElementType<IndicatorView> INDICATOR =
        new HudElementType<>("indicator", IndicatorView.class, 10, 350);
    /** The "server not responding" notice; centred horizontally by its renderer, moved up and down by the user. */
    public static final HudElementType<BannerView> LAG_METER =
        new HudElementType<>("lagmeter", BannerView.class, 0, 70);
    /** The greeting after joining; centred horizontally by its renderer, moved up and down by the user. */
    public static final HudElementType<BannerView> WELCOMER =
        new HudElementType<>("welcomer", BannerView.class, 0, 30);
    /** The player's own model in a card; moved by the user. */
    public static final HudElementType<PlayerModelView> PLAYER_MODEL =
        new HudElementType<>("playermodel", PlayerModelView.class, -70, 270);

    /**
     * Placed by its renderer at the top centre, at 0.08 of the screen's height, over the other
     * elements while it shows (ADR-0187).
     */
    public static final HudElementType<KillStreakView> KILL_STREAK =
        new HudElementType<>("killstreak", KillStreakView.class, 0, 0, true);

    /**
     * Drawn across the whole screen by its renderer: the arrow by the crosshair, the marker where the
     * waypoint is. Over the other elements, so a marker or edge card is never hidden by one.
     */
    public static final HudElementType<GpsView> GPS =
        new HudElementType<>("gps", GpsView.class, 0, 0, true);

    private HudElements() {
    }
}
