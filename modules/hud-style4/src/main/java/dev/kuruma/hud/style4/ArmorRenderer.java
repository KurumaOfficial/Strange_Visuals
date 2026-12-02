package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.hud.ArmorStart;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's armour: one panel 42 tall, 5 plus 33 per worn piece wide, the helmet first; each
 * piece 28 units big with its durability bar (26 by 2) under it. A piece put on or taken off slides
 * its 33 in or out (exponential, 10 a second) so the panel never jumps. The layout editor shows the
 * four places as faint panels while nothing is worn.
 *
 * <p>The plate is placed freely in the layout editor; until the user moves it, it starts beside the
 * hotbar on the side of the main hand ({@link ArmorView#rightHanded()}, ADR-0333). This style always draws
 * its own plate, so {@link ArmorView#styledHotbar()}, which chooses between style 1's vanilla hotbar
 * slices and its panel, changes nothing here.
 */
final class ArmorRenderer implements HudRenderer<ArmorView> {

    private static final float SLOT = 33;
    private static final float ITEM = 28;
    private static final float HEIGHT = 42;
    private static final float PREVIEW_WIDTH = 137;
    private final Look look;
    private final float[] shown = new float[ArmorView.SLOTS];
    /** The last piece worn in each place, drawn while a taken-off piece slides out. */
    private final ItemStack[] worn = {ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY};
    private long last;
    private boolean empty;
    private boolean column;

    ArmorRenderer(Look look) {
        this.look = look;
    }

    @Override
    public void measure(ArmorView view, HudBox box) {
        long now = System.nanoTime();
        float seconds = last == 0 ? 1 : Math.min(1, (now - last) / 1e9f);
        last = now;
        float factor = 1 - (float) Math.exp(-10 * seconds);
        float width = 5;
        column = view.vertical();
        empty = true;
        for (int slot = 0; slot < ArmorView.SLOTS; slot++) {
            ItemStack stack = view.stack(slot);
            if (!stack.isEmpty()) {
                worn[slot] = stack;
            }
            float target = stack.isEmpty() ? 0 : 1;
            shown[slot] += (target - shown[slot]) * factor;
            if (Math.abs(target - shown[slot]) < 0.001f) {
                shown[slot] = target;
            }
            if (shown[slot] == 0) {
                worn[slot] = ItemStack.EMPTY;
            }
            width += SLOT * shown[slot];
            empty &= shown[slot] == 0;
        }
        if (empty) {
            if (box.editing()) {
                if (column) {
                    Look.size(box, HEIGHT, PREVIEW_WIDTH);
                } else {
                    Look.size(box, PREVIEW_WIDTH, HEIGHT);
                }
            } else {
                box.size(0, 0);
            }
        } else if (column) {
            Look.size(box, HEIGHT, width);
        } else {
            Look.size(box, width, HEIGHT);
        }
        var window = Minecraft.getInstance().getWindow();
        start(view, box, window.getGuiScaledWidth(), window.getGuiScaledHeight());
    }

    /** Where the plate starts, once measured: beside the hotbar on the side of the main hand (ADR-0333). */
    void start(ArmorView view, HudBox box, int screenWidth, int screenHeight) {
        box.startAt(ArmorStart.x(screenWidth, view.rightHanded(), box.width()), ArmorStart.y(screenHeight, box.height()));
    }

    @Override
    public void draw(GuiGraphics graphics, ArmorView view, HudBox box) {
        if (empty && !box.editing()) {
            return;
        }
        look.begin(graphics, box);
        float width = box.width() / Look.scale();
        float height = box.height() / Look.scale();
        if (view.background()) {
            look.panel(0, 0, width, height, 8, 1);
        }
        // Upright, the helmet is on top and the pieces go down the plate instead of along it.
        float at = 5.3f;
        for (int slot = ArmorView.SLOTS - 1; slot >= 0; slot--) {
            float x = column ? (HEIGHT - ITEM) / 2 : at;
            float y = column ? at : 5;
            if (empty) {
                look.panel(x, column ? y : 7, ITEM, ITEM, 4, 0.3f);
                at += SLOT;
                continue;
            }
            float part = shown[slot];
            if (part <= 0) {
                continue;
            }
            ItemStack stack = worn[slot];
            graphics.pose().pushMatrix();
            graphics.pose().translate(x + ITEM / 2, y + ITEM / 2).scale(part).translate(-(x + ITEM / 2), -(y + ITEM / 2));
            look.item(stack, x, y, ITEM);
            if (stack.isDamageableItem()) {
                look.durability(stack, x + 1, y + ITEM + 2, 26, 2);
            }
            graphics.pose().popMatrix();
            at += SLOT * part;
        }
        look.end();
    }
}
