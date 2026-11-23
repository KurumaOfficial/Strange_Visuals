package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlDataType;

public final class MeshVertexFormats {
    public static final MeshVertexFormat POSITION_TEXTURE_COLOR;
    public static final MeshVertexFormat POSITION;
    public static final MeshVertexFormat POSITION_COLOR_TEXTURE;
    public static final MeshVertexFormat POSITION_TEXTURE;
    public static final MeshVertexFormat POSITION_COLOR;

    static {
        POSITION = MeshVertexFormat.builder().build();
        POSITION_COLOR = MeshVertexFormat.builder().element("Color", GlDataType.FLOAT, 4).build();
        POSITION_TEXTURE =
                MeshVertexFormat.builder().element("Texture", GlDataType.FLOAT, 2).build();
        POSITION_COLOR_TEXTURE =
                MeshVertexFormat.builder()
                        .element("Color", GlDataType.FLOAT, 4)
                        .element("Texture", GlDataType.FLOAT, 2)
                        .build();
        POSITION_TEXTURE_COLOR =
                MeshVertexFormat.builder()
                        .element("Texture", GlDataType.FLOAT, 2)
                        .element("Color", GlDataType.FLOAT, 4)
                        .build();
    }
}
