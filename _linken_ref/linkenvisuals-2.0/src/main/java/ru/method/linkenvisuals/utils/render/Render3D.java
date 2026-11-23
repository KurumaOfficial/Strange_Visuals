package ru.method.linkenvisuals.utils.render;

import ru.method.linkenvisuals.api.mixins.accessors.IWorldRenderer;

import ru.method.linkenvisuals.utils.Wrapper;

import lombok.experimental.UtilityClass;

import com.mojang.blaze3d.platform.GlStateManager;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.gl.ShaderProgramKeys;

import net.minecraft.client.render.*;

import net.minecraft.client.util.math.MatrixStack;

import net.minecraft.util.Identifier;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

import net.minecraft.util.math.Direction;

import net.minecraft.util.math.RotationAxis;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

import org.joml.Matrix4f;

import org.joml.Vector4f;

import org.lwjgl.opengl.GL11;

import java.awt.*;

import java.util.ArrayList;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

import java.util.List;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@UtilityClass

public class Render3D implements Wrapper {

    public boolean rendering = false;

    public final List<VertexCollection> QUADS = new ArrayList<>();
    public final List<VertexCollection> DEPTH_QUADS = new ArrayList<>();

    // Молния киллэффекта: аддитивные квады. Рисуются ДО прохода FogBlur, с тестом глубины, но БЕЗ её
    // записи — поэтому туман размывает молнию по глубине фона (столб уходит в небо → мылится ВМЕСТЕ с
    // миром), а не оставляет её резким near-пятном поверх размытого мира. Без тумана рисуется как обычно.
    public final List<VertexCollection> LIGHTNING_QUADS = new ArrayList<>();

    public final List<VertexCollection> DEBUG_LINES = new ArrayList<>();
    public final List<VertexCollection> DEPTH_DEBUG_LINES = new ArrayList<>();

    public final List<VertexCollection> SHINE_QUADS = new ArrayList<>();
    public final List<VertexCollection> DEPTH_SHINE_QUADS = new ArrayList<>();

    public final List<VertexCollection> SHINE_DEBUG_LINES = new ArrayList<>();
    public final List<VertexCollection> DEPTH_SHINE_DEBUG_LINES = new ArrayList<>();

    public final List<TexturedQuad> TEXTURED_QUADS = new ArrayList<>();
    public final List<TexturedQuad> TEXTURED_QUADS_ADDITIVE = new ArrayList<>();

    public final List<TexturedQuad> TEXTURED_QUADS_DEPTH = new ArrayList<>();
    public final List<TexturedQuad> TEXTURED_QUADS_DEPTH_ADDITIVE = new ArrayList<>();
    public final List<VariableLine> VARIABLE_LINES = new ArrayList<>();
    public final List<VariableLine> DEPTH_VARIABLE_LINES = new ArrayList<>();
    private final Map<Identifier, List<TexturedQuad>> textureBatches = new LinkedHashMap<>();
    // LRU с эвикцией: динамические VoxelShape (поршни/сундуки/нестандартные блоки) иначе копятся всю сессию.
    private static final int SHAPE_CACHE_CAPACITY = 256;
    private final Map<VoxelShape, ShapeCache> SHAPE_CACHE = new LinkedHashMap<>(64, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<VoxelShape, ShapeCache> eldest) {
            return size() > SHAPE_CACHE_CAPACITY;
        }
    };
    private Matrix4f lastProjectionMatrix = new Matrix4f();
    private Matrix4f lastWorldSpaceMatrix = new Matrix4f();
    // Переиспользуемый стек для биллбордов/ориентированных текстур (render-поток, по одному use за вызов).
    // Каждый вызов начинается с loadIdentity(); итоговый entry копируется в quad, поэтому наложения нет.
    private final MatrixStack billboardScratch = new MatrixStack();
    private static final int MAX_TEXTURE_BATCHES = 256;

    public void setLastProjectionMatrix(Matrix4f matrix) {
        if (matrix == null) return;
        lastProjectionMatrix.set(matrix);
    }

    public Matrix4f getLastProjectionMatrix() {
        return new Matrix4f(lastProjectionMatrix);
    }

    public void setLastWorldSpaceMatrix(MatrixStack.Entry entry) {
        if (entry == null) return;
        lastWorldSpaceMatrix.set(entry.getPositionMatrix());
    }

    public Matrix4f getLastWorldSpaceMatrix() {
        return new Matrix4f(lastWorldSpaceMatrix);
    }


    public void renderCube(MatrixStack matrices, Vec3d vec3d, double size, boolean fill, Color fillColor, boolean outline, Color outlineColor) {

        if (outline) renderBoxOutline(matrices, new Box(vec3d.add(-0.5 * size, -0.5 * size,-0.5 * size), vec3d.add(0.5 * size, 0.5 * size,0.5 * size)), outlineColor);

        if (fill) renderBox(matrices, new Box(vec3d.add(-0.5 * size, -0.5 * size, -0.5 * size), vec3d.add(0.5 * size, 0.5 * size, 0.5 * size)), fillColor);

    }

    public void renderCube(MatrixStack matrices, Box box, boolean fill, Color fillColor, boolean outline, Color outlineColor) {

        if (outline) renderBoxOutline(matrices, box, outlineColor);

        if (fill) renderBox(matrices, box, fillColor);

    }

    public static void drawLine(MatrixStack matrices, Vec3d from, Vec3d to, Color color) {
        drawLine(matrices, from, to, color, false);
    }

    public static void drawLine(MatrixStack matrices, Vec3d from, Vec3d to, Color color, boolean depthTest) {

        if (!rendering) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        Vec3d camera = mc.gameRenderer.getCamera().getPos();

        float fromX = (float) (from.x - camera.x);

        float fromY = (float) (from.y - camera.y);

        float fromZ = (float) (from.z - camera.z);

        float toX = (float) (to.x - camera.x);

        float toY = (float) (to.y - camera.y);

        float toZ = (float) (to.z - camera.z);

        (depthTest ? DEPTH_DEBUG_LINES : DEBUG_LINES).add(new VertexCollection(

                new Vertex(matrix, fromX, fromY, fromZ, color.getRGB()),

                new Vertex(matrix, toX, toY, toZ, color.getRGB())

        ));

    }

    public static void drawLine(MatrixStack matrices, Vec3d from, Vec3d to, Color colorStart, Color colorEnd, float width, boolean depthTest) {
        if (colorStart == null || colorEnd == null) return;
        drawLine(matrices, from, to, colorStart.getRGB(), colorEnd.getRGB(), width, depthTest);
    }

    public static void drawLine(MatrixStack matrices, Vec3d from, Vec3d to, Color color, float width, boolean depthTest) {
        if (color == null) return;
        int rgb = color.getRGB();
        drawLine(matrices, from, to, rgb, rgb, width, depthTest);
    }

    public static void drawLine(MatrixStack matrices, Vec3d from, Vec3d to, int color, float width, boolean depthTest) {
        drawLine(matrices, from, to, color, color, width, depthTest);
    }

    /** int-ядро: Vertex хранит int argb, поэтому НЕ оборачиваем цвет в java.awt.Color (per-entity per-frame ESP). */
    public static void drawLine(MatrixStack matrices, Vec3d from, Vec3d to, int colorStart, int colorEnd, float width, boolean depthTest) {
        if (!rendering) return;
        if (matrices == null || from == null || to == null) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Vec3d camera = mc.gameRenderer.getCamera().getPos();
        float fromX = (float) (from.x - camera.x);
        float fromY = (float) (from.y - camera.y);
        float fromZ = (float) (from.z - camera.z);
        float toX = (float) (to.x - camera.x);
        float toY = (float) (to.y - camera.y);
        float toZ = (float) (to.z - camera.z);

        VariableLine line = new VariableLine(
                new Vertex(matrix, fromX, fromY, fromZ, colorStart),
                new Vertex(matrix, toX, toY, toZ, colorEnd),
                Math.max(1.0f, width)
        );
        (depthTest ? DEPTH_VARIABLE_LINES : VARIABLE_LINES).add(line);
    }

    public void renderBox(MatrixStack matrices, Box box, Color color) {

        renderGradientBox(matrices, box, color, color);

    }

    public void renderBoxOutline(MatrixStack matrices, Box box, Color color) {

        renderGradientBoxOutline(matrices, box, color, color);

    }

    public void renderTriangle(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Color color) {
        renderTriangle(matrices, p1, p2, p3, color, false);
    }

    public void renderTriangle(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Color color, boolean depthTest) {

        if (!rendering) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        Vec3d camera = mc.gameRenderer.getCamera().getPos();

        float x1 = (float) (p1.x - camera.x);

        float y1 = (float) (p1.y - camera.y);

        float z1 = (float) (p1.z - camera.z);

        float x2 = (float) (p2.x - camera.x);

        float y2 = (float) (p2.y - camera.y);

        float z2 = (float) (p2.z - camera.z);

        float x3 = (float) (p3.x - camera.x);

        float y3 = (float) (p3.y - camera.y);

        float z3 = (float) (p3.z - camera.z);

        (depthTest ? DEPTH_QUADS : QUADS).add(new VertexCollection(

                new Vertex(matrix, x1, y1, z1, color.getRGB()),

                new Vertex(matrix, x2, y2, z2, color.getRGB()),

                new Vertex(matrix, x3, y3, z3, color.getRGB()),

                new Vertex(matrix, x1, y1, z1, color.getRGB())

        ));

    }

    public void renderGradientBox(MatrixStack matrices, Box box, Color startColor, Color endColor) {

        if (!rendering) return;

        if (!isVisible(box)) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        box = cameraTransform(box, matrix);

        QUADS.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.minZ, startColor.getRGB())));

        QUADS.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.maxZ, startColor.getRGB())));

        QUADS.add(new VertexCollection(new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.minZ, startColor.getRGB())));

        QUADS.add(new VertexCollection(new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.minZ, startColor.getRGB())));

        QUADS.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.maxZ, startColor.getRGB())));

        QUADS.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.maxZ, endColor.getRGB())));

    }

    public void renderCircle(MatrixStack matrices, Vec3d center, double radius, Color color) {

        if (!rendering) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        Vec3d camera = mc.gameRenderer.getCamera().getPos();

        int segments = 64;

        for (int i = 0; i < segments; i++) {

            double angle1 = 2.0 * Math.PI * i / segments;

            double angle2 = 2.0 * Math.PI * (i + 1) / segments;

            double x1 = center.x + radius * Math.cos(angle1) - camera.x;

            double z1 = center.z + radius * Math.sin(angle1) - camera.z;

            double x2 = center.x + radius * Math.cos(angle2) - camera.x;

            double z2 = center.z + radius * Math.sin(angle2) - camera.z;

            double y = center.y - camera.y;

            DEBUG_LINES.add(new VertexCollection(

                    new Vertex(matrix, (float) x1, (float) y, (float) z1, color.getRGB()),

                    new Vertex(matrix, (float) x2, (float) y, (float) z2, color.getRGB())

            ));

        }

    }

    public void renderGradientBoxOutline(MatrixStack matrices, Box box, Color startColor, Color endColor) {

        if (!rendering) return;

        if (!isVisible(box)) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        box = cameraTransform(box, matrix);

        DEBUG_LINES.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.maxZ, endColor.getRGB())));

        DEBUG_LINES.add(new VertexCollection(new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.minZ, endColor.getRGB())));

        DEBUG_LINES.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.maxZ, startColor.getRGB())));

        DEBUG_LINES.add(new VertexCollection(new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.minZ, startColor.getRGB())));

        DEBUG_LINES.add(new VertexCollection(new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.minZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.minZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.minZ, startColor.getRGB())));

        DEBUG_LINES.add(new VertexCollection(new Vertex(matrix, (float) box.maxX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.maxX, (float) box.maxY, (float) box.maxZ, startColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.minY, (float) box.maxZ, endColor.getRGB()),

                new Vertex(matrix, (float) box.minX, (float) box.maxY, (float) box.maxZ, startColor.getRGB())));

    }

    public void drawQuad(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Vec3d p4, Color color, boolean depthTest) {
        if (!rendering) return;
        if (matrices == null || p1 == null || p2 == null || p3 == null || p4 == null || color == null) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Vec3d camera = mc.gameRenderer.getCamera().getPos();
        Vertex v1 = new Vertex(matrix, (float) (p1.x - camera.x), (float) (p1.y - camera.y), (float) (p1.z - camera.z), color.getRGB());
        Vertex v2 = new Vertex(matrix, (float) (p2.x - camera.x), (float) (p2.y - camera.y), (float) (p2.z - camera.z), color.getRGB());
        Vertex v3 = new Vertex(matrix, (float) (p3.x - camera.x), (float) (p3.y - camera.y), (float) (p3.z - camera.z), color.getRGB());
        Vertex v4 = new Vertex(matrix, (float) (p4.x - camera.x), (float) (p4.y - camera.y), (float) (p4.z - camera.z), color.getRGB());
        (depthTest ? DEPTH_QUADS : QUADS).add(new VertexCollection(v1, v2, v3, v4));
    }

    public void drawQuad(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Vec3d p4, int color, boolean depthTest) {
        drawQuad(matrices, p1, p2, p3, p4, fromArgb(color), depthTest);
    }

    /**
     * Аддитивный камера-относительный квад в отдельный буфер молнии (ARGB-цвет). Конвенция координат
     * та же, что у {@link #drawQuad}: мировая матрица + камера-относительные точки. Буфер рисуется
     * методом {@link #drawLightning()} ДО FogBlur, поэтому туман мылит молнию по глубине фона.
     */
    public void drawLightningQuad(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Vec3d p4, int color) {
        if (!rendering) return;
        if (matrices == null || p1 == null || p2 == null || p3 == null || p4 == null) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Vec3d camera = mc.gameRenderer.getCamera().getPos();
        Vertex v1 = new Vertex(matrix, (float) (p1.x - camera.x), (float) (p1.y - camera.y), (float) (p1.z - camera.z), color);
        Vertex v2 = new Vertex(matrix, (float) (p2.x - camera.x), (float) (p2.y - camera.y), (float) (p2.z - camera.z), color);
        Vertex v3 = new Vertex(matrix, (float) (p3.x - camera.x), (float) (p3.y - camera.y), (float) (p3.z - camera.z), color);
        Vertex v4 = new Vertex(matrix, (float) (p4.x - camera.x), (float) (p4.y - camera.y), (float) (p4.z - camera.z), color);
        LIGHTNING_QUADS.add(new VertexCollection(v1, v2, v3, v4));
    }

    /**
     * Отрисовать накопленную молнию: аддитивно (shine), с тестом глубины (перекрывается миром), но БЕЗ
     * записи глубины — чтобы FogBlur размывал её по глубине окружения. Вызывается из GameRendererMixin
     * ДО {@code fogBlur.renderCurrent()} (при активном тумане) либо в обычной точке (без тумана).
     */
    public void drawLightning() {
        if (LIGHTNING_QUADS.isEmpty()) return;
        drawDepth(LIGHTNING_QUADS, List.of(), true);
    }

    public void drawGradientQuad(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Vec3d p4, Color c1, Color c2, Color c3, Color c4, boolean depthTest) {
        if (!rendering) return;
        if (matrices == null || p1 == null || p2 == null || p3 == null || p4 == null || c1 == null || c2 == null || c3 == null || c4 == null) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Vec3d camera = mc.gameRenderer.getCamera().getPos();
        Vertex v1 = new Vertex(matrix, (float) (p1.x - camera.x), (float) (p1.y - camera.y), (float) (p1.z - camera.z), c1.getRGB());
        Vertex v2 = new Vertex(matrix, (float) (p2.x - camera.x), (float) (p2.y - camera.y), (float) (p2.z - camera.z), c2.getRGB());
        Vertex v3 = new Vertex(matrix, (float) (p3.x - camera.x), (float) (p3.y - camera.y), (float) (p3.z - camera.z), c3.getRGB());
        Vertex v4 = new Vertex(matrix, (float) (p4.x - camera.x), (float) (p4.y - camera.y), (float) (p4.z - camera.z), c4.getRGB());
        (depthTest ? DEPTH_QUADS : QUADS).add(new VertexCollection(v1, v2, v3, v4));
    }

    public void drawGradientQuad(MatrixStack matrices, Vec3d p1, Vec3d p2, Vec3d p3, Vec3d p4, int c1, int c2, int c3, int c4, boolean depthTest) {
        drawGradientQuad(matrices, p1, p2, p3, p4, fromArgb(c1), fromArgb(c2), fromArgb(c3), fromArgb(c4), depthTest);
    }

    public void drawBox(MatrixStack matrices, Box box, Color color, float lineWidth, boolean line, boolean fill, boolean depthTest) {
        if (!rendering) return;
        if (matrices == null || box == null || color == null) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Vec3d camera = mc.gameRenderer.getCamera().getPos();
        Box expanded = box.expand(1.0e-3);
        // Камера-относительные координаты один раз: раньше на каждый бокс аллоцировалось ~48 промежуточных Vec3d за кадр.
        float x1 = (float) (expanded.minX - camera.x);
        float y1 = (float) (expanded.minY - camera.y);
        float z1 = (float) (expanded.minZ - camera.z);
        float x2 = (float) (expanded.maxX - camera.x);
        float y2 = (float) (expanded.maxY - camera.y);
        float z2 = (float) (expanded.maxZ - camera.z);
        int argb = color.getRGB();

        if (fill) {
            int fillArgb = multiplyAlpha(argb, 0.1f);
            List<VertexCollection> target = depthTest ? DEPTH_QUADS : QUADS;
            quad(target, matrix, x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2, fillArgb);
            quad(target, matrix, x1, y1, z1, x1, y2, z1, x2, y2, z1, x2, y1, z1, fillArgb);
            quad(target, matrix, x2, y1, z1, x2, y2, z1, x2, y2, z2, x2, y1, z2, fillArgb);
            quad(target, matrix, x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2, fillArgb);
            quad(target, matrix, x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1, fillArgb);
            quad(target, matrix, x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1, fillArgb);
        }

        if (line) {
            float width = Math.max(1.0f, lineWidth);
            List<VariableLine> target = depthTest ? DEPTH_VARIABLE_LINES : VARIABLE_LINES;
            edge(target, matrix, x1, y1, z1, x2, y1, z1, argb, width);
            edge(target, matrix, x2, y1, z1, x2, y1, z2, argb, width);
            edge(target, matrix, x2, y1, z2, x1, y1, z2, argb, width);
            edge(target, matrix, x1, y1, z2, x1, y1, z1, argb, width);
            edge(target, matrix, x1, y1, z2, x1, y2, z2, argb, width);
            edge(target, matrix, x1, y1, z1, x1, y2, z1, argb, width);
            edge(target, matrix, x2, y1, z2, x2, y2, z2, argb, width);
            edge(target, matrix, x2, y1, z1, x2, y2, z1, argb, width);
            edge(target, matrix, x1, y2, z1, x2, y2, z1, argb, width);
            edge(target, matrix, x2, y2, z1, x2, y2, z2, argb, width);
            edge(target, matrix, x2, y2, z2, x1, y2, z2, argb, width);
            edge(target, matrix, x1, y2, z2, x1, y2, z1, argb, width);
        }
    }

    private void quad(List<VertexCollection> target, Matrix4f matrix,
                      float x1, float y1, float z1, float x2, float y2, float z2,
                      float x3, float y3, float z3, float x4, float y4, float z4, int argb) {
        target.add(new VertexCollection(
                new Vertex(matrix, x1, y1, z1, argb),
                new Vertex(matrix, x2, y2, z2, argb),
                new Vertex(matrix, x3, y3, z3, argb),
                new Vertex(matrix, x4, y4, z4, argb)));
    }

    private void edge(List<VariableLine> target, Matrix4f matrix,
                      float x1, float y1, float z1, float x2, float y2, float z2, int argb, float width) {
        target.add(new VariableLine(
                new Vertex(matrix, x1, y1, z1, argb),
                new Vertex(matrix, x2, y2, z2, argb),
                width));
    }

    public void drawBox(MatrixStack matrices, Box box, int color, float lineWidth, boolean line, boolean fill, boolean depthTest) {
        drawBox(matrices, box, fromArgb(color), lineWidth, line, fill, depthTest);
    }

    public void drawShape(MatrixStack matrices, BlockPos blockPos, VoxelShape voxelShape, Color color, float lineWidth, boolean fill, boolean depthTest) {
        if (!rendering) return;
        if (matrices == null || blockPos == null || voxelShape == null || voxelShape.isEmpty() || color == null) return;

        ShapeCache cache = SHAPE_CACHE.computeIfAbsent(voxelShape, Render3D::buildShapeCache);
        double ox = blockPos.getX();
        double oy = blockPos.getY();
        double oz = blockPos.getZ();
        if (fill) {
            for (Box box : cache.boxes()) {
                drawBox(matrices, box.offset(ox, oy, oz), color, lineWidth, false, true, depthTest);
            }
        }
        // Рёбра пишутся напрямую: раньше start().add(offset)/end().add(offset) — 2 Vec3d на ребро за кадр.
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        Vec3d camera = mc.gameRenderer.getCamera().getPos();
        int argb = color.getRGB();
        float width = Math.max(1.0f, lineWidth);
        List<VariableLine> target = depthTest ? DEPTH_VARIABLE_LINES : VARIABLE_LINES;
        for (ShapeLine line : cache.lines()) {
            edge(target, matrix,
                    (float) (line.start().x + ox - camera.x),
                    (float) (line.start().y + oy - camera.y),
                    (float) (line.start().z + oz - camera.z),
                    (float) (line.end().x + ox - camera.x),
                    (float) (line.end().y + oy - camera.y),
                    (float) (line.end().z + oz - camera.z),
                    argb, width);
        }
    }

    public void drawShape(MatrixStack matrices, BlockPos blockPos, VoxelShape voxelShape, int color, float lineWidth, boolean fill, boolean depthTest) {
        drawShape(matrices, blockPos, voxelShape, fromArgb(color), lineWidth, fill, depthTest);
    }

    private ShapeCache buildShapeCache(VoxelShape voxelShape) {
        List<Box> boxes = voxelShape.getBoundingBoxes();
        List<ShapeLine> lines = new ArrayList<>();
        voxelShape.forEachEdge((minX, minY, minZ, maxX, maxY, maxZ) ->
                lines.add(new ShapeLine(new Vec3d(minX, minY, minZ), new Vec3d(maxX, maxY, maxZ))));
        return new ShapeCache(boxes, lines);
    }

    private int multiplyAlpha(int argb, float alpha) {
        int scaled = Math.max(0, Math.min(255, Math.round(((argb >>> 24) & 0xFF) * alpha)));
        return (scaled << 24) | (argb & 0x00FFFFFF);
    }

    private Color fromArgb(int color) {
        return new Color(color, true);
    }

    public void prepare() {
        QUADS.clear();
        DEPTH_QUADS.clear();
        LIGHTNING_QUADS.clear();
        DEBUG_LINES.clear();
        DEPTH_DEBUG_LINES.clear();
        SHINE_QUADS.clear();
        DEPTH_SHINE_QUADS.clear();
        SHINE_DEBUG_LINES.clear();
        DEPTH_SHINE_DEBUG_LINES.clear();
        TEXTURED_QUADS.clear();
        TEXTURED_QUADS_ADDITIVE.clear();
        TEXTURED_QUADS_DEPTH.clear();
        TEXTURED_QUADS_DEPTH_ADDITIVE.clear();
        VARIABLE_LINES.clear();
        DEPTH_VARIABLE_LINES.clear();
        rendering = true;
    }

    public void draw(List<VertexCollection> quads, List<VertexCollection> debugLines, boolean shine) {
        if (quads.isEmpty() && debugLines.isEmpty()) return;

        RenderSystem.enableBlend();

        if (shine) RenderSystem.blendFunc(770, 32772);

        else RenderSystem.blendFuncSeparate(GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SrcFactor.ONE, GlStateManager.DstFactor.ZERO);

        if (!quads.isEmpty()) {

            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);

            for (VertexCollection collection : quads) collection.vertex(buffer);

            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

            RenderSystem.disableCull();

            BufferRenderer.drawWithGlobalProgram(buffer.end());

            RenderSystem.enableCull();

        }

        if (!debugLines.isEmpty()) {

            BufferBuilder buffer = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

            for (VertexCollection collection : debugLines) collection.vertex(buffer);

            RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);

            GL11.glHint(GL11.GL_LINE_SMOOTH_HINT, GL11.GL_NICEST);

            GL11.glEnable(GL11.GL_LINE_SMOOTH);

            BufferRenderer.drawWithGlobalProgram(buffer.end());

            GL11.glDisable(GL11.GL_LINE_SMOOTH);

        }

        RenderSystem.disableBlend();

    }

    public void drawVariableWidthLines(boolean depthTest) {
        List<VariableLine> lines = depthTest ? DEPTH_VARIABLE_LINES : VARIABLE_LINES;
        if (lines.isEmpty()) return;

        if (depthTest) {
            RenderSystem.enableDepthTest();
            // НЕ пишем глубину: запись глубины полупрозрачными сглаженными линиями ломает их вид
            // (самоперекрытие/z-файтинг → «полу-чёрные» кубы). Только тест глубины.
            RenderSystem.depthMask(false);
        } else {
            RenderSystem.disableDepthTest();
        }

        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.blendFuncSeparate(
                GlStateManager.SrcFactor.SRC_ALPHA,
                GlStateManager.DstFactor.ONE_MINUS_SRC_ALPHA,
                GlStateManager.SrcFactor.ONE,
                GlStateManager.DstFactor.ZERO
        );
        drawVariableLines(lines);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();

        if (depthTest) {
            RenderSystem.depthMask(true);
        } else {
            RenderSystem.enableDepthTest();
        }

        lines.clear();
    }

    private static float[] widthScratch = new float[8]; // переиспользуемый буфер уникальных ширин (только рендер-тред)

    private void drawVariableLines(List<VariableLine> lines) {
        if (lines.isEmpty()) return;
        // Уникальные ширины БЕЗ stream/боксинга/LinkedHashSet: обычно 1-2 значения — линейный дедуп в scratch.
        int wc = 0;
        for (VariableLine line : lines) {
            float w = line.width();
            boolean seen = false;
            for (int i = 0; i < wc; i++) {
                if (Float.compare(widthScratch[i], w) == 0) { seen = true; break; }
            }
            if (!seen) {
                if (wc == widthScratch.length) widthScratch = java.util.Arrays.copyOf(widthScratch, wc * 2);
                widthScratch[wc++] = w;
            }
        }
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        GL11.glEnable(GL11.GL_LINE_SMOOTH);
        GL11.glHint(GL11.GL_LINE_SMOOTH_HINT, GL11.GL_NICEST);

        for (int wi = 0; wi < wc; wi++) {
            float width = widthScratch[wi];
            RenderSystem.lineWidth(width);
            BufferBuilder buffer = RenderSystem.renderThreadTesselator()
                    .begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
            for (VariableLine line : lines) {
                if (Float.compare(line.width(), width) != 0) continue;
                Vertex start = line.start();
                Vertex end = line.end();
                buffer.vertex(start.matrix, start.x, start.y, start.z).color(start.color);
                buffer.vertex(end.matrix, end.x, end.y, end.z).color(end.color);
            }
            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }
        RenderSystem.lineWidth(1.0f);
        GL11.glDisable(GL11.GL_LINE_SMOOTH);
    }

    public void drawDepth(List<VertexCollection> quads, List<VertexCollection> debugLines, boolean shine) {
        if (quads.isEmpty() && debugLines.isEmpty()) return;

        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        try {
            draw(quads, debugLines, shine);
        } finally {
            RenderSystem.depthMask(true);
        }
    }

        public void renderBillboardTexture(Vec3d position, float size, Identifier texture, int color, boolean depthTest) {
        renderBillboardTexture(position, size, texture, color, depthTest, false);
    }

    public void renderBillboardTexture(Vec3d position, float size, Identifier texture, int color, boolean depthTest, boolean additive) {
        if (!rendering) return;

        Camera camera = mc.gameRenderer.getCamera();
        MatrixStack billboardStack = billboardScratch;
        billboardStack.loadIdentity();
        Vec3d cameraPos = camera.getPos();
        billboardStack.translate(position.x - cameraPos.x, position.y - cameraPos.y, position.z - cameraPos.z);
        billboardStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
        billboardStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
        MatrixStack.Entry entry = billboardStack.peek().copy();

        int alpha = (color >>> 24) & 0xFF;
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;

        TexturedQuad quad = new TexturedQuad(entry, texture, -size / 2f, -size / 2f, size, size, red, green, blue, alpha);

        if (depthTest) {
            if (additive) {
                TEXTURED_QUADS_DEPTH_ADDITIVE.add(quad);
            } else {
                TEXTURED_QUADS_DEPTH.add(quad);
            }
        } else {
            if (additive) {
                TEXTURED_QUADS_ADDITIVE.add(quad);
            } else {
                TEXTURED_QUADS.add(quad);
            }
        }
    }

    public void renderOrientedTexture(Vec3d position, float size, Identifier texture, int color, Direction face, boolean depthTest) {
        renderOrientedTexture(position, size, texture, color, face, depthTest, false);
    }

    public void renderOrientedTexture(Vec3d position, float size, Identifier texture, int color, Direction face, boolean depthTest, boolean additive) {
        if (!rendering) return;

        Camera camera = mc.gameRenderer.getCamera();
        MatrixStack orientedStack = billboardScratch;
        orientedStack.loadIdentity();
        Vec3d cameraPos = camera.getPos();
        orientedStack.translate(position.x - cameraPos.x, position.y - cameraPos.y, position.z - cameraPos.z);
        applyFaceRotation(orientedStack, face);
        MatrixStack.Entry entry = orientedStack.peek().copy();

        int alpha = (color >>> 24) & 0xFF;
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;

        TexturedQuad quad = new TexturedQuad(entry, texture, -size / 2f, -size / 2f, size, size, red, green, blue, alpha);

        if (depthTest) {
            if (additive) {
                TEXTURED_QUADS_DEPTH_ADDITIVE.add(quad);
            } else {
                TEXTURED_QUADS_DEPTH.add(quad);
            }
        } else {
            if (additive) {
                TEXTURED_QUADS_ADDITIVE.add(quad);
            } else {
                TEXTURED_QUADS.add(quad);
            }
        }
    }

    public void drawTexture(MatrixStack.Entry entry, Identifier texture, float x, float y, float width, float height, int color, boolean depthTest) {
        drawTexture(entry, texture, x, y, width, height, color, depthTest, false);
    }

    public void drawTexture(MatrixStack.Entry entry, Identifier texture, float x, float y, float width, float height, int color, boolean depthTest, boolean additive) {
        if (!rendering || entry == null || texture == null) return;

        int alpha = (color >>> 24) & 0xFF;
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;
        TexturedQuad quad = new TexturedQuad(entry, texture, x, y, width, height, red, green, blue, alpha);

        if (depthTest) {
            if (additive) TEXTURED_QUADS_DEPTH_ADDITIVE.add(quad);
            else TEXTURED_QUADS_DEPTH.add(quad);
        } else {
            if (additive) TEXTURED_QUADS_ADDITIVE.add(quad);
            else TEXTURED_QUADS.add(quad);
        }
    }

    private void applyFaceRotation(MatrixStack stack, Direction face) {
        switch (face) {
            case UP -> stack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90f));
            case DOWN -> stack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90f));
            case NORTH -> stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180f));
            case SOUTH -> { }
            case EAST -> stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-90f));
            case WEST -> stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90f));
        }
    }

    public void drawTextures() {
        drawTexturedQuads(TEXTURED_QUADS, false, false, false);
        drawTexturedQuads(TEXTURED_QUADS_ADDITIVE, false, true, false);
        drawTexturedQuads(TEXTURED_QUADS_DEPTH, true, false, false);
        drawTexturedQuads(TEXTURED_QUADS_DEPTH_ADDITIVE, true, true, false);
    }

    /**
     * Раньше здесь текстурные билборды (партиклы/кристаллы) рисовались ДО прохода FogBlur с ЗАПИСЬЮ ГЛУБИНЫ.
     * Но шейдер POSITION_TEX_COLOR не отбрасывает прозрачные фрагменты, поэтому ПРОЗРАЧНЫЕ пиксели квадрата
     * тоже писали глубину → FogBlur читал её и рисовал тёмные прямоугольники вокруг кристаллов.
     * Теперь текстурные билборды рисуются ПОСЛЕ фога (в {@link #drawTextures()}, без записи глубины) —
     * резко и без тёмных рамок. Метод оставлен no-op (вызывается из GameRendererMixin).
     */
    public void drawDepthTexturesPreFog() {
        // no-op: см. комментарий выше.
    }

    private void drawTexturedQuads(List<TexturedQuad> textures, boolean depthTest, boolean additive, boolean depthWrite) {
        if (textures.isEmpty()) {
            return;
        }

        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        if (additive) {
            RenderSystem.blendFunc(GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.ONE);
        } else {
            RenderSystem.blendFunc(GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.ONE_MINUS_SRC_ALPHA);
        }

        if (depthTest) {
            RenderSystem.enableDepthTest();
            // depthWrite=true для пред-фог прохода партиклов (пишем глубину, чтобы блюр мылил их по дальности).
            RenderSystem.depthMask(depthWrite);
        } else {
            RenderSystem.disableDepthTest();
        }

        textureBatches.values().forEach(List::clear);
        for (TexturedQuad quad : textures) {
            Identifier texture = quad.texture();
            List<TexturedQuad> batch = textureBatches.get(texture);
            if (batch == null) {
                if (textureBatches.size() >= MAX_TEXTURE_BATCHES) {
                    textureBatches.clear();
                }
                batch = new ArrayList<>();
                textureBatches.put(texture, batch);
            }
            batch.add(quad);
        }

        for (Map.Entry<Identifier, List<TexturedQuad>> entry : textureBatches.entrySet()) {
            List<TexturedQuad> batch = entry.getValue();
            if (batch.isEmpty()) continue;

            RenderSystem.setShaderTexture(0, entry.getKey());
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
            BufferBuilder buffer = RenderSystem.renderThreadTesselator()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            for (TexturedQuad quad : batch) {
                emitTexturedQuad(buffer, quad);
            }
            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }

        if (depthTest) {
            RenderSystem.depthMask(true);
        } else {
            RenderSystem.enableDepthTest();
        }

        RenderSystem.enableCull();
        RenderSystem.disableBlend();

        textures.clear();
    }

    private void emitTexturedQuad(BufferBuilder buffer, TexturedQuad quad) {
        Matrix4f matrix = quad.entry().getPositionMatrix();
        float x = quad.x();
        float y = quad.y();
        float width = quad.width();
        float height = quad.height();
        int red = quad.red();
        int green = quad.green();
        int blue = quad.blue();
        int alpha = quad.alpha();

        buffer.vertex(matrix, x, y + height, 0.0f).texture(0.0f, 1.0f).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + width, y + height, 0.0f).texture(1.0f, 1.0f).color(red, green, blue, alpha);
        buffer.vertex(matrix, x + width, y, 0.0f).texture(1.0f, 0.0f).color(red, green, blue, alpha);
        buffer.vertex(matrix, x, y, 0.0f).texture(0.0f, 0.0f).color(red, green, blue, alpha);
    }

    private boolean isVisible(Box box) {

        return ((IWorldRenderer) mc.worldRenderer).getFrustum().isVisible(box);

    }

    private Vec3d cameraTransform(Vec3d vec3d, Matrix4f matrix) {

        Vec3d camera = mc.gameRenderer.getCamera().getPos();

        Vector4f vec = new Vector4f((float) (vec3d.x - camera.x), (float) (vec3d.y - camera.y), (float) (vec3d.z - camera.z), 1.0f);

        vec.mul(matrix);

        return new Vec3d(vec.x(), vec.y(), vec.z());

    }

    private Box cameraTransform(Box box, Matrix4f matrix) {

        Vec3d min = cameraTransform(new Vec3d(box.minX, box.minY, box.minZ), matrix);

        Vec3d max = cameraTransform(new Vec3d(box.maxX, box.maxY, box.maxZ), matrix);

        return new Box(min, max);

    }

    private record TexturedQuad(MatrixStack.Entry entry, Identifier texture, float x, float y, float width, float height, int red, int green, int blue, int alpha) { }

    private record VariableLine(Vertex start, Vertex end, float width) { }

    private record ShapeLine(Vec3d start, Vec3d end) { }

    private record ShapeCache(List<Box> boxes, List<ShapeLine> lines) { }

    private record VertexCollection(Vertex... vertices) {

        public void vertex(BufferBuilder buffer) {

            for (Vertex vertex : vertices) buffer.vertex(vertex.matrix, vertex.x, vertex.y, vertex.z).color(vertex.color);

        }

    }

    private record Vertex(Matrix4f matrix, float x, float y, float z, int color) { }

}

