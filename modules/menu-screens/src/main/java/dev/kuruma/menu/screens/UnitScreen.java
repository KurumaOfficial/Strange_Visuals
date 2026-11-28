package dev.kuruma.menu.screens;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.StyleUnits;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * A start screen drawn in its style's own unit, as its reference draws it: a fixed number of frame
 * pixels to the unit whatever Minecraft's GUI scale is, or one GUI pixel with the shared "unit
 * scale" setting at GAME. Each frame the screen lays out its click boxes again; a left click runs the
 * topmost box under the pointer, and the pointer turns into a hand over one.
 */
public abstract class UnitScreen extends Screen {

    private static final int MAX_REGIONS = 64;

    protected final StartScreenContext context;
    private final ClientTheme theme;
    private final float framePixels;
    private final float[] boxes = new float[MAX_REGIONS * 4];
    private final Runnable[] actions = new Runnable[MAX_REGIONS];
    private int regions;
    private boolean pointing;
    /** GUI pixels per unit. */
    protected float unit = 1;
    /** The screen's size in units. */
    protected float wide;
    protected float high;
    /** The pointer in units. */
    protected float pointerX;
    protected float pointerY;

    protected UnitScreen(Component title, StartScreenContext context, float framePixels) {
        super(title);
        this.context = context;
        this.theme = context.services().require(ClientTheme.class);
        this.framePixels = framePixels;
    }

    /** Measures the screen in units and starts drawing in them; pair with {@link #endUnits}. */
    protected final void beginUnits(GuiGraphics graphics, int mouseX, int mouseY) {
        unit = guiPerUnit(theme);
        wide = width / unit;
        high = height / unit;
        pointerX = mouseX / unit;
        pointerY = mouseY / unit;
        regions = 0;
        pointing = false;
        graphics.pose().pushMatrix();
        graphics.pose().scale(unit, unit);
    }

    /**
     * GUI pixels per unit for this frame: {@code framePixels} frame pixels by default, or one GUI
     * pixel with the shared unit scale at GAME. A style laid out on a fixed design height overrides it.
     */
    protected float guiPerUnit(ClientTheme theme) {
        return StyleUnits.guiPerUnit(theme.unitScale(), framePixels, minecraft.getWindow().getGuiScale());
    }

    protected final void endUnits(GuiGraphics graphics) {
        graphics.pose().popMatrix();
        if (pointing) {
            graphics.requestCursor(CursorTypes.POINTING_HAND);
        }
    }

    /** Whether the pointer is in the box, edges included. */
    public final boolean over(float x, float y, float w, float h) {
        return pointerX >= x && pointerY >= y && pointerX <= x + w && pointerY <= y + h;
    }

    /** Asks for the hand cursor this frame. */
    public final void point() {
        pointing = true;
    }

    /** A box that runs {@code action} when clicked this frame; later boxes lie on top. */
    protected final void region(float x, float y, float w, float h, Runnable action) {
        if (regions == MAX_REGIONS) {
            throw new IllegalStateException("More than " + MAX_REGIONS + " click boxes on " + getClass().getSimpleName());
        }
        int at = regions * 4;
        boxes[at] = x;
        boxes[at + 1] = y;
        boxes[at + 2] = w;
        boxes[at + 3] = h;
        actions[regions++] = action;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            float x = (float) event.x() / unit;
            float y = (float) event.y() / unit;
            for (int i = regions - 1; i >= 0; i--) {
                int at = i * 4;
                if (x >= boxes[at] && y >= boxes[at + 1] && x <= boxes[at] + boxes[at + 2] && y <= boxes[at + 1] + boxes[at + 3]) {
                    actions[i].run();
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }
}
