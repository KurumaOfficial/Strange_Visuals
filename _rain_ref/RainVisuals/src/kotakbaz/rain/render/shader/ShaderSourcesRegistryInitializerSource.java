package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.font.MsdfGlyphColoredGlyph;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.text.Text;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ShaderSourcesRegistryInitializerSource
        extends LinkedHashMap<Text, List<? extends MsdfGlyphColoredGlyph>> {
    public ShaderSourcesRegistryInitializerSource() {
        super(1001, 0.75f, true);
    }

    @Override
    protected boolean removeEldestEntry(
            Map.Entry<Text, List<? extends MsdfGlyphColoredGlyph>> entry) {
        Intrinsics.checkNotNullParameter(entry, "eldest");
        return this.size() > 1000;
    }
}
