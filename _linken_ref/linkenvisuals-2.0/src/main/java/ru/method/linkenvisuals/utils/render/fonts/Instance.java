package ru.method.linkenvisuals.utils.render.fonts;

import ru.method.linkenvisuals.api.render.msdf.MsdfFont;

public record Instance(MsdfFont font, float size) {
    public float getWidth(String text) {
        return font.getWidth(text, size);
    }

    public float getHeight() {
        return font.getHeight(size);
    }
}
