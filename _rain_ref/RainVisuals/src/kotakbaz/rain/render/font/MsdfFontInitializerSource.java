package kotakbaz.rain.render.font;

import kotlin.jvm.internal.Intrinsics;

import java.util.LinkedHashMap;
import java.util.Map;

public final class MsdfFontInitializerSource
        extends LinkedHashMap<String, MsdfFontWidthCacheEntry> {
    public MsdfFontInitializerSource() {
        super(256, 0.75f, false);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<String, MsdfFontWidthCacheEntry> entry) {
        Intrinsics.checkNotNullParameter(entry, "eldest");
        return this.size() > 2048;
    }
}
