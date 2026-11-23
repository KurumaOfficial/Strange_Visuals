package unkw.visualtest.client.hud;

import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.state.SquidEntityRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Util;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public final class HudEntityPreview {
    private static final Identifier PREVIEW_TEXTURE = Identifier.of("visual-test", "runtime/entity_preview");
    // Виджет рисуется ~50px: 160 даёт ~3× суперсэмплинг при GL_LINEAR — визуально неотличимо от 400,
    // а clear + рендер модели в FBO каждый кадр дешевле в ~6 раз по филлрейту.
    private static final int PREVIEW_SIZE = 160;
    private static SimpleFramebuffer previewFramebuffer;
    private static boolean rendering;
    private static Framebuffer framebufferOverride;

    // Скретч-объекты JOML: рендер живёт только на render-потоке (guard rendering) — статики безопасны,
    // избавляют от new Matrix4f/Quaternionf/Vector3f каждый кадр.
    private static final Matrix4f ORTHO_PROJECTION =
            new Matrix4f().setOrtho(0.0F, PREVIEW_SIZE, PREVIEW_SIZE, 0.0F, 1000.0F, 21000.0F);
    private static final Matrix4f OLD_PROJECTION = new Matrix4f();
    private static final Quaternionf ROTATION = new Quaternionf();
    private static final Quaternionf PREVIOUS_ROTATION = new Quaternionf();
    private static final Vector3f TRANSLATION = new Vector3f();
    // Инверсия камеры (tilt -24°) — константа: conjugate+rotateY считаются один раз.
    private static final Quaternionf CAMERA_INVERSE = new Quaternionf()
            .rotateX(-24.0F * MathHelper.RADIANS_PER_DEGREE)
            .conjugate()
            .rotateY(MathHelper.PI);

    private HudEntityPreview() {
    }

    public static Framebuffer getFramebufferOverride() {
        return framebufferOverride;
    }

    public static void render(DrawContext context, MinecraftClient client, LivingEntity entity, int x, int y, int width, int height) {
        if (rendering || entity == null || entity.isRemoved() || width < 4 || height < 4) {
            return;
        }

        context.draw();
        rendering = true;
        try {
            ensureFramebuffer(client);
            renderOffscreen(client, entity);
            context.drawTexture(
                    RenderLayer::getGuiTextured,
                    PREVIEW_TEXTURE,
                    x,
                    y,
                    0.0F,
                    PREVIEW_SIZE,
                    width,
                    height,
                    PREVIEW_SIZE,
                    -PREVIEW_SIZE,
                    PREVIEW_SIZE,
                    PREVIEW_SIZE
            );
            context.draw();
        } finally {
            rendering = false;
        }
    }

    private static void ensureFramebuffer(MinecraftClient client) {
        if (previewFramebuffer != null) {
            return;
        }
        previewFramebuffer = new SimpleFramebuffer(PREVIEW_SIZE, PREVIEW_SIZE, true);
        previewFramebuffer.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
        previewFramebuffer.setTexFilter(GL11.GL_LINEAR);
        client.getTextureManager().registerTexture(PREVIEW_TEXTURE, new FramebufferTexture(previewFramebuffer));
    }

    private static void renderOffscreen(MinecraftClient client, LivingEntity entity) {
        Framebuffer mainFramebuffer = client.getFramebuffer();
        Matrix4f oldProjection = OLD_PROJECTION.set(RenderSystem.getProjectionMatrix());
        ProjectionType oldProjectionType = RenderSystem.getProjectionType();
        var modelView = RenderSystem.getModelViewStack();
        boolean oldDepthTest = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean oldDepthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        boolean modelViewPushed = false;
        DrawContext offscreen = null;

        try {
            RenderSystem.colorMask(true, true, true, true);
            previewFramebuffer.clear();
            previewFramebuffer.beginWrite(true);
            framebufferOverride = previewFramebuffer;
            RenderSystem.setProjectionMatrix(ORTHO_PROJECTION, ProjectionType.ORTHOGRAPHIC);
            modelView.pushMatrix();
            modelViewPushed = true;
            modelView.translation(0.0F, 0.0F, -11000.0F);
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            offscreen = new DrawContext(client, client.getBufferBuilders().getEntityVertexConsumers());
            renderModel(offscreen, client, entity, 0, 0, PREVIEW_SIZE, PREVIEW_SIZE);
        } finally {
            try {
                if (offscreen != null) {
                    offscreen.draw();
                }
            } finally {
                framebufferOverride = null;
                if (modelViewPushed) {
                    modelView.popMatrix();
                }
                previewFramebuffer.endWrite();
                mainFramebuffer.beginWrite(true);
                RenderSystem.setProjectionMatrix(oldProjection, oldProjectionType);
                if (oldDepthTest) {
                    RenderSystem.enableDepthTest();
                } else {
                    RenderSystem.disableDepthTest();
                }
                RenderSystem.depthMask(oldDepthMask);
                DiffuseLighting.enableGuiDepthLighting();
            }
        }
    }

    private static void renderModel(DrawContext context, MinecraftClient client, LivingEntity entity, int x, int y, int width, int height) {
        var standingDimensions = entity.getDimensions(EntityPose.STANDING);
        float entityHeight = Math.max(0.2F, standingDimensions.height());
        float entityWidth = Math.max(0.2F, standingDimensions.width());
        float unit = Math.min(width, height) / 50.0F;
        float visualWidth = Math.max(entityWidth, entityHeight * 0.6F);
        float fitScale = Math.min(36.0F * unit / entityHeight, 30.0F * unit / visualWidth);
        float scale = Math.max(0.1F, Math.min(24.0F * unit, fitScale));
        float groundY = y + 41.0F * unit;
        float modelCenterY = groundY - entityHeight * scale * 0.5F;
        float tilt = -24.0F * MathHelper.RADIANS_PER_DEGREE;
        float spin = (Util.getMeasuringTimeMs() % 30000L) / 30000.0F * MathHelper.TAU;
        float yaw = 90.0F * MathHelper.RADIANS_PER_DEGREE + spin;
        Quaternionf rotation = ROTATION.identity()
                .rotateZ(MathHelper.PI)
                .rotateX(tilt)
                .rotateY(yaw);
        Vector3f translation = TRANSLATION.set(0.0F, entityHeight / 2.0F, 0.0F);
        MatrixStack matrices = context.getMatrices();
        EntityRenderDispatcher dispatcher = client.getEntityRenderDispatcher();
        Quaternionf previousRotation = PREVIOUS_ROTATION.set(dispatcher.getRotation());

        matrices.push();
        try {
            matrices.translate(x + width / 2.0F, modelCenterY, 50.0F);
            matrices.scale(scale, scale, -scale);
            matrices.translate(translation.x, translation.y, translation.z);
            matrices.multiply(rotation);
            context.draw();
            DiffuseLighting.method_34742();
            dispatcher.setRotation(CAMERA_INVERSE);
            context.draw(consumers -> renderClean(dispatcher.getRenderer(entity), entity, matrices, consumers));
            context.draw();
        } finally {
            dispatcher.setRotation(previousRotation);
            matrices.pop();
            DiffuseLighting.enableGuiDepthLighting();
        }
    }

    private static <E extends Entity, S extends EntityRenderState> void renderClean(
            EntityRenderer<? super E, S> renderer,
            E entity,
            MatrixStack matrices,
            VertexConsumerProvider consumers
    ) {
        S state = renderer.getAndUpdateRenderState(entity, 1.0F);
        boolean invisible = state.invisible;
        boolean onFire = state.onFire;
        boolean sneaking = state.sneaking;
        float age = state.age;
        var displayName = state.displayName;
        var nameLabelPos = state.nameLabelPos;
        var leashData = state.leashData;

        state.invisible = false;
        state.onFire = false;
        state.sneaking = false;
        state.age = 0.0F;
        state.displayName = null;
        state.nameLabelPos = null;
        state.leashData = null;

        matrices.push();
        try {
            if (state instanceof LivingEntityRenderState livingState) {
                renderLiving(renderer, state, matrices, consumers, livingState);
            } else {
                renderer.render(state, matrices, consumers, LightmapTextureManager.MAX_LIGHT_COORDINATE);
            }
        } finally {
            matrices.pop();
            state.invisible = invisible;
            state.onFire = onFire;
            state.sneaking = sneaking;
            state.age = age;
            state.displayName = displayName;
            state.nameLabelPos = nameLabelPos;
            state.leashData = leashData;
        }
    }

    private static <E extends Entity, S extends EntityRenderState> void renderLiving(
            EntityRenderer<? super E, S> renderer,
            S state,
            MatrixStack matrices,
            VertexConsumerProvider consumers,
            LivingEntityRenderState livingState
    ) {
        boolean hurt = livingState.hurt;
        boolean outline = livingState.hasOutline;
        boolean invisibleToPlayer = livingState.invisibleToPlayer;
        boolean shaking = livingState.shaking;
        float deathTime = livingState.deathTime;
        float bodyYaw = livingState.bodyYaw;
        float yawDegrees = livingState.yawDegrees;
        float pitch = livingState.pitch;
        float limbFrequency = livingState.limbFrequency;
        float limbAmplitudeMultiplier = livingState.limbAmplitudeMultiplier;
        float headItemAnimationProgress = livingState.headItemAnimationProgress;
        boolean usingRiptide = livingState.usingRiptide;
        boolean flipUpsideDown = livingState.flipUpsideDown;
        var sleepingDirection = livingState.sleepingDirection;
        EntityPose pose = livingState.pose;

        livingState.hurt = false;
        livingState.hasOutline = false;
        livingState.invisibleToPlayer = false;
        livingState.shaking = false;
        livingState.deathTime = 0.0F;
        livingState.bodyYaw = 180.0F;
        livingState.yawDegrees = 0.0F;
        livingState.pitch = 0.0F;
        livingState.limbFrequency = 0.0F;
        livingState.limbAmplitudeMultiplier = 0.0F;
        livingState.headItemAnimationProgress = 0.0F;
        livingState.usingRiptide = false;
        livingState.flipUpsideDown = false;
        livingState.sleepingDirection = null;
        livingState.pose = EntityPose.STANDING;

        try {
            if (livingState instanceof PlayerEntityRenderState playerState) {
                renderPlayer(renderer, state, matrices, consumers, playerState);
            } else if (livingState instanceof BipedEntityRenderState bipedState) {
                renderBiped(renderer, state, matrices, consumers, bipedState);
            } else if (livingState instanceof SquidEntityRenderState squidState) {
                renderSquid(renderer, state, matrices, consumers, squidState);
            } else {
                renderer.render(state, matrices, consumers, LightmapTextureManager.MAX_LIGHT_COORDINATE);
            }
        } finally {
            livingState.hurt = hurt;
            livingState.hasOutline = outline;
            livingState.invisibleToPlayer = invisibleToPlayer;
            livingState.shaking = shaking;
            livingState.deathTime = deathTime;
            livingState.bodyYaw = bodyYaw;
            livingState.yawDegrees = yawDegrees;
            livingState.pitch = pitch;
            livingState.limbFrequency = limbFrequency;
            livingState.limbAmplitudeMultiplier = limbAmplitudeMultiplier;
            livingState.headItemAnimationProgress = headItemAnimationProgress;
            livingState.usingRiptide = usingRiptide;
            livingState.flipUpsideDown = flipUpsideDown;
            livingState.sleepingDirection = sleepingDirection;
            livingState.pose = pose;
        }
    }

    private static <E extends Entity, S extends EntityRenderState> void renderPlayer(
            EntityRenderer<? super E, S> renderer,
            S state,
            MatrixStack matrices,
            VertexConsumerProvider consumers,
            PlayerEntityRenderState playerState
    ) {
        float capeX = playerState.field_53536;
        float capeY = playerState.field_53537;
        float capeZ = playerState.field_53538;
        int itemUseTimeLeft = playerState.itemUseTimeLeft;
        float glidingTicks = playerState.glidingTicks;
        boolean applyFlyingRotation = playerState.applyFlyingRotation;
        float flyingRotation = playerState.flyingRotation;
        boolean handSwinging = playerState.handSwinging;
        int stuckArrowCount = playerState.stuckArrowCount;

        playerState.field_53536 = 0.0F;
        playerState.field_53537 = 0.0F;
        playerState.field_53538 = 0.0F;
        playerState.itemUseTimeLeft = 0;
        playerState.glidingTicks = 0.0F;
        playerState.applyFlyingRotation = false;
        playerState.flyingRotation = 0.0F;
        playerState.handSwinging = false;
        playerState.stuckArrowCount = 0;

        try {
            renderBiped(renderer, state, matrices, consumers, playerState);
        } finally {
            playerState.field_53536 = capeX;
            playerState.field_53537 = capeY;
            playerState.field_53538 = capeZ;
            playerState.itemUseTimeLeft = itemUseTimeLeft;
            playerState.glidingTicks = glidingTicks;
            playerState.applyFlyingRotation = applyFlyingRotation;
            playerState.flyingRotation = flyingRotation;
            playerState.handSwinging = handSwinging;
            playerState.stuckArrowCount = stuckArrowCount;
        }
    }

    private static <E extends Entity, S extends EntityRenderState> void renderBiped(
            EntityRenderer<? super E, S> renderer,
            S state,
            MatrixStack matrices,
            VertexConsumerProvider consumers,
            BipedEntityRenderState bipedState
    ) {
        float leaningPitch = bipedState.leaningPitch;
        float handSwingProgress = bipedState.handSwingProgress;
        float limbAmplitudeInverse = bipedState.limbAmplitudeInverse;
        float crossbowPullTime = bipedState.crossbowPullTime;
        int itemUseTime = bipedState.itemUseTime;
        boolean inSneakingPose = bipedState.isInSneakingPose;
        boolean gliding = bipedState.isGliding;
        boolean swimming = bipedState.isSwimming;
        boolean hasVehicle = bipedState.hasVehicle;
        boolean usingItem = bipedState.isUsingItem;
        float leftWingPitch = bipedState.leftWingPitch;
        float leftWingYaw = bipedState.leftWingYaw;
        float leftWingRoll = bipedState.leftWingRoll;
        BipedEntityModel.ArmPose rightArmPose = bipedState.rightArmPose;
        BipedEntityModel.ArmPose leftArmPose = bipedState.leftArmPose;

        bipedState.leaningPitch = 0.0F;
        bipedState.handSwingProgress = 0.0F;
        bipedState.limbAmplitudeInverse = 1.0F;
        bipedState.crossbowPullTime = 0.0F;
        bipedState.itemUseTime = 0;
        bipedState.isInSneakingPose = false;
        bipedState.isGliding = false;
        bipedState.isSwimming = false;
        bipedState.hasVehicle = false;
        bipedState.isUsingItem = false;
        bipedState.leftWingPitch = MathHelper.PI / 12.0F;
        bipedState.leftWingYaw = 0.0F;
        bipedState.leftWingRoll = -MathHelper.PI / 12.0F;
        bipedState.rightArmPose = bipedState.rightHandItemState.isEmpty()
                ? BipedEntityModel.ArmPose.EMPTY
                : BipedEntityModel.ArmPose.ITEM;
        bipedState.leftArmPose = bipedState.leftHandItemState.isEmpty()
                ? BipedEntityModel.ArmPose.EMPTY
                : BipedEntityModel.ArmPose.ITEM;

        try {
            renderer.render(state, matrices, consumers, LightmapTextureManager.MAX_LIGHT_COORDINATE);
        } finally {
            bipedState.leaningPitch = leaningPitch;
            bipedState.handSwingProgress = handSwingProgress;
            bipedState.limbAmplitudeInverse = limbAmplitudeInverse;
            bipedState.crossbowPullTime = crossbowPullTime;
            bipedState.itemUseTime = itemUseTime;
            bipedState.isInSneakingPose = inSneakingPose;
            bipedState.isGliding = gliding;
            bipedState.isSwimming = swimming;
            bipedState.hasVehicle = hasVehicle;
            bipedState.isUsingItem = usingItem;
            bipedState.leftWingPitch = leftWingPitch;
            bipedState.leftWingYaw = leftWingYaw;
            bipedState.leftWingRoll = leftWingRoll;
            bipedState.rightArmPose = rightArmPose;
            bipedState.leftArmPose = leftArmPose;
        }
    }

    private static <E extends Entity, S extends EntityRenderState> void renderSquid(
            EntityRenderer<? super E, S> renderer,
            S state,
            MatrixStack matrices,
            VertexConsumerProvider consumers,
            SquidEntityRenderState squidState
    ) {
        float tentacleAngle = squidState.tentacleAngle;
        float tiltAngle = squidState.tiltAngle;
        float rollAngle = squidState.rollAngle;

        squidState.tentacleAngle = 0.0F;
        squidState.tiltAngle = 0.0F;
        squidState.rollAngle = 0.0F;

        try {
            renderer.render(state, matrices, consumers, LightmapTextureManager.MAX_LIGHT_COORDINATE);
        } finally {
            squidState.tentacleAngle = tentacleAngle;
            squidState.tiltAngle = tiltAngle;
            squidState.rollAngle = rollAngle;
        }
    }

    private static final class FramebufferTexture extends AbstractTexture {
        private final SimpleFramebuffer framebuffer;

        private FramebufferTexture(SimpleFramebuffer framebuffer) {
            this.framebuffer = framebuffer;
        }

        @Override
        public int getGlId() {
            return framebuffer.getColorAttachment();
        }

        @Override
        public void setFilter(TriState bilinear, boolean mipmap) {
        }

        @Override
        public void setFilter(boolean bilinear, boolean mipmap) {
        }

        @Override
        public void clearGlId() {
        }

        @Override
        public void close() {
        }
    }
}
