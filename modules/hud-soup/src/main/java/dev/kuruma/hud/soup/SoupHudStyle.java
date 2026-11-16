package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.render.Draw;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphics;

/** The Soup HUD style. */
final class SoupHudStyle implements HudStyle {

    static final String ID = "soup";

    private final Map<HudElementType<?>, HudRenderer<?>> renderers;
    private final ClientTheme theme;

    SoupHudStyle(ClientTheme theme) {
        this.theme = theme;
        this.renderers = Map.of(
            HudElements.WATERMARK, new WatermarkRenderer(theme),
            HudElements.POTIONS, new PotionsRenderer(theme),
            HudElements.ARMOR, new ArmorRenderer(),
            HudElements.BOSS_BARS, new BossBarsRenderer(theme),
            HudElements.SCOREBOARD, new ScoreboardRenderer(theme),
            HudElements.NOTIFICATIONS, new NotificationsRenderer(theme),
            HudElements.HOT_KEYS, new HotKeysRenderer(theme),
            HudElements.COOLDOWNS, new CooldownsRenderer(theme),
            HudElements.INVENTORY, new InventoryRenderer(theme),
            HudElements.CONSUMABLE, new ConsumableRenderer(theme));
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public String nameKey() {
        return "style.hud.soup.name";
    }

    // The map is keyed by element type and every value was put in under the type of its own view.
    @SuppressWarnings("unchecked")
    @Override
    public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
        return (HudRenderer<V>) renderers.get(type);
    }

    /** The reference draws guides as half-transparent text colour. */
    @Override
    public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        SoupPalette.use(theme.palette());
        Draw.rect(graphics, x, y, width, height, SoupPalette.text(0.5f));
    }
}
