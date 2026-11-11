package dev.kuruma.features.client.trails;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.render.WorldGeometry;
import dev.kuruma.render.KurumaRenderTypes;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Soup-compatible trail renderer.
 *
 * <p>Trail quads use the custom translucent {@code trail_ribbon} pipeline, debug lines reuse
 * {@code lines}, and Tail billboards use the Soup additive firefly texture path.</p>
 */
final class TrailsRenderer {
    private static final Identifier TAIL_TEXTURE = Identifier.fromNamespaceAndPath(
        "kuruma_features_client",
        "textures/particles/firefly.png"
    );
    private static final float TAIL_SIZE = 0.6f;

    private final TrailsSettings settings;
    private final ThemeService theme;
    private final FriendService friends;
    private final RenderType trailType = KurumaRenderTypes.trailRibbon();
    private final RenderType tailType = KurumaRenderTypes.additiveTextured(TAIL_TEXTURE);
    private final int[] palette = new int[4];
    private final Quaternionf billboardRotation = new Quaternionf();

    TrailsRenderer(TrailsSettings settings, ThemeService theme, FriendService friends) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.friends = Objects.requireNonNull(friends, "friends");
    }

    void render(
        WorldRenderContext context,
        ClientLevel level,
        LocalPlayer self,
        Map<UUID, List<Trail>> trails,
        float partialTick
    ) {
        Camera camera = context.gameRenderer().getMainCamera();
        Vec3 cameraPos = camera.position();
        boolean firstPerson = Minecraft.getInstance().options.getCameraType().isFirstPerson();
        PoseStack pose = context.matrices();
        MultiBufferSource consumers = context.consumers();
        int paletteSize = updatePalette();
        boolean trailsMode = settings.players() == TrailPlayers.TRAIL;
        boolean tailMode = settings.players() == TrailPlayers.TAIL;
        boolean drewTrails = false;
        boolean drewLines = false;
        boolean drewTails = false;
        if (trailsMode) {
            pose.pushPose();
            pose.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
        }

        for (AbstractClientPlayer player : level.players()) {
            if (!shouldRender(player, self, firstPerson, cameraPos)) {
                continue;
            }
            List<Trail> playerTrails = trails.get(player.getUUID());
            if (playerTrails == null || playerTrails.isEmpty()) {
                continue;
            }
            if (trailsMode) {
                VertexConsumer quads = consumers.getBuffer(trailType);
                drewTrails |= renderTrailQuads(pose, quads, playerTrails, paletteSize, partialTick);
                if (settings.debugLines() && playerTrails.size() >= 2) {
                    VertexConsumer lines = consumers.getBuffer(RenderTypes.lines());
                    drewLines |= renderDebugLines(pose, lines, playerTrails, paletteSize, partialTick);
                }
            } else if (tailMode) {
                VertexConsumer quads = consumers.getBuffer(tailType);
                drewTails |= renderTails(
                    pose,
                    quads,
                    playerTrails,
                    camera,
                    cameraPos,
                    paletteSize,
                    partialTick
                );
            }
        }

        if (trailsMode) {
            pose.popPose();
        }

        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            if (drewTrails) {
                bufferSource.endBatch(trailType);
            }
            if (drewLines) {
                bufferSource.endBatch(RenderTypes.lines());
            }
            if (drewTails) {
                bufferSource.endBatch(tailType);
            }
        }
    }

    private boolean shouldRender(
        AbstractClientPlayer player,
        LocalPlayer self,
        boolean firstPerson,
        Vec3 cameraPos
    ) {
        if (player == self) {
            if (firstPerson && (settings.players() == TrailPlayers.TAIL || settings.onlyF5())) {
                return false;
            }
        } else if (!settings.friends() || !friends.isFriend(player.getUUID())) {
            return false;
        }
        return player.position().distanceToSqr(cameraPos) <= 4096.0;
    }

    private boolean renderTrailQuads(
        PoseStack pose,
        VertexConsumer consumer,
        List<Trail> trails,
        int paletteSize,
        float partialTick
    ) {
        if (trails.size() < 2) {
            return false;
        }
        float heightPercent = settings.height() / 100.0f;
        float baseAlpha = 255.0f * (settings.trailAlpha() / 100.0f);
        PoseStack.Pose entry = pose.last();
        for (int index = 0; index < trails.size() - 1; index++) {
            Trail current = trails.get(index);
            Trail next = trails.get(index + 1);
            Vec3 currentPos = current.interpolate(partialTick);
            Vec3 nextPos = next.interpolate(partialTick);
            float currentAlpha = current.alpha() * baseAlpha / 255.0f;
            float nextAlpha = next.alpha() * baseAlpha / 255.0f;
            int currentColor = animatedColor(current, current.progress(), paletteSize);
            int nextColor = animatedColor(next, next.progress(), paletteSize);
            float currentHeight = current.entityHeight() * heightPercent;
            float nextHeight = next.entityHeight() * heightPercent;
            float currentOffset = current.entityHeight() / 2.0f;
            float nextOffset = next.entityHeight() / 2.0f;
            float x1 = (float) currentPos.x;
            float y1 = (float) currentPos.y + currentOffset - currentHeight / 2.0f
                + settings.down();
            float z1 = (float) currentPos.z;
            float x2 = (float) nextPos.x;
            float y2 = (float) nextPos.y + nextOffset - nextHeight / 2.0f + settings.down();
            float z2 = (float) nextPos.z;
            int[] currentAlphas = segmentAlphas(currentHeight, currentAlpha);
            int[] nextAlphas = segmentAlphas(nextHeight, nextAlpha);

            quad(
                entry,
                consumer,
                x1, y1, z1,
                x2, y2, z2,
                x2, y2 + nextHeight / 2.0f, z2,
                x1, y1 + currentHeight / 2.0f, z1,
                currentColor, currentAlphas[0],
                nextColor, nextAlphas[0],
                nextColor, nextAlphas[1],
                currentColor, currentAlphas[1]
            );
            if (!settings.renderHalf()) {
                quad(
                    entry,
                    consumer,
                    x1, y1 + currentHeight / 2.0f, z1,
                    x2, y2 + nextHeight / 2.0f, z2,
                    x2, y2 + nextHeight, z2,
                    x1, y1 + currentHeight, z1,
                    currentColor, currentAlphas[1],
                    nextColor, nextAlphas[1],
                    nextColor, nextAlphas[2],
                    currentColor, currentAlphas[2]
                );
            }
        }
        return true;
    }

    private int[] segmentAlphas(float height, float alphaFactor) {
        return switch (settings.style()) {
            case FADED -> new int[]{
                (int) (fadedAlpha(0.0f, height) * alphaFactor),
                (int) (fadedAlpha(height / 2.0f, height) * alphaFactor),
                settings.renderHalf()
                    ? 0
                    : (int) (fadedAlpha(height, height) * alphaFactor)
            };
            case INVERT -> new int[]{
                (int) (invertedAlpha(0.0f, height) * alphaFactor),
                (int) (invertedAlpha(height / 2.0f, height) * alphaFactor),
                settings.renderHalf()
                    ? 0
                    : (int) (invertedAlpha(height, height) * alphaFactor)
            };
            case SOLID -> new int[]{
                (int) (255.0f * alphaFactor),
                (int) (255.0f * alphaFactor),
                settings.renderHalf() ? 0 : (int) (255.0f * alphaFactor)
            };
        };
    }

    private float fadedAlpha(float yOffset, float height) {
        float relative = yOffset / height;
        return relative <= 0.5f
            ? (1.0f - relative / 0.5f)
            : (relative - 0.5f) / 0.5f;
    }

    private float invertedAlpha(float yOffset, float height) {
        float relative = yOffset / height;
        int alphaFactor = (int) (255.0f * (settings.alphaFactor() / 100.0f));
        return relative <= 0.5f
            ? (alphaFactor + relative / 0.5f * (255 - alphaFactor)) / 255.0f
            : (255.0f - (relative - 0.5f) / 0.5f * (255 - alphaFactor)) / 255.0f;
    }

    private boolean renderDebugLines(
        PoseStack pose,
        VertexConsumer consumer,
        List<Trail> trails,
        int paletteSize,
        float partialTick
    ) {
        float heightPercent = settings.height() / 100.0f;
        PoseStack.Pose entry = pose.last();
        for (int index = 0; index < trails.size() - 1; index++) {
            Trail current = trails.get(index);
            Trail next = trails.get(index + 1);
            Vec3 currentPos = current.interpolate(partialTick);
            Vec3 nextPos = next.interpolate(partialTick);
            float currentHeight = current.entityHeight() * heightPercent;
            float nextHeight = next.entityHeight() * heightPercent;
            float currentOffset = current.entityHeight() / 2.0f;
            float nextOffset = next.entityHeight() / 2.0f;
            int currentColor = animatedColor(current, current.progress(), paletteSize);
            int nextColor = animatedColor(next, next.progress(), paletteSize);
            float averageAlpha = (current.alpha() + next.alpha()) / 2.0f;
            int color = multiplyAlpha(averageColor(currentColor, nextColor), averageAlpha);
            double currentBottom = currentPos.y + currentOffset - currentHeight / 2.0f
                + settings.down();
            double nextBottom = nextPos.y + nextOffset - nextHeight / 2.0f + settings.down();
            double currentTop = currentPos.y + currentOffset + currentHeight / 2.0f
                + settings.down();
            double nextTop = nextPos.y + nextOffset + nextHeight / 2.0f + settings.down();
            WorldGeometry.drawLine(
                pose,
                consumer,
                currentPos.x, currentBottom, currentPos.z,
                nextPos.x, nextBottom, nextPos.z,
                color,
                settings.lineWidth()
            );
            if (!settings.renderHalf()) {
                WorldGeometry.drawLine(
                    pose,
                    consumer,
                    currentPos.x, currentTop, currentPos.z,
                    nextPos.x, nextTop, nextPos.z,
                    color,
                    settings.lineWidth()
                );
            }
        }
        return true;
    }

    private boolean renderTails(
        PoseStack pose,
        VertexConsumer consumer,
        List<Trail> trails,
        Camera camera,
        Vec3 cameraPos,
        int paletteSize,
        float partialTick
    ) {
        for (Trail trail : trails) {
            Vec3 pos = trail.interpolate(partialTick);
            float alpha = trail.alpha();
            int[] colors = tailColors(trail, alpha, paletteSize);
            pose.pushPose();
            try {
                pose.translate(
                    pos.x - cameraPos.x,
                    pos.y - cameraPos.y + 0.9,
                    pos.z - cameraPos.z
                );
                billboardRotation.set(camera.rotation());
                pose.mulPose(billboardRotation);
                PoseStack.Pose entry = pose.last();
                tailVertex(entry, consumer, -TAIL_SIZE, TAIL_SIZE, 0.0f, 1.0f, colors[0]);
                tailVertex(entry, consumer, TAIL_SIZE, TAIL_SIZE, 1.0f, 1.0f, colors[1]);
                tailVertex(entry, consumer, TAIL_SIZE, -TAIL_SIZE, 1.0f, 0.0f, colors[2]);
                tailVertex(entry, consumer, -TAIL_SIZE, -TAIL_SIZE, 0.0f, 0.0f, colors[3]);
            } finally {
                pose.popPose();
            }
        }
        return !trails.isEmpty();
    }

    private int[] tailColors(Trail trail, float alpha, int paletteSize) {
        if (settings.colorMode() == TrailColorMode.CUSTOM) {
            if (settings.colorAnimation() == TrailColorAnimation.WAVE) {
                int color = waveColor(palette, paletteSize, alpha);
                return new int[]{color, color, color, color};
            }
            return new int[]{
                vertexColor(palette, paletteSize, 0, alpha),
                vertexColor(palette, paletteSize, 90, alpha),
                vertexColor(palette, paletteSize, 180, alpha),
                vertexColor(palette, paletteSize, 270, alpha)
            };
        }
        int base = trail.color();
        float factor = (float) Math.pow(1.0f - trail.progress(), 2.0);
        int color = multiplyAlpha(lerpToWhite(base, factor), alpha);
        return new int[]{color, color, color, color};
    }

    private static void tailVertex(
        PoseStack.Pose entry,
        VertexConsumer consumer,
        float x,
        float y,
        float u,
        float v,
        int color
    ) {
        consumer.addVertex(entry, x, y, 0.0f)
            .setColor(color)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(entry, 0.0f, 0.0f, 1.0f);
    }

    private int animatedColor(Trail trail, float progress, int paletteSize) {
        if (settings.colorMode() == TrailColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        if (settings.colorAnimation() == TrailColorAnimation.WAVE) {
            return waveColor(palette, paletteSize, 1.0f);
        }
        int index = Math.min((int) (progress * paletteSize), paletteSize - 1);
        int next = Math.min(index + 1, paletteSize - 1);
        float lerp = progress * paletteSize - (int) (progress * paletteSize);
        return mix(palette[index], palette[next], lerp);
    }

    static int waveColor(int[] colors, int count, float alpha) {
        if (count <= 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        if (count == 2) {
            int angle = (int) (System.currentTimeMillis() / 8L % 360L);
            angle = angle >= 180 ? 360 - angle : angle;
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float timeProgress = (float) (System.currentTimeMillis() / 10L % (count * 360L)) / 360.0f;
        int index1 = (int) Math.floor(timeProgress) % count;
        int index2 = (index1 + 1) % count;
        float lerp = timeProgress - (float) Math.floor(timeProgress);
        return multiplyAlpha(mix(colors[index1], colors[index2], lerp), alpha);
    }

    static int vertexColor(int[] colors, int count, int angleOffset, float alpha) {
        if (count <= 1) {
            return multiplyAlpha(colors[0], alpha);
        }
        int angle = (int) ((System.currentTimeMillis() / 8L + angleOffset) % 360L);
        if (count == 2) {
            angle = angle >= 180 ? 360 - angle : angle;
            return multiplyAlpha(mix(colors[0], colors[1], angle / 180.0f), alpha);
        }
        float progress = angle / 360.0f;
        float colorIndex = progress * count;
        int index1 = (int) colorIndex % count;
        int index2 = (index1 + 1) % count;
        float lerp = colorIndex - (int) colorIndex;
        return multiplyAlpha(mix(colors[index1], colors[index2], lerp), alpha);
    }

    private int updatePalette() {
        MultiColor colors = settings.colors();
        int count = switch (settings.colorCount()) {
            case SOLO -> 1;
            case DUO -> 2;
            case TRIPLE -> 3;
            case QUARTET -> 4;
        };
        palette[0] = colors.color1();
        palette[1] = colors.color2();
        palette[2] = colors.color3();
        palette[3] = colors.color4();
        return count;
    }

    static int multiplyAlpha(int color, float alpha) {
        int outAlpha = Math.round(
            ((color >>> 24) & 0xFF) * Math.max(0.0f, Math.min(1.0f, alpha))
        );
        return (outAlpha << 24) | (color & 0x00FFFFFF);
    }

    private static int averageColor(int first, int second) {
        int a = (((first >>> 24) & 0xFF) + ((second >>> 24) & 0xFF)) / 2;
        int r = (((first >>> 16) & 0xFF) + ((second >>> 16) & 0xFF)) / 2;
        int g = (((first >>> 8) & 0xFF) + ((second >>> 8) & 0xFF)) / 2;
        int b = ((first & 0xFF) + (second & 0xFF)) / 2;
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int lerpToWhite(int color, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int alpha = (color >>> 24) & 0xFF;
        int red = (color >>> 16) & 0xFF;
        int green = (color >>> 8) & 0xFF;
        int blue = color & 0xFF;
        int newRed = Math.round(red + (255 - red) * clamped);
        int newGreen = Math.round(green + (255 - green) * clamped);
        int newBlue = Math.round(blue + (255 - blue) * clamped);
        return (alpha << 24) | (newRed << 16) | (newGreen << 8) | newBlue;
    }

    static int mix(int first, int second, float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        int a = channel(first, second, clamped, 24);
        int r = channel(first, second, clamped, 16);
        int g = channel(first, second, clamped, 8);
        int b = channel(first, second, clamped, 0);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int channel(int first, int second, float progress, int shift) {
        int start = (first >>> shift) & 0xFF;
        int end = (second >>> shift) & 0xFF;
        return (int) Math.floor(start + (end - start) * progress);
    }

    private static void quad(
        PoseStack.Pose entry,
        VertexConsumer consumer,
        float x1,
        float y1,
        float z1,
        float x2,
        float y2,
        float z2,
        float x3,
        float y3,
        float z3,
        float x4,
        float y4,
        float z4,
        int color1,
        int alpha1,
        int color2,
        int alpha2,
        int color3,
        int alpha3,
        int color4,
        int alpha4
    ) {
        consumer.addVertex(entry, x1, y1, z1)
            .setColor(withAlpha(color1, alpha1));
        consumer.addVertex(entry, x2, y2, z2)
            .setColor(withAlpha(color2, alpha2));
        consumer.addVertex(entry, x3, y3, z3)
            .setColor(withAlpha(color3, alpha3));
        consumer.addVertex(entry, x4, y4, z4)
            .setColor(withAlpha(color4, alpha4));
    }

    private static int withAlpha(int color, int alpha) {
        int clamped = Math.max(0, Math.min(255, alpha));
        return (clamped << 24) | (color & 0x00FFFFFF);
    }
}
