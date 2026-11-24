package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.core.style.StyleSlot;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.junit.jupiter.api.Test;

/** An element the active style does not draw is drawn by the first installed style that does. */
class HudEntryFallbackTest {

    private static final HudElementType<HudView> TYPE = new HudElementType<>("test", HudView.class, 0, 0);

    private static final class Renderer implements HudRenderer<HudView> {
        @Override
        public void measure(HudView view, HudBox box) {
        }

        @Override
        public void draw(GuiGraphics graphics, HudView view, HudBox box) {
        }
    }

    private record Style(String id, HudRenderer<HudView> drawn) implements HudStyle {
        @Override
        public String nameKey() {
            return id;
        }

        @SuppressWarnings("unchecked")
        @Override
        public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
            return TYPE.equals(type) ? (HudRenderer<V>) drawn : null;
        }

        @Override
        public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        }
    }

    private static HudEntry<HudView> entry() {
        return new HudEntry<>(TYPE, new HudView() { }, new HudAppear());
    }

    @Test
    void activeStyleDrawsItsOwnElements() {
        Renderer own = new Renderer();
        Style active = new Style("active", own);
        HudEntry<HudView> entry = entry();
        assertSame(own, entry.renderer(active, List.of(new Style("other", new Renderer()), active)));
        assertFalse(entry.drawnByFallback());
    }

    @Test
    void missingElementFallsBackToFirstInstalledStyleThatDrawsIt() {
        Renderer fallback = new Renderer();
        Style active = new Style("active", null);
        HudEntry<HudView> entry = entry();
        assertSame(fallback, entry.renderer(active, List.of(active, new Style("none", null), new Style("style1", fallback))));
        assertTrue(entry.drawnByFallback());
    }

    @Test
    void noStyleDrawingTheElementLeavesItUndrawn() {
        Style active = new Style("active", null);
        HudEntry<HudView> entry = entry();
        assertNull(entry.renderer(active, List.of(active)));
        assertFalse(entry.drawnByFallback());
    }

    @Test
    void placementsHaveIndependentPositionsAndUseTheSameStyleRenderer() {
        HudElementType<HudView> first = TYPE.placedAs("test_first", 5, 10);
        HudElementType<HudView> second = TYPE.placedAs("test_second", 40, 30);
        HudView view = new HudView() { };
        Renderer renderer = new Renderer();
        Style active = new Style("active", renderer);
        HudEntry<HudView> entry = new HudEntry<>(first, view, new HudAppear());
        assertSame(renderer, entry.renderer(active, List.of(active)));
        assertFalse(entry.drawnByFallback());

        HudHost host = new HudHost(new StyleSlot<>("hud", "active"), () -> 0);
        host.show(TYPE, view);
        host.show(first, view);
        host.show(second, view);
        host.hide(first);

        JsonObject positions = new JsonObject();
        host.write(positions);
        assertEquals(0, positions.getAsJsonObject("test").get("x").getAsInt());
        assertEquals(5, positions.getAsJsonObject("test_first").get("x").getAsInt());
        assertEquals(40, positions.getAsJsonObject("test_second").get("x").getAsInt());
    }
}
