package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonObject;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.core.style.StyleSlot;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

/** {@link HudBox#startAt}: the renderer's place holds until the user moves the element (ADR-0333). */
class HudHostStartPlaceTest {

    private static final HudElementType<HudView> TYPE = new HudElementType<>("armorlike", HudView.class, 0, 0);

    /** Asks for a start place in every frame and notes where the core put the box. */
    private static final class Renderer implements HudRenderer<HudView> {
        float drawnX = Float.NaN;
        float drawnY = Float.NaN;

        @Override
        public void measure(HudView view, HudBox box) {
            box.size(20, 10);
            box.startAt(300, 200);
        }

        @Override
        public void draw(GuiGraphics graphics, HudView view, HudBox box) {
            drawnX = box.x();
            drawnY = box.y();
        }
    }

    private record Style(String id, Renderer renderer) implements HudStyle {
        @Override
        public String nameKey() {
            return "style";
        }

        @SuppressWarnings("unchecked")
        @Override
        public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
            return (HudRenderer<V>) (type.equals(TYPE) ? renderer : null);
        }

        @Override
        public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        }
    }

    private final AtomicLong clock = new AtomicLong(1_000);
    private final Matrix3x2f pose = new Matrix3x2f();
    private final Renderer renderer = new Renderer();
    private final StyleSlot<HudStyle> styles = new StyleSlot<>("hud", "only");
    private final HudHost host = new HudHost(styles, clock::get);

    private void frame() {
        clock.addAndGet(250);
        host.render(null, pose, 400, false);
    }

    private void start() {
        styles.register(new Style("only", renderer));
        styles.freeze();
        host.start();
        host.show(TYPE, new HudView() { });
    }

    private static JsonObject saved(int x, int y) {
        JsonObject block = new JsonObject();
        JsonObject place = new JsonObject();
        place.addProperty("x", x);
        place.addProperty("y", y);
        block.add(TYPE.id(), place);
        return block;
    }

    @Test
    void anElementNobodyMovedStandsWhereTheRendererStartsIt() {
        start();
        frame();
        assertEquals(300, renderer.drawnX);
        assertEquals(200, renderer.drawnY);
    }

    @Test
    void anElementSavedAtItsFirstPlaceStartsWhereTheRendererSays() {
        host.read(saved(0, 0));
        start();
        frame();
        assertEquals(300, renderer.drawnX);
        assertEquals(200, renderer.drawnY);
    }

    @Test
    void anElementTheUserMovedStaysWhereTheUserPutIt() {
        host.read(saved(40, 30));
        start();
        frame();
        assertEquals(40, renderer.drawnX);
        assertEquals(30, renderer.drawnY);
    }
}
