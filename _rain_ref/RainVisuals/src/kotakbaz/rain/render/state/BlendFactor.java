package kotakbaz.rain.render.state;

public enum BlendFactor {
    SRC_ALPHA(770),
    ONE_MINUS_DST_COLOR(775),
    DST_COLOR(774),
    ONE_MINUS_SRC_ALPHA(771),
    CONSTANT_ALPHA(32771),
    ONE_MINUS_CONSTANT_ALPHA(32772),
    DST_ALPHA(772),
    ONE_MINUS_SRC_COLOR(769),
    SRC_COLOR(768),
    ONE_MINUS_DST_ALPHA(773),
    ONE_MINUS_CONSTANT_COLOR(32770),
    ZERO(0),
    CONSTANT_COLOR(32769),
    ONE(1);

    public final int glId;

    BlendFactor(int var3) {
        this.glId = var3;
    }
}
