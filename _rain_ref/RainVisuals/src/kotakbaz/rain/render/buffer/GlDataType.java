package kotakbaz.rain.render.buffer;

import org.lwjgl.system.MemoryUtil;

import java.util.function.BiConsumer;

public record GlDataType<T>(
        int byteSize,
        String typeName,
        int glId,
        Class<T> clazz,
        BiConsumer<Long, T[]> uploadConsumer) {
    public static final GlDataType<Byte> UNSIGNED_BYTE =
            new GlDataType<>(
                    1,
                    "Unsigned Byte",
                    5121,
                    Byte.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutByte(var0 + var2, var1[var2]);
                        }
                    });
    public static final GlDataType<Short> UNSIGNED_SHORT =
            new GlDataType<>(
                    2,
                    "Unsigned Short",
                    5122,
                    Short.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutShort(var0 + 2L * var2, var1[var2]);
                        }
                    });
    public static final GlDataType<Float> FLOAT =
            new GlDataType<>(
                    4,
                    "Float",
                    5126,
                    Float.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutFloat(var0 + 4L * var2, var1[var2]);
                        }
                    });
    public static final GlDataType<Integer> INT =
            new GlDataType<>(
                    4,
                    "Int",
                    5124,
                    Integer.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutInt(var0 + 4L * var2, var1[var2]);
                        }
                    });
    public static final GlDataType<Integer> UNSIGNED_INT =
            new GlDataType<>(
                    4,
                    "Unsigned Int",
                    5125,
                    Integer.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutInt(var0 + 4L * var2, var1[var2]);
                        }
                    });
    public static final GlDataType<Byte> BYTE =
            new GlDataType<>(
                    1,
                    "Byte",
                    5120,
                    Byte.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutByte(var0 + var2, var1[var2]);
                        }
                    });
    public static final GlDataType<Short> SHORT =
            new GlDataType<>(
                    2,
                    "Short",
                    5123,
                    Short.class,
                    (var0, var1) -> {
                        for (int var2 = 0; var2 < var1.length; var2++) {
                            MemoryUtil.memPutShort(var0 + 2L * var2, var1[var2]);
                        }
                    });
}
