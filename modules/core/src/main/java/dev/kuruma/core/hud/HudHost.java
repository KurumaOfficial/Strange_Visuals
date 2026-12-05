package dev.kuruma.core.hud;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudScaled;
import dev.kuruma.api.hud.HudStyle;
import dev.kuruma.api.hud.HudSurface;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.api.hud.ItemDecorator;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.api.style.StyleSelection;
import dev.kuruma.api.client.ConfigSection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.LongSupplier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Places, animates, persists and drags HUD elements, and has the active HUD style draw them.
 *
 * <p>The behaviour is style 1's: elements sit at whole GUI coordinates; they appear and disappear over
 * 200 ms; in the chat screen the left button drags one, clamped to the screen, snapping within
 * {@value #SNAP} units to the edges of the other elements and to the screen centre, with the line
 * it snapped to drawn as a guide; the layout is saved when the drag ends. Alt held while dragging puts
 * the element exactly where the mouse is; a switch at the top of the screen chooses a grid of
 * {@value HudEditing#GRID} units instead of the neighbours; Ctrl+Z and Ctrl+Y take back and put again
 * the moves, and the middle button sends an element to the place it first had (ADR-0253).
 *
 * <p>The core draws nothing itself. An element whose type the active style does not support is
 * drawn by the first installed style that does, and reported once per style; with no HUD style
 * installed nothing is shown, which is reported once at start. The frame path allocates nothing. Client thread only.
 *
 * <p>An element whose view or renderer throws is not drawn from then on, until it is shown again or
 * the HUD style changes; the failure is logged once as a WARN and the game goes on (ADR-0146). The
 * GUI transform is put back; a scissor the renderer left open lasts to the end of that frame.
 */
public final class HudHost implements Hud, HudSurface, ConfigSection {

    /** Snapping distance of a dragged element, in GUI units. */
    static final int SNAP = 3;
    /** Below this appear progress an element is not drawn. */
    private static final float VISIBLE = 0.01f;
    private static final String KEY = "hud";
    /** Beside the element ids in the saved block; no element has this id. */
    private static final String GRID_KEY = "grid";
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hud");

    private final StyleSelection<HudStyle> styles;
    private final LongSupplier clock;
    private final List<HudEntry<?>> entries = new ArrayList<>();
    private final Map<String, Position> positions = new HashMap<>();
    private HudStyle style;
    private Runnable changed = () -> { };
    private HudEntry<?> dragged;
    private ItemOverlayView itemOverlay;
    /** The GUI transform before an element is drawn, put back when it fails. */
    private final org.joml.Matrix3x2f poseMark = new org.joml.Matrix3x2f();
    private int dragOffsetX;
    private int dragOffsetY;
    private int dragFromX;
    private int dragFromY;
    private final HudEditing editing = new HudEditing();
    /** Whether a dragged element snaps to a grid rather than to the others; saved with the layout. */
    private boolean grid;
    private Function<String, String> text = key -> key;
    /** Where the switch was drawn in this frame; it takes clicks only while the chat shows it. */
    private boolean controlsShown;
    private int switchX;
    private int switchY;
    private int switchWidth;
    private int switchHeight;
    private int hintY;

    /**
     * @param clock milliseconds, for the appear animation
     */
    public HudHost(StyleSelection<HudStyle> styles, LongSupplier clock) {
        this.styles = Objects.requireNonNull(styles, "styles");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /** Starts following the style selection; call once the styles are frozen and the config is read. */
    public void start() {
        style = styles.active().orElse(null);
        styles.addListener(selected -> {
            style = selected;
            for (HudEntry<?> entry : entries) {
                entry.resetFailure();
            }
        });
        if (style == null) {
            LOGGER.warn("No HUD style is installed; HUD elements are not shown");
        }
    }

    @Override
    public <V extends HudView> void show(HudElementType<V> type, V view) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(view, "view");
        long now = clock.getAsLong();
        int index = indexOf(type);
        HudAppear appear = index >= 0 ? entries.get(index).appear : new HudAppear();
        appear.direct(true, now);
        HudEntry<V> entry = new HudEntry<>(type, view, appear);
        if (index >= 0) {
            if (dragged == entries.get(index)) {
                dragged = entry;
            }
            entries.set(index, entry);
        } else {
            entries.add(entry);
        }
        positions.computeIfAbsent(type.id(), id -> new Position(type.defaultX(), type.defaultY()));
    }

    @Override
    public void showItemOverlay(ItemOverlayView view) {
        itemOverlay = Objects.requireNonNull(view, "view");
    }

    @Override
    public void hideItemOverlay() {
        itemOverlay = null;
    }

    private ItemDecorator decorator() {
        return itemOverlay == null || style == null ? null : style.itemDecorator();
    }

    @Override
    public float itemScale() {
        return itemOverlay == null ? 1 : itemOverlay.itemScale();
    }

    @Override
    public boolean decorateBar(GuiGraphics graphics, ItemStack stack, int x, int y) {
        ItemDecorator decorator = decorator();
        return decorator != null && decorator.bar(graphics, itemOverlay, stack, x, y);
    }

    @Override
    public boolean decorateCount(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, String text) {
        ItemDecorator decorator = decorator();
        return decorator != null && decorator.count(graphics, itemOverlay, font, stack, x, y, text);
    }

    @Override
    public boolean decorateCooldown(GuiGraphics graphics, ItemStack stack, int x, int y, float progress) {
        ItemDecorator decorator = decorator();
        return decorator != null && decorator.cooldown(graphics, itemOverlay, stack, x, y, progress);
    }

    @Override
    public void hide(HudElementType<?> type) {
        int index = indexOf(type);
        if (index >= 0) {
            entries.get(index).appear.direct(false, clock.getAsLong());
            if (dragged == entries.get(index)) {
                dragged = null;
            }
        }
    }

    /** Draws the elements in the order they appeared, those {@linkplain HudElementType#overlay() over the rest} last. */
    @Override
    public void render(GuiGraphics graphics, boolean editing) {
        render(graphics, graphics.pose(), graphics.guiWidth(), editing);
    }

    /** {@link #render(GuiGraphics, boolean)} with the transform and width of {@code graphics} given apart, for tests. */
    void render(GuiGraphics graphics, org.joml.Matrix3x2f pose, int screenWidth, boolean editing) {
        long now = clock.getAsLong();
        for (int index = 0; index < entries.size(); index++) {
            if (entries.get(index).appear.hidden(now)) {
                entries.remove(index--);
            }
        }
        for (int pass = 0; pass < 2; pass++) {
            boolean overlays = pass == 1;
            for (int index = 0; index < entries.size(); index++) {
                HudEntry<?> entry = entries.get(index);
                if (entry.type.overlay() != overlays || style == null || entry.failedIn(style)) {
                    continue;
                }
                poseMark.set(pose);
                try {
                    if (editing || entry.view.hasContent()) {
                        draw(graphics, pose, entry, entry.appear.value(now), screenWidth, editing);
                    }
                } catch (RuntimeException e) {
                    pose.set(poseMark);
                    entry.fail(style);
                    LOGGER.warn("HUD element '{}' failed in style '{}'; it is hidden until it is shown again or the"
                        + " HUD style changes", entry.type.id(), style.id(), e);
                }
            }
        }
    }

    private <V extends HudView> void draw(
        GuiGraphics graphics, org.joml.Matrix3x2f pose, HudEntry<V> entry, float opacity, int screenWidth, boolean editing) {
        HudRenderer<V> renderer = entry.renderer(style, styles.available());
        if (renderer == null || entry.drawnByFallback()) {
            entry.reportMissing(style, LOGGER);
        }
        if (renderer == null) {
            return;
        }
        Position position = positions.get(entry.type.id());
        if (position.x < 0) {
            position.x += screenWidth;
        }
        float oldWidth = entry.box.width();
        entry.box.resetRequests();
        entry.box.editing(editing);
        entry.box.scale(style.elementScale(entry.type));
        long started = dev.kuruma.core.perf.Timings.start();
        entry.measure(renderer);
        float scale = entry.box.scale();
        if (entry.box.growsLeft() && oldWidth > 0 && entry != dragged
            && oldWidth != entry.box.width() && position.x + oldWidth * scale / 2 > screenWidth / 2.0f) {
            float right = position.x + oldWidth * scale;
            if (entry.box.fitsHorizontally()) {
                right = Math.min(right, screenWidth);
            }
            position.x = Math.round(right - entry.box.drawnWidth());
        }
        float x = entry.box.fitsHorizontally()
            ? Math.clamp(position.x, 0, Math.max(0, screenWidth - entry.box.drawnWidth())) : position.x;
        if (entry.box.pinned()) {
            entry.box.position(entry.box.pinnedLeft(), entry.box.pinnedY());
        } else if (entry.box.pinnedX()) {
            entry.box.position(entry.box.pinnedLeft(), position.y);
        } else if (entry.box.pinnedYOnly()) {
            entry.box.position(x, entry.box.pinnedY());
        } else if (entry.box.startsAt() && position.x == entry.type.defaultX() && position.y == entry.type.defaultY()) {
            entry.box.position(entry.box.startLeft(), entry.box.startTop());
        } else {
            entry.box.position(x, position.y);
        }
        entry.box.opacity(opacity);
        if (opacity > VISIBLE) {
            if (scale != 1) {
                // The style's scale grows the element about its top left corner (ADR-0445), or about its centre
                // when it asks (the notification island, ADR-0470).
                float left = entry.box.x();
                float top = entry.box.y();
                if (entry.box.scalesAboutCentre()) {
                    left += entry.box.width() / 2;
                    top += entry.box.height() / 2;
                }
                pose.translate(left, top).scale(scale, scale).translate(-left, -top);
            }
            float viewScale = entry.view instanceof HudScaled scaled ? scaled.scale() : 1.0f;
            if (viewScale == 1.0f || !(viewScale > 0.0f)) {
                entry.draw(graphics, renderer);
            } else {
                // Larger or smaller about the box's centre height and its edge nearer the side of the screen.
                HudBox box = entry.box;
                float pivotX = pivotX(box.x(), box.width(), screenWidth);
                float pivotY = box.y() + box.height() / 2.0f;
                graphics.pose().pushMatrix();
                graphics.pose().translate(pivotX * (1.0f - viewScale), pivotY * (1.0f - viewScale));
                graphics.pose().scale(viewScale, viewScale);
                try {
                    entry.draw(graphics, renderer);
                } finally {
                    graphics.pose().popMatrix();
                }
            }
            if (scale != 1) {
                pose.set(poseMark);
            }
        }
        if (dev.kuruma.core.perf.Timings.ENABLED) {
            dev.kuruma.core.perf.Timings.end(entry.profileKey(), started);
        }
    }

    /** The edge of a box that stays put when it is scaled: its right edge on the right half of the screen, else its left. */
    static float pivotX(float x, float width, int screenWidth) {
        return x + width / 2.0f > screenWidth / 2.0f ? x + width : x;
    }

    @Override
    public void renderLayoutEditor(GuiGraphics graphics, int mouseX, int mouseY, boolean free) {
        controlsShown = false;
        if (dragged == null) {
            return;
        }
        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();
        HudBox box = dragged.box;
        boolean moveX = !box.pinnedX();
        boolean moveY = !box.pinnedYOnly();
        int width = Math.round(box.drawnWidth());
        int height = Math.round(box.drawnHeight());
        int wantedX = mouseX + dragOffsetX;
        int wantedY = mouseY + dragOffsetY;
        int x = Math.max(0, Math.min(wantedX, screenWidth - width));
        int y = Math.max(0, Math.min(wantedY, screenHeight - height));
        if (free) {
            // Alt: where the mouse puts it, kept on the screen and no more.
        } else if (grid) {
            for (int line = HudEditing.GRID; line < screenWidth; line += HudEditing.GRID) {
                graphics.fill(line, 0, line + 1, screenHeight, 0x14FFFFFF);
            }
            for (int line = HudEditing.GRID; line < screenHeight; line += HudEditing.GRID) {
                graphics.fill(0, line, screenWidth, line + 1, 0x14FFFFFF);
            }
            x = HudEditing.snap(wantedX, screenWidth - width);
            y = HudEditing.snap(wantedY, screenHeight - height);
        } else {
            int[] snapped = snapToOthers(graphics, moveX, moveY, wantedX, wantedY, x, y, width, height);
            x = snapped[0];
            y = snapped[1];
        }
        Position position = positions.get(dragged.type.id());
        if (moveX) {
            position.x = x;
        }
        if (moveY) {
            position.y = y;
        }
    }

    /** Style 1's snapping: to the edges of the other elements and to the middle of the screen. */
    private int[] snapToOthers(GuiGraphics graphics, boolean moveX, boolean moveY, int wantedX, int wantedY,
                               int x, int y, int width, int height) {
        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();
        for (HudEntry<?> other : entries) {
            if (other == dragged || !other.appear.forwards() || style == null || other.failedIn(style)
                || other.renderer(style, styles.available()) == null) {
                continue;
            }
            int otherX = Math.round(other.box.x());
            int otherY = Math.round(other.box.y());
            int afterX = otherX + Math.round(other.box.drawnWidth()) + SNAP;
            int beforeX = otherX - width - SNAP;
            int belowY = otherY + Math.round(other.box.drawnHeight()) + SNAP;
            int aboveY = otherY - height - SNAP;
            if (moveX && Math.abs(afterX - wantedX) <= SNAP) {
                guide(graphics, afterX - 1.5f, 0, 1, screenHeight);
                x = afterX;
            }
            if (moveX && Math.abs(beforeX - wantedX) <= SNAP) {
                guide(graphics, beforeX + width + 1, 0, 1, screenHeight);
                x = beforeX;
            }
            if (moveY && Math.abs(belowY - wantedY) <= SNAP) {
                guide(graphics, 0, belowY - 1.5f, screenWidth, 1);
                y = belowY;
            }
            if (moveY && Math.abs(aboveY - wantedY) <= SNAP) {
                guide(graphics, 0, aboveY + height + 1, screenWidth, 1);
                y = aboveY;
            }
            if (moveY && Math.abs(otherY - wantedY) <= SNAP) {
                guide(graphics, 0, otherY - 1.5f, screenWidth, 1);
                y = otherY;
            }
        }
        if (moveX && Math.abs(wantedX - (screenWidth - width) / 2.0f) <= SNAP) {
            guide(graphics, screenWidth / 2.0f - 0.5f, 0, 1, screenHeight);
            x = (screenWidth - width) / 2;
        }
        if (moveY && Math.abs(wantedY - (screenHeight - height) / 2.0f) <= SNAP) {
            guide(graphics, 0, screenHeight / 2.0f - 0.5f, screenWidth, 1);
            y = (screenHeight - height) / 2;
        }
        return new int[] {x, y};
    }

    private void guide(GuiGraphics graphics, float x, float y, float width, float height) {
        if (style != null) {
            style.drawGuide(graphics, x, y, width, height);
        }
    }

    @Override
    public boolean grab(double mouseX, double mouseY, int button) {
        if (style == null || button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
            return false;
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && controlsShown && mouseX >= switchX && mouseX < switchX + switchWidth
            && mouseY >= switchY && mouseY < switchY + switchHeight) {
            grid = !grid;
            changed.run();
            return true;
        }
        for (int index = entries.size() - 1; index >= 0; index--) {
            HudEntry<?> entry = entries.get(index);
            HudBox box = entry.box;
            if (entry.appear.forwards() && !entry.failedIn(style) && entry.renderer(style, styles.available()) != null && !box.pinned()
                && mouseX >= box.x() && mouseX < box.x() + box.drawnWidth()
                && mouseY >= box.y() && mouseY < box.y() + box.drawnHeight()) {
                Position position = positions.get(entry.type.id());
                if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
                    return reset(entry, position);
                }
                dragged = entry;
                dragOffsetX = Math.round(box.x()) - (int) mouseX;
                dragOffsetY = Math.round(box.y()) - (int) mouseY;
                dragFromX = position.x;
                dragFromY = position.y;
                return true;
            }
        }
        return false;
    }

    /** Sends an element back to the place it first had; a move like the others, so it can be taken back. */
    private boolean reset(HudEntry<?> entry, Position position) {
        int x = entry.type.defaultX();
        int y = entry.type.defaultY();
        if (x != position.x || y != position.y) {
            editing.push(new HudEditing.Move(entry.type.id(), position.x, position.y, x, y));
            position.x = x;
            position.y = y;
            changed.run();
        }
        return true;
    }

    @Override
    public void release() {
        if (dragged != null) {
            Position position = positions.get(dragged.type.id());
            if (position.x != dragFromX || position.y != dragFromY) {
                editing.push(new HudEditing.Move(dragged.type.id(), dragFromX, dragFromY, position.x, position.y));
            }
            dragged = null;
            changed.run();
        }
    }

    @Override
    public boolean key(int key, boolean control, boolean shift) {
        if (!control || dragged != null) {
            return false;
        }
        boolean back;
        HudEditing.Move move;
        if (key == GLFW.GLFW_KEY_Z && !shift) {
            move = editing.undo();
            back = true;
        } else if (key == GLFW.GLFW_KEY_Y || key == GLFW.GLFW_KEY_Z) {
            move = editing.redo();
            back = false;
        } else {
            return false;
        }
        Position position = move == null ? null : positions.get(move.id());
        if (position == null) {
            return move != null;
        }
        position.x = back ? move.fromX() : move.toX();
        position.y = back ? move.fromY() : move.toY();
        changed.run();
        return true;
    }

    /** Gives the editor the words of its switch and hints; the keys are the core's lang keys. */
    public void editorText(Function<String, String> text) {
        this.text = Objects.requireNonNull(text, "text");
    }

    @Override
    public void renderEditorControls(GuiGraphics graphics, int mouseX, int mouseY) {
        Font font = net.minecraft.client.Minecraft.getInstance().font;
        String label = text.apply(grid ? "hud.editor.grid" : "hud.editor.free");
        String hint = text.apply("hud.editor.hint");
        int padding = 5;
        switchWidth = font.width(label) + padding * 2;
        switchHeight = font.lineHeight + padding;
        switchX = (graphics.guiWidth() - switchWidth) / 2;
        switchY = 4;
        controlsShown = true;
        boolean hovered = mouseX >= switchX && mouseX < switchX + switchWidth && mouseY >= switchY
            && mouseY < switchY + switchHeight;
        graphics.fill(switchX, switchY, switchX + switchWidth, switchY + switchHeight, hovered ? 0xC0303040 : 0xA0101018);
        graphics.drawString(font, label, switchX + padding, switchY + padding / 2 + 1, grid ? 0xFF8CD98C : 0xFFFFFFFF, false);
        int hintWidth = font.width(hint);
        int hintX = (graphics.guiWidth() - hintWidth) / 2;
        if (dragged == null) {
            // Under the switch, or lower where an element (the armour panel in the top row) already stands.
            hintY = HudEditorHint.row(switchY + switchHeight + 3, graphics.guiHeight(), font.lineHeight, hintX,
                hintX + hintWidth, elementBoxes());
        }
        graphics.drawString(font, hint, hintX, hintY, 0x90FFFFFF, false);
    }

    /** The places the shown elements took in their last frame, each {x, y, width, height}. */
    private List<int[]> elementBoxes() {
        List<int[]> boxes = new ArrayList<>(entries.size());
        for (HudEntry<?> entry : entries) {
            HudBox box = entry.box;
            if (style == null || entry.failedIn(style) || !entry.appear.forwards() || box.width() <= 0 || box.height() <= 0) {
                continue;
            }
            boxes.add(new int[] {Math.round(box.x()), Math.round(box.y()), Math.round(box.drawnWidth()), Math.round(box.drawnHeight())});
        }
        return boxes;
    }

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public void read(JsonObject stored) {
        for (Map.Entry<String, JsonElement> element : stored.entrySet()) {
            if (GRID_KEY.equals(element.getKey())) {
                grid = element.getValue() instanceof JsonPrimitive on && on.isBoolean() && on.getAsBoolean();
            } else if (element.getValue() instanceof JsonObject saved
                && saved.get("x") instanceof JsonPrimitive x && x.isNumber()
                && saved.get("y") instanceof JsonPrimitive y && y.isNumber()) {
                positions.put(element.getKey(), new Position(x.getAsInt(), y.getAsInt()));
            }
        }
    }

    @Override
    public void write(JsonObject block) {
        if (grid) {
            block.addProperty(GRID_KEY, true);
        }
        for (Map.Entry<String, Position> entry : positions.entrySet()) {
            JsonObject saved = new JsonObject();
            saved.addProperty("x", entry.getValue().x);
            saved.addProperty("y", entry.getValue().y);
            block.add(entry.getKey(), saved);
        }
    }

    @Override
    public void listen(Runnable listener) {
        this.changed = Objects.requireNonNull(listener, "listener");
    }

    private int indexOf(HudElementType<?> type) {
        for (int index = 0; index < entries.size(); index++) {
            if (entries.get(index).type.equals(type)) {
                return index;
            }
        }
        return -1;
    }

    /** Top-left corner of an element in GUI units. */
    private static final class Position {
        int x;
        int y;

        Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
