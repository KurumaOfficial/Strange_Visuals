package dev.kuruma.hud.style1;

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

/** Shared card elements for four independently registered layouts: style 1, style 5, style 6 and style 7. */
final class Style1HudStyle implements HudStyle {

    enum Layout {
        STYLE1("style1"), STYLE5("style5"), STYLE6("style6"), STYLE7("style7");

        final String id;

        Layout(String id) {
            this.id = id;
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
        boolean style5 = layout == Layout.STYLE5;
        boolean style6 = layout == Layout.STYLE6;
        boolean style7 = layout == Layout.STYLE7;
        Map<HudElementType<?>, HudRenderer<?>> map = new java.util.HashMap<>();
        put(map, HudElements.WATERMARK, style5 ? new Style5WatermarkRenderer(theme)
            : style6 ? new Style6WatermarkRenderer(theme)
            : style7 ? new Style7WatermarkRenderer(theme) : new WatermarkRenderer(theme));
        put(map, HudElements.GPS, new GpsRenderer(theme));
        put(map, HudElements.POTIONS, style6 ? new Style6PotionsRenderer(theme)
            : style7 ? new Style7PotionsRenderer(theme) : new PotionsRenderer(theme, style5));
        put(map, HudElements.ARMOR, style7 ? new Style7ArmorRenderer(theme) : new ArmorRenderer(theme));
        put(map, HudElements.BOSS_BARS, new BossBarsRenderer(theme));
        put(map, HudElements.SCOREBOARD, new ScoreboardRenderer(theme));
        put(map, HudElements.NOTIFICATIONS, style7 ? new Style7NotificationsRenderer(theme) : new NotificationsRenderer(theme));
        put(map, HudElements.HOT_KEYS, style6 ? new Style6HotKeysRenderer(theme)
            : style7 ? new Style7HotKeysRenderer(theme) : new HotKeysRenderer(theme, style5));
        put(map, HudElements.COOLDOWNS, style6 ? new Style6CooldownsRenderer(theme)
            : style7 ? new Style7CooldownsRenderer(theme) : new CooldownsRenderer(theme));
        put(map, HudElements.INVENTORY, new InventoryRenderer(theme));
        put(map, HudElements.CONSUMABLE, new ConsumableRenderer(theme));
        put(map, HudElements.CROSSHAIR, new dev.kuruma.render.CrossHairRenderer(theme));
        put(map, HudElements.TARGET_HUD, new TargetHudRenderer(theme, style7 ? TargetHudRenderer.Card.STYLE7
            : style6 ? TargetHudRenderer.Card.STYLE6 : TargetHudRenderer.Card.SHARED, unit));
        put(map, HudElements.PLAYER_INFO, style7 ? new Style7PlayerInfoRenderer(theme) : new PlayerInfoRenderer(theme));
        put(map, HudElements.MODULES_LIST, new ModulesListRenderer(theme));
        put(map, HudElements.HOT_BAR, new HotBarRenderer(theme, style5));
        put(map, HudElements.SATURATION, new SaturationRenderer());
        put(map, HudElements.LOW_HP, style6 ? new Style6LowHpRenderer(theme, unit) : new LowHpRenderer(theme));
        put(map, HudElements.HIT_COUNTER, style6 ? new Style6HitCounterRenderer(theme, unit) : new HitCounterRenderer(theme));
        put(map, HudElements.TOTEM_BAR, style6 ? new Style6TotemBarRenderer() : new TotemBarRenderer(theme));
        this.renderers = Map.copyOf(map);
        this.itemDecorator = new Style1ItemDecorator(theme);
    }

    /**
     * Pairs an element type with a renderer of the same view type. In style 6 the elements its
     * reference lays out in its own unit are drawn in it (ADR-0114).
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
        HudElements.INVENTORY, HudElements.NOTIFICATIONS, HudElements.LOW_HP, HudElements.HIT_COUNTER);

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
