package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HitCounterView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.LowHpView;
import dev.kuruma.api.hud.TotemBarView;
import dev.kuruma.render.hud.LowHpWarning;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Compact status cards using the active style 4 surface and shared HUD positions. */
final class StatusRenderers {

    private static final float HEIGHT = 42;
    private static final float TEXT = 21;
    private static final float PAD = 12;
    private static final int WHITE = 0xFFFFFFFF;

    private StatusRenderers() {
    }

    record Hits(Look look) implements HudRenderer<HitCounterView> {
        @Override
        public void measure(HitCounterView view, HudBox box) {
            Look.size(box, Math.max(80, look.width(TEXT, label(view, box)) + PAD * 2), HEIGHT);
            var window = Minecraft.getInstance().getWindow();
            float factor = Look.scale();
            float top = WarningPlaces.hitCounterTop(view, window.getGuiScaledHeight() / factor, HEIGHT, factor);
            box.pin((window.getGuiScaledWidth() - box.width()) / 2, top * factor);
        }

        @Override
        public void draw(GuiGraphics graphics, HitCounterView view, HudBox box) {
            view.frame(System.currentTimeMillis());
            float alpha = box.editing() ? 1 : view.appear();
            if (alpha < 0.01f) {
                return;
            }
            float width = Look.units(box.width());
            int color = view.broken() ? HitCounterView.BROKEN : view.color();
            look.begin(graphics, box);
            look.panel(0, 0, width, HEIGHT, 8, alpha);
            String label = label(view, box);
            float size = TEXT * (1 + 0.1f * view.pop());
            look.text(size, label, (width - look.width(size, label)) / 2, Look.centered(size, 18), color, alpha);
            look.fill(PAD, 32, width - 2 * PAD, 3, 1, 0x337F7F7F);
            look.fill(PAD, 32, (width - 2 * PAD) * view.window(), 3, 1, color);
            look.end();
        }

        private static String label(HitCounterView view, HudBox box) {
            return "×" + (box.editing() ? Math.max(2, view.count()) : view.count());
        }
    }

    record Health(Look look) implements HudRenderer<LowHpView> {
        @Override
        public void measure(LowHpView view, HudBox box) {
            Look.size(box, view.heart() ? Math.max(86, look.width(TEXT, view.health()) + 54) : 0,
                view.heart() ? HEIGHT : 0);
            var window = Minecraft.getInstance().getWindow();
            float factor = Look.scale();
            float x = WarningPlaces.lowHpLeft(view, window.getGuiScaledWidth() / factor, Look.units(box.width()));
            float y = WarningPlaces.lowHpMiddle(view, window.getGuiScaledHeight() / factor, factor);
            box.pin(x * factor, y * factor - box.height() / 2);
        }

        @Override
        public void draw(GuiGraphics graphics, LowHpView view, HudBox box) {
            view.frame(System.nanoTime());
            if (!box.editing()) {
                LowHpWarning.edges(graphics, view, graphics.guiWidth(), graphics.guiHeight());
            }
            float alpha = box.editing() ? 1 : view.appear();
            if (!view.heart() || alpha < 0.01f) {
                return;
            }
            float size = 19 * (1 + 0.16f * view.beat());
            look.begin(graphics, box);
            look.panel(0, 0, Look.units(box.width()), HEIGHT, 8, alpha);
            LowHpWarning.heart(graphics, PAD + (19 - size) / 2, (HEIGHT - size) / 2, size, alpha * box.opacity());
            look.text(TEXT, view.health(), 40, Look.centered(TEXT, HEIGHT / 2), LowHpView.color(view.severity()), alpha);
            look.end();
        }
    }

    record Totems(Look look) implements HudRenderer<TotemBarView> {
        private static final ItemStack TOTEM = new ItemStack(Items.TOTEM_OF_UNDYING);

        @Override
        public void measure(TotemBarView view, HudBox box) {
            Look.size(box, Math.max(82, look.width(TEXT, Integer.toString(view.count())) + 58), HEIGHT);
            var window = Minecraft.getInstance().getWindow();
            float right = window.getGuiScaledWidth() / 2f + 91;
            box.pin(right - box.width(), window.getGuiScaledHeight() - 46.5f - view.raise() - box.height() / 2);
        }

        @Override
        public void draw(GuiGraphics graphics, TotemBarView view, HudBox box) {
            look.begin(graphics, box);
            look.panel(0, 0, Look.units(box.width()), HEIGHT, 8, 1);
            look.item(TOTEM, PAD, 8, 26);
            look.text(TEXT, Integer.toString(view.count()), 44, Look.centered(TEXT, HEIGHT / 2),
                view.held() > 0 ? look.accent() : WHITE, 1);
            look.end();
        }
    }
}
