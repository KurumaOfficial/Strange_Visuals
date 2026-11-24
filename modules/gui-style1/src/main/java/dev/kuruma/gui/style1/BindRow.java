package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.KeyBindSetting;
import org.lwjgl.glfw.GLFW;
import dev.kuruma.render.SurfaceLook;

/** A key: name and a tag with the key's name; click the row, then press a key or Delete. */
final class BindRow extends SettingRow {

    private static final float TAG_TEXT = 13;

    private final KeyBindSetting bind;
    private boolean binding;
    private int shownCode = Integer.MIN_VALUE;
    private boolean shownBinding;
    private SurfaceLook shownLook;
    private String tag = "";
    private float tagWidth;

    BindRow(KeyBindSetting bind, MenuHost host) {
        super(bind, host);
        this.bind = bind;
    }

    @Override
    void measure(Ui ui) {
        SurfaceLook look = Style1Colors.look();
        if (bind.get() != shownCode || binding != shownBinding || look != shownLook) {
            shownCode = bind.get();
            shownBinding = binding;
            shownLook = look;
            String name = BindNames.name(shownCode);
            tag = binding ? "(" + name + ") ..." : name;
            tagWidth = Ui.width(TAG_TEXT, tag) - 2;
        }
        height = nameHeight(ui, 74, 18);
    }

    @Override
    void render(Ui ui) {
        ui.box(x + width - tagWidth - 17, y + height / 2 - 5.75f, tagWidth + 10, 11.5f, 2, 2, 0,
            Style1Colors.guiRect(1), Style1Colors.outline());
        ui.text(TAG_TEXT, tag, x + width - 12 - tagWidth - 1, y + height / 2 - 1 + 0.25f, Style1Colors.BIND_TEXT);
        drawName(ui);
    }

    @Override
    boolean click(Ui ui, double mouseX, double mouseY, int button) {
        if (clickReset(mouseX, mouseY, button)) {
            return true;
        }
        if (button == 0 && Ui.inside(mouseX, mouseY, x, y, width, height)) {
            binding = !binding;
            return true;
        }
        if (binding && button > 1) {
            bind.set(button);
            binding = false;
            return true;
        }
        if (binding && button == 0) {
            binding = false;
        }
        return false;
    }

    @Override
    boolean key(int key) {
        if (!binding) {
            return false;
        }
        bind.set(key == GLFW.GLFW_KEY_DELETE ? KeyBindSetting.UNBOUND : key);
        binding = false;
        return true;
    }

    @Override
    boolean hovered(double mouseX, double mouseY) {
        return setting.isVisible() && Ui.inside(mouseX, mouseY, x, y, width, height);
    }
}
