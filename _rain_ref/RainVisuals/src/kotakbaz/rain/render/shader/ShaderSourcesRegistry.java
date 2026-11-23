package kotakbaz.rain.render.shader;

import kotakbaz.rain.render.font.MsdfGlyphColoredGlyph;
import kotakbaz.rain.util.text.SymbolReplacements;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.text.KeybindTextContent;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.text.TextContent;
import net.minecraft.text.TranslatableTextContent;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class ShaderSourcesRegistry {
    @NotNull public static final ShaderSourcesRegistry INSTANCE;
    @NotNull private static final ShaderSourcesRegistryInitializerSource glyphCache;
    private static final int CACHE_LIMIT = 1000;

    private ShaderSourcesRegistry() {}

    private final void parseTextRecursive(Text text, int n, List<MsdfGlyphColoredGlyph> list) {
        Style style = text.getStyle();
        Intrinsics.checkNotNullExpressionValue((Object) style, (String) "getStyle(...)");
        Style style2 = style;
        TextColor textColor = style2.getColor();
        int n2 = textColor != null ? textColor.getRgb() | 0xFF000000 : n;
        TextContent textContent = text.getContent();
        Intrinsics.checkNotNullExpressionValue((Object) textContent, (String) "getContents(...)");
        TextContent textContent2 = textContent;
        Object object = textContent2;
        String string =
                object instanceof PlainTextContent.Literal
                        ? ((PlainTextContent.Literal) textContent2).string()
                        : (object instanceof TranslatableTextContent
                                ? ((TranslatableTextContent) textContent2).getKey()
                                : (object instanceof KeybindTextContent
                                        ? ((KeybindTextContent) textContent2).getKey()
                                        : ""));
        Intrinsics.checkNotNull((Object) string);
        String string2 = string;
        if (((CharSequence) string2).length() == 0) {
            for (Object e : text.getSiblings()) {
                Intrinsics.checkNotNullExpressionValue(e, (String) "next(...)");
                object = (Text) e;
                this.parseTextRecursive((Text) object, n2, list);
            }
            return;
        }
        string2 = SymbolReplacements.INSTANCE.replaceSymbols(string2);
        int n3 = 0;
        while (n3 < string2.length()) {
            char c = string2.charAt(n3);
            if ((c == '\u00a7' || c == '&') && n3 + 1 < string2.length()) {
                n3 += 2;
                continue;
            }
            list.add(new MsdfGlyphColoredGlyph(c, n2));
            ++n3;
        }
        for (Object e : text.getSiblings()) {
            Intrinsics.checkNotNullExpressionValue(e, (String) "next(...)");
            Text text2 = (Text) e;
            this.parseTextRecursive(text2, n2, list);
        }
    }

    @NotNull
    public final List<MsdfGlyphColoredGlyph> parseTextToColoredGlyphs(@NotNull Text text) {
        Intrinsics.checkNotNullParameter((Object) text, (String) "text");
        List list = (List) glyphCache.get((Object) text);
        if (list != null) {
            List list2 = list;
            boolean bl = false;
            return list2;
        }
        ArrayList arrayList = new ArrayList(text.getString().length());
        this.parseTextRecursive(text, -1, arrayList);
        ((Map) glyphCache).put(text, arrayList);
        return arrayList;
    }

    static {
        INSTANCE = new ShaderSourcesRegistry();
        glyphCache = new ShaderSourcesRegistryInitializerSource();
    }
}
