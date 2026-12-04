package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.core.style.StyleSlot;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.junit.jupiter.api.Test;

/** {@link HudStyle#elementScale}: the host grows an element about its top left corner and takes its place as scaled (ADR-0445). */
class HudHostScaleTest {

    private static final HudElementType<HudView> TYPE = new HudElementType<>("scaled", HudView.class, 50, 40);

    private static final class Renderer implements HudRenderer<HudView> {
        final Vector2f cornerOnScreen = new Vector2f();
        final Vector2f farCornerOnScreen = new Vector2f();
        float measuredWidth;

        @Override
        public void measure(HudView view, HudBox box) {
            box.size(20, 10);
        }

        @Override
        public void draw(GuiGraphics graphics, HudView view, HudBox box) {
            // Where the element's own corners land on the screen under the transform the host left.
            POSE.transformPosition(box.x(), box.y(), cornerOnScreen);
            POSE.transformPosition(box.x() + box.width(), box.y() + box.height(), farCornerOnScreen);
            measuredWidth = box.drawnWidth();
        }
    }

    private static final Matrix3x2f POSE = new Matrix3x2f();

    private static final class Style implements HudStyle {
        final Renderer renderer = new Renderer();
        float scale = 1;

        @Override
        public String id() {
            return "only";
        }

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
        public float elementScale(HudElementType<?> type) {
            return scale;
        }

        @Override
        public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        }
    }

    private final AtomicLong clock = new AtomicLong(1_000);
    private final Style style = new Style();
    private final StyleSlot<HudStyle> styles = new StyleSlot<>("hud", "only");
    private final HudHost host = new HudHost(styles, clock::get);

    private void frame() {
        clock.addAndGet(250);
        POSE.identity();
        host.render(null, POSE, 400, false);
    }

    private void start() {
        styles.register(style);
        styles.freeze();
        host.start();
        host.show(TYPE, new HudView() { });
    }

    @Test
    void anElementAtHalfScaleKeepsItsCornerAndHalvesItsSize() {
        start();
        style.scale = 0.5f;
        frame();
        assertEquals(50, style.renderer.cornerOnScreen.x, 1e-4f);
        assertEquals(40, style.renderer.cornerOnScreen.y, 1e-4f);
        assertEquals(60, style.renderer.farCornerOnScreen.x, 1e-4f);
        assertEquals(45, style.renderer.farCornerOnScreen.y, 1e-4f);
        assertEquals(10, style.renderer.measuredWidth, 1e-4f);
    }

    @Test
    void anElementAtOneAndAHalfScaleGrowsFromItsCorner() {
        start();
        style.scale = 1.5f;
        frame();
        assertEquals(50, style.renderer.cornerOnScreen.x, 1e-4f);
        assertEquals(80, style.renderer.farCornerOnScreen.x, 1e-4f);
        assertEquals(55, style.renderer.farCornerOnScreen.y, 1e-4f);
    }

    @Test
    void theHostLeavesTheTransformAsItFoundItAndAScaleOfOneDrawsPlainly() {
        start();
        style.scale = 1.25f;
        frame();
        Matrix3x2f after = new Matrix3x2f(POSE);
        assertEquals(new Matrix3x2f(), after);
        style.scale = 1;
        frame();
        assertEquals(70, style.renderer.farCornerOnScreen.x, 1e-4f);
    }
}
