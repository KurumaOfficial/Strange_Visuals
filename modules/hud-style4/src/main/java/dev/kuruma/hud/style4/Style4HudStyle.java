package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.api.hud.ItemDecorator;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The style 4 HUD style (ADR-0028): the elements style 4 has - watermark, key binds, effects,
 * armour, target - drawn as it draws them, on its shaded panels with its text; every other element
 * and the item decorations drawn in the same language (ADR-0026).
 */
final class Style4HudStyle implements HudStyle {

    static final String ID = "style4";

    private final Map<HudElementType<?>, HudRenderer<?>> renderers;
    private final Style4ItemDecorator decorator;
    private final Look look;

    Style4HudStyle(Look look) {
        this.look = look;
        this.decorator = new Style4ItemDecorator(look);
        Map<HudElementType<?>, HudRenderer<?>> map = new HashMap<>();
        put(map, HudElements.WATERMARK, new WatermarkRenderer(look));
        put(map, HudElements.HOT_KEYS, new HotKeysRenderer(look));
        put(map, HudElements.POTIONS, new PotionsRenderer(look));
        put(map, HudElements.ARMOR, new ArmorRenderer(look));
        put(map, HudElements.TARGET_HUD, new TargetHudRenderer(look));
        put(map, HudElements.BOSS_BARS, new BossBarsRenderer(look));
        put(map, HudElements.CONSUMABLE, new ConsumableRenderer(look));
        put(map, HudElements.COOLDOWNS, new CooldownsRenderer(look));
        put(map, HudElements.GPS, new GpsRenderer(look));
        put(map, HudElements.HOT_BAR, new HotBarRenderer(look));
        put(map, HudElements.INVENTORY, new InventoryRenderer(look));
        put(map, HudElements.MODULES_LIST, new ModulesListRenderer(look));
        // The stack, or style 5's island in this style's design (ADR-0186).
        put(map, HudElements.NOTIFICATIONS, new dev.kuruma.render.hud.NoticeIsland(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4, new NotificationsRenderer(look)));
        put(map, HudElements.PLAYER_INFO, new PlayerInfoRenderer(look));
        put(map, HudElements.SATURATION, new SaturationRenderer(look));
        put(map, HudElements.SCOREBOARD, new ScoreboardRenderer(look));
        put(map, HudElements.HIT_COUNTER, new StatusRenderers.Hits(look));
        put(map, HudElements.LOW_HP, new StatusRenderers.Health(look));
        put(map, HudElements.TOTEM_BAR, new StatusRenderers.Totems(look));
        put(map, HudElements.USE_PROGRESS, new UseProgressRenderer(look));
        put(map, HudElements.KEYSTROKES, new KeystrokesRenderer(look));
        put(map, HudElements.TNT_TIMER, new InfoCardRenderer(look));
        put(map, HudElements.FALL_DAMAGE, new InfoCardRenderer(look));
        put(map, HudElements.MUSIC, new InfoCardRenderer(look));
        put(map, HudElements.KILL_STREAK, new dev.kuruma.render.hud.KillStreakCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.DIRECTION, new dev.kuruma.render.hud.DirectionCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.METRICS, new dev.kuruma.render.hud.MetricsCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.PLAYER_BADGE, new dev.kuruma.render.hud.PlayerBadgeCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.GRAPH, new dev.kuruma.render.hud.GraphCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.INDICATOR, new dev.kuruma.render.hud.IndicatorCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.LAG_METER, new dev.kuruma.render.hud.BannerCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.WELCOMER, new dev.kuruma.render.hud.BannerCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.PLAYER_MODEL, new dev.kuruma.render.hud.PlayerModelCard(look.theme,
            dev.kuruma.render.SurfaceLook.STYLE4));
        put(map, HudElements.CROSSHAIR, new dev.kuruma.render.CrossHairRenderer(look.theme));
        this.renderers = Map.copyOf(map);
    }

    private <V extends HudView> void put(
        Map<HudElementType<?>, HudRenderer<?>> map, HudElementType<V> type, HudRenderer<V> renderer) {
        map.put(type, new DesignedRenderer<>(look, renderer));
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public boolean supportsDesign() {
        return true;
    }

    @Override
    public String nameKey() {
        return "style.hud.style4.name";
    }

    // The map is keyed by element type and every value was put in under the type of its own view.
    @SuppressWarnings("unchecked")
    @Override
    public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
        return (HudRenderer<V>) renderers.get(type);
    }

    @Override
    public float elementScale(HudElementType<?> type) {
        return dev.kuruma.render.hud.Style5Scale.of(look.theme, type);
    }

    @Override
    public ItemDecorator itemDecorator() {
        return decorator;
    }

    /** The layout editor outlines elements in white at a fifth, as the menu's separators. */
    @Override
    public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        look.prepare();
        dev.kuruma.render.Draw.rect(graphics, x, y, width, height, look.ink(0x33FFFFFF));
    }

    private record DesignedRenderer<V extends HudView>(Look look, HudRenderer<V> renderer) implements HudRenderer<V> {
        @Override
        public void measure(V view, HudBox box) {
            look.prepare();
            renderer.measure(view, box);
        }

        @Override
        public void draw(GuiGraphics graphics, V view, HudBox box) {
            renderer.draw(graphics, view, box);
        }
    }
}
