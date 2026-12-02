package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The spirit kill effect: when the last living thing the player hit dies, a pale translucent copy
 * of its model, in its resting pose and facing its body's way, rises four blocks over three
 * seconds, slowing as it goes, with a faint echo around it and two fainter copies trailing below;
 * a soul sound plays where it died. At most five at once (ADR-0094).
 */
final class SpiritKillEffect implements WorldRender.EntityEffect {

    /** What dying sets the effect off. */
    enum Target { PLAYERS, ANIMALS, MOBS }

    static final int LIMIT = 5;
    static final long DURATION_MILLIS = 3000L;
    private static final long WATCH_MILLIS = 5_000L;
    private static final double RANGE_SQUARED = MarkRange.SQUARED;
    /** Packed full-bright light, as the reference draws. */
    private static final int FULL_BRIGHT = 15728880;
    /** The spirit's tint: 0.85, 0.9, 1.0 of white. */
    private static final int RED = (int) (0.85f * 255.0f);
    private static final int GREEN = (int) (0.9f * 255.0f);
    private static final int BLUE = 255;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/killeffect/spirit");

    private final MultiSelectSetting<Target> targets;
    private final Spirit[] active = new Spirit[LIMIT];
    private final PoseStack modelPose = new PoseStack();
    private LivingEntity watched;
    private long attackedAt;
    private ClientLevel level;
    private int count;
    private boolean warned;

    private final EffectSounds sounds;

    SpiritKillEffect(MultiSelectSetting<Target> targets, EffectSounds sounds) {
        this.targets = targets;
        this.sounds = sounds;
    }

    /** The reference's kinds: players, then passive animals, then other mobs. */
    static Target kind(Entity entity) {
        if (entity instanceof Player) {
            return Target.PLAYERS;
        }
        if (entity instanceof AgeableMob) {
            return Target.ANIMALS;
        }
        return entity instanceof Mob ? Target.MOBS : null;
    }

    /** How high the spirit has risen at {@code progress} (0 to 1): four blocks, slowing. */
    static float rise(float progress) {
        float eased = 1.0f - (1.0f - progress) * (1.0f - progress);
        return eased * 4.0f;
    }

    /** The spirit's alpha at {@code progress}: in over the first tenth, then fading from 0.4. */
    static float alpha(float progress) {
        float fadeIn = progress < 0.1f ? progress / 0.1f : 1.0f;
        return (1.0f - progress) * 0.4f * fadeIn;
    }

    /** The spirit's scale at {@code progress}: four hundredths larger by the end. */
    static float scale(float progress) {
        return 1.0f + progress * 0.04f;
    }

    void clear() {
        java.util.Arrays.fill(active, null);
        count = 0;
        watched = null;
        level = null;
    }

    /** The player hit {@code target}: it is the one watched now, if its kind is chosen. */
    void attacked(Entity target) {
        Minecraft minecraft = Minecraft.getInstance();
        updateLevel(minecraft);
        if (target instanceof LivingEntity living && visible(minecraft.player, living)) {
            Target kind = kind(target);
            if (kind != null && targets.contains(kind)) {
                watched = living;
                attackedAt = System.currentTimeMillis();
            }
        }
    }

    /** Checks a single recent visible death, then advances the existing spirit model pool. */
    void tick(Minecraft minecraft, Consumer<LivingEntity> death) {
        updateLevel(minecraft);
        if (level == null) {
            return;
        }
        long now = System.currentTimeMillis();
        LivingEntity target = watched;
        if (target != null) {
            if (now - attackedAt > WATCH_MILLIS || target.level() != level || target.isRemoved()) {
                watched = null;
            } else if (target.isDeadOrDying()) {
                watched = null;
                if (visible(minecraft.player, target)) {
                    death.accept(target);
                }
            }
        }
        int kept = 0;
        for (int i = 0; i < count; i++) {
            if (active[i].progress(now) < 1.0f) {
                active[kept++] = active[i];
            }
        }
        for (int i = kept; i < count; i++) {
            active[i] = null;
        }
        count = kept;
    }

    private void updateLevel(Minecraft minecraft) {
        ClientLevel current = minecraft.player == null ? null : minecraft.level;
        if (current != level) {
            clear();
            level = current;
        }
    }

    private boolean visible(LocalPlayer player, LivingEntity target) {
        return player != null && target != player && target.level() == level && !target.isRemoved()
            && !target.isSpectator() && !target.isInvisible() && !target.isInvisibleTo(player)
            && player.distanceToSqr(target) <= RANGE_SQUARED && player.hasLineOfSight(target);
    }

    void start(LivingEntity entity) {
        sounds.play(level, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.SOUL_ESCAPE.value(),
            SoundSource.PLAYERS, 2.0f, 0.7f);
        Spirit spirit;
        try {
            spirit = Spirit.of(entity, System.currentTimeMillis());
        } catch (RuntimeException exception) {
            if (!warned) {
                warned = true;
                LOGGER.warn("Could not take the model of {} for a spirit", entity.getType(), exception);
            }
            return;
        }
        if (spirit == null) {
            if (!warned) {
                warned = true;
                LOGGER.warn("No living model to raise a spirit for {}", entity.getType());
            }
            return;
        }
        if (count == LIMIT) {
            System.arraycopy(active, 1, active, 0, LIMIT - 1);
            count--;
        }
        active[count++] = spirit;
    }

    @Override
    public void submit(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector) {
        if (level == null || level != Minecraft.getInstance().level) {
            return;
        }
        long now = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            Spirit spirit = active[i];
            float progress = spirit.progress(now);
            if (progress >= 1.0f) {
                continue;
            }
            float height = rise(progress);
            float alpha = alpha(progress);
            float size = scale(progress);
            copy(pose, camera, collector, spirit, height, size, alpha);
            if (alpha * 0.25f > 0.01f) {
                copy(pose, camera, collector, spirit, height, size * 1.06f, alpha * 0.25f);
            }
            float second = alpha * 0.18f;
            float secondHeight = height - 0.4f;
            if (second > 0.01f && secondHeight > 0.0f) {
                copy(pose, camera, collector, spirit, secondHeight, size * 0.98f, second);
            }
            float third = alpha * 0.08f;
            float thirdHeight = height - 0.9f;
            if (third > 0.01f && thirdHeight > 0.0f) {
                copy(pose, camera, collector, spirit, thirdHeight, size * 0.95f, third);
            }
        }
    }

    private void copy(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector, Spirit spirit,
                      float height, float size, float alpha) {
        if (alpha < 0.01f) {
            return;
        }
        int color = (int) (alpha * 255.0f) << 24 | RED << 16 | GREEN << 8 | BLUE;
        modelPose.last().set(pose.last());
        modelPose.translate(spirit.x - camera.pos.x, spirit.y + height - camera.pos.y, spirit.z - camera.pos.z);
        modelPose.mulPose(Axis.YN.rotationDegrees(spirit.bodyYaw + 180.0f));
        modelPose.scale(-size, -size, size);
        if (spirit.player) {
            modelPose.scale(0.9375f, 0.9375f, 0.9375f);
        }
        if (spirit.baby) {
            modelPose.scale(0.5f, 0.5f, 0.5f);
        }
        modelPose.translate(0.0, -1.5009998593782101, 0.0);
        try {
            spirit.submit(modelPose, collector, color);
        } catch (RuntimeException exception) {
            spirit.disable();
            if (!warned) {
                warned = true;
                LOGGER.warn("Could not submit a spirit model", exception);
            }
        } finally {
            while (!modelPose.isEmpty()) {
                modelPose.popPose();
            }
        }
    }

    /** One rising spirit: where its thing died, which way it faced, and its resting model. */
    private static final class Spirit {
        final double x;
        final double y;
        final double z;
        final float bodyYaw;
        final boolean player;
        final boolean baby;
        final long start;
        private Model<?> model;

        private Spirit(LivingEntity entity, long start, Model<?> model) {
            this.x = entity.getX();
            this.y = entity.getY();
            this.z = entity.getZ();
            this.bodyYaw = entity.yBodyRot;
            this.player = entity instanceof AbstractClientPlayer;
            this.baby = entity.isBaby();
            this.start = start;
            this.model = model;
        }

        static Spirit of(LivingEntity entity, long start) {
            var renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(entity);
            if (!(renderer instanceof LivingEntityRenderer<?, ?, ?> living)) {
                return null;
            }
            Model<?> model = Model.of(living, entity);
            return model == null ? null : new Spirit(entity, start, model);
        }

        float progress(long now) {
            return Math.min(1.0f, (float) (now - start) / DURATION_MILLIS);
        }

        void submit(PoseStack pose, SubmitNodeCollector collector, int color) {
            if (model != null) {
                model.submit(pose, collector, color);
            }
        }

        void disable() {
            model = null;
        }
    }

    /**
     * A living renderer's model with a fresh, resting render state, wearing the texture of the
     * entity itself (its variant or skin).
     */
    private record Model<S extends LivingEntityRenderState>(net.minecraft.client.model.EntityModel<? super S> model,
                                                            S state, Identifier texture) {

        @SuppressWarnings("unchecked")
        static <S extends LivingEntityRenderState> Model<S> of(LivingEntityRenderer<?, S, ?> renderer, LivingEntity entity) {
            S state = renderer.createRenderState();
            state.isBaby = entity.isBaby();
            S own = ((LivingEntityRenderer<LivingEntity, S, ?>) renderer).createRenderState(entity, 1.0f);
            return new Model<>(renderer.getModel(), state, renderer.getTextureLocation(own));
        }

        void submit(PoseStack pose, SubmitNodeCollector collector, int color) {
            // The full overload: the short one takes its third int as the outline colour and tints white.
            collector.submitModel(model, state, pose, RenderTypes.entityTranslucent(texture), FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY, color, null, 0, null);
        }
    }
}
