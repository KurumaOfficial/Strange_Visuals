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
import org.junit.jupiter.api.Test;

/** A HUD element that throws is hidden and logged instead of taking the game down (ADR-0146). */
class HudHostFailureTest {

    private static final HudElementType<HudView> BROKEN = new HudElementType<>("broken", HudView.class, 0, 0);
    private static final HudElementType<HudView> STEADY = new HudElementType<>("steady", HudView.class, 0, 0);

    /** Counts its calls and throws while {@code failing}, after moving the transform as a renderer would. */
    private static final class Renderer implements HudRenderer<HudView> {
        private final Matrix3x2f pose;
        boolean failing;
        int drawn;

        Renderer(Matrix3x2f pose) {
            this.pose = pose;
        }

        @Override
        public void measure(HudView view, HudBox box) {
            box.size(10, 10);
            if (failing) {
                pose.translate(50, 50);
                throw new IllegalStateException("renderer failure under test");
            }
        }

        @Override
        public void draw(GuiGraphics graphics, HudView view, HudBox box) {
            drawn++;
        }
    }

    private record Style(String id, Renderer broken, Renderer steady) implements HudStyle {
        @Override
        public String nameKey() {
            return id;
        }

        @SuppressWarnings("unchecked")
        @Override
        public <V extends HudView> HudRenderer<V> renderer(HudElementType<V> type) {
            return (HudRenderer<V>) (type.equals(BROKEN) ? broken : type.equals(STEADY) ? steady : null);
        }

        @Override
        public void drawGuide(GuiGraphics graphics, float x, float y, float width, float height) {
        }
    }

    private final AtomicLong clock = new AtomicLong(1_000);
    private final Matrix3x2f pose = new Matrix3x2f();
    private final Renderer broken = new Renderer(pose);
    private final Renderer steady = new Renderer(pose);
    private final StyleSlot<HudStyle> styles = new StyleSlot<>("hud", "first");
    private final HudHost host = new HudHost(styles, clock::get);

    private void frames(int count) {
        for (int frame = 0; frame < count; frame++) {
            clock.addAndGet(250);
            host.render(null, pose, 400, false);
        }
    }

    @Test
    void aThrowingElementIsHiddenTheOthersGoOnAndShowingItAgainRetries() {
        styles.register(new Style("first", broken, steady));
        styles.register(new Style("second", broken, steady));
        styles.freeze();
        host.start();
        HudView view = new HudView() { };
        host.show(BROKEN, view);
        host.show(STEADY, view);

        broken.failing = true;
        frames(3);
        assertEquals(0, broken.drawn);
        assertEquals(3, steady.drawn);
        assertEquals(new Matrix3x2f(), pose, "the transform is put back after the failure");

        broken.failing = false;
        frames(1);
        assertEquals(0, broken.drawn, "still hidden in the style it failed in");

        host.show(BROKEN, view);
        frames(1);
        assertEquals(1, broken.drawn, "shown again, it is drawn again");

        broken.failing = true;
        frames(1);
        broken.failing = false;
        styles.select("second");
        frames(1);
        assertEquals(2, broken.drawn, "another style draws it again");
        styles.select("first");
        frames(1);
        assertEquals(3, broken.drawn, "switching back also retries the original style");
    }
}
