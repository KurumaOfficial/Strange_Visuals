package Holo.Project.api.system.font.entry;

import Holo.Project.api.system.font.glyph.Glyph;

public record DrawEntry(float atX, float atY, int color, Glyph toDraw) {
}
