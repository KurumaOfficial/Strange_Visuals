package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.render.hud.HotBarRenderer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;

/**
 * A complete layout of the style 2 HUD family. The crosshair uses its own settings and the
 * other elements draw through the layout's paint kit.
 */
final class Style2HudStyle implements HudStyle {

    private final Map<HudElementType<?>, HudRenderer<?>> renderers;
    private final Kit kit;
    private final Style2ItemDecorator itemDecorator;

    Style2HudStyle(Kit kit) {
        this.kit = kit;
        Map<HudElementType<?>, HudRenderer<?>> map = new HashMap<>();
        // Style 8's own watermark, after its reference (ADR-0488); the other layouts keep the shared one.
        if (kit.layout() == Style2HudLayout.MODERN) {
            put(map, HudElements.WATERMARK, new Style8WatermarkRenderer(kit));
        } else {
            put(map, HudElements.WATERMARK, new WatermarkRenderer(kit));
        }
        put(map, HudElements.MODULES_LIST, new ModulesListRenderer(kit));
        put(map, HudElements.PLAYER_INFO, new PlayerInfoRenderer(kit));
        put(map, HudElements.HOT_KEYS, new HotKeysRenderer(kit));
        put(map, HudElements.INVENTORY, new InventoryRenderer(kit));
        put(map, HudElements.POTIONS, new PotionsRenderer(kit));
        put(map, HudElements.COOLDOWNS, new CooldownsRenderer(kit));
        put(map, HudElements.ARMOR, new ArmorRenderer(kit));
        put(map, HudElements.BOSS_BARS, new BossBarsRenderer(kit));
        put(map, HudElements.SCOREBOARD, new ScoreboardRenderer(kit));
        put(map, HudElements.TARGET_HUD, new TargetHudRenderer(kit));
        put(map, HudElements.HOT_BAR, new HotBarRenderer(new Style2HotBarPaint(kit)));
        put(map, HudElements.CROSSHAIR, new dev.kuruma.render.CrossHairRenderer(kit.theme()));
        put(map, HudElements.CONSUMABLE, new ConsumableRenderer(kit));
        put(map, HudElements.GPS, new GpsRenderer(kit, new dev.kuruma.render.WaypointMarks(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2)));
        // The stack, or style 5's island in this family's design (ADR-0186).
        put(map, HudElements.NOTIFICATIONS, new dev.kuruma.render.hud.NoticeIsland(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2, new NotificationsRenderer(kit)));
        put(map, HudElements.SATURATION, new SaturationRenderer(kit));
        put(map, HudElements.LOW_HP, new LowHpRenderer(kit));
        put(map, HudElements.HIT_COUNTER, new HitCounterRenderer(kit));
        put(map, HudElements.TOTEM_BAR, new TotemBarRenderer(kit));
        put(map, HudElements.USE_PROGRESS, new UseProgressRenderer(kit));
        put(map, HudElements.KEYSTROKES, new KeystrokesRenderer(kit));
        put(map, HudElements.TNT_TIMER, new InfoCardRenderer(kit));
        put(map, HudElements.FALL_DAMAGE, new InfoCardRenderer(kit));
        put(map, HudElements.MUSIC, new MusicRenderer(kit));
        put(map, HudElements.KILL_STREAK, new dev.kuruma.render.hud.KillStreakCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.DIRECTION, new dev.kuruma.render.hud.DirectionCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.METRICS, new dev.kuruma.render.hud.MetricsCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.PLAYER_BADGE, new dev.kuruma.render.hud.PlayerBadgeCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.GRAPH, new dev.kuruma.render.hud.GraphCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.INDICATOR, new dev.kuruma.render.hud.IndicatorCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.LAG_METER, new dev.kuruma.render.hud.BannerCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.WELCOMER, new dev.kuruma.render.hud.BannerCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        put(map, HudElements.PLAYER_MODEL, new dev.kuruma.render.hud.PlayerModelCard(kit.theme(),
            dev.kuruma.render.SurfaceLook.STYLE2));
        this.renderers = Map.copyOf(map);
        this.itemDecorator = new Style2ItemDecorator(kit);
    }

    private <V extends HudView> void put(
        Map<HudElementType<?>, HudRenderer<?>> map, HudElementType<V> type, HudRenderer<V> renderer) {
        map.put(type, new DesignedRenderer<>(kit, renderer));
    }

    @Override
    public float elementScale(HudElementType<?> type) {
        return dev.kuruma.render.hud.Style5Scale.of(kit.theme(), type);
    }

    @Override
    public dev.kuruma.api.hud.ItemDecorator itemDecorator() {
        return itemDecorator;
    }

    @Override
    public String id() {
        return kit.layout().id();
    }

    @Override
    public boolean supportsDesign() {
        return true;
    }

    @Override
    public String nameKey() {
        return "style.hud." + id() + ".name";
    }

    // The map is keyed by element type and every value was put in under the type of its own view.
    @SuppressWarnings("unchecked")
    @Override
    public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
        return (HudRenderer<V>) renderers.get(type);
    }

    /** The reference's layout editor outlines elements in the text colour; guides take it too. */
    @Override
    public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        kit.update();
        dev.kuruma.render.Draw.rect(graphics, x, y, width, height, kit.text(200, 1));
    }

    private record DesignedRenderer<V extends HudView>(Kit kit, HudRenderer<V> renderer) implements HudRenderer<V> {
        @Override
        public void measure(V view, HudBox box) {
            kit.update();
            renderer.measure(view, box);
        }

        @Override
        public void draw(GuiGraphics graphics, V view, HudBox box) {
            renderer.draw(graphics, view, box);
        }
    }
}
