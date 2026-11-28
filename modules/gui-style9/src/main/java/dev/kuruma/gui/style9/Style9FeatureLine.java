package dev.kuruma.gui.style9;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.gui.MenuMemory;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.render.menu.MenuWidgetHost;
import dev.kuruma.render.menu.SettingRows;
import java.util.List;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

/**
 * A feature in a style 9 panel, as the reference's module button: a gradient of the button colour
 * fading to the right under every feature, the enabled colour sliding in from the left while the
 * feature is on, its name in white when on and light grey when off, "+" or "-" at the right when it
 * has settings, and its settings unfolding under it, the height easing open.
 *
 * <p>Left press toggles the feature, right press unfolds it, middle press waits for its key.
 */
final class Style9FeatureLine extends Style9Item {

    private final Feature feature;
    private final FeatureCatalog catalog;
    private final MenuMemory memory;
    private final String label;
    private final boolean hasSettings;
    private List<Style9Item> items;
    private boolean unfolded;
    private boolean binding;
    private float fill = Float.NaN;
    private float shownHeight = ROW;
    private int shownBind = Integer.MIN_VALUE;
    private String bindText = "";

    Style9FeatureLine(Feature feature, FeatureCatalog catalog, MenuMemory memory, MenuWidgetHost host) {
        super(null, host);
        this.feature = feature;
        this.catalog = catalog;
        this.memory = memory;
        this.label = host.lang(feature.nameKey());
        this.hasSettings = !feature.settingList().isEmpty() || feature.bindable();
        this.unfolded = hasSettings && memory.expanded(feature.id());
    }

    Feature feature() {
        return feature;
    }

    String label() {
        return label;
    }

    @Override
    boolean unfolded() {
        return unfolded;
    }

    private List<Style9Item> items() {
        if (items == null) {
            items = Style9Rows.of(feature, catalog, host);
        }
        return items;
    }

    /** The full height the line wants: its row and, unfolded, every line under it that shows. */
    private float targetHeight() {
        float height = ROW;
        if (unfolded) {
            for (Style9Item item : items()) {
                if (item.shown()) {
                    height += item.height();
                }
            }
        }
        return height;
    }

    @Override
    float height() {
        return shownHeight;
    }

    /** Eases the unfolded height; once a frame, before the panel lays its lines out. */
    void animate() {
        float target = targetHeight();
        shownHeight = Math.abs(shownHeight - target) < 0.25f ? target : host.ease(shownHeight, target, 0.35f);
    }

    @Override
    void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
        boolean on = catalog.isEnabled(feature.id());
        fill = Float.isNaN(fill) ? (on ? 1 : 0) : host.ease(fill, on ? 1 : 0, 0.3f);
        boolean over = inside(mouseX, mouseY, x, y, width, ROW);
        hover(over);
        paint.horizontal(x + 1, y + 0.5f, width - 2, ROW - 1, paint.button(), paint.button() & 0xFFFFFF);
        if (fill > 0.01f) {
            paint.rect(x + 1, y + 0.5f, (width - 1) * fill - 1, ROW - 1, 0, paint.enabled());
        }
        String name = binding ? host.widgetText("press") : label;
        paint.line(name, x + 3, textY(y), on ? paint.enabledText() : paint.text());
        drawBind(paint, x, y, name);
        if (hasSettings) {
            Style9Rows.foldMark(paint, unfolded, x, y, width, textY(y) + hover);
        }
        if (shownHeight <= ROW + 0.5f) {
            return;
        }
        float bottom = y + shownHeight;
        boolean easing = Math.abs(shownHeight - targetHeight()) > 0.01f;
        if (easing) {
            // The settings unroll under the row, cut at the eased height as the reference cuts them.
            paint.graphics().enableScissor((int) Math.floor(x), (int) Math.floor(y + ROW), (int) Math.ceil(x + width),
                (int) Math.ceil(bottom));
        }
        float itemY = y + ROW;
        for (Style9Item item : items()) {
            if (!item.shown()) {
                continue;
            }
            if (itemY >= bottom) {
                break;
            }
            item.draw(paint, x, itemY, width, mouseX, mouseY);
            itemY += item.height();
        }
        if (easing) {
            paint.graphics().disableScissor();
        }
    }

    /** The feature's key after its name, small, when it has one: the reference's "Binds". */
    private void drawBind(Style9Paint paint, float x, float y, String name) {
        int bind = catalog.bind(feature.id());
        if (!feature.bindable() || bind == KeyBindSetting.UNBOUND || binding) {
            return;
        }
        if (bind != shownBind) {
            shownBind = bind;
            bindText = "[" + SettingRows.keyName(bind).toUpperCase(Locale.ROOT) + "]";
        }
        paint.line(Style9Paint.SIZE * 0.65f, bindText, x + 3 + paint.width(name) + 3, textY(y) + 1.6f, paint.dim());
    }

    /** Whether the pointer is over the feature's own row. */
    boolean overRow(double mouseX, double mouseY, float x, float y, float width) {
        return inside(mouseX, mouseY, x, y, width, ROW);
    }

    @Override
    boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
        if (binding) {
            catalog.setBind(feature.id(), button);
            binding = false;
            return true;
        }
        if (overRow(mouseX, mouseY, x, y, width)) {
            switch (button) {
                case GLFW.GLFW_MOUSE_BUTTON_LEFT -> {
                    if (!feature.alwaysEnabled()) {
                        catalog.toggle(feature.id());
                        boolean on = catalog.isEnabled(feature.id());
                        host.interfaceSound(on ? InterfaceEvent.MODULE_ENABLE : InterfaceEvent.MODULE_DISABLE);
                    }
                }
                case GLFW.GLFW_MOUSE_BUTTON_RIGHT -> unfold(!unfolded);
                case GLFW.GLFW_MOUSE_BUTTON_MIDDLE -> binding = feature.bindable();
                default -> {
                    return false;
                }
            }
            return true;
        }
        if (!unfolded) {
            return false;
        }
        float itemY = y + ROW;
        for (Style9Item item : items()) {
            if (!item.shown()) {
                continue;
            }
            if (mouseY >= itemY && mouseY < itemY + item.height() && item.press(mouseX, mouseY, x, itemY, width, button)) {
                return true;
            }
            itemY += item.height();
        }
        return false;
    }

    /** Folds or unfolds the settings, remembered between launches. */
    void unfold(boolean open) {
        if (!hasSettings || open == unfolded) {
            return;
        }
        unfolded = open;
        memory.setExpanded(feature.id(), open);
        host.interfaceSound(InterfaceEvent.GROUP_OPEN);
        if (!open) {
            release();
            stopListening();
        }
    }

    /** A press anywhere else: a key line waiting for a key takes the mouse button. */
    boolean pressElsewhere(int button) {
        if (items == null) {
            return false;
        }
        for (Style9Item item : items) {
            if (item instanceof Style9Rows.Key key && key.pressElsewhere(button)) {
                return true;
            }
        }
        return false;
    }

    @Override
    void drag(double mouseX, double mouseY, float x, float y, float width) {
        if (items == null || !unfolded) {
            return;
        }
        float itemY = y + ROW;
        for (Style9Item item : items) {
            if (item.shown()) {
                item.drag(mouseX, mouseY, x, itemY, width);
                itemY += item.height();
            }
        }
    }

    @Override
    void release() {
        if (items != null) {
            items.forEach(Style9Item::release);
        }
    }

    @Override
    boolean key(int key) {
        if (binding) {
            if (key != GLFW.GLFW_KEY_ESCAPE) {
                catalog.setBind(feature.id(), key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE
                    ? KeyBindSetting.UNBOUND : key);
            }
            binding = false;
            return true;
        }
        if (items != null) {
            for (Style9Item item : items) {
                if (item.listening() && item.key(key)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    boolean type(int codePoint) {
        if (items != null) {
            for (Style9Item item : items) {
                if (item.listening() && item.type(codePoint)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    boolean listening() {
        if (binding) {
            return true;
        }
        if (items != null) {
            for (Style9Item item : items) {
                if (item.listening()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    void stopListening() {
        binding = false;
        if (items != null) {
            items.forEach(Style9Item::stopListening);
        }
    }
}
