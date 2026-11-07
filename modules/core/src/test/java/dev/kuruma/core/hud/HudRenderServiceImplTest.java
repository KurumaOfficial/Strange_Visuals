package dev.kuruma.core.hud;

import dev.kuruma.api.hud.HudElement;
import net.minecraft.client.gui.GuiGraphics;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudRenderServiceImplTest {
    @Test
    void rendersInRegistrationOrderAndUnregistersIdempotently() {
        HudRenderServiceImpl service = new HudRenderServiceImpl();
        List<String> order = new ArrayList<>();
        service.register(new TestElement("first", order));
        service.register(new TestElement("second", order));

        service.renderAll(null, 0.5f);
        assertEquals(List.of("first", "second"), order);

        service.unregister("first");
        service.unregister("first");
        service.renderAll(null, 0.5f);
        assertEquals(List.of("first", "second", "second"), order);
        assertEquals(1, service.elements().size());
    }

    @Test
    void rejectsDuplicateAndBlankIds() {
        HudRenderServiceImpl service = new HudRenderServiceImpl();
        service.register(new TestElement("first", new ArrayList<>()));

        assertThrows(IllegalArgumentException.class, () ->
            service.register(new TestElement("first", new ArrayList<>()))
        );
        assertThrows(IllegalArgumentException.class, () ->
            service.register(new TestElement(" ", new ArrayList<>()))
        );
    }

    @Test
    void removesElementAfterThreeConsecutiveFailures() {
        HudRenderServiceImpl service = new HudRenderServiceImpl();
        service.register(new FailingElement("broken"));

        service.renderAll(null, 0.0f);
        service.renderAll(null, 0.0f);
        assertEquals(1, service.elements().size());
        service.renderAll(null, 0.0f);

        assertTrue(service.elements().isEmpty());
    }

    private static final class TestElement implements HudElement {
        private final String id;
        private final List<String> order;

        private TestElement(String id, List<String> order) {
            this.id = id;
            this.order = order;
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public void render(GuiGraphics graphics, float partialTick) {
            order.add(id);
        }
    }

    private static final class FailingElement implements HudElement {
        private final String id;

        private FailingElement(String id) {
            this.id = id;
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public void render(GuiGraphics graphics, float partialTick) {
            throw new IllegalStateException("intentional test failure");
        }
    }
}
