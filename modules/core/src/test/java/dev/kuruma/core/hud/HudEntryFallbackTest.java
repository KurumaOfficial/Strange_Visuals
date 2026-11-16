package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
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
            return (HudRenderer<V>) drawn;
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
        assertSame(fallback, entry.renderer(active, List.of(active, new Style("none", null), new Style("soup", fallback))));
        assertTrue(entry.drawnByFallback());
    }

    @Test
    void noStyleDrawingTheElementLeavesItUndrawn() {
        Style active = new Style("active", null);
        HudEntry<HudView> entry = entry();
        assertNull(entry.renderer(active, List.of(active)));
        assertFalse(entry.drawnByFallback());
    }
}
