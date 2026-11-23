package kotakbaz.rain.render.font;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MsdfGlyphColoredGlyph {
    private final int color;
    private final char c;

    public final int getColor() {
        return this.color;
    }

    @NotNull
    public String toString() {
        return "" + this.c + this.color;
    }

    public MsdfGlyphColoredGlyph(char var1, int var2) {
        this.c = var1;
        this.color = var2;
    }

    public int hashCode() {
        int var1 = Character.hashCode(this.c);
        return var1 * 31 + Integer.hashCode(this.color);
    }

    public final char getC() {
        return this.c;
    }

    public final int component2() {
        return this.color;
    }

    public final char component1() {
        return this.c;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MsdfGlyphColoredGlyph var2)) {
            return false;
        } else {
            return this.c != var2.c ? false : this.color == var2.color;
        }
    }

    @NotNull
    public final MsdfGlyphColoredGlyph copy(char var1, int var2) {
        return new MsdfGlyphColoredGlyph(var1, var2);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MsdfGlyphColoredGlyph copy$default(
            MsdfGlyphColoredGlyph msdfGlyphColoredGlyph, char c, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            c = msdfGlyphColoredGlyph.c;
        }
        if ((n2 & 2) != 0) {
            n = msdfGlyphColoredGlyph.color;
        }
        return msdfGlyphColoredGlyph.copy(c, n);
    }
}
