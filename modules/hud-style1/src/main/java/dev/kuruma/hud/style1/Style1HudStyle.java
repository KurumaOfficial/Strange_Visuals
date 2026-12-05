package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.DirectionCard;
import dev.kuruma.render.hud.KillStreakCard;
import dev.kuruma.render.hud.MetricsCard;
import dev.kuruma.render.hud.PlayerBadgeCard;
import dev.kuruma.render.hud.NoticeIsland;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;

/** Shared card elements for five independently registered layouts: style 1, style 5, style 6, style 7 and style 9. */
final class Style1HudStyle implements HudStyle {

    enum Layout {
        STYLE1("style1", SurfaceLook.STYLE1), STYLE5("style5", SurfaceLook.STYLE5), STYLE6("style6", SurfaceLook.STYLE6),
        STYLE7("style7", SurfaceLook.STYLE7), STYLE9("style9", SurfaceLook.STYLE9);

        final String id;
        /** The layout's own design, for what the shared renderers draw in it. */
        final SurfaceLook look;

        Layout(String id, SurfaceLook look) {
            this.id = id;
            this.look = look;
        }
    }

    private final Map<HudElementType<?>, HudRenderer<?>> renderers;
    private final ClientTheme theme;
    private final Layout layout;
    private final Style1ItemDecorator itemDecorator;
    private final Style6Unit unit;

    Style1HudStyle(ClientTheme theme, Layout layout) {
        this.theme = theme;
        this.layout = layout;
        this.unit = new Style6Unit(theme);
        Map<HudElementType<?>, HudRenderer<?>> map = new HashMap<>();
        // Shared by the five layouts.
        put(map, HudElements.GPS, new GpsRenderer(theme, layout.look));
        put(map, HudElements.BOSS_BARS, new BossBarsRenderer(theme));
        put(map, HudElements.SCOREBOARD, new ScoreboardRenderer(theme));
        put(map, HudElements.CONSUMABLE, new ConsumableRenderer(theme));
        put(map, HudElements.CROSSHAIR, new dev.kuruma.render.CrossHairRenderer(theme));
        put(map, HudElements.MODULES_LIST, new ModulesListRenderer(theme, layout == Layout.STYLE9));
        put(map, HudElements.SATURATION, new SaturationRenderer());
        put(map, HudElements.KILL_STREAK, new KillStreakCard(theme, layout.look));
        put(map, HudElements.PLAYER_BADGE, new PlayerBadgeCard(theme, layout.look));
        // Each layout's own; the parity gate reads every arm as one layout (ADR-0145).
        switch (layout) {
            case STYLE1 -> {
                put(map, HudElements.GRAPH, new dev.kuruma.render.hud.GraphCard(theme, layout.look));
                put(map, HudElements.INDICATOR, new dev.kuruma.render.hud.IndicatorCard(theme, layout.look));
                put(map, HudElements.PLAYER_MODEL, new dev.kuruma.render.hud.PlayerModelCard(theme, layout.look));
                put(map, HudElements.DIRECTION, new DirectionCard(theme, layout.look));
                put(map, HudElements.METRICS, new MetricsCard(theme, layout.look));
                put(map, HudElements.LAG_METER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.WELCOMER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.INVENTORY, new InventoryRenderer(theme));
                put(map, HudElements.WATERMARK, new WatermarkRenderer(theme));
                put(map, HudElements.POTIONS, new PotionsRenderer(theme, false));
                put(map, HudElements.ARMOR, new ArmorRenderer(theme));
                put(map, HudElements.NOTIFICATIONS, notices(new NotificationsRenderer(theme)));
                put(map, HudElements.HOT_KEYS, new HotKeysRenderer(theme, false));
                put(map, HudElements.COOLDOWNS, new CooldownsRenderer(theme));
                put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, TargetHudRenderer.Card.SHARED, unit));
                put(map, HudElements.PLAYER_INFO, new PlayerInfoRenderer(theme));
                put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, false));
                put(map, HudElements.LOW_HP, new LowHpRenderer(theme));
                put(map, HudElements.HIT_COUNTER, new HitCounterRenderer(theme));
                put(map, HudElements.TOTEM_BAR, new TotemBarRenderer(theme));
                put(map, HudElements.USE_PROGRESS, new UseProgressRenderer(theme));
                put(map, HudElements.KEYSTROKES, new KeystrokesRenderer(theme));
                put(map, HudElements.TNT_TIMER, new InfoCardRenderer(theme));
                put(map, HudElements.FALL_DAMAGE, new InfoCardRenderer(theme));
                put(map, HudElements.MUSIC, new InfoCardRenderer(theme));
            }
            case STYLE5 -> {
                put(map, HudElements.GRAPH, new dev.kuruma.render.hud.GraphCard(theme, layout.look));
                put(map, HudElements.INDICATOR, new dev.kuruma.render.hud.IndicatorCard(theme, layout.look));
                put(map, HudElements.PLAYER_MODEL, new dev.kuruma.render.hud.PlayerModelCard(theme, layout.look));
                put(map, HudElements.DIRECTION, new DirectionCard(theme, layout.look));
                put(map, HudElements.METRICS, new MetricsCard(theme, layout.look));
                put(map, HudElements.LAG_METER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.WELCOMER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.INVENTORY, new InventoryRenderer(theme));
                put(map, HudElements.WATERMARK, new Style5WatermarkRenderer(theme));
                put(map, HudElements.POTIONS, new PotionsRenderer(theme, true));
                put(map, HudElements.ARMOR, new ArmorRenderer(theme));
                put(map, HudElements.NOTIFICATIONS, notices(new NotificationsRenderer(theme)));
                put(map, HudElements.HOT_KEYS, new HotKeysRenderer(theme, true));
                put(map, HudElements.COOLDOWNS, new CooldownsRenderer(theme));
                put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, TargetHudRenderer.Card.SHARED, unit));
                put(map, HudElements.PLAYER_INFO, new PlayerInfoRenderer(theme));
                put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, true));
                put(map, HudElements.LOW_HP, new LowHpRenderer(theme));
                put(map, HudElements.HIT_COUNTER, new HitCounterRenderer(theme));
                put(map, HudElements.TOTEM_BAR, new TotemBarRenderer(theme));
                put(map, HudElements.USE_PROGRESS, new UseProgressRenderer(theme));
                put(map, HudElements.KEYSTROKES, new KeystrokesRenderer(theme));
                put(map, HudElements.TNT_TIMER, new InfoCardRenderer(theme));
                put(map, HudElements.FALL_DAMAGE, new InfoCardRenderer(theme));
                put(map, HudElements.MUSIC, new dev.kuruma.render.hud.MusicIsland(theme, dev.kuruma.render.SurfaceLook.STYLE5, new InfoCardRenderer(theme)));
            }
            case STYLE6 -> {
                put(map, HudElements.GRAPH, new dev.kuruma.render.hud.GraphCard(theme, layout.look));
                put(map, HudElements.INDICATOR, new dev.kuruma.render.hud.IndicatorCard(theme, layout.look));
                put(map, HudElements.PLAYER_MODEL, new dev.kuruma.render.hud.PlayerModelCard(theme, layout.look));
                put(map, HudElements.DIRECTION, new DirectionCard(theme, layout.look));
                put(map, HudElements.METRICS, new MetricsCard(theme, layout.look));
                put(map, HudElements.LAG_METER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.WELCOMER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.INVENTORY, new Style6InventoryRenderer(theme));
                put(map, HudElements.WATERMARK, new Style6WatermarkRenderer(theme));
                put(map, HudElements.POTIONS, new Style6PotionsRenderer(theme));
                put(map, HudElements.ARMOR, new ArmorRenderer(theme, true));
                put(map, HudElements.NOTIFICATIONS, notices(new Style6NotificationsRenderer(theme, unit)));
                put(map, HudElements.HOT_KEYS, new Style6HotKeysRenderer(theme));
                put(map, HudElements.COOLDOWNS, new Style6CooldownsRenderer(theme));
                put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, TargetHudRenderer.Card.STYLE6, unit));
                put(map, HudElements.PLAYER_INFO, new PlayerInfoRenderer(theme));
                put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, false));
                put(map, HudElements.LOW_HP, new Style6LowHpRenderer(theme, unit));
                put(map, HudElements.HIT_COUNTER, new Style6HitCounterRenderer(theme, unit));
                put(map, HudElements.TOTEM_BAR, new Style6TotemBarRenderer());
                put(map, HudElements.USE_PROGRESS, new Style6UseProgressRenderer(theme));
                put(map, HudElements.KEYSTROKES, new Style6KeystrokesRenderer(theme));
                put(map, HudElements.TNT_TIMER, new Style6InfoCardRenderer(theme));
                put(map, HudElements.FALL_DAMAGE, new Style6InfoCardRenderer(theme));
                put(map, HudElements.MUSIC, new Style6MusicRenderer(theme));
            }
            case STYLE7 -> {
                put(map, HudElements.GRAPH, new dev.kuruma.render.hud.GraphCard(theme, layout.look));
                put(map, HudElements.INDICATOR, new dev.kuruma.render.hud.IndicatorCard(theme, layout.look));
                put(map, HudElements.PLAYER_MODEL, new dev.kuruma.render.hud.PlayerModelCard(theme, layout.look));
                put(map, HudElements.DIRECTION, new DirectionCard(theme, layout.look));
                put(map, HudElements.METRICS, new MetricsCard(theme, layout.look));
                put(map, HudElements.LAG_METER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.WELCOMER, new dev.kuruma.render.hud.BannerCard(theme, layout.look));
                put(map, HudElements.INVENTORY, new InventoryRenderer(theme));
                put(map, HudElements.WATERMARK, new Style7WatermarkRenderer(theme));
                put(map, HudElements.POTIONS, new Style7PotionsRenderer(theme));
                put(map, HudElements.ARMOR, new Style7ArmorRenderer(theme));
                put(map, HudElements.NOTIFICATIONS, notices(new Style7NotificationsRenderer(theme)));
                put(map, HudElements.HOT_KEYS, new Style7HotKeysRenderer(theme));
                put(map, HudElements.COOLDOWNS, new Style7CooldownsRenderer(theme));
                put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, TargetHudRenderer.Card.STYLE7, unit));
                put(map, HudElements.PLAYER_INFO, new Style7PlayerInfoRenderer(theme));
                put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, false));
                put(map, HudElements.LOW_HP, new LowHpRenderer(theme));
                put(map, HudElements.HIT_COUNTER, new HitCounterRenderer(theme));
                put(map, HudElements.TOTEM_BAR, new TotemBarRenderer(theme));
                put(map, HudElements.USE_PROGRESS, new UseProgressRenderer(theme));
                put(map, HudElements.KEYSTROKES, new KeystrokesRenderer(theme));
                put(map, HudElements.TNT_TIMER, new InfoCardRenderer(theme));
                put(map, HudElements.FALL_DAMAGE, new InfoCardRenderer(theme));
                put(map, HudElements.MUSIC, new Style7MusicRenderer(theme));
            }
            case STYLE9 -> {
                put(map, HudElements.GRAPH, new Style9GraphRenderer(theme));
                put(map, HudElements.INDICATOR, new Style9IndicatorRenderer(theme));
                put(map, HudElements.PLAYER_MODEL, new Style9PlayerModelRenderer(theme));
                // Style 9's own elements are the reference's bare text (ADR-0411); the rest keep the shared cards in its look.
                put(map, HudElements.DIRECTION, new Style9DirectionRenderer(theme));
                put(map, HudElements.METRICS, new Style9MetricsRenderer(theme));
                put(map, HudElements.LAG_METER, new Style9BannerRenderer(theme));
                put(map, HudElements.WELCOMER, new Style9BannerRenderer(theme));
                put(map, HudElements.INVENTORY, new Style9InventoryRenderer(theme));
                put(map, HudElements.WATERMARK, new Style9WatermarkRenderer(theme));
                put(map, HudElements.POTIONS, new Style9PotionsRenderer(theme));
                put(map, HudElements.ARMOR, new Style9ArmorRenderer(theme));
                put(map, HudElements.NOTIFICATIONS, notices(new Style9NotificationsRenderer(theme)));
                put(map, HudElements.HOT_KEYS, new HotKeysRenderer(theme, false));
                put(map, HudElements.COOLDOWNS, new CooldownsRenderer(theme));
                put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, TargetHudRenderer.Card.SHARED, unit));
                put(map, HudElements.PLAYER_INFO, new Style9PlayerInfoRenderer(theme));
                put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, false));
                put(map, HudElements.LOW_HP, new LowHpRenderer(theme));
                put(map, HudElements.HIT_COUNTER, new HitCounterRenderer(theme));
                put(map, HudElements.TOTEM_BAR, new Style9TotemBarRenderer(theme));
                put(map, HudElements.USE_PROGRESS, new UseProgressRenderer(theme));
                put(map, HudElements.KEYSTROKES, new KeystrokesRenderer(theme));
                put(map, HudElements.TNT_TIMER, new InfoCardRenderer(theme));
                put(map, HudElements.FALL_DAMAGE, new InfoCardRenderer(theme));
                put(map, HudElements.MUSIC, new Style9MusicRenderer(theme));
            }
        }
        this.renderers = Map.copyOf(map);
        this.itemDecorator = new Style1ItemDecorator(theme);
    }

    /**
     * The layout's notification stack, or style 5's island when the user chose it (ADR-0186). The
     * island sits outside style 6's unit: it keeps the reference's GUI units in every layout.
     */
    private HudRenderer<NotificationsView> notices(HudRenderer<NotificationsView> stack) {
        return new NoticeIsland(theme, layout.look, layout == Layout.STYLE6 ? unit.scaled(stack) : stack);
    }

    /**
     * Pairs an element type with a renderer of the same view type. In style 6 the elements its
     * reference lays out in its own unit are drawn in it (ADR-0115).
     */
    private <V extends HudView> void put(
        Map<HudElementType<?>, HudRenderer<?>> map, HudElementType<V> type, HudRenderer<V> renderer) {
        HudRenderer<V> placed = layout == Layout.STYLE6 && STYLE6_UNIT.contains(type) ? unit.scaled(renderer) : renderer;
        map.put(type, new DesignedRenderer<>(theme, placed));
    }

    /**
     * The elements style 6's reference draws in its unit of two screen pixels; the rest - the
     * game's own bars and what sits by the hotbar - stay in GUI units, as there.
     */
    private static final java.util.Set<HudElementType<?>> STYLE6_UNIT = java.util.Set.of(HudElements.WATERMARK,
        HudElements.POTIONS, HudElements.HOT_KEYS, HudElements.COOLDOWNS, HudElements.TARGET_HUD,
        HudElements.INVENTORY, HudElements.LOW_HP, HudElements.HIT_COUNTER, HudElements.USE_PROGRESS,
        HudElements.KEYSTROKES, HudElements.TNT_TIMER, HudElements.FALL_DAMAGE, HudElements.MUSIC);

    @Override
    public String id() {
        return layout.id;
    }

    @Override
    public boolean supportsDesign() {
        return true;
    }

    @Override
    public String nameKey() {
        return "style.hud." + layout.id + ".name";
    }

    // The map is keyed by element type and every value was put in under the type of its own view.
    @SuppressWarnings("unchecked")
    @Override
    public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
        return (HudRenderer<V>) renderers.get(type);
    }

    @Override
    public float elementScale(HudElementType<?> type) {
        return dev.kuruma.render.hud.Style5Scale.of(theme, type);
    }

    @Override
    public dev.kuruma.api.hud.ItemDecorator itemDecorator() {
        return itemDecorator;
    }

    /** The reference draws guides as half-transparent text colour. */
    @Override
    public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        Style1Palette.use(theme);
        Draw.rect(graphics, x, y, width, height, Style1Palette.text(0.5f));
    }

    private record DesignedRenderer<V extends HudView>(ClientTheme theme, HudRenderer<V> renderer) implements HudRenderer<V> {
        @Override
        public void measure(V view, HudBox box) {
            Style1Palette.use(theme);
            renderer.measure(view, box);
        }

        @Override
        public void draw(GuiGraphics graphics, V view, HudBox box) {
            renderer.draw(graphics, view, box);
        }
    }
}
