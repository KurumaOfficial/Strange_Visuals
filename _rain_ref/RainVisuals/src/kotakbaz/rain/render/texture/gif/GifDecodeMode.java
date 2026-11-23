package kotakbaz.rain.render.texture.gif;

public enum GifDecodeMode {
    FULL(GifDecoders::decompileFull),
    DELTAS(GifDecoders::decompileDeltas);

    public final GifDecoder gifDecompiler;

    GifDecodeMode(GifDecoder var3) {
        this.gifDecompiler = var3;
    }
}
