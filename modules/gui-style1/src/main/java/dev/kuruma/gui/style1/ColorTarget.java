package dev.kuruma.gui.style1;

import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.MultiColorSetting;

/** A colour the picker edits: a colour setting, or one slot of a colour list. */
interface ColorTarget {

    int get();

    void set(int argb);

    static ColorTarget of(ColorSetting setting) {
        return new ColorTarget() {
            @Override
            public int get() {
                return setting.get();
            }

            @Override
            public void set(int argb) {
                setting.set(argb);
            }
        };
    }

    static ColorTarget of(MultiColorSetting setting, int slot) {
        return new ColorTarget() {
            @Override
            public int get() {
                return setting.value().get(slot);
            }

            @Override
            public void set(int argb) {
                setting.set(slot, argb);
            }
        };
    }
}
