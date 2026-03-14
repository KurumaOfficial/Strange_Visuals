package Holo.Project.rendering.font.entry;

import Holo.Project.rendering.font.glyph.Glyph;

public record DrawEntry(float atX, float atY, int color, Glyph toDraw) {
}
