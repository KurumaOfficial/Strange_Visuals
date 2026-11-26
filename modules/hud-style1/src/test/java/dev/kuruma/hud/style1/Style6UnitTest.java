package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.api.hud.Style6Scalable;
import net.minecraft.client.gui.GuiGraphics;
import org.junit.jupiter.api.Test;

final class Style6UnitTest {

    @Test
    void combinesLocalAndGlobalScaleInTheLayoutBoxWithoutMovingItsOrigin() {
        var unit = new Style6Unit(() -> 0.75);
        var renderer = unit.scaled(new Card(unit));
        var box = new HudBox();
        box.position(20, 30);
        renderer.measure(new View(2), box);

        assertEquals(1.5f, unit.factor());
        assertEquals(124.5f, box.width());
        assertEquals(45.0f, box.height());
        assertEquals(20.0f, box.x());
        assertEquals(30.0f, box.y());
    }

    @Test
    void convertsTheAnchorAtNonIntegerScaleUsingTheSameUnitsAsTheCard() {
        var unit = new Style6Unit(() -> 0.625);
        var renderer = unit.scaled(new Card(unit));
        var box = new HudBox();
        box.editing(true);
        renderer.measure(new View(0.8f), box);

        assertTrue(box.pinnedX());
        assertEquals(10.0f, box.pinnedLeft());
        assertEquals(41.5f, box.width());
        assertEquals(15.0f, box.height());
    }

    private record View(float style6Scale) implements HudView, Style6Scalable {
    }

    private record Card(Style6Unit unit) implements HudRenderer<View> {
        @Override
        public void measure(View view, HudBox box) {
            box.size(83, 30);
            if (box.editing()) {
                box.pinX(10 / unit.factor());
            }
        }

        @Override
        public void draw(GuiGraphics graphics, View view, HudBox box) {
            throw new UnsupportedOperationException();
        }
    }
}
