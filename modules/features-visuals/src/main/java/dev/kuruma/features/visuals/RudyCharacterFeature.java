package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.AvatarCharacter;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.features.visuals.character.CharacterMesh;
import dev.kuruma.render.WorldTexture;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.joml.Quaternionf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Rudy (ADR-0482): one's own player drawn as the rigid Rudy character, worn from the cosmetics menu's characters. The
 * game leaves out the player's body, armour and cape; the model's parts move to Rudy's joints, so the items in the
 * hands, the swing and walking follow, and each piece of the mesh is drawn on its part. Drawn on this client only; the
 * doll shows it when worn or tried on.
 */
public final class RudyCharacterFeature extends Feature implements AvatarCharacter {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final String MESH = "/assets/kuruma/models/character/rudy.mesh";
    private static final WorldTexture[] TEXTURES = {
        WorldTexture.classpath("/assets/kuruma/models/character/rudy_0.png"),
        WorldTexture.classpath("/assets/kuruma/models/character/rudy_1.png")};
    /** Joints of the head, body, right and left arm, right and left leg, in blocks below the model's top (the asset's data). */
    private static final float[][] JOINTS = {
        {0.0f, 0.20f, 0.0f}, {0.0f, 0.65f, 0.0f}, {-0.59f, 0.52f, -0.03f},
        {0.59f, 0.52f, -0.03f}, {-0.23f, 1.30f, -0.027f}, {0.16f, 1.30f, -0.027f}};
    /** How far vanilla lowers the upper body of a crouching player, in blocks (3.2 texels). */
    private static final float CROUCH = 3.2f / 16.0f;

    private final Quaternionf turn = new Quaternionf();
    private FeatureCatalog catalog;
    private Cosmetics cosmetics;
    private CharacterMesh mesh;
    private boolean failed;

    public RudyCharacterFeature() {
        super("rudycharacter", FeatureCategory.VISUALS);
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        cosmetics = services.require(Cosmetics.class);
        cosmetics.register(new Cosmetics.Category("characters", "cosmetics.category.characters"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled),
                (pose, collector, light, state, model) -> submit(false, pose, collector, light, state, model),
                (pose, collector, light, state, model) -> submit(true, pose, collector, light, state, model)));
        // Set while installed, not only while worn: an item only tried on is drawn on the doll too.
        services.require(Overrides.class).set(OverrideSlots.AVATAR_CHARACTER, this);
    }

    @Override
    public boolean replaces(AvatarRenderState state, boolean doll) {
        var player = Minecraft.getInstance().player;
        if (player == null || state.id != player.getId() || !doll && (state.isInvisible || state.isSpectator)) {
            return false;
        }
        boolean worn = catalog.isEnabled(id()) || doll && id().equals(cosmetics.previewed());
        return worn && mesh() != null;
    }

    @Override
    public void pose(HumanoidRenderState state, HumanoidModel<?> model) {
        float crouch = state.isCrouching ? CROUCH : 0.0f;
        joint(model.head, 0, crouch);
        joint(model.body, 1, crouch);
        joint(model.rightArm, 2, crouch);
        joint(model.leftArm, 3, crouch);
        joint(model.rightLeg, 4, 0.0f);
        joint(model.leftLeg, 5, 0.0f);
    }

    private static void joint(ModelPart part, int index, float lower) {
        float[] at = JOINTS[index];
        part.x = at[0] * 16.0f;
        part.y = (at[1] + lower) * 16.0f;
        part.z = at[2] * 16.0f;
    }

    /** Draws the pieces on the model's parts; the registry asks only while the item is worn, or on the doll tried on. */
    private void submit(boolean doll, PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state,
                        PlayerModel model) {
        CharacterMesh figure = mesh();
        if (figure == null || !replaces(state, doll)) {
            return;
        }
        ModelPart[] parts = {model.head, model.body, model.rightArm, model.leftArm, model.rightLeg, model.leftLeg};
        for (CharacterMesh.Piece piece : figure.pieces()) {
            var texture = TEXTURES[piece.texture()].id();
            if (texture == null) {
                continue;
            }
            pose.pushPose();
            place(pose, parts[piece.part()]);
            collector.submitCustomGeometry(pose, RenderTypes.entityCutoutNoCull(texture),
                (at, out) -> triangles(piece.vertices(), at, out, light));
            pose.popPose();
        }
    }

    private void place(PoseStack pose, ModelPart part) {
        pose.translate(part.x / 16.0f, part.y / 16.0f, part.z / 16.0f);
        if (part.xRot != 0.0f || part.yRot != 0.0f || part.zRot != 0.0f) {
            pose.mulPose(turn.rotationZYX(part.zRot, part.yRot, part.xRot));
        }
    }

    /** Entity render types take quads: each triangle goes out as a quad whose last corner repeats its third. */
    private static void triangles(float[] data, PoseStack.Pose at, VertexConsumer out, int light) {
        for (int i = 0; i < data.length; i += 3 * CharacterMesh.FLOATS) {
            vertex(data, i, at, out, light);
            vertex(data, i + CharacterMesh.FLOATS, at, out, light);
            vertex(data, i + 2 * CharacterMesh.FLOATS, at, out, light);
            vertex(data, i + 2 * CharacterMesh.FLOATS, at, out, light);
        }
    }

    private static void vertex(float[] data, int i, PoseStack.Pose at, VertexConsumer out, int light) {
        out.addVertex(at, data[i], data[i + 1], data[i + 2])
            .setColor(-1)
            .setUv(data[i + 6], data[i + 7])
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(light)
            .setNormal(at, data[i + 3], data[i + 4], data[i + 5]);
    }

    /** The mesh, read on first use; one that cannot be read is reported once, and the player keeps its own model. */
    private CharacterMesh mesh() {
        if (mesh == null && !failed) {
            try (var stream = RudyCharacterFeature.class.getResourceAsStream(MESH)) {
                if (stream == null) {
                    throw new IOException("missing " + MESH);
                }
                mesh = CharacterMesh.read(stream, TEXTURES.length);
            } catch (IOException | RuntimeException e) {
                failed = true;
                LOGGER.error("The Rudy character cannot be read; the player keeps its own model", e);
            }
        }
        return mesh;
    }
}
