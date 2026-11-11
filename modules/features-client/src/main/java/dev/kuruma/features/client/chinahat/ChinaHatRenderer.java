package dev.kuruma.features.client.chinahat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
import dev.kuruma.features.client.render.WorldGeometry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.Objects;

/**
 * Soup-compatible ChinaHat renderer.
 *
 * <p>Renders a translucent gradient cone at each nearby player's head, plus a darker underside and
 * a 4 px brim outline. The hat uses a world-space billboard model because 1.21.11's player feature
 * renderer is not exposed to mods.</p>
 */
final class ChinaHatRenderer {
    private static final float RADIUS = 0.65f;
    private static final float APEX_Y = 0.3f;
    private static final int STEP = 9;
    private static final float OUTLINE_WIDTH = 4.0f;
    private static final float HELMET_LIFT = 0.06f;

    private final ChinaHatSettings settings;
    private final ThemeService theme;
    private final FriendService friends;
    private final Quaternionf yawRotation = new Quaternionf();
    private final Quaternionf pitchRotation = new Quaternionf();
    private final Quaternionf spinRotation = new Quaternionf();

    ChinaHatRenderer(
        ChinaHatSettings settings,
        ThemeService theme,
        FriendService friends
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.friends = Objects.requireNonNull(friends, "friends");
    }

    void render(WorldRenderContext context, long nowMs) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (level == null || minecraft.player == null) {
            return;
        }
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float spin = (nowMs % 360_000L) / 1000.0f * settings.rotationSpeed() * 360.0f;

        VertexConsumer fill = consumers.getBuffer(RenderTypes.debugQuads());
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof AbstractClientPlayer player) || skip(player, minecraft)) {
                continue;
            }
            pose.pushPose();
            try {
                applyTransform(pose, player, cameraPos, partialTick, spin);
                renderTopAndBottom(pose, fill);
            } finally {
                pose.popPose();
            }
        }

        VertexConsumer lines = consumers.getBuffer(RenderTypes.lines());
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof AbstractClientPlayer player) || skip(player, minecraft)) {
                continue;
            }
            pose.pushPose();
            try {
                applyTransform(pose, player, cameraPos, partialTick, spin);
                renderOutline(pose, lines);
            } finally {
                pose.popPose();
            }
        }
        WorldGeometry.flush(consumers);
    }

    private boolean skip(AbstractClientPlayer player, Minecraft minecraft) {
        if (player == minecraft.player) {
            return minecraft.options.getCameraType().isFirstPerson();
        }
        return !shouldRenderOther(settings.renderOnFriends(), friends.isFriend(player.getUUID()));
    }

    /**
     * Returns whether another player should receive a hat.
     *
     * <p>Soup keeps a friends-only player cache and uses {@code renderOnFriends} as the switch for
     * that cache; non-friends never receive a hat, even when the switch is on.</p>
     *
     * @param renderOnFriends configured friend switch
     * @param friend          whether the player is in the friend list
     * @return {@code true} only for a friend while the switch is on
     */
    static boolean shouldRenderOther(boolean renderOnFriends, boolean friend) {
        return renderOnFriends && friend;
    }

    private void applyTransform(
        PoseStack pose,
        AbstractClientPlayer player,
        Vec3 cameraPos,
        float partialTick,
        float spin
    ) {
        Vec3 pos = player.getPosition(partialTick);
        float lift = player.getItemBySlot(EquipmentSlot.HEAD).isEmpty() ? 0.0f : HELMET_LIFT;
        pose.translate(
            pos.x - cameraPos.x,
            pos.y + player.getBbHeight() + lift - cameraPos.y,
            pos.z - cameraPos.z
        );
        float headYaw = Mth.lerp(partialTick, player.yHeadRotO, player.getYHeadRot());
        float headPitch = Mth.lerp(partialTick, player.xRotO, player.getXRot());
        yawRotation.rotationY((float) Math.toRadians(headYaw));
        pose.mulPose(yawRotation);
        pitchRotation.rotationX((float) Math.toRadians(headPitch));
        pose.mulPose(pitchRotation);
        spinRotation.rotationY((float) Math.toRadians(spin));
        pose.mulPose(spinRotation);
    }

    private void renderTopAndBottom(
        PoseStack pose,
        VertexConsumer consumer
    ) {
        for (int angle = 0; angle < 360; angle += STEP) {
            float angle1 = (float) Math.toRadians(angle);
            float angle2 = (float) Math.toRadians(angle + STEP);
            float x1 = Mth.sin(angle1) * RADIUS;
            float z1 = -Mth.cos(angle1) * RADIUS;
            float x2 = Mth.sin(angle2) * RADIUS;
            float z2 = -Mth.cos(angle2) * RADIUS;
            int base1 = gradientColor(angle);
            int base2 = gradientColor(angle + STEP);
            int center = withAlpha(base1, settings.centerAlpha());
            int edge1 = withAlpha(base1, settings.edgeAlpha());
            int edge2 = withAlpha(base2, settings.edgeAlpha());
            triangle(
                pose, consumer,
                center, edge1, edge2,
                0.0f, APEX_Y, 0.0f,
                x1, 0.0f, z1,
                x2, 0.0f, z2
            );
            int darkCenter = withAlpha(darken(base1, 1), settings.centerAlpha());
            int darkEdge1 = withAlpha(darken(base1, 4), settings.edgeAlpha());
            int darkEdge2 = withAlpha(darken(base2, 4), settings.edgeAlpha());
            triangle(
                pose, consumer,
                darkCenter, darkEdge2, darkEdge1,
                0.0f, APEX_Y, 0.0f,
                x2, 0.0f, z2,
                x1, 0.0f, z1
            );
        }
    }

    private void renderOutline(
        PoseStack pose,
        VertexConsumer consumer
    ) {
        if (Minecraft.getInstance().screen instanceof InventoryScreen
            || Minecraft.getInstance().screen instanceof CreativeModeInventoryScreen) {
            return;
        }
        for (int angle = 0; angle < 360; angle += STEP) {
            float angle1 = (float) Math.toRadians(angle);
            float angle2 = (float) Math.toRadians(angle + STEP);
            float x1 = Mth.sin(angle1) * RADIUS;
            float z1 = -Mth.cos(angle1) * RADIUS;
            float x2 = Mth.sin(angle2) * RADIUS;
            float z2 = -Mth.cos(angle2) * RADIUS;
            int color = (darken(gradientColor(angle), 1) & 0x00FFFFFF) | 0xFF000000;
            WorldGeometry.drawLine(
                pose, consumer,
                x1, 0.0f, z1,
                x2, 0.0f, z2,
                color, OUTLINE_WIDTH
            );
        }
    }

    private static void triangle(
        PoseStack pose,
        VertexConsumer consumer,
        int colorA,
        int colorB,
        int colorC,
        float ax,
        float ay,
        float az,
        float bx,
        float by,
        float bz,
        float cx,
        float cy,
        float cz
    ) {
        PoseStack.Pose entry = pose.last();
        consumer.addVertex(entry, ax, ay, az).setColor(colorA);
        consumer.addVertex(entry, bx, by, bz).setColor(colorB);
        consumer.addVertex(entry, cx, cy, cz).setColor(colorC);
        consumer.addVertex(entry, cx, cy, cz).setColor(colorC);
    }

    int gradientColor(float angle) {
        if (settings.colorMode() == HatColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        int count = switch (settings.colorCount()) {
            case SOLO -> 1;
            case DUO -> 2;
            case TRIPLE -> 3;
            case QUARTET -> 4;
        };
        MultiColor colors = settings.colors();
        float normalized = angle % 360.0f;
        if (normalized < 0.0f) {
            normalized += 360.0f;
        }
        float degreesPerColor = 360.0f / count;
        int index1 = (int) (normalized / degreesPerColor) % count;
        int index2 = (index1 + 1) % count;
        float factor = (normalized % degreesPerColor) / degreesPerColor;
        return PaletteColor.mix(colorAt(colors, index1), colorAt(colors, index2), factor);
    }

    private static int colorAt(MultiColor colors, int index) {
        return switch (index) {
            case 0 -> colors.color1();
            case 1 -> colors.color2();
            case 2 -> colors.color3();
            default -> colors.color4();
        };
    }

    /**
     * Applies Soup's 10%-per-step darkening.
     *
     * @param color ARGB color
     * @param steps darkening steps
     * @return darkened color
     */
    static int darken(int color, int steps) {
        int a = (color >>> 24) & 0xFF;
        int r = (color >>> 16) & 0xFF;
        int g = (color >>> 8) & 0xFF;
        int b = color & 0xFF;
        for (int i = 0; i < steps; i++) {
            r -= r / 10;
            g -= g / 10;
            b -= b / 10;
        }
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /**
     * Replaces the alpha channel.
     *
     * @param color ARGB color
     * @param alpha alpha in {@code [0, 1]}
     * @return color with the new alpha
     */
    static int withAlpha(int color, float alpha) {
        int outAlpha = (int) (Math.max(0.0f, Math.min(1.0f, alpha)) * 255.0f);
        return (outAlpha << 24) | (color & 0x00FFFFFF);
    }

}
