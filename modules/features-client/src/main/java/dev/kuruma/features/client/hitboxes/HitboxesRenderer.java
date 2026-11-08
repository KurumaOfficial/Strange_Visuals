package dev.kuruma.features.client.hitboxes;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldGeometry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Objects;

/**
 * Soup-compatible hitbox renderer.
 *
 * <p>Runs after entity submission, culls with the extraction frustum and emits one fill/outline
 * batch for every visible entity. Living entities use Soup's damage tint and optional red eyes
 * square.</p>
 */
final class HitboxesRenderer {
    private static final int EYES_COLOR = 0xFFFF0000;

    private final HitboxesSettings settings;
    private final ThemeService theme;
    private final FriendService friends;
    private Frustum frustum;
    private boolean active;

    HitboxesRenderer(HitboxesSettings settings, ThemeService theme, FriendService friends) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.friends = Objects.requireNonNull(friends, "friends");
    }

    boolean active() {
        return active;
    }

    void setActive(boolean active) {
        this.active = active;
        if (!active) {
            this.frustum = null;
        }
    }

    /**
     * Caches the frame frustum for the drawing pass.
     *
     * @param context extraction context
     */
    void captureFrustum(WorldExtractionContext context) {
        this.frustum = context.frustum();
    }

    /**
     * Draws hitboxes for all renderable entities.
     *
     * @param context after-entities render context
     */
    void render(WorldRenderContext context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        Vec3 camera = context.gameRenderer().getMainCamera().position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        HitboxRenderMode mode = settings.renderMode();
        boolean drawFill = mode.fill();
        boolean drawOutline = mode.outline();
        int syncColor = theme.primaryClientColor();
        int syncFriendColor = theme.palette().friendColor();

        if (drawFill) {
            VertexConsumer fill = consumers.getBuffer(RenderTypes.debugQuads());
            emitPass(
                minecraft,
                pose,
                fill,
                null,
                camera,
                partialTick,
                syncColor,
                syncFriendColor,
                true,
                false
            );
        }
        if (drawOutline || settings.eyesLine()) {
            VertexConsumer lines = consumers.getBuffer(RenderTypes.lines());
            emitPass(
                minecraft,
                pose,
                null,
                lines,
                camera,
                partialTick,
                syncColor,
                syncFriendColor,
                false,
                drawOutline
            );
        }
        WorldGeometry.flush(consumers);
    }

    private void emitPass(
        Minecraft minecraft,
        PoseStack pose,
        VertexConsumer fill,
        VertexConsumer lines,
        Vec3 camera,
        float partialTick,
        int syncColor,
        int syncFriendColor,
        boolean drawFill,
        boolean drawOutline
    ) {
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson();
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (entity.isRemoved() || entity == minecraft.player && firstPerson) {
                continue;
            }
            Vec3 offset = entity.getPosition(partialTick).subtract(entity.position());
            AABB box = entity.getBoundingBox().move(offset);
            if (frustum != null && !frustum.isVisible(box)) {
                continue;
            }
            boolean friend = entity instanceof Player player
                && friends.isFriend(player.getUUID());
            int color = resolveColor(
                friend,
                settings.colorMode(),
                settings.color(),
                settings.friendColor(),
                syncColor,
                syncFriendColor
            );
            if (entity instanceof LivingEntity living) {
                color = WorldGeometry.lerpToRed(
                    color,
                    Math.min(living.hurtTime / 10.0f, 1.0f)
                );
            }
            WorldGeometry.drawBox(
                pose,
                fill,
                lines,
                box,
                -camera.x,
                -camera.y,
                -camera.z,
                color,
                drawFill,
                drawOutline
            );
            if (lines != null && settings.eyesLine() && entity instanceof LivingEntity living) {
                drawEyes(pose, lines, living, offset, camera);
            }
        }
    }

    /**
     * Resolves the Soup hitbox color.
     *
     * @param friend       whether the entity is a friend
     * @param mode         active color mode
     * @param custom       custom hitbox color
     * @param customFriend custom friend color
     * @param sync         theme primary color
     * @param syncFriend   theme friend color
     * @return resolved ARGB color
     */
    static int resolveColor(
        boolean friend,
        HitboxColorMode mode,
        int custom,
        int customFriend,
        int sync,
        int syncFriend
    ) {
        if (mode == HitboxColorMode.CUSTOM) {
            return friend ? customFriend : custom;
        }
        return friend ? syncFriend : sync;
    }

    private static void drawEyes(
        PoseStack pose,
        VertexConsumer lines,
        LivingEntity entity,
        Vec3 offset,
        Vec3 camera
    ) {
        float width = entity.getBbWidth();
        Vec3 eyeMin = entity.getEyePosition()
            .add(offset)
            .add(-width / 2.0, 0.0, -width / 2.0)
            .subtract(camera);
        Vec3 right = eyeMin.add(width, 0.0, 0.0);
        Vec3 back = eyeMin.add(0.0, 0.0, width);
        Vec3 corner = eyeMin.add(width, 0.0, width);
        WorldGeometry.drawLine(
            pose, lines, eyeMin.x, eyeMin.y, eyeMin.z, right.x, right.y, right.z,
            EYES_COLOR, WorldGeometry.LINE_WIDTH
        );
        WorldGeometry.drawLine(
            pose, lines, right.x, right.y, right.z, corner.x, corner.y, corner.z,
            EYES_COLOR, WorldGeometry.LINE_WIDTH
        );
        WorldGeometry.drawLine(
            pose, lines, eyeMin.x, eyeMin.y, eyeMin.z, back.x, back.y, back.z,
            EYES_COLOR, WorldGeometry.LINE_WIDTH
        );
        WorldGeometry.drawLine(
            pose, lines, back.x, back.y, back.z, corner.x, corner.y, corner.z,
            EYES_COLOR, WorldGeometry.LINE_WIDTH
        );
    }
}
