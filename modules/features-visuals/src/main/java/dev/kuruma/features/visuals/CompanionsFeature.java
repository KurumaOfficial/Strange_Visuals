package dev.kuruma.features.visuals;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.EntityTexture;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.features.visuals.companion.CompanionKind;
import dev.kuruma.features.visuals.companion.CompanionMotion;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.fish.Pufferfish;
import org.joml.Quaternionf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A creature that follows one's own player - a bat, a parrot, a fairy, a bee, a vex, an axolotl, a
 * fox, a pig, a frog, a pufferfish, a slime or a raven - drawn with the game's own model of it, on the client only
 * (ADR-0425, ADR-0473, ADR-0474). The raven is the parrot's model in a picture of our own: the picture is put in the
 * texture manager when the raven is made and taken out when it goes, and only this creature's render state is drawn
 * with it, so parrots in the world keep their own.
 * Each is an item of the cosmetics menu; one is worn at a time. The creature is a client-side entity
 * that never joins the world: it is ticked here at the game's rate, placed by {@link CompanionMotion}
 * and submitted in the entity pass, so nothing is sent and nothing else sees it.
 *
 * <p>While no companion is worn the entity pass is not asked for anything (the override slot is
 * empty) and no creature exists. The per-frame work allocates nothing of its own: the creature and
 * its render state are made once when it is put on.
 */
public final class CompanionsFeature extends Feature implements WorldRender.EntityEffect {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");
    private static final long TICK_MILLIS = 50L;
    private static final int MAX_CATCH_UP = 3;

    private final StringSetting worn = settings().string("worn", "", 32);
    private final FloatSetting radius = settings().steppedFloat("radius", 0.65f, 0.15f, 2.5f, 0.01f);
    private final FloatSetting height = settings().steppedFloat("height", 0.95f, -0.5f, 3.0f, 0.01f);
    private final FloatSetting speed = settings().steppedFloat("speed", 1.15f, 0.05f, 5.0f, 0.01f);
    private final FloatSetting scale = settings().steppedFloat("scale", 0.55f, 0.15f, 2.0f, 0.01f);
    private final BooleanSetting firstPerson = settings().bool("firstperson", true);

    private final CompanionMotion motion = new CompanionMotion();
    private final Quaternionf turn = new Quaternionf();
    private final EntityTexture pictureSwap = state -> state == this.renderState ? this.picture : null;
    private Identifier picture;
    private Overrides overrides;
    private Entity creature;
    private CompanionKind creatureKind;
    private ClientLevel creatureLevel;
    private EntityRenderer<Entity, EntityRenderState> renderer;
    private EntityRenderState renderState;
    private long lastTick;
    private boolean installed;
    private String failed = "";

    public CompanionsFeature() {
        super("companions", FeatureCategory.VISUALS);
    }

    @Override
    public boolean alwaysEnabled() {
        return true;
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
        overrides = services.require(Overrides.class);
        var cosmetics = services.require(Cosmetics.class);
        List<Setting<?>> shown = List.of(radius, height, speed, scale, firstPerson);
        var category = new Cosmetics.Category("companions", "cosmetics.category.companions");
        for (CompanionKind kind : CompanionKind.values()) {
            cosmetics.register(category, new Cosmetics.Item("companion_" + kind.id(), "cosmetics.companion." + kind.id(),
                "cosmetics.companion.desc", shown, () -> kind.id().equals(worn.value()), on -> wear(kind, on),
                (pose, collector, light, state, model) -> { },
                (pose, collector, light, state, model) -> drawBesideDoll(kind, pose, collector)));
        }
        sync();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        sync();
    }

    private void wear(CompanionKind kind, boolean on) {
        if (on) {
            worn.set(kind.id());
        } else if (kind.id().equals(worn.value())) {
            worn.set("");
        }
        sync();
    }

    /** Fills the entity pass slot while a companion is worn, and empties it (and drops the creature) when none is. */
    private void sync() {
        if (overrides == null) {
            return;
        }
        boolean want = CompanionKind.of(worn.value()) != null;
        if (want && !installed) {
            overrides.set(OverrideSlots.COMPANION_MODEL, this);
            installed = true;
        } else if (!want && installed) {
            overrides.clear(OverrideSlots.COMPANION_MODEL);
            installed = false;
            release();
            dropPicture();
        }
        if (!worn.value().equals(failed)) {
            failed = "";
        }
    }

    private void release() {
        creature = null;
        creatureKind = null;
        creatureLevel = null;
        renderer = null;
        renderState = null;
        lastTick = 0L;
        motion.reset();
    }

    @Override
    public void submit(PoseStack pose, CameraRenderState camera, SubmitNodeCollector collector) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        CompanionKind kind = CompanionKind.of(worn.value());
        if (kind == null || player == null || minecraft.level == null || player.isSpectator()
            || minecraft.options.getCameraType().isFirstPerson() && !firstPerson.get()
            || !ensure(minecraft.level, kind)) {
            return;
        }
        float partial = advance(player, kind);
        float size = scale.get();
        double x = creature.xo + (creature.getX() - creature.xo) * partial;
        double y = creature.yo + (creature.getY() - creature.yo) * partial;
        double z = creature.zo + (creature.getZ() - creature.zo) * partial;
        renderer.extractRenderState(creature, renderState, partial);
        pose.pushPose();
        pose.translate(x - camera.pos.x, y - camera.pos.y, z - camera.pos.z);
        pose.scale(size, size, size);
        minecraft.getEntityRenderDispatcher().submit(renderState, camera, 0.0, 0.0, 0.0, pose, collector);
        pose.popPose();
    }

    /** The creature, standing beside the doll of the cosmetics menu, turned to face the front. */
    private void drawBesideDoll(CompanionKind kind, PoseStack pose, SubmitNodeCollector collector) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || !ensure(minecraft.level, kind)) {
            return;
        }
        float partial = Math.min(1.0f, (Util.getMillis() - lastTick) / (float) TICK_MILLIS);
        renderer.extractRenderState(creature, renderState, partial);
        float size = scale.get();
        pose.pushPose();
        pose.translate(-0.55f, 1.501f, -0.45f);
        pose.mulPose(turn.rotationZ((float) Math.PI));
        pose.scale(size, size, size);
        minecraft.getEntityRenderDispatcher().submit(renderState, DOLL_CAMERA, 0.0, 0.0, 0.0, pose, collector);
        pose.popPose();
    }

    private static final CameraRenderState DOLL_CAMERA = new CameraRenderState();

    /** Makes the creature of {@code kind} for {@code level} when there is none; {@code false} when it cannot be made. */
    @SuppressWarnings("unchecked")
    private boolean ensure(ClientLevel level, CompanionKind kind) {
        if (creature != null && creatureKind == kind && creatureLevel == level) {
            return true;
        }
        if (kind.id().equals(failed)) {
            return false;
        }
        release();
        try {
            Entity made = kind.type().create(level, EntitySpawnReason.LOAD);
            if (made == null) {
                throw new IllegalStateException("no creature of " + kind.id());
            }
            made.setSilent(true);
            made.setNoGravity(true);
            made.setInvulnerable(true);
            made.noPhysics = true;
            if (made instanceof Mob mob) {
                mob.setNoAi(true);
            }
            renderer = (EntityRenderer<Entity, EntityRenderState>) Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(made);
            renderState = renderer.createRenderState();
            creature = made;
            creatureKind = kind;
            creatureLevel = level;
            usePicture(kind);
            return true;
        } catch (RuntimeException e) {
            failed = kind.id();
            release();
            LOGGER.error("Companion '{}' cannot be made; it is not drawn", kind.id(), e);
            return false;
        }
    }

    /**
     * Puts the picture of {@code kind}, if it has one, in the texture manager and the entity texture slot; takes out
     * the one of a kind worn before. Render thread, once per creature made.
     */
    private void usePicture(CompanionKind kind) {
        dropPicture();
        if (kind.picture() == null) {
            return;
        }
        try (InputStream in = CompanionsFeature.class.getResourceAsStream(kind.picture())) {
            if (in == null) {
                LOGGER.error("The picture {} of companion '{}' is missing; it keeps the creature's own", kind.picture(), kind.id());
                return;
            }
            NativeImage image = NativeImage.read(in);
            Identifier id = Identifier.fromNamespaceAndPath("kuruma", "companions/" + kind.id());
            Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(() -> "kuruma companion", image));
            picture = id;
            overrides.set(OverrideSlots.ENTITY_TEXTURE, pictureSwap);
        } catch (IOException e) {
            LOGGER.error("The picture {} of companion '{}' cannot be read; it keeps the creature's own", kind.picture(), kind.id(), e);
        }
    }

    private void dropPicture() {
        if (picture == null) {
            return;
        }
        overrides.clear(OverrideSlots.ENTITY_TEXTURE);
        Minecraft.getInstance().getTextureManager().release(picture);
        picture = null;
    }

    /** Ticks the creature for the time that has passed, at most a few ticks at once; returns how far into the next tick it is. */
    private float advance(LocalPlayer player, CompanionKind kind) {
        long now = Util.getMillis();
        if (lastTick == 0L || now - lastTick > TICK_MILLIS * 10L) {
            lastTick = now - TICK_MILLIS;
            motion.reset();
        }
        int ticks = 0;
        while (now - lastTick >= TICK_MILLIS && ticks < MAX_CATCH_UP) {
            tick(player, kind);
            lastTick += TICK_MILLIS;
            ticks++;
        }
        if (now - lastTick >= TICK_MILLIS) {
            lastTick = now;
        }
        return Math.min(1.0f, (now - lastTick) / (float) TICK_MILLIS);
    }

    private void tick(LocalPlayer player, CompanionKind kind) {
        creature.setOldPosAndRot();
        if (creature instanceof LivingEntity living) {
            living.yBodyRotO = living.yBodyRot;
            living.yHeadRotO = living.yHeadRot;
        }
        creature.tickCount++;
        motion.step(kind.gait(), player.getX(), player.getY(), player.getZ(), player.yBodyRot, player.onGround(),
            radius.get(), height.get(), speed.get());
        place(kind);
        if (creature instanceof Pufferfish fish) {
            int puff = CompanionMotion.puff(creature.tickCount * (TICK_MILLIS / 1000.0));
            if (fish.getPuffState() != puff) {
                fish.setPuffState(puff);
            }
        }
        creature.setDeltaMovement(motion.moveX, motion.moveY, motion.moveZ);
        try {
            creature.tick();
        } catch (RuntimeException e) {
            failed = kind.id();
            release();
            LOGGER.error("Companion '{}' failed while ticking; it is not drawn", kind.id(), e);
            return;
        }
        place(kind);
    }

    /** Puts the creature where the motion says, turned its way; the game's own tick moves it a little on its own. */
    private void place(CompanionKind kind) {
        creature.setPos(motion.x, motion.y + motion.hop, motion.z);
        creature.setYRot(motion.yaw);
        creature.setXRot(0.0f);
        creature.setOnGround(motion.grounded(kind.gait()));
        if (creature instanceof LivingEntity living) {
            living.yBodyRot = motion.yaw;
            living.yHeadRot = motion.yaw;
        }
    }
}
