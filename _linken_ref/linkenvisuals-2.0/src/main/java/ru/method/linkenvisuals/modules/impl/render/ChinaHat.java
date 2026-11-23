package ru.method.linkenvisuals.modules.impl.render;


import com.mojang.blaze3d.systems.RenderSystem;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.events.impl.EventRender3D;
import ru.method.linkenvisuals.managers.misc.FriendManager;
import ru.method.linkenvisuals.modules.api.Category;
import ru.method.linkenvisuals.modules.api.Module;
import ru.method.linkenvisuals.modules.settings.api.Nameable;
import ru.method.linkenvisuals.modules.settings.impl.BooleanSetting;
import ru.method.linkenvisuals.modules.settings.impl.EnumSetting;
import ru.method.linkenvisuals.utils.render.ColorUtils;

import java.awt.Color;


public class ChinaHat extends Module {

    private static final int SEGMENTS = 96;
    private static final float DEFAULT_RADIUS = 0.62f;
    private static final float DEFAULT_HEIGHT = 0.35f;
    private static final float TIP_ALPHA = 1f;
    private static final float BASE_ALPHA_FACTOR = 0.7f;
    private static final float SPIN_SPEED_DEGREES = 50f;

    private final BooleanSetting showFriends = new BooleanSetting("settings.chinahat.show_friends", true);
    private final BooleanSetting rainbow = new BooleanSetting("settings.chinahat.rainbow", false);
    private final EnumSetting<HatStyle> style = new EnumSetting<>("settings.chinahat.style", HatStyle.Classic);

    public ChinaHat() {
        super("ChinaHat", Category.Visuals);
    }

    @EventHandler
    public void onRender3D(EventRender3D.Game event) {
        if (fullNullCheck()) return;

        float tickDelta = event.getTickCounter().getTickDelta(true);
        MatrixStack matrices = event.getMatrixStack();
        FriendManager friendManager = LinkenVisuals.getInstance().getFriendManager();

        for (PlayerEntity player : mc.world.getPlayers()) {
            boolean isSelf = player == mc.player;
            if (isSelf && mc.options.getPerspective().isFirstPerson()) continue;

            if (!isSelf) {
                if (!showFriends.getValue()) continue;
                if (friendManager == null || !friendManager.isFriend(player.getGameProfile().getName())) {
                    continue;
                }
            }
            renderHatForPlayer(matrices, player, tickDelta);
        }
    }

    private void renderHatForPlayer(MatrixStack matrices, PlayerEntity player, float tickDelta) {
        Vec3d playerPos = player.getLerpedPos(tickDelta);
        Vec3d cameraPos = mc.gameRenderer.getCamera().getPos();

        matrices.push();
        try {
            matrices.translate(playerPos.x - cameraPos.x, playerPos.y - cameraPos.y, playerPos.z - cameraPos.z);

            float bodyYaw = MathHelper.lerp(tickDelta, player.prevBodyYaw, player.bodyYaw);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-bodyYaw));

            // Наруто-наклон корпуса: шляпа должна следовать за визуально наклонённой головой. После поворота
            // по bodyYaw локальная ось +Z = «вперёд», и POSITIVE_X.rotation(+lean) кренит верх вперёд — как у тела
            // (совпадает с дугой нимба). Только свой игрок и только 3-е лицо (для self ChinaHat и так рисуется
            // только в 3-м лице — см. проверку firstPerson выше).
            if (player == mc.player
                    && ru.method.linkenvisuals.cosmetics.render.CosmeticPosePatch.selfActive) {
                float pY = ru.method.linkenvisuals.cosmetics.render.CosmeticPosePatch.selfPivotY;
                float ln = ru.method.linkenvisuals.cosmetics.render.CosmeticPosePatch.selfLeanRad;
                matrices.translate(0.0, pY, 0.0);
                matrices.multiply(RotationAxis.POSITIVE_X.rotation(ln));
                matrices.translate(0.0, -pY, 0.0);
            }

            float eyeHeight = player.getEyeHeight(player.getPose());
            matrices.translate(0.0, eyeHeight - 0.15f, 0.0);

            float headYaw = MathHelper.lerp(tickDelta, player.prevHeadYaw, player.headYaw);
            float netHeadYaw = headYaw - bodyYaw;
            float headPitch = MathHelper.lerp(tickDelta, player.prevPitch, player.getPitch());

            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-netHeadYaw));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(headPitch));
            // Наруто-доворот головы: модель головы наклонена ещё на selfHeadDeltaPitch (headDown), а headPitch
            // выше — только look-угол камеры. Докручиваем на ту же дельту, чтобы шляпа следовала за головой.
            if (player == mc.player
                    && ru.method.linkenvisuals.cosmetics.render.CosmeticPosePatch.selfActive
                    && Math.abs(ru.method.linkenvisuals.cosmetics.render.CosmeticPosePatch.selfHeadDeltaPitch) > 0.0001f) {
                matrices.multiply(RotationAxis.POSITIVE_X.rotation(
                        ru.method.linkenvisuals.cosmetics.render.CosmeticPosePatch.selfHeadDeltaPitch));
            }

            float pitchRad = (float) Math.toRadians(MathHelper.clamp(headPitch, -90.0f, 90.0f));
            float cosPitch = MathHelper.clamp((float) Math.cos(pitchRad), 0.0f, 1.0f);
            float tiltFactor = 1.0f - cosPitch;
            float upMultiplier = headPitch < 0.0f ? 1.6f : 1.0f;

            float clearance = 0.03f * cosPitch + (headPitch < 0.0f ? 0.008f * tiltFactor : 0.0f);
            float dynamicOffset = 0.04f + 0.08f * tiltFactor * upMultiplier - 0.05f;
            float forwardOffset = -0.06f * tiltFactor * Math.signum(headPitch) * upMultiplier;
            matrices.translate(0.0, (player.isInSneakingPose() ? 0.305f : 0.265f) + clearance + dynamicOffset, forwardOffset);

            float spin = (float) (((System.currentTimeMillis() - LinkenVisuals.getInstance().getInitTime()) / 1000.0) * SPIN_SPEED_DEGREES);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(spin));

            Color color = resolveHatColor(player);
            HatStyle activeStyle = style.getValue();
            float finalRadius = MathHelper.clamp(DEFAULT_RADIUS * activeStyle.radiusMultiplier, 0.25f, 1.25f);
            float finalHeight = MathHelper.clamp(DEFAULT_HEIGHT * activeStyle.heightMultiplier, 0.1f, 0.85f);
            int styleSegments = SEGMENTS;
            float finalTipAlpha = MathHelper.clamp(TIP_ALPHA * activeStyle.tipAlphaMultiplier, 0.05f, 1.0f);
            float finalBaseAlpha = MathHelper.clamp(BASE_ALPHA_FACTOR * activeStyle.baseAlphaMultiplier, 0.05f, 1.0f);

            switch (activeStyle) {
                case Classic -> renderConeHat(matrices, finalRadius, finalHeight, color, styleSegments, finalTipAlpha, finalBaseAlpha);
                case Layered -> {
                    renderConeHat(matrices, finalRadius, finalHeight * 0.92f, color, styleSegments, finalTipAlpha * 0.95f, finalBaseAlpha);
                    matrices.push();
                    matrices.translate(0.0f, finalHeight * 0.32f, 0.0f);
                    renderConeHat(matrices, finalRadius * 0.62f, finalHeight * 0.68f, ColorUtils.fade(color, Color.WHITE, 0.24f), Math.max(24, styleSegments - 8), finalTipAlpha, finalBaseAlpha * 0.7f);
                    matrices.pop();
                }
                case Halo -> {
                    renderRing(matrices, finalRadius * 0.74f, finalRadius, color, styleSegments, finalBaseAlpha, finalHeight * 0.58f);
                    renderRing(matrices, finalRadius * 0.42f, finalRadius * 0.56f, ColorUtils.fade(color, Color.WHITE, 0.4f), styleSegments, finalTipAlpha, finalHeight * 0.58f);
                }
            }
        } finally {
            matrices.pop();
        }
    }

    private Color resolveHatColor(PlayerEntity player) {
        if (rainbow.getValue()) {
            float offset = ((System.currentTimeMillis() - LinkenVisuals.getInstance().getInitTime()) % 6000L) / 6000f;
            offset += (player.getId() & 31) / 31f;
            return ColorUtils.getGlobalColor(offset);
        }
        return ColorUtils.getGlobalColor();
    }

    private void renderConeHat(MatrixStack matrices, float radius, float height, Color color, int segments, float tipAlphaValue, float baseAlphaValue) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
        RenderSystem.depthMask(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
        GL11.glDisable(GL11.GL_CULL_FACE);

        Matrix4f pose = matrices.peek().getPositionMatrix();
        Tessellator tessellator = Tessellator.getInstance();

        float tipAlpha = MathHelper.clamp(tipAlphaValue, 0.0f, 1.0f);
        float baseAlpha = MathHelper.clamp(baseAlphaValue, 0.0f, 1.0f);

        float r = color.getRed() / 255f;
        float g = color.getGreen() / 255f;
        float b = color.getBlue() / 255f;

        // 1) Залитое основание шляпы (triangle fan) — чтобы конус был «закрыт» снизу.
        BufferBuilder base = tessellator.begin(VertexFormat.DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
        base.vertex(pose, 0.0f, 0.0f, 0.0f).color(r, g, b, baseAlpha);
        for (int i = 0; i <= segments; i++) {
            double angle = (i / (double) segments) * Math.PI * 2.0;
            base.vertex(pose, (float) (Math.cos(angle) * radius), 0.0f, (float) (Math.sin(angle) * radius)).color(r, g, b, baseAlpha);
        }
        BufferRenderer.drawWithGlobalProgram(base.end());

        // 2) Боковая поверхность конуса (triangle strip).
        BufferBuilder builder = tessellator.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
        for (int i = 0; i <= segments; i++) {
            double angle = (i / (double) segments) * Math.PI * 2.0;
            float x = (float) (Math.cos(angle) * radius);
            float z = (float) (Math.sin(angle) * radius);

            builder.vertex(pose, x, 0.0f, z).color(r, g, b, baseAlpha);
            builder.vertex(pose, 0.0f, height, 0.0f).color(r, g, b, tipAlpha);
        }
        BufferRenderer.drawWithGlobalProgram(builder.end());

        // 3) Обводка по контуру основания (line strip), полная непрозрачность.
        RenderSystem.lineWidth(2.5f);
        BufferBuilder outline = tessellator.begin(VertexFormat.DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        for (int i = 0; i <= segments; i++) {
            double angle = (i / (double) segments) * Math.PI * 2.0;
            outline.vertex(pose, (float) (Math.cos(angle) * radius), 0.0f, (float) (Math.sin(angle) * radius)).color(r, g, b, 1.0f);
        }
        BufferRenderer.drawWithGlobalProgram(outline.end());
        RenderSystem.lineWidth(1.0f);

        GL11.glEnable(GL11.GL_CULL_FACE);
    }

    private void renderRing(MatrixStack matrices, float innerRadius, float outerRadius, Color color, int segments, float alpha, float y) {
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
        RenderSystem.depthMask(true);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
        GL11.glDisable(GL11.GL_CULL_FACE);

        Matrix4f pose = matrices.peek().getPositionMatrix();
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder builder = tessellator.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        float ringAlpha = MathHelper.clamp(alpha, 0.0f, 1.0f);
        float r = color.getRed() / 255f;
        float g = color.getGreen() / 255f;
        float b = color.getBlue() / 255f;

        for (int i = 0; i <= segments; i++) {
            double angle = (i / (double) segments) * Math.PI * 2.0;
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);

            builder.vertex(pose, cos * outerRadius, y, sin * outerRadius).color(r, g, b, ringAlpha * 0.95f);
            builder.vertex(pose, cos * innerRadius, y, sin * innerRadius).color(r, g, b, ringAlpha);
        }

        BufferRenderer.drawWithGlobalProgram(builder.end());
        GL11.glEnable(GL11.GL_CULL_FACE);
    }

    private enum HatStyle implements Nameable {
        Classic("settings.chinahat.style.classic", 1.0f, 1.0f, 1.0f, 1.0f),
        Layered("settings.chinahat.style.layered", 1.0f, 1.0f, 1.0f, 1.0f),
        Halo("settings.chinahat.style.halo", 1.0f, 1.0f, 1.0f, 0.95f);

        private final String name;
        private final float radiusMultiplier;
        private final float heightMultiplier;
        private final float tipAlphaMultiplier;
        private final float baseAlphaMultiplier;

        HatStyle(String name, float radiusMultiplier, float heightMultiplier, float tipAlphaMultiplier, float baseAlphaMultiplier) {
            this.name = name;
            this.radiusMultiplier = radiusMultiplier;
            this.heightMultiplier = heightMultiplier;
            this.tipAlphaMultiplier = tipAlphaMultiplier;
            this.baseAlphaMultiplier = baseAlphaMultiplier;
        }

        @Override
        public String getName() {
            return name;
        }
    }
}

