package dev.kuruma.features.hud.gps;

import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

import java.util.Locale;
import java.util.Objects;

/**
 * Soup-compatible GPS overlay: a rotated arrow and a projected world marker.
 */
final class GpsRenderer {
    static final float ARROW_FONT_SIZE = 15.0f;
    static final float SCREEN_MARGIN = 100.0f;

    private static final Identifier ARROW_FILL = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/gps/arrow_fill.png"
    );
    private static final Identifier ARROW_OUTLINE = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/gps/arrow_outline.png"
    );
    private static final Identifier LOCATION_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/gps/loc.png"
    );

    private final GpsSettings settings;
    private final GpsState state;
    private final ThemeService theme;
    private final GpsRadiusAnimation radiusAnimation = new GpsRadiusAnimation();

    GpsRenderer(GpsSettings settings, GpsState state, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void render(GuiGraphics graphics, float partialTick) {
        BlockPos target = state.target();
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (target == null || player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        radiusAnimation.target(player.isSprinting(), now);
        if (minecraft.options.getCameraType().isFirstPerson()) {
            renderArrow(graphics, player, target, partialTick, now);
        }
        if (settings.showBeam()) {
            renderLocationIcon(graphics, player, target, partialTick);
        }
    }

    private void renderArrow(
        GuiGraphics graphics,
        Player player,
        BlockPos target,
        float partialTick,
        long now
    ) {
        float middleX = graphics.guiWidth() / 2.0f;
        float middleY = graphics.guiHeight() / 2.0f;
        float anchorX;
        float anchorY;
        float posY;
        if (settings.anchor() == GpsAnchor.POINT) {
            anchorX = middleX;
            anchorY = middleY / 2.0f;
            posY = anchorY;
        } else {
            anchorX = middleX;
            anchorY = middleY;
            float radius = settings.arrowRadius() + radiusAnimation.value(now);
            posY = middleY - radius;
        }
        float size = settings.arrowSize();
        float yaw = rotationToTarget(player, target, partialTick)
            - player.getYRot(partialTick);
        int color = theme.primaryClientColor();
        boolean bottomText = settings.showDistance()
            && settings.distancePosition() == GpsDistancePosition.ARROW
            && settings.anchor() == GpsAnchor.POINT
            && settings.distanceTextPosition() == GpsDistanceTextPosition.BOTTOM;

        graphics.pose().pushMatrix();
        try {
            graphics.pose().translate(anchorX, anchorY);
            graphics.pose().rotate((float) Math.toRadians(yaw));
            graphics.pose().translate(-anchorX, -anchorY);
            drawGradientTexture(
                graphics,
                arrowTexture(),
                anchorX - size / 2.0f,
                posY,
                size,
                color
            );
            if (settings.showDistance()
                && settings.distancePosition() == GpsDistancePosition.ARROW
                && !bottomText) {
                float textY = settings.anchor() == GpsAnchor.POINT
                    && settings.distanceTextPosition() == GpsDistanceTextPosition.ABOVE
                    ? posY - 10.0f
                    : posY + size + 4.0f;
                drawDistance(graphics, player, target, partialTick, anchorX, textY);
            }
        } finally {
            graphics.pose().popMatrix();
        }
        if (bottomText) {
            drawDistance(graphics, player, target, partialTick, anchorX, posY + size + 4.0f);
        }
    }

    private void renderLocationIcon(
        GuiGraphics graphics,
        Player player,
        BlockPos target,
        float partialTick
    ) {
        float targetY = state.ignoreY()
            ? (float) (player.getY(partialTick) + player.getBbHeight() / 2.0f)
            : target.getY() + 0.5f;
        Vec3 world = new Vec3(target.getX() + 0.5, targetY, target.getZ() + 0.5);
        ScreenPoint point = project(graphics, world);
        if (point == null) {
            return;
        }
        float size = settings.markerSize();
        int color = theme.primaryClientColor();
        drawGradientTexture(
            graphics,
            LOCATION_ICON,
            point.x() - size / 2.0f,
            point.y(),
            size,
            color
        );
        if (settings.showDistance()
            && settings.distancePosition() == GpsDistancePosition.LOCATION_ICON) {
            drawDistance(
                graphics,
                player,
                target,
                partialTick,
                point.x(),
                point.y() + size + 4.0f
            );
        }
    }

    private void drawDistance(
        GuiGraphics graphics,
        Player player,
        BlockPos target,
        float partialTick,
        float centerX,
        float y
    ) {
        float distance = GpsState.horizontalDistance(
            player.getX(partialTick),
            player.getZ(partialTick),
            target
        );
        String text = String.format(Locale.ROOT, "%.1fm", distance);
        int width = Minecraft.getInstance().font.width(text);
        int x = Math.round(centerX - width / 2.0f);
        KurumaRender.text(
            graphics,
            text,
            x,
            Math.round(y),
            settings.distanceColor(),
            (int) ARROW_FONT_SIZE,
            KurumaFontFamily.INTER_BOLD
        );
    }

    private Identifier arrowTexture() {
        return settings.arrowType() == GpsArrowType.OUTLINE ? ARROW_OUTLINE : ARROW_FILL;
    }

    private static void drawGradientTexture(
        GuiGraphics graphics,
        Identifier textureId,
        float x,
        float y,
        float size,
        int topColor
    ) {
        AbstractTexture texture = Minecraft.getInstance().getTextureManager().getTexture(textureId);
        if (texture.getTextureView() == null || texture.getSampler() == null) {
            return;
        }
        int bottomColor = HudPaint.multiplyAlpha(HudPaint.multDark(topColor, 0.4f), 0.5f);
        GpsTextureQuad quad = new GpsTextureQuad(
            RenderPipelines.GUI_TEXTURED,
            TextureSetup.singleTexture(texture.getTextureView(), texture.getSampler()),
            new Matrix3x2f(graphics.pose()),
            x,
            y,
            x + size,
            y + size,
            0.0f,
            0.0f,
            1.0f,
            1.0f,
            topColor,
            bottomColor,
            null
        );
        KurumaRender.submit(graphics, quad);
    }

    private static ScreenPoint project(GuiGraphics graphics, Vec3 world) {
        Minecraft minecraft = Minecraft.getInstance();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 cameraPos = camera.position();
        Vector3f view = new Vector3f(
            (float) (world.x - cameraPos.x),
            (float) (world.y - cameraPos.y),
            (float) (world.z - cameraPos.z)
        );
        view.rotate(new Quaternionf(camera.rotation()).conjugate());
        Matrix4f projection = minecraft.gameRenderer.getProjectionMatrix(
            minecraft.options.fov().get().floatValue()
        );
        Vector4f clip = projection.transform(new Vector4f(view.x, view.y, view.z, 1.0f));
        if (clip.w <= 0.0f) {
            return null;
        }
        float screenX = (clip.x / clip.w * 0.5f + 0.5f) * graphics.guiWidth();
        float screenY = (1.0f - (clip.y / clip.w * 0.5f + 0.5f)) * graphics.guiHeight();
        if (screenX < -SCREEN_MARGIN || screenX > graphics.guiWidth() + SCREEN_MARGIN
            || screenY < -SCREEN_MARGIN || screenY > graphics.guiHeight() + SCREEN_MARGIN) {
            return null;
        }
        return new ScreenPoint(screenX, screenY);
    }

    private static float rotationToTarget(Player player, BlockPos target, float partialTick) {
        double dx = target.getX() - player.getX(partialTick);
        double dz = target.getZ() - player.getZ(partialTick);
        return (float) (-(Math.atan2(dx, dz) * (180.0 / Math.PI)));
    }

    record ScreenPoint(float x, float y) {
    }
}
