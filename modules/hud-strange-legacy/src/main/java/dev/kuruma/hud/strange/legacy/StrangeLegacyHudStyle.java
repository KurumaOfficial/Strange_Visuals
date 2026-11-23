package dev.kuruma.hud.strange.legacy;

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
 * The Strange Legacy HUD style. It draws the elements Strange Visuals 1.6.0 has as the reference
 * does, and every other element - GPS, notifications, consumables, the item overlay - in the
 * reference's language (ADR-0026); the crosshair is the shared one, its look being its own setting.
 */
final class StrangeLegacyHudStyle implements HudStyle {

    static final String ID = "strange_legacy";

    private final Map<HudElementType<?>, HudRenderer<?>> renderers;
    private final Kit kit;
    private final StrangeItemDecorator itemDecorator;

    StrangeLegacyHudStyle(Kit kit) {
        this.kit = kit;
        Map<HudElementType<?>, HudRenderer<?>> map = new HashMap<>();
        put(map, HudElements.WATERMARK, new WatermarkRenderer(kit));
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
        put(map, HudElements.HOT_BAR, new HotBarRenderer(new LegacyHotBarPaint(kit)));
        put(map, HudElements.CROSSHAIR, new dev.kuruma.render.CrossHairRenderer(kit.theme()));
        put(map, HudElements.CONSUMABLE, new ConsumableRenderer(kit));
        put(map, HudElements.GPS, new GpsRenderer(kit));
        put(map, HudElements.NOTIFICATIONS, new NotificationsRenderer(kit));
        put(map, HudElements.SATURATION, new SaturationRenderer(kit));
        this.renderers = Map.copyOf(map);
        this.itemDecorator = new StrangeItemDecorator(kit);
    }

    private static <V extends HudView> void put(
        Map<HudElementType<?>, HudRenderer<?>> map, HudElementType<V> type, HudRenderer<V> renderer) {
        map.put(type, renderer);
    }

    @Override
    public dev.kuruma.api.hud.ItemDecorator itemDecorator() {
        return itemDecorator;
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public String nameKey() {
        return "style.hud.strange_legacy.name";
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
}
