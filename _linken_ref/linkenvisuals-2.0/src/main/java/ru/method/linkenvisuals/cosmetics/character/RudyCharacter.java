package ru.method.linkenvisuals.cosmetics.character;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.accessors.ICharacterRenderState;

import java.io.DataInputStream;
import java.io.IOException;

/** Rigid mesh parts follow vanilla arm/use-item poses, with Rudy's own attachment pivots. */
public final class RudyCharacter {
    private static final Identifier MODEL = LinkenVisuals.id("characters/rudy.mesh");
    private static final Identifier[] TEXTURES = {
            LinkenVisuals.id("characters/rudy_0.png"), LinkenVisuals.id("characters/rudy_1.png")};
    private static Mesh[] meshes;
    private static boolean failed;
    private record Mesh(int part, int material, float[] vertices) {}

    private RudyCharacter() {}

    public static boolean active(Object state) {
        return state instanceof ICharacterRenderState character && character.linkenvisuals$isRudy();
    }

    public static void reset() { meshes = null; failed = false; }

    public static boolean available() {
        if (meshes != null) return true;
        if (failed) return false;
        try (var stream = MinecraftClient.getInstance().getResourceManager().open(MODEL);
             var input = new DataInputStream(stream)) {
            if (input.readInt() != 0x52554459) throw new IOException("Invalid Rudy mesh header");
            int count = input.readInt();
            if (count < 1 || count > 64) throw new IOException("Invalid mesh count");
            Mesh[] loaded = new Mesh[count];
            for (int i = 0; i < count; i++) {
                int part = input.readInt(), material = input.readInt(), vertices = input.readInt();
                if (part < 0 || part > 5 || material < 0 || material >= TEXTURES.length
                        || vertices < 3 || vertices > 100_000 || vertices % 3 != 0)
                    throw new IOException("Invalid Rudy mesh part");
                float[] data = new float[vertices * 8];
                for (int v = 0; v < data.length; v++) {
                    data[v] = input.readFloat();
                    if (!Float.isFinite(data[v])) throw new IOException("Non-finite vertex");
                }
                loaded[i] = new Mesh(part, material, data);
            }
            meshes = loaded;
            return true;
        } catch (IOException | RuntimeException exception) {
            failed = true;
            LinkenVisuals.LOGGER.error("Could not load Rudy character; using player model", exception);
            return false;
        }
    }

    public static void pose(PlayerEntityModel model, PlayerEntityRenderState state) {
        float crouch = state.isInSneakingPose ? .16f : 0f;
        pivot(model.head, 0, .20f + crouch, 0);
        pivot(model.body, 0, .65f + crouch, 0);
        pivot(model.rightArm, -.59f, .52f + crouch, -.03f);
        pivot(model.leftArm, .59f, .52f + crouch, -.03f);
        pivot(model.rightLeg, -.23f, 1.30f, -.027f);
        pivot(model.leftLeg, .16f, 1.30f, -.027f);
        model.hat.copyTransform(model.head);
        model.jacket.copyTransform(model.body);
        model.rightSleeve.copyTransform(model.rightArm);
        model.leftSleeve.copyTransform(model.leftArm);
        model.rightPants.copyTransform(model.rightLeg);
        model.leftPants.copyTransform(model.leftLeg);
    }

    private static void pivot(ModelPart part, float x, float y, float z) {
        part.setPivot(x * 16, y * 16, z * 16);
    }

    public static void render(PlayerEntityModel model, MatrixStack matrices, VertexConsumerProvider buffers,
                              int light, int overlay, int color, boolean translucent, boolean outline) {
        if (!available()) return;
        for (Mesh mesh : meshes) {
            ModelPart part = switch (mesh.part) {
                case 0 -> model.head;
                case 1 -> model.body;
                case 2 -> model.rightArm;
                case 3 -> model.leftArm;
                case 4 -> model.rightLeg;
                default -> model.leftLeg;
            };
            Identifier texture = TEXTURES[mesh.material];
            RenderLayer layer = outline ? RenderLayer.getOutline(texture)
                    : translucent ? RenderLayer.getEntityTranslucent(texture)
                    : RenderLayer.getEntityCutoutNoCull(texture);
            VertexConsumer consumer = buffers.getBuffer(layer);
            matrices.push();
            try {
                part.rotate(matrices);
                MatrixStack.Entry entry = matrices.peek();
                float[] data = mesh.vertices;
                // Entity layers use QUADS. Repeat the last vertex of each triangle to make a degenerate quad.
                for (int v = 0; v < data.length; v += 24) {
                    vertex(consumer, entry, data, v, light, overlay, color);
                    vertex(consumer, entry, data, v + 8, light, overlay, color);
                    vertex(consumer, entry, data, v + 16, light, overlay, color);
                    vertex(consumer, entry, data, v + 16, light, overlay, color);
                }
            } finally { matrices.pop(); }
        }
    }

    private static void vertex(VertexConsumer out, MatrixStack.Entry entry, float[] v, int i,
                               int light, int overlay, int color) {
        out.vertex(entry.getPositionMatrix(), v[i], v[i + 1], v[i + 2]).color(color)
                .texture(v[i + 6], v[i + 7]).overlay(overlay).light(light)
                .normal(entry, v[i + 3], v[i + 4], v[i + 5]);
    }
}
