package dev.kuruma.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.PlayerNameplates;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;

/** Submits a depth-tested billboard using the vanilla nameplate anchor. */
public final class PlayerNameplate {

    private PlayerNameplate() {
    }

    public static void submit(AvatarRenderState state, PlayerNameplates.PlayerTag tag, PlayerNameplates.Format format,
                              PoseStack stack, SubmitNodeCollector nodes, CameraRenderState camera, Font font) {
        var attachment = state.nameTagAttachment;
        if (attachment == null || state.nameTag == null) {
            return;
        }
        float scale = scale(format.size(), format.fixedSize(), state.distanceToCameraSq);
        int background = Math.round(format.backgroundAlpha() * 153.0f) << 24 | 0x00141414;
        int foreground = tag.friend() ? 0xFF55FF55 : 0xFFFFFFFF;

        stack.pushPose();
        stack.translate(attachment.x, attachment.y + 0.5, attachment.z);
        stack.mulPose(camera.orientation);
        stack.scale(scale, -scale, scale);
        float y = state.showExtraEars ? -10.0f : 0.0f;
        var name = format.serverPrefix() ? state.nameTag : tag.name();
        text(stack, nodes, font, name, y, state.lightCoords, foreground, background, format.textShadow());
        if (state.scoreText != null) {
            text(stack, nodes, font, state.scoreText, y + 10, state.lightCoords, 0xFFFFFFFF, background, format.textShadow());
        }
        icons(tag, stack, nodes, y - 10, state.lightCoords);
        stack.popPose();
    }

    private static void text(PoseStack stack, SubmitNodeCollector nodes, Font font, Component content, float y,
                             int light, int color, int background, boolean shadow) {
        var glyphs = content.getVisualOrderText();
        nodes.submitText(stack, -font.width(glyphs) / 2.0f, y, glyphs, shadow, Font.DisplayMode.NORMAL,
            light, color, background, 0);
    }

    private static void icons(PlayerNameplates.PlayerTag tag, PoseStack stack, SubmitNodeCollector nodes, float y, int light) {
        int count = tag.iconCount();
        float x = -(count - 1) * 8.0f;
        for (int i = 0; i < count; i++) {
            stack.pushPose();
            stack.translate(x + i * 16.0f, y, 0.0f);
            stack.scale(12.0f, -12.0f, 12.0f);
            tag.icon(i).submit(stack, nodes, light, OverlayTexture.NO_OVERLAY, 0);
            stack.popPose();
        }
    }

    /** Scale of the name in world units per font pixel, with a bounded distance adjustment. */
    static float scale(float size, boolean fixed, double distanceSquared) {
        float base = fixed ? 0.025f : (float) Math.clamp(Math.sqrt(distanceSquared) * 0.0015, 0.015, 0.08);
        return base * size * (16.0f / 9.0f);
    }
}
