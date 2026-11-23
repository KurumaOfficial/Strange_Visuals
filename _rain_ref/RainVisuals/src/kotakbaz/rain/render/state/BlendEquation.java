package kotakbaz.rain.render.state;

public enum BlendEquation {
    DST_COLOR(774),
    CONSTANT_ALPHA(32771),
    ZERO(0),
    SRC_ALPHA(770),
    CONSTANT_COLOR(32769),
    SRC_COLOR(768),
    SRC_ALPHA_SATURATE(776),
    ONE_MINUS_SRC_ALPHA(771),
    ONE_MINUS_SRC_COLOR(769),
    ONE_MINUS_CONSTANT_COLOR(32770),
    ONE_MINUS_DST_ALPHA(773),
    ONE_MINUS_CONSTANT_ALPHA(32772),
    DST_ALPHA(772),
    ONE(1),
    ONE_MINUS_DST_COLOR(775);

    public final int glId;

    BlendEquation(int var3) {
        this.glId = var3;
    }
}
