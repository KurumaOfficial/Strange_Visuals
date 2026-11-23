import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import static org.lwjgl.opengl.GL33C.*;

/** Standalone hidden-window pixel regression test; uses the project's cached LWJGL jars. */
public class VerifyStrokeBatch {
    private static final int SIZE = 384;
    private record Stroke(float x, float y, float w, float h, float angle, int color) {}

    public static void main(String[] args) throws Exception {
        if (!GLFW.glfwInit()) throw new AssertionError("GLFW unavailable");
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE, GLFW.GLFW_OPENGL_CORE_PROFILE);
        long window = GLFW.glfwCreateWindow(SIZE, SIZE, "Stroke regression", 0, 0);
        if (window == 0) throw new AssertionError("OpenGL context unavailable");
        try {
            GLFW.glfwMakeContextCurrent(window);
            GL.createCapabilities();
            Path core = Path.of("src/main/resources/assets/linkenvisuals/shaders/core");
            String common = Files.readString(core.resolve("../include/common.glsl"));
            int oldProgram = program(core, "rectangle", common);
            int batchProgram = program(core, "rounded_stroke_batch", common);
            int fbo = glGenFramebuffers();
            glBindFramebuffer(GL_FRAMEBUFFER, fbo);
            int texture = glGenTextures();
            glBindTexture(GL_TEXTURE_2D, texture);
            glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA8, SIZE, SIZE, 0, GL_RGBA, GL_UNSIGNED_BYTE, (ByteBuffer) null);
            glFramebufferTexture2D(GL_FRAMEBUFFER, GL_COLOR_ATTACHMENT0, GL_TEXTURE_2D, texture, 0);
            if (glCheckFramebufferStatus(GL_FRAMEBUFFER) != GL_FRAMEBUFFER_COMPLETE) throw new AssertionError("FBO");
            glViewport(0, 0, SIZE, SIZE);
            glDisable(GL_DITHER);
            glEnable(GL_BLEND);
            glBlendFuncSeparate(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA, GL_ONE, GL_ZERO);
            Random random = new Random(3070);
            for (int scene = 0; scene < 8; scene++) {
                Stroke[] strokes = new Stroke[80];
                for (int i = 0; i < strokes.length; i++) {
                    strokes[i] = new Stroke(30 + random.nextFloat() * 300, 30 + random.nextFloat() * 300,
                            0.2f + random.nextFloat() * 65, 1f + random.nextFloat() * 7,
                            random.nextFloat() * 6.283185f, random.nextInt());
                }
                ByteBuffer expected = render(oldProgram, strokes, false);
                ByteBuffer actual = render(batchProgram, strokes, true);
                int different = 0, maxError = 0;
                for (int i = 0; i < expected.capacity(); i++) {
                    int error = Math.abs(Byte.toUnsignedInt(expected.get(i)) - Byte.toUnsignedInt(actual.get(i)));
                    if (error != 0) different++;
                    maxError = Math.max(maxError, error);
                }
                if (different != 0) throw new AssertionError("Scene " + scene + ": " + different + " channels differ, max=" + maxError);
            }
            System.out.println("PASS: 8 scenes, 640 overlapping/rotated/transparent strokes, exact RGBA match. 80 draws -> 1 per scene.");
            System.out.println("Renderer: " + glGetString(GL_RENDERER));
        } finally {
            GLFW.glfwDestroyWindow(window);
            GLFW.glfwTerminate();
        }
    }

    private static int program(Path core, String name, String common) throws Exception {
        int program = glCreateProgram();
        for (int type : new int[]{GL_VERTEX_SHADER, GL_FRAGMENT_SHADER}) {
            String source = Files.readString(core.resolve(name + (type == GL_VERTEX_SHADER ? ".vsh" : ".fsh")))
                    .replace("#moj_import <linkenvisuals:common.glsl>", common);
            int shader = glCreateShader(type);
            glShaderSource(shader, source);
            glCompileShader(shader);
            if (glGetShaderi(shader, GL_COMPILE_STATUS) == 0) throw new AssertionError(glGetShaderInfoLog(shader));
            glAttachShader(program, shader);
        }
        glLinkProgram(program);
        if (glGetProgrami(program, GL_LINK_STATUS) == 0) throw new AssertionError(glGetProgramInfoLog(program));
        glUseProgram(program);
        float[] identity = {1,0,0,0, 0,1,0,0, 0,0,1,0, 0,0,0,1};
        glUniformMatrix4fv(glGetUniformLocation(program, "ModelViewMat"), false, identity);
        glUniformMatrix4fv(glGetUniformLocation(program, "ProjMat"), false,
                new float[]{2f/SIZE,0,0,0, 0,2f/SIZE,0,0, 0,0,1,0, -1,-1,0,1});
        return program;
    }

    private static ByteBuffer render(int program, Stroke[] strokes, boolean batch) {
        glClearColor(0.13f, 0.21f, 0.09f, 1f);
        glClear(GL_COLOR_BUFFER_BIT);
        glUseProgram(program);
        float[] vertices = new float[strokes.length * 4 * 9];
        int[] indices = new int[strokes.length * 6];
        int cursor = 0;
        for (int i = 0; i < strokes.length; i++) {
            Stroke s = strokes[i];
            float cos = (float) Math.cos(s.angle), sin = (float) Math.sin(s.angle);
            for (int v = 0; v < 4; v++) {
                float x = v < 2 ? 0 : s.w, y = v == 0 || v == 3 ? 0 : s.h;
                vertices[cursor++] = s.x + x * cos - y * sin;
                vertices[cursor++] = s.y + x * sin + y * cos;
                vertices[cursor++] = 0;
                vertices[cursor++] = s.w;
                vertices[cursor++] = s.h;
                vertices[cursor++] = ((s.color >>> 16) & 255) / 255f;
                vertices[cursor++] = ((s.color >>> 8) & 255) / 255f;
                vertices[cursor++] = (s.color & 255) / 255f;
                vertices[cursor++] = ((s.color >>> 24) & 255) / 255f;
            }
            int[] quad = {0,1,2,2,3,0};
            for (int k = 0; k < 6; k++) indices[i * 6 + k] = i * 4 + quad[k];
        }
        int vao = glGenVertexArrays(), vbo = glGenBuffers(), ebo = glGenBuffers();
        glBindVertexArray(vao);
        glBindBuffer(GL_ARRAY_BUFFER, vbo);
        glBufferData(GL_ARRAY_BUFFER, vertices, GL_STATIC_DRAW);
        attribute(program, "Position", 3, 0);
        attribute(program, "UV0", 2, 12);
        attribute(program, "Color", 4, 20);
        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, ebo);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, indices, GL_STATIC_DRAW);
        if (batch) {
            glDrawElements(GL_TRIANGLES, indices.length, GL_UNSIGNED_INT, 0L);
        } else {
            for (int i = 0; i < strokes.length; i++) {
                Stroke s = strokes[i];
                float r = Math.min(s.w, s.h) * 0.5f;
                glUniform2f(glGetUniformLocation(program, "Size"), s.w, s.h);
                glUniform4f(glGetUniformLocation(program, "Radius"), r, r, r, r);
                glUniform1f(glGetUniformLocation(program, "Smoothness"), 1f);
                glDrawElements(GL_TRIANGLES, 6, GL_UNSIGNED_INT, i * 24L);
            }
        }
        ByteBuffer pixels = BufferUtils.createByteBuffer(SIZE * SIZE * 4);
        glReadPixels(0, 0, SIZE, SIZE, GL_RGBA, GL_UNSIGNED_BYTE, pixels);
        if (glGetError() != GL_NO_ERROR) throw new AssertionError("OpenGL error");
        glDeleteBuffers(vbo);
        glDeleteBuffers(ebo);
        glDeleteVertexArrays(vao);
        return pixels;
    }

    private static void attribute(int program, String name, int count, long offset) {
        int location = glGetAttribLocation(program, name);
        if (location < 0) return;
        glEnableVertexAttribArray(location);
        glVertexAttribPointer(location, count, GL_FLOAT, false, 36, offset);
    }
}
