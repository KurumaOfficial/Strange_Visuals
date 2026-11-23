package unkw.visualtest.client.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import org.joml.Matrix4f;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class RoundFontRenderer {
    private static final Identifier METRICS = Identifier.of("visual-test", "font/round.json");
    private static final Identifier ATLAS = Identifier.of("visual-test", "textures/font/round.png");
    private static final ShaderProgramKey PROGRAM = new ShaderProgramKey(
            Identifier.of("visual-test", "core/msdf_text"),
            VertexFormats.POSITION_TEXTURE_COLOR,
            Defines.EMPTY
    );
    private static final RenderLayer LAYER = RenderLayer.of(
            "visual_test_msdf_text",
            VertexFormats.POSITION_TEXTURE_COLOR,
            VertexFormat.DrawMode.QUADS,
            786432,
            RenderLayer.MultiPhaseParameters.builder()
                    .texture(new RenderPhase.Texture(ATLAS, TriState.TRUE, false))
                    .program(new RenderPhase.ShaderProgram(PROGRAM))
                    .transparency(RenderPhase.TRANSLUCENT_TRANSPARENCY)
                    .depthTest(RenderPhase.LEQUAL_DEPTH_TEST)
                    .build(false)
    );
    private static final List<TextCommand> COMMANDS = new ArrayList<>();
    private static FontData data;

    private RoundFontRenderer() {
    }

    static void beginFrame() {
        COMMANDS.clear();
    }

    static void queue(String value, float x, float y, float size, int color) {
        if (!value.isEmpty() && size > 0.0F) {
            COMMANDS.add(new TextCommand(value, x, y, size, color));
        }
    }

    static float width(String value, float size) {
        FontData font = data();
        float lineWidth = 0.0F;
        float maxWidth = 0.0F;
        for (int offset = 0; offset < value.length(); ) {
            int codePoint = value.codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (codePoint == '\n') {
                maxWidth = Math.max(maxWidth, lineWidth);
                lineWidth = 0.0F;
            } else if (codePoint != '\r') {
                lineWidth += font.glyph(codePoint).advance() * size;
            }
        }
        return Math.max(maxWidth, lineWidth);
    }

    static void flush(DrawContext context) {
        if (COMMANDS.isEmpty()) {
            return;
        }
        FontData font = data();
        Matrix4f matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(providers -> {
            VertexConsumer vertices = providers.getBuffer(LAYER);
            for (TextCommand command : COMMANDS) {
                drawCommand(vertices, matrix, font, command);
            }
        });
        COMMANDS.clear();
        resetTextureUnit0();
    }

    // Не оставляем round-атлас (ATLAS) забинженным на текстур-юните 0: clearRenderState у LAYER пуст,
    // поэтому после флеша round.png физически висит на юните 0, и ванильный рендер карт в item-frame'ах
    // сэмплит его вместо текстуры карты (символы/кружки атласа на рамках). Простой bindTexture(0)
    // схлопывается cache-guard'ом GlStateManager при рассинхроне кэша и физики — поэтому форсим:
    // активный юнит 0 → бинд ЗАВЕДОМО живого ненулевого id (color-attachment главного FBO) → бинд 0.
    private static void resetTextureUnit0() {
        com.mojang.blaze3d.systems.RenderSystem.activeTexture(org.lwjgl.opengl.GL13.GL_TEXTURE0);
        int live = MinecraftClient.getInstance().getFramebuffer().getColorAttachment();
        com.mojang.blaze3d.systems.RenderSystem.bindTexture(live);
        com.mojang.blaze3d.systems.RenderSystem.bindTexture(0);
        com.mojang.blaze3d.systems.RenderSystem.setShaderTexture(0, 0);
    }

    private static void drawCommand(VertexConsumer vertices, Matrix4f matrix, FontData font, TextCommand command) {
        float penX = command.x();
        float baseline = command.y() + font.ascender() * command.size();
        for (int offset = 0; offset < command.value().length(); ) {
            int codePoint = command.value().codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (codePoint == '\n') {
                penX = command.x();
                baseline += font.lineHeight() * command.size();
                continue;
            }
            if (codePoint == '\r') {
                continue;
            }
            Glyph glyph = font.glyph(codePoint);
            if (glyph.plane() != null && glyph.atlas() != null) {
                float left = penX + glyph.plane().left() * command.size();
                float right = penX + glyph.plane().right() * command.size();
                float top = baseline - glyph.plane().top() * command.size();
                float bottom = baseline - glyph.plane().bottom() * command.size();
                float uLeft = glyph.atlas().left() / font.atlasWidth();
                float uRight = glyph.atlas().right() / font.atlasWidth();
                float vTop = (font.atlasHeight() - glyph.atlas().top()) / font.atlasHeight();
                float vBottom = (font.atlasHeight() - glyph.atlas().bottom()) / font.atlasHeight();
                vertices.vertex(matrix, left, top, 0.0F).texture(uLeft, vTop).color(command.color());
                vertices.vertex(matrix, left, bottom, 0.0F).texture(uLeft, vBottom).color(command.color());
                vertices.vertex(matrix, right, bottom, 0.0F).texture(uRight, vBottom).color(command.color());
                vertices.vertex(matrix, right, top, 0.0F).texture(uRight, vTop).color(command.color());
            }
            penX += glyph.advance() * command.size();
        }
    }

    private static FontData data() {
        if (data == null) {
            data = loadData();
        }
        return data;
    }

    private static FontData loadData() {
        Resource resource = MinecraftClient.getInstance().getResourceManager().getResource(METRICS)
                .orElseThrow(() -> new IllegalStateException("Missing round font metrics"));
        try (Reader reader = resource.getReader()) {
            return FontData.read(reader);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read round font metrics", exception);
        }
    }

    private record TextCommand(String value, float x, float y, float size, int color) {
    }

    private record Bounds(float left, float bottom, float right, float top) {
    }

    private record Glyph(float advance, Bounds plane, Bounds atlas) {
    }

    private record FontData(float atlasWidth, float atlasHeight, float ascender, float lineHeight,
                            Map<Integer, Glyph> glyphs, Glyph fallback) {
        private static FontData read(Reader reader) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            JsonObject atlas = root.getAsJsonObject("atlas");
            if (!"mtsdf".equals(atlas.get("type").getAsString()) || !"bottom".equals(atlas.get("yOrigin").getAsString())) {
                throw new IllegalStateException("Unsupported round font atlas");
            }
            float atlasWidth = atlas.get("width").getAsFloat();
            float atlasHeight = atlas.get("height").getAsFloat();
            JsonObject metrics = root.getAsJsonObject("metrics");
            float ascender = metrics.get("ascender").getAsFloat();
            float lineHeight = metrics.get("lineHeight").getAsFloat();
            Map<Integer, Glyph> glyphs = new HashMap<>();
            JsonArray entries = root.getAsJsonArray("glyphs");
            entries.forEach(element -> {
                JsonObject entry = element.getAsJsonObject();
                int codePoint = entry.get("unicode").getAsInt();
                float advance = entry.get("advance").getAsFloat();
                glyphs.put(codePoint, new Glyph(advance, bounds(entry, "planeBounds"), bounds(entry, "atlasBounds")));
            });
            Glyph fallback = glyphs.get((int) '?');
            if (fallback == null) {
                throw new IllegalStateException("Round font has no fallback glyph");
            }
            return new FontData(atlasWidth, atlasHeight, ascender, lineHeight, Map.copyOf(glyphs), fallback);
        }

        private static Bounds bounds(JsonObject entry, String name) {
            if (!entry.has(name)) {
                return null;
            }
            JsonObject value = entry.getAsJsonObject(name);
            return new Bounds(
                    value.get("left").getAsFloat(),
                    value.get("bottom").getAsFloat(),
                    value.get("right").getAsFloat(),
                    value.get("top").getAsFloat()
            );
        }

        private Glyph glyph(int codePoint) {
            return glyphs.getOrDefault(codePoint, fallback);
        }
    }
}
