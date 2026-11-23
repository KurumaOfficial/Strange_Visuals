package kotakbaz.rain.render.font;

import com.google.gson.Gson;

import kotakbaz.rain.client.ClientConstants;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.render.texture.RainGlTexture;
import kotakbaz.rain.render.texture.TextureColorMode;
import kotakbaz.rain.render.texture.TextureFiltering;
import kotakbaz.rain.render.texture.TexturePixels;
import kotakbaz.rain.render.texture.TextureSources;
import kotakbaz.rain.render.texture.TextureWrapping;
import kotakbaz.rain.util.io.Resources;

import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class FontBuilder {
    @NotNull private String dataPath = "";
    @NotNull private String atlasPath = "";
    @NotNull private String name = "";

    @NotNull
    public final MsdfFont build() {
        FontData fontData = this.loadFontData();
        RainGlTexture rainGlTexture = this.loadFontTexture();
        float f = fontData.getAtlas().getWidth();
        float f2 = fontData.getAtlas().getHeight();
        HashMap<Integer, MsdfGlyph> hashMap = new HashMap<>(fontData.getGlyphs().size());
        Iterable<FontDataGlyphData> glyphs = fontData.getGlyphs();
        boolean bl = false;
        Iterator<FontDataGlyphData> iterator2 = glyphs.iterator();
        while (iterator2.hasNext()) {
            Object t = iterator2.next();
            FontDataGlyphData fontDataGlyphData = (FontDataGlyphData) t;
            boolean bl2 = false;
            ((Map) hashMap)
                    .put(fontDataGlyphData.getUnicode(), new MsdfGlyph(fontDataGlyphData, f, f2));
        }
        HashMap<Integer, Map<Integer, Float>> kerningMap = new HashMap<>();
        Iterable<FontDataKerningData> iterable = fontData.getKernings();
        boolean bl3 = false;
        for (FontDataKerningData fontDataKerningData : iterable) {
            Map map;
            boolean bl4 = false;
            Map kerning =
                    kerningMap.computeIfAbsent(
                            fontDataKerningData.getLeftChar(),
                            arg_0 ->
                                    FontBuilder.build$lambda$1$1(
                                            (Function1<Integer, Map>) FontBuilder::build$lambda$1$0,
                                            arg_0));
            Intrinsics.checkNotNullExpressionValue(kerning, "computeIfAbsent(...)");
            map = kerning;
            map.put(
                    fontDataKerningData.getRightChar(),
                    Float.valueOf(fontDataKerningData.getAdvance()));
        }
        return new MsdfFont(
                this.name,
                rainGlTexture,
                fontData.getAtlas(),
                fontData.getMetrics(),
                hashMap,
                kerningMap);
    }

    @NotNull
    public final FontBuilder find(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "fontName");
        this.name = string;
        this.dataPath = "assets/" + ClientConstants.getCLIENT_ID() + "/fonts/" + string + ".json";
        this.atlasPath = "assets/" + ClientConstants.getCLIENT_ID() + "/fonts/" + string + ".png";
        return this;
    }

    public FontBuilder() {
        super();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final FontData loadFontData() {
        InputStream inputStream = Resources.fromAssets(this.dataPath);
        if (inputStream == null) {
            throw new IllegalStateException(
                    ("Font data file not found: " + this.dataPath).toString());
        }
        InputStream inputStream2 = inputStream;
        Closeable closeable = inputStream2;
        Throwable throwable = null;
        try {
            FontData fontData;
            InputStream inputStream3 = (InputStream) closeable;
            boolean bl = false;
            Closeable closeable2 = new InputStreamReader(inputStream3, StandardCharsets.UTF_8);
            Throwable throwable2 = null;
            try {
                InputStreamReader inputStreamReader = (InputStreamReader) closeable2;
                boolean bl2 = false;
                FontData fontData2 =
                        new Gson().fromJson((Reader) inputStreamReader, FontData.class);
                if (fontData2 == null) {
                    throw new IllegalStateException(
                            ("Failed to parse font data: " + this.dataPath).toString());
                }
                fontData = fontData2;
            } catch (Throwable throwable3) {
                try {
                    try {
                        throwable2 = throwable3;
                        throw throwable3;
                    } catch (Throwable throwable4) {
                        CloseableKt.closeFinally(closeable2, throwable2);
                        throw throwable4;
                    }
                } catch (Throwable throwable5) {
                    throwable = throwable5;
                    throw throwable5;
                }
            }
            CloseableKt.closeFinally(closeable2, throwable2);
            FontData fontData3 = fontData;
            return fontData3;
        } finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final RainGlTexture loadFontTexture() {
        InputStream inputStream = Resources.fromAssets(this.atlasPath);
        if (inputStream == null) {
            throw new IllegalStateException(
                    ("Font atlas file not found: " + this.atlasPath).toString());
        }
        InputStream inputStream2 = inputStream;
        Closeable closeable = inputStream2;
        Throwable throwable = null;
        try {
            InputStream inputStream3 = (InputStream) closeable;
            boolean bl = false;
            TexturePixels texturePixels =
                    TextureSources.INPUT_STREAM.load(
                            inputStream3,
                            TextureColorMode.RGBA,
                            TextureFiltering.SMOOTH,
                            TextureWrapping.DEFAULT);
            RainGlTexture rainGlTexture =
                    RainGlTexture.of(
                            "font_"
                                    + KotlinDefaults.replace$default(
                                            this.name, '/', '_', false, 4, null),
                            texturePixels);
            Intrinsics.checkNotNullExpressionValue(rainGlTexture, "of(...)");
            RainGlTexture rainGlTexture2 = rainGlTexture;
            return rainGlTexture2;
        } catch (Throwable throwable2) {
            throwable = throwable2;
            throw FontBuilder.<RuntimeException>rain$visualRethrow(throwable2);
        } finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    // Compile-only exception representation; RestoreVisualCheckedIO_v1 removes this adapter.
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException rain$visualRethrow(Throwable error)
            throws E {
        throw (E) error;
    }

    private static final Map build$lambda$1$1(Function1 function1, Object object) {
        return (Map) function1.invoke(object);
    }

    private static final Map build$lambda$1$0(Integer n) {
        Intrinsics.checkNotNullParameter(n, "it");
        return new HashMap();
    }
}
