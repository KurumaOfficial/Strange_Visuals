package dev.kuruma.core.hud;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudRenderer;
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
import java.util.function.LongSupplier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Places, animates, persists and drags HUD elements, and has the active HUD style draw them.
 *
 * <p>The behaviour is style 1's: elements sit at whole GUI coordinates; they appear and disappear over
 * 200 ms; in the chat screen the left button drags one, clamped to the screen, snapping within
 * {@value #SNAP} units to the edges of the other elements and to the screen centre, with the line
 * it snapped to drawn as a guide; the layout is saved when the drag ends.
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
                        draw(graphics, entry, entry.appear.value(now), screenWidth, editing);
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
        GuiGraphics graphics, HudEntry<V> entry, float opacity, int screenWidth, boolean editing) {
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
        long started = dev.kuruma.core.perf.Timings.start();
        entry.measure(renderer);
        if (entry.box.growsLeft() && oldWidth > 0 && entry != dragged
            && oldWidth != entry.box.width() && position.x + oldWidth / 2 > screenWidth / 2.0f) {
            float right = position.x + oldWidth;
            if (entry.box.fitsHorizontally()) {
                right = Math.min(right, screenWidth);
            }
            position.x = Math.round(right - entry.box.width());
        }
        float x = entry.box.fitsHorizontally()
            ? Math.clamp(position.x, 0, Math.max(0, screenWidth - entry.box.width())) : position.x;
        if (entry.box.pinned()) {
            entry.box.position(entry.box.pinnedLeft(), entry.box.pinnedY());
        } else if (entry.box.pinnedX()) {
            entry.box.position(entry.box.pinnedLeft(), position.y);
        } else if (entry.box.pinnedYOnly()) {
            entry.box.position(x, entry.box.pinnedY());
        } else {
            entry.box.position(x, position.y);
        }
        entry.box.opacity(opacity);
        if (opacity > VISIBLE) {
            entry.draw(graphics, renderer);
        }
        if (dev.kuruma.core.perf.Timings.ENABLED) {
            dev.kuruma.core.perf.Timings.end(entry.profileKey(), started);
        }
    }

    @Override
    public void renderLayoutEditor(GuiGraphics graphics, int mouseX, int mouseY) {
        if (dragged == null) {
            return;
        }
        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();
        HudBox box = dragged.box;
        boolean moveX = !box.pinnedX();
        boolean moveY = !box.pinnedYOnly();
        int width = Math.round(box.width());
        int height = Math.round(box.height());
        int wantedX = mouseX + dragOffsetX;
        int wantedY = mouseY + dragOffsetY;
        int x = Math.max(0, Math.min(wantedX, screenWidth - width));
        int y = Math.max(0, Math.min(wantedY, screenHeight - height));
        for (HudEntry<?> other : entries) {
            if (other == dragged || !other.appear.forwards() || style == null || other.failedIn(style)
                || other.renderer(style, styles.available()) == null) {
                continue;
            }
            int otherX = Math.round(other.box.x());
            int otherY = Math.round(other.box.y());
            int afterX = otherX + Math.round(other.box.width()) + SNAP;
            int beforeX = otherX - width - SNAP;
            int belowY = otherY + Math.round(other.box.height()) + SNAP;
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
        Position position = positions.get(dragged.type.id());
        if (moveX) {
            position.x = x;
        }
        if (moveY) {
            position.y = y;
        }
    }

    private void guide(GuiGraphics graphics, float x, float y, float width, float height) {
        if (style != null) {
            style.drawGuide(graphics, x, y, width, height);
        }
    }

    @Override
    public boolean grab(double mouseX, double mouseY, int button) {
        if (button != 0 || style == null) {
            return false;
        }
        for (int index = entries.size() - 1; index >= 0; index--) {
            HudEntry<?> entry = entries.get(index);
            HudBox box = entry.box;
            if (entry.appear.forwards() && !entry.failedIn(style) && entry.renderer(style, styles.available()) != null && !box.pinned()
                && mouseX >= box.x() && mouseX < box.x() + box.width()
                && mouseY >= box.y() && mouseY < box.y() + box.height()) {
                dragged = entry;
                dragOffsetX = Math.round(box.x()) - (int) mouseX;
                dragOffsetY = Math.round(box.y()) - (int) mouseY;
                return true;
            }
        }
        return false;
    }

    @Override
    public void release() {
        if (dragged != null) {
            dragged = null;
            changed.run();
        }
    }

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public void read(JsonObject stored) {
        for (Map.Entry<String, JsonElement> element : stored.entrySet()) {
            if (element.getValue() instanceof JsonObject saved
                && saved.get("x") instanceof JsonPrimitive x && x.isNumber()
                && saved.get("y") instanceof JsonPrimitive y && y.isNumber()) {
                positions.put(element.getKey(), new Position(x.getAsInt(), y.getAsInt()));
            }
        }
    }

    @Override
    public void write(JsonObject block) {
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
