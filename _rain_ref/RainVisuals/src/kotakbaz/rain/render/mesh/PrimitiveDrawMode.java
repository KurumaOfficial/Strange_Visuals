package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.AutoIndexBuffer;

import java.util.function.IntUnaryOperator;

public record PrimitiveDrawMode(
        int glId,
        boolean useIndexBuffer,
        AutoIndexBuffer indexBufferGenerator,
        IntUnaryOperator indexCountFunction) {
    public static final PrimitiveDrawMode LINE_STRIP =
            new PrimitiveDrawMode(3, false, null, var0 -> 0);
    public static final PrimitiveDrawMode TRIANGLE_STRIP =
            new PrimitiveDrawMode(5, false, null, var0 -> 0);
    public static final PrimitiveDrawMode TRIANGLES =
            new PrimitiveDrawMode(4, false, null, var0 -> 0);
    public static final PrimitiveDrawMode LINES = new PrimitiveDrawMode(1, false, null, var0 -> 0);
    public static final PrimitiveDrawMode QUADS =
            new PrimitiveDrawMode(
                    4,
                    true,
                    new AutoIndexBuffer(
                            4,
                            6,
                            (var0, var1) -> {
                                var0.accept(var1);
                                var0.accept(var1 + 1);
                                var0.accept(var1 + 2);
                                var0.accept(var1 + 2);
                                var0.accept(var1 + 3);
                                var0.accept(var1);
                            }),
                    var0 -> var0 / 4 * 6);
    public static final PrimitiveDrawMode TRIANGLE_FAN =
            new PrimitiveDrawMode(6, false, null, var0 -> 0);
}
