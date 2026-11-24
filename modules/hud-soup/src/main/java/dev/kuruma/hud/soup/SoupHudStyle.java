package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.render.Draw;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;

/** Shared card elements for four independently registered layouts: SOUP, Linken, Pulse and Rain. */
final class SoupHudStyle implements HudStyle {

    enum Layout {
        SOUP("soup"), LINKEN("linken"), PULSE("pulse"), RAIN("rain");

        final String id;

        Layout(String id) {
            this.id = id;
        }
    }

    private final Map<HudElementType<?>, HudRenderer<?>> renderers;
    private final ClientTheme theme;
    private final Layout layout;
    private final SoupItemDecorator itemDecorator;

    SoupHudStyle(ClientTheme theme, Layout layout) {
        this.theme = theme;
        this.layout = layout;
        boolean linken = layout == Layout.LINKEN;
        boolean pulse = layout == Layout.PULSE;
        boolean rain = layout == Layout.RAIN;
        Map<HudElementType<?>, HudRenderer<?>> map = new java.util.HashMap<>();
        put(map, HudElements.WATERMARK, linken ? new LinkenWatermarkRenderer(theme)
            : pulse ? new PulseWatermarkRenderer(theme)
            : rain ? new RainWatermarkRenderer(theme) : new WatermarkRenderer(theme));
        put(map, HudElements.GPS, new GpsRenderer(theme));
        put(map, HudElements.POTIONS, pulse ? new PulsePotionsRenderer(theme)
            : rain ? new RainPotionsRenderer(theme) : new PotionsRenderer(theme, linken));
        put(map, HudElements.ARMOR, rain ? new RainArmorRenderer(theme) : new ArmorRenderer(theme));
        put(map, HudElements.BOSS_BARS, new BossBarsRenderer(theme));
        put(map, HudElements.SCOREBOARD, new ScoreboardRenderer(theme));
        put(map, HudElements.NOTIFICATIONS, rain ? new RainNotificationsRenderer(theme) : new NotificationsRenderer(theme));
        put(map, HudElements.HOT_KEYS, pulse ? new PulseHotKeysRenderer(theme)
            : rain ? new RainHotKeysRenderer(theme) : new HotKeysRenderer(theme, linken));
        put(map, HudElements.COOLDOWNS, pulse ? new PulseCooldownsRenderer(theme)
            : rain ? new RainCooldownsRenderer(theme) : new CooldownsRenderer(theme));
        put(map, HudElements.INVENTORY, new InventoryRenderer(theme));
        put(map, HudElements.CONSUMABLE, new ConsumableRenderer(theme));
        put(map, HudElements.CROSSHAIR, new dev.kuruma.render.CrossHairRenderer(theme));
        put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, rain));
        put(map, HudElements.PLAYER_INFO, rain ? new RainPlayerInfoRenderer(theme) : new PlayerInfoRenderer(theme));
        put(map, HudElements.MODULES_LIST, new ModulesListRenderer(theme));
        put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, linken));
        put(map, HudElements.SATURATION, new SaturationRenderer());
        this.renderers = Map.copyOf(map);
        this.itemDecorator = new SoupItemDecorator(theme);
    }

    /** Pairs an element type with a renderer of the same view type. */
    private <V extends HudView> void put(
        Map<HudElementType<?>, HudRenderer<?>> map, HudElementType<V> type, HudRenderer<V> renderer) {
        map.put(type, new DesignedRenderer<>(theme, renderer));
    }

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
    public dev.kuruma.api.hud.ItemDecorator itemDecorator() {
        return itemDecorator;
    }

    /** The reference draws guides as half-transparent text colour. */
    @Override
    public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        SoupPalette.use(theme);
        Draw.rect(graphics, x, y, width, height, SoupPalette.text(0.5f));
    }

    private record DesignedRenderer<V extends HudView>(ClientTheme theme, HudRenderer<V> renderer) implements HudRenderer<V> {
        @Override
        public void measure(V view, HudBox box) {
            SoupPalette.use(theme);
            renderer.measure(view, box);
        }

        @Override
        public void draw(GuiGraphics graphics, V view, HudBox box) {
            renderer.draw(graphics, view, box);
        }
    }
}
