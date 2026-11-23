package kotakbaz.rain.render.exception;

import kotakbaz.rain.render.shader.ShaderException;

public class MissingVertexElementException extends ShaderException {
    private static final long serialVersionUID = 1835464041015596438L;

    public MissingVertexElementException(String var1) {
        super(
                "No such vertex element.",
                String.format("Cannot find vertex element '%s'.", var1),
                new String[] {
                    "You may have misspelled the vertex element name.",
                    "When creating a VertexBuilder, you selected the wrong VertexBuilder."
                },
                new String[] {
                    "Check that you have written the names of the vertex elements correctly in both the vertex format builder and the vertex builder method.",
                    "Check that you selected the correct vertex format when creating VertexBuilder."
                });
    }
}
